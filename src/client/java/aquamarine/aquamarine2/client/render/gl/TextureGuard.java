package aquamarine.aquamarine2.client.render.gl;

import static org.lwjgl.opengl.GL33C.*;

/**
 * A tiny save/restore of the texture binding NanoVG touches outside its own flush: the bound 2D texture of the active
 * unit and the pixel-unpack buffer. NanoVG uploads new font glyphs and images the moment they are needed, binding its
 * textures with raw GL. Minecraft keeps a Java-side cache of the bound texture and skips binds it thinks are already
 * done, so after such an upload its own next glyph upload went into NanoVG's texture (vanilla letters turned into
 * blanks and garbage). Restoring the binding keeps that cache true. Three cheap queries, no allocation.
 */
public final class TextureGuard {
    private static final TextureGuard[] POOL = new TextureGuard[8];
    private static int depth;

    private int activeUnit;
    private int texture;
    private int unpackBuffer;

    private TextureGuard() {
    }

    public static TextureGuard save() {
        TextureGuard guard;
        if (depth < POOL.length) {
            guard = POOL[depth];
            if (guard == null) {
                guard = new TextureGuard();
                POOL[depth] = guard;
            }
        } else {
            guard = new TextureGuard();
        }
        depth++;
        guard.activeUnit = glGetInteger(GL_ACTIVE_TEXTURE);
        guard.texture = glGetInteger(GL_TEXTURE_BINDING_2D);
        guard.unpackBuffer = glGetInteger(GL_PIXEL_UNPACK_BUFFER_BINDING);
        if (guard.unpackBuffer != 0) {
            // NanoVG reads its pixels from client memory
            glBindBuffer(GL_PIXEL_UNPACK_BUFFER, 0);
        }
        return guard;
    }

    public void restore() {
        depth = Math.max(0, depth - 1);
        glActiveTexture(activeUnit);
        glBindTexture(GL_TEXTURE_2D, texture);
        if (unpackBuffer != 0) {
            glBindBuffer(GL_PIXEL_UNPACK_BUFFER, unpackBuffer);
        }
    }
}
