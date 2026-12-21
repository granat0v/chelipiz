package zombie.client.render.gl;

import static org.lwjgl.opengl.GL33C.*;

/**
 * An off-screen framebuffer (RGBA8) managed with raw OpenGL.
 * <ul>
 *     <li>{@code repeatX}: horizontal wrap = repeat (seamless strips).</li>
 *     <li>{@code mipmaps}: trilinear filtering; call {@link #generateMipmaps()} after rendering.</li>
 * </ul>
 */
public final class RenderTarget {
    private final boolean repeatX;
    private final boolean mipmaps;
    private final int internalFormat;

    private int framebuffer;
    private int texture;
    private int width;
    private int height;

    public RenderTarget() {
        this(false, false);
    }

    public RenderTarget(boolean repeatX, boolean mipmaps) {
        this(repeatX, mipmaps, GL_RGBA8);
    }

    /** @param internalFormat {@code GL_RGBA8} or {@code GL_RGBA16F} (feedback buffers, averages) */
    public RenderTarget(boolean repeatX, boolean mipmaps, int internalFormat) {
        this.repeatX = repeatX;
        this.mipmaps = mipmaps;
        this.internalFormat = internalFormat;
    }

    public void ensureSize(int newWidth, int newHeight) {
        newWidth = Math.max(1, newWidth);
        newHeight = Math.max(1, newHeight);
        if (framebuffer != 0 && newWidth == width && newHeight == height) {
            return;
        }
        delete();
        width = newWidth;
        height = newHeight;

        int prevActive = glGetInteger(GL_ACTIVE_TEXTURE);
        glActiveTexture(GL_TEXTURE0);
        int prevTex0 = glGetInteger(GL_TEXTURE_BINDING_2D);
        int levels = mipmaps ? 1 + (int) Math.floor(Math.log(Math.max(width, height)) / Math.log(2)) : 1;
        texture = glGenTextures();
        glBindTexture(GL_TEXTURE_2D, texture);
        glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MIN_FILTER, mipmaps ? GL_LINEAR_MIPMAP_LINEAR : GL_LINEAR);
        glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MAG_FILTER, GL_LINEAR);
        glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_S, repeatX ? GL_REPEAT : GL_CLAMP_TO_EDGE);
        glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_T, GL_CLAMP_TO_EDGE);
        glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_BASE_LEVEL, 0);
        glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MAX_LEVEL, levels - 1);
        int w = width;
        int h = height;
        for (int level = 0; level < levels; level++) {
            glTexImage2D(GL_TEXTURE_2D, level, internalFormat, w, h, 0, GL_RGBA,
                    internalFormat == GL_RGBA8 ? GL_UNSIGNED_BYTE : GL_FLOAT, 0L);
            w = Math.max(1, w / 2);
            h = Math.max(1, h / 2);
        }

        framebuffer = glGenFramebuffers();
        glBindFramebuffer(GL_FRAMEBUFFER, framebuffer);
        glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, texture, 0);
        int status = glCheckFramebufferStatus(GL_FRAMEBUFFER);
        glBindTexture(GL_TEXTURE_2D, prevTex0);
        glActiveTexture(prevActive);
        if (status != GL_FRAMEBUFFER_COMPLETE) {
            throw new IllegalStateException("Zombie render target is incomplete: 0x" + Integer.toHexString(status));
        }
    }

    /** Clears the colour to transparent black (state: binds this target). */
    public void clear() {
        bindAsOutput();
        glClearColor(0f, 0f, 0f, 0f);
        glClear(GL_COLOR_BUFFER_BIT);
    }

    public void bindAsOutput() {
        glBindFramebuffer(GL_FRAMEBUFFER, framebuffer);
        glViewport(0, 0, width, height);
    }

    public void generateMipmaps() {
        if (mipmaps && texture != 0) {
            glBindTexture(GL_TEXTURE_2D, texture);
            glGenerateMipmap(GL_TEXTURE_2D);
        }
    }

    public int texture() {
        return texture;
    }

    public int width() {
        return width;
    }

    public int height() {
        return height;
    }

    public void delete() {
        if (framebuffer != 0) {
            glDeleteFramebuffers(framebuffer);
            framebuffer = 0;
        }
        if (texture != 0) {
            glDeleteTextures(texture);
            texture = 0;
        }
    }
}
