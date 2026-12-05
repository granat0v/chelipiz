package aquamarine.aquamarine2.client.render;

import aquamarine.aquamarine2.Aquamarine2;
import org.lwjgl.opengl.GL11C;
import org.lwjgl.opengl.GL12C;
import org.lwjgl.opengl.GL30C;
import org.lwjgl.stb.STBImage;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;

/**
 * Loads crisp supersampled RGBA8 vector icons and the Aquamarine mark into OpenGL textures.
 */
public final class SpriteAtlas implements AutoCloseable {
    public enum Icon {
        COMBAT(0),
        MOVEMENT(1),
        VISUALS(2),
        PLAYER(3),
        LAYERS(4),
        HUD(5),
        THEMES(6),
        CONFIGS(7),
        SETTINGS(8),
        SEARCH(9),
        CENTER_ALIGN(10),
        STAR_OUTLINE(11),
        STAR_FILLED(12),
        RESET(13),
        CHECK(14),
        CLOSE(15),
        PLUS(16),
        TRASH(17),
        COPY(18),
        IMPORT(19),
        CHEVRON_DOWN(20),
        CHEVRON_RIGHT(21),
        KEYBOARD(22),
        SLIDERS(23),
        SHIELD(24),
        HEART(25),
        ZAP(26),
        COMPASS(27),
        CLOCK(28),
        DROPLET(29),
        WAVES(30),
        SHADOW(31);

        private final int index;

        Icon(int index) {
            this.index = index;
        }

        public int index() {
            return index;
        }
    }

    private static final int ATLAS_COLS = 8;
    private static final int ATLAS_ROWS = 4;

    private int logoTexId = 0;
    private int iconsTexId = 0;
    private boolean initialized = false;

    public void initIfNeeded() {
        if (initialized) {
            return;
        }
        logoTexId = loadTexture("/assets/aquamarine2/textures/logo.png");
        iconsTexId = loadTexture("/assets/aquamarine2/textures/icons.png");
        initialized = true;
    }

    private static int loadTexture(String resourcePath) {
        try (InputStream in = SpriteAtlas.class.getResourceAsStream(resourcePath)) {
            if (in == null) {
                Aquamarine2.LOGGER.error("Missing texture resource: {}", resourcePath);
                return 0;
            }
            byte[] rawBytes = in.readAllBytes();
            ByteBuffer encoded = MemoryUtil.memAlloc(rawBytes.length);
            encoded.put(rawBytes).flip();

            try (MemoryStack stack = MemoryStack.stackPush()) {
                IntBuffer w = stack.mallocInt(1);
                IntBuffer h = stack.mallocInt(1);
                IntBuffer ch = stack.mallocInt(1);
                STBImage.stbi_set_flip_vertically_on_load(false);
                ByteBuffer decoded = STBImage.stbi_load_from_memory(encoded, w, h, ch, 4);
                if (decoded == null) {
                    Aquamarine2.LOGGER.error("stbi_load failed for {}: {}", resourcePath, STBImage.stbi_failure_reason());
                    return 0;
                }
                try {
                    int tex = GL11C.glGenTextures();
                    GL11C.glBindTexture(GL11C.GL_TEXTURE_2D, tex);
                    GL11C.glPixelStorei(GL11C.GL_UNPACK_ALIGNMENT, 4);
                    GL11C.glTexImage2D(GL11C.GL_TEXTURE_2D, 0, GL11C.GL_RGBA8, w.get(0), h.get(0), 0, GL11C.GL_RGBA, GL11C.GL_UNSIGNED_BYTE, decoded);
                    GL30C.glGenerateMipmap(GL11C.GL_TEXTURE_2D);
                    GL11C.glTexParameteri(GL11C.GL_TEXTURE_2D, GL11C.GL_TEXTURE_MIN_FILTER, GL11C.GL_LINEAR_MIPMAP_LINEAR);
                    GL11C.glTexParameteri(GL11C.GL_TEXTURE_2D, GL11C.GL_TEXTURE_MAG_FILTER, GL11C.GL_LINEAR);
                    GL11C.glTexParameteri(GL11C.GL_TEXTURE_2D, GL11C.GL_TEXTURE_WRAP_S, GL12C.GL_CLAMP_TO_EDGE);
                    GL11C.glTexParameteri(GL11C.GL_TEXTURE_2D, GL11C.GL_TEXTURE_WRAP_T, GL12C.GL_CLAMP_TO_EDGE);
                    return tex;
                } finally {
                    STBImage.stbi_image_free(decoded);
                }
            } finally {
                MemoryUtil.memFree(encoded);
            }
        } catch (IOException e) {
            Aquamarine2.LOGGER.error("Failed loading texture {}", resourcePath, e);
            return 0;
        }
    }

    public int logoTextureId() {
        return logoTexId;
    }

    public int iconsTextureId() {
        return iconsTexId;
    }

    public float u0(Icon icon) {
        return (icon.index() % ATLAS_COLS) / (float) ATLAS_COLS;
    }

    public float v0(Icon icon) {
        return (icon.index() / ATLAS_COLS) / (float) ATLAS_ROWS;
    }

    public float u1(Icon icon) {
        return ((icon.index() % ATLAS_COLS) + 1) / (float) ATLAS_COLS;
    }

    public float v1(Icon icon) {
        return ((icon.index() / ATLAS_COLS) + 1) / (float) ATLAS_ROWS;
    }

    @Override
    public void close() {
        if (logoTexId != 0) {
            GL11C.glDeleteTextures(logoTexId);
            logoTexId = 0;
        }
        if (iconsTexId != 0) {
            GL11C.glDeleteTextures(iconsTexId);
            iconsTexId = 0;
        }
        initialized = false;
    }
}
