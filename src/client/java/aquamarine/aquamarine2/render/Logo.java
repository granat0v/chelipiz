package aquamarine.aquamarine2.render;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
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
        if (texture > 0) return;
        try (InputStream in = Logo.class.getClassLoader()
                .getResourceAsStream("assets/aquamarine2/logo.png")) {
            if (in == null) return;
            BufferedImage img = ImageIO.read(in);
            if (img == null) return;
            width = img.getWidth();
            height = img.getHeight();
            int[] px = img.getRGB(0, 0, width, height, null, 0, width);
            ByteBuffer buf = org.lwjgl.BufferUtils.createByteBuffer(px.length * 4);
            for (int p : px) {
                int a = (p >>> 24) & 0xFF;
                buf.put((byte) 0xFF).put((byte) 0xFF).put((byte) 0xFF).put((byte) a);
            }
            buf.flip();
            texture = GL11.glGenTextures();
            GL11.glBindTexture(GL11.GL_TEXTURE_2D, texture);
            GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_LINEAR);
            GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_LINEAR);
            GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_S, GL11.GL_REPEAT);
            GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_T, GL11.GL_REPEAT);
            GL11.glTexImage2D(GL11.GL_TEXTURE_2D, 0, GL11.GL_RGBA, width, height, 0,
                    GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, buf);
            GL11.glBindTexture(GL11.GL_TEXTURE_2D, 0);
        } catch (IOException ignored) {
        }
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
