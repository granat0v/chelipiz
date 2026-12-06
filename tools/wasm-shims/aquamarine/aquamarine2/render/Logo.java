package aquamarine.aquamarine2.render;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

import org.lwjgl.opengl.GL11;

/** Loads the bundled logo.png into an OpenGL texture (luminance-alpha). */
public final class Logo {
    private static int texture = -1;
    private static int width, height;

    private Logo() {}

    public static void ensure() {
        throw new UnsupportedOperationException("wasm-shim");
    }

    public static int texture() { ensure(); return texture; }
    public static int width() { ensure(); return width; }
    public static int height() { ensure(); return height; }

    /** Draw the logo at (x, y) with the given height; returns drawn width. */
    public static float draw(ShapeBatch b, float x, float y, float h, int argb) {
        ensure();
        if (texture <= 0) return 0;
        float w = h * (width / (float) height);
        b.texture(texture);
        b.texturedRect(x, y, w, h, 0f, 0f, 1f, 1f, argb);
        return w;
    }
}
