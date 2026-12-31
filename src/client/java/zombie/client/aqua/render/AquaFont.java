package zombie.client.aqua.render;

import zombie.client.aqua.TopHud;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.FreeTypeUtil;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.resource.Resource;
import net.minecraft.util.Identifier;
import org.lwjgl.PointerBuffer;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.util.freetype.FT_Bitmap;
import org.lwjgl.util.freetype.FT_Face;
import org.lwjgl.util.freetype.FT_GlyphSlot;
import org.lwjgl.util.freetype.FreeType;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Optional;

/**
 * High-DPI FreeType TrueType font renderer with subpixel float positioning and linear texture filtering.
 * Remains razor-sharp at any ClickGUI or HUD scale without bitmap stair-stepping.
 */
public final class AquaFont {
    private static final int RASTER_HEIGHT = 48;
    private static final int ATLAS_SIZE = 1024;
    private static final int GLYPH_PAD = 3;

    private final String fontPath;
    private ByteBuffer fontMemory;
    private FT_Face face;
    private NativeImage atlasImage;
    private NativeImageBackedTexture atlasTexture;
    private final Int2ObjectMap<Glyph> glyphs = new Int2ObjectOpenHashMap<>();

    private int cursorX = GLYPH_PAD;
    private int cursorY = GLYPH_PAD;
    private int rowHeight = 0;
    private float ascenderPx = 38.0f;
    private float lineHeightPx = 56.0f;
    private boolean initialized = false;
    private boolean dirty = false;

    private record Glyph(
            float u0,
            float v0,
            float u1,
            float v1,
            float width,
            float height,
            float bearingX,
            float bearingY,
            float advance
    ) {
    }

    public AquaFont(String fontFileName) {
        this.fontPath = "font/" + fontFileName;
    }

    private void ensureInitialized() {
        if (initialized) {
            return;
        }
        initialized = true;
        try {
            Identifier id = Identifier.of(TopHud.MOD_ID, fontPath);
            Optional<Resource> resOpt = MinecraftClient.getInstance().getResourceManager().getResource(id);
            byte[] bytes;
            if (resOpt.isPresent()) {
                try (InputStream in = resOpt.get().getInputStream()) {
                    bytes = in.readAllBytes();
                }
            } else {
                String cp = "/assets/" + TopHud.MOD_ID + "/" + fontPath;
                try (InputStream in = AquaFont.class.getResourceAsStream(cp)) {
                    if (in == null) {
                        TopHud.LOGGER.error("Missing font resource: {}", cp);
                        return;
                    }
                    bytes = in.readAllBytes();
                }
            }

            fontMemory = MemoryUtil.memAlloc(bytes.length);
            fontMemory.put(bytes).flip();

            atlasImage = new NativeImage(NativeImage.Format.RGBA, ATLAS_SIZE, ATLAS_SIZE, false);
            atlasImage.fillRect(0, 0, ATLAS_SIZE, ATLAS_SIZE, 0x00FFFFFF);

            synchronized (FreeTypeUtil.LOCK) {
                try (MemoryStack stack = MemoryStack.stackPush()) {
                    PointerBuffer ptr = stack.mallocPointer(1);
                    long lib = FreeTypeUtil.initialize();
                    int err = FreeType.FT_New_Memory_Face(lib, fontMemory, 0L, ptr);
                    if (err != 0) {
                        TopHud.LOGGER.error("FT_New_Memory_Face error {} for {}", err, fontPath);
                        return;
                    }
                    face = FT_Face.create(ptr.get(0));
                    FreeType.FT_Set_Pixel_Sizes(face, 0, RASTER_HEIGHT);

                    if (face.size() != null && face.size().metrics() != null) {
                        ascenderPx = face.size().metrics().ascender() / 64.0f;
                        lineHeightPx = face.size().metrics().height() / 64.0f;
                    }
                }

                for (int cp = 32; cp <= 126; cp++) {
                    bakeGlyphLocked(cp);
                }
                for (int cp = 0x0400; cp <= 0x045F; cp++) {
                    bakeGlyphLocked(cp);
                }
                int[] extras = {'—', '–', '•', '…', '°', '×', '✓', '«', '»', '№', '₽', '€', '$', '↑', '↓', '←', '→', '∞'};
                for (int cp : extras) {
                    bakeGlyphLocked(cp);
                }
            }

            atlasTexture = new NativeImageBackedTexture(() -> "aquamarine_font_" + fontPath, atlasImage);
            dirty = false;
        } catch (Exception e) {
            TopHud.LOGGER.error("Failed to initialize AquaFont {}", fontPath, e);
        }
    }

    private Glyph getGlyph(int codepoint) {
        Glyph g = glyphs.get(codepoint);
        if (g != null) {
            return g;
        }
        if (face == null || atlasImage == null) {
            return null;
        }
        synchronized (FreeTypeUtil.LOCK) {
            g = bakeGlyphLocked(codepoint);
        }
        if (dirty && atlasTexture != null) {
            atlasTexture.upload();
            dirty = false;
        }
        return g;
    }

    private Glyph bakeGlyphLocked(int codepoint) {
        if (face == null || atlasImage == null) {
            return null;
        }
        if (FreeType.FT_Load_Char(face, codepoint, FreeType.FT_LOAD_RENDER) != 0) {
            return glyphs.get('?');
        }
        FT_GlyphSlot slot = face.glyph();
        if (slot == null) {
            return null;
        }
        FT_Bitmap bmp = slot.bitmap();
        int bw = bmp.width();
        int bh = bmp.rows();
        int pitch = bmp.pitch();
        float advance = slot.advance().x() / 64.0f;
        float bearingX = slot.bitmap_left();
        float bearingY = slot.bitmap_top();

        if (bw <= 0 || bh <= 0) {
            Glyph space = new Glyph(0f, 0f, 0f, 0f, 0f, 0f, bearingX, bearingY, advance);
            glyphs.put(codepoint, space);
            return space;
        }

        if (cursorX + bw + GLYPH_PAD >= ATLAS_SIZE) {
            cursorX = GLYPH_PAD;
            cursorY += rowHeight + GLYPH_PAD;
            rowHeight = 0;
        }
        if (cursorY + bh + GLYPH_PAD >= ATLAS_SIZE) {
            return glyphs.get('?');
        }

        ByteBuffer buf = bmp.buffer(bh * Math.abs(pitch));
        if (buf != null) {
            for (int row = 0; row < bh; row++) {
                int rowOffset = pitch >= 0 ? row * pitch : (bh - 1 - row) * (-pitch);
                for (int col = 0; col < bw; col++) {
                    int alpha = buf.get(rowOffset + col) & 0xFF;
                    if (alpha > 0) {
                        atlasImage.setColorArgb(cursorX + col, cursorY + row, (alpha << 24) | 0x00FFFFFF);
                    }
                }
            }
        }

        float inv = 1.0f / (float) ATLAS_SIZE;
        Glyph baked = new Glyph(
                cursorX * inv,
                cursorY * inv,
                (cursorX + bw) * inv,
                (cursorY + bh) * inv,
                bw,
                bh,
                bearingX,
                bearingY,
                advance
        );

        cursorX += bw + GLYPH_PAD;
        rowHeight = Math.max(rowHeight, bh);
        dirty = true;
        glyphs.put(codepoint, baked);
        return baked;
    }

    public boolean canRender(int codepoint) {
        if (codepoint == ' ') {
            return true;
        }
        ensureInitialized();
        if (face == null) {
            return false;
        }
        synchronized (FreeTypeUtil.LOCK) {
            return FreeType.FT_Get_Char_Index(face, codepoint) != 0;
        }
    }

    public float getCharAdvance(int codepoint, float size) {
        ensureInitialized();
        if (face == null) {
            return MinecraftClient.getInstance().textRenderer.getWidth(Character.toString(codepoint)) * (size / 9.0f);
        }
        Glyph g = getGlyph(codepoint);
        return g != null ? g.advance * (size / (float) RASTER_HEIGHT) : 0.0f;
    }

    public float getWidth(String text, float size) {
        if (text == null || text.isEmpty()) {
            return 0.0f;
        }
        ensureInitialized();
        if (face == null) {
            return MinecraftClient.getInstance().textRenderer.getWidth(text) * (size / 9.0f);
        }
        float scale = size / (float) RASTER_HEIGHT;
        float width = 0.0f;
        for (int i = 0; i < text.length(); ) {
            int cp = text.codePointAt(i);
            i += Character.charCount(cp);
            Glyph g = getGlyph(cp);
            if (g != null) {
                width += g.advance * scale;
            }
        }
        return width;
    }

    public float getCapHeight(float size) {
        ensureInitialized();
        return (ascenderPx * 0.72f) * (size / (float) RASTER_HEIGHT);
    }

    public float getLineHeight(float size) {
        ensureInitialized();
        return lineHeightPx * (size / (float) RASTER_HEIGHT);
    }

    public void draw(DrawContext context, String text, float x, float y, float size, int argbColor) {
        if (text == null || text.isEmpty() || ColorUtil.alpha(argbColor) <= 1) {
            return;
        }
        ensureInitialized();
        if (atlasTexture == null || atlasTexture.getGlTextureView() == null) {
            context.drawText(MinecraftClient.getInstance().textRenderer, text, Math.round(x), Math.round(y), argbColor, false);
            return;
        }

        float scale = size / (float) RASTER_HEIGHT;
        float baselineY = y + ascenderPx * scale;
        float penX = x;

        GpuSampler linearSampler = RenderSystem.getSamplerCache().get(FilterMode.LINEAR);
        TextureSetup texSetup = TextureSetup.of(atlasTexture.getGlTextureView(), linearSampler);

        for (int i = 0; i < text.length(); ) {
            int cp = text.codePointAt(i);
            i += Character.charCount(cp);
            Glyph g = getGlyph(cp);
            if (g == null) {
                continue;
            }
            if (g.width > 0.0f && g.height > 0.0f) {
                float gx0 = penX + g.bearingX * scale;
                float gy0 = baselineY - g.bearingY * scale;
                float gx1 = gx0 + g.width * scale;
                float gy1 = gy0 + g.height * scale;
                Render2DEngine.drawTexturedQuad(
                        context,
                        RenderPipelines.GUI_TEXTURED,
                        texSetup,
                        gx0, gy0, gx1, gy1,
                        g.u0, g.v0, g.u1, g.v1,
                        argbColor
                );
            }
            penX += g.advance * scale;
        }
    }

    /**
     * Draws text with a continuous animated brand shimmer wave across all glyphs.
     */
    public void drawShimmerVCentered(
            DrawContext context,
            String text,
            float x,
            float rowY,
            float rowHeight,
            float size,
            int accentArgb,
            int textPrimaryArgb,
            float timeSeconds,
            float alphaFactor
    ) {
        if (text == null || text.isEmpty() || alphaFactor <= 0.005f) {
            return;
        }
        ensureInitialized();
        float totalW = Math.max(1.0f, getWidth(text, size));
        float scale = size / (float) RASTER_HEIGHT;
        float capH = ascenderPx * 0.73f * scale;
        float baselineY = rowY + (rowHeight + capH) * 0.5f;

        if (atlasTexture == null || atlasTexture.getGlTextureView() == null) {
            int fallback = ColorUtil.brandShimmer(accentArgb, textPrimaryArgb, 0.5f, timeSeconds, alphaFactor);
            drawVCentered(context, text, x, rowY, rowHeight, size, fallback);
            return;
        }

        GpuSampler linearSampler = RenderSystem.getSamplerCache().get(FilterMode.LINEAR);
        TextureSetup texSetup = TextureSetup.of(atlasTexture.getGlTextureView(), linearSampler);

        float penX = x;
        for (int i = 0; i < text.length(); ) {
            int cp = text.codePointAt(i);
            i += Character.charCount(cp);
            Glyph g = getGlyph(cp);
            if (g == null) {
                continue;
            }
            if (g.width > 0.0f && g.height > 0.0f) {
                float gx0 = penX + g.bearingX * scale;
                float gy0 = baselineY - g.bearingY * scale;
                float gx1 = gx0 + g.width * scale;
                float gy1 = gy0 + g.height * scale;

                float u0 = (gx0 - x) / totalW;
                float u1 = (gx1 - x) / totalW;
                int cLeft = ColorUtil.brandShimmer(accentArgb, textPrimaryArgb, u0, timeSeconds, alphaFactor);
                int cRight = ColorUtil.brandShimmer(accentArgb, textPrimaryArgb, u1, timeSeconds, alphaFactor);

                Render2DEngine.drawTexturedQuadGradient(
                        context,
                        RenderPipelines.GUI_TEXTURED,
                        texSetup,
                        gx0, gy0, gx1, gy1,
                        g.u0, g.v0, g.u1, g.v1,
                        cLeft, cLeft, cRight, cRight
                );
            }
            penX += g.advance * scale;
        }
    }

    public void drawShimmerCentered(
            DrawContext context,
            String text,
            float centerX,
            float rowY,
            float rowHeight,
            float size,
            int accentArgb,
            int textPrimaryArgb,
            float timeSeconds,
            float alphaFactor
    ) {
        float w = getWidth(text, size);
        drawShimmerVCentered(context, text, centerX - w * 0.5f, rowY, rowHeight, size, accentArgb, textPrimaryArgb, timeSeconds, alphaFactor);
    }

    public void drawVCentered(DrawContext context, String text, float x, float rowY, float rowHeight, float size, int argbColor) {
        ensureInitialized();
        float scale = size / (float) RASTER_HEIGHT;
        float capH = ascenderPx * 0.73f * scale;
        float baselineY = rowY + (rowHeight + capH) * 0.5f;
        float topY = baselineY - ascenderPx * scale;
        draw(context, text, x, topY, size, argbColor);
    }

    public void drawCentered(DrawContext context, String text, float centerX, float rowY, float rowHeight, float size, int argbColor) {
        float w = getWidth(text, size);
        drawVCentered(context, text, centerX - w * 0.5f, rowY, rowHeight, size, argbColor);
    }

    public String trimToWidth(String text, float maxWidth, float size) {
        if (text == null || getWidth(text, size) <= maxWidth) {
            return text;
        }
        String ellipsis = "…";
        float ellW = getWidth(ellipsis, size);
        StringBuilder sb = new StringBuilder();
        float acc = 0.0f;
        float scale = size / (float) RASTER_HEIGHT;
        for (int i = 0; i < text.length(); ) {
            int cp = text.codePointAt(i);
            i += Character.charCount(cp);
            Glyph g = getGlyph(cp);
            float adv = g != null ? g.advance * scale : 0.0f;
            if (acc + adv + ellW > maxWidth) {
                break;
            }
            sb.appendCodePoint(cp);
            acc += adv;
        }
        return sb.append(ellipsis).toString();
    }
}
