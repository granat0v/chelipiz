package aquamarine.aquamarine2.client.render.font;

import aquamarine.aquamarine2.client.render.MeshBuilder;
import aquamarine.aquamarine2.client.render.Texture;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.TextureFormat;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import org.lwjgl.BufferUtils;
import org.lwjgl.stb.STBTTFontinfo;
import org.lwjgl.stb.STBTTPackContext;
import org.lwjgl.stb.STBTTPackRange;
import org.lwjgl.stb.STBTTPackedchar;
import org.lwjgl.stb.STBTruetype;
import org.lwjgl.system.MemoryStack;

import java.nio.ByteBuffer;
import java.nio.IntBuffer;

/**
 * Baked TTF glyph atlas, rendered through a single mesh.
 */
public class Font {
    public final Texture texture;
    private final int height;
    private final float ascent;
    private final Int2ObjectOpenHashMap<CharData> charMap = new Int2ObjectOpenHashMap<>();
    private static final int ATLAS_SIZE = 1024;

    public Font(ByteBuffer fontBuffer, int height) {
        this.height = height;

        STBTTFontinfo fontInfo = STBTTFontinfo.create();
        STBTruetype.stbtt_InitFont(fontInfo, fontBuffer);

        ByteBuffer bitmap = BufferUtils.createByteBuffer(ATLAS_SIZE * ATLAS_SIZE);

        STBTTPackedchar.Buffer[] cdata = {
            STBTTPackedchar.create(95),   // Basic latin
            STBTTPackedchar.create(96),   // Latin 1 supplement
            STBTTPackedchar.create(128),  // Latin extended-A
            STBTTPackedchar.create(144),  // Greek and coptic
            STBTTPackedchar.create(256)   // Cyrillic
        };

        STBTTPackContext packContext = STBTTPackContext.create();
        STBTruetype.stbtt_PackBegin(packContext, bitmap, ATLAS_SIZE, ATLAS_SIZE, 0, 1);

        STBTTPackRange.Buffer packRange = STBTTPackRange.create(cdata.length);
        packRange.put(STBTTPackRange.create().set(height, 32, null, 95, cdata[0], (byte) 1, (byte) 1));
        packRange.put(STBTTPackRange.create().set(height, 160, null, 96, cdata[1], (byte) 1, (byte) 1));
        packRange.put(STBTTPackRange.create().set(height, 256, null, 128, cdata[2], (byte) 1, (byte) 1));
        packRange.put(STBTTPackRange.create().set(height, 880, null, 144, cdata[3], (byte) 1, (byte) 1));
        packRange.put(STBTTPackRange.create().set(height, 1024, null, 256, cdata[4], (byte) 1, (byte) 1));
        packRange.flip();

        STBTruetype.stbtt_PackFontRanges(packContext, fontBuffer, 0, packRange);
        STBTruetype.stbtt_PackEnd(packContext);

        texture = new Texture(ATLAS_SIZE, ATLAS_SIZE, TextureFormat.RED8, FilterMode.LINEAR, FilterMode.LINEAR);
        texture.upload(bitmap);

        float scale = STBTruetype.stbtt_ScaleForPixelHeight(fontInfo, height);

        try (MemoryStack stack = MemoryStack.stackPush()) {
            IntBuffer ascent = stack.mallocInt(1);
            STBTruetype.stbtt_GetFontVMetrics(fontInfo, ascent, null, null);
            this.ascent = ascent.get(0) * scale;
        }

        float ipw = 1f / ATLAS_SIZE;
        float iph = 1f / ATLAS_SIZE;

        for (int i = 0; i < cdata.length; i++) {
            STBTTPackedchar.Buffer cbuf = cdata[i];
            int offset = packRange.get(i).first_unicode_codepoint_in_range();

            for (int j = 0; j < cbuf.capacity(); j++) {
                STBTTPackedchar packedChar = cbuf.get(j);

                charMap.put(j + offset, new CharData(
                    packedChar.xoff(),
                    packedChar.yoff(),
                    packedChar.xoff2(),
                    packedChar.yoff2(),
                    packedChar.x0() * ipw,
                    packedChar.y0() * iph,
                    packedChar.x1() * ipw,
                    packedChar.y1() * iph,
                    packedChar.xadvance()
                ));
            }
        }
    }

    public double getWidth(String string, double charScale) {
        double width = 0;
        int length = string.length();

        for (int i = 0; i < length; i++) {
            int cp = string.charAt(i);
            CharData c = charMap.get(cp);
            if (c == null) c = charMap.get(32);
            width += c.xAdvance() * charScale;
        }

        return width;
    }

    public int getHeight() {
        return height;
    }

    public float getAscent() {
        return ascent;
    }

    /**
     * Renders the string with its top-left corner at (x, y) scaled by charScale.
     * Returns the end x position.
     */
    public double render(MeshBuilder mesh, String string, double x, double y, int r, int g, int b, int a, double charScale) {
        y += ascent * charScale;

        int length = string.length();
        mesh.ensureCapacity(length * 4, length * 6);

        for (int i = 0; i < length; i++) {
            int cp = string.charAt(i);
            CharData c = charMap.get(cp);
            if (c == null) c = charMap.get(32);

            mesh.quad(
                mesh.vec2(x + c.x0() * charScale, y + c.y0() * charScale).vec2(c.u0(), c.v0()).color(r, g, b, a).next(),
                mesh.vec2(x + c.x0() * charScale, y + c.y1() * charScale).vec2(c.u0(), c.v1()).color(r, g, b, a).next(),
                mesh.vec2(x + c.x1() * charScale, y + c.y1() * charScale).vec2(c.u1(), c.v1()).color(r, g, b, a).next(),
                mesh.vec2(x + c.x1() * charScale, y + c.y0() * charScale).vec2(c.u1(), c.v0()).color(r, g, b, a).next()
            );

            x += c.xAdvance() * charScale;
        }

        return x;
    }

    private record CharData(float x0, float y0, float x1, float y1, float u0, float v0, float u1, float v1, float xAdvance) {}
}
