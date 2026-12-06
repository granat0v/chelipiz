package aquamarine.aquamarine2.client.media;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.lwjgl.stb.STBImage;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;

/**
 * Cover art of the current track as one square GPU texture. Decoding, cropping and scaling happen
 * on the backend thread that delivered the bytes; the render thread only copies the finished pixels
 * into the texture, so a large cover never costs a frame.
 */
public final class MediaArtwork {
    private static final Logger LOG = LoggerFactory.getLogger("aquamarine2/media");
    public static final int SIZE = 192;
    private static final int MAX_BYTES = 12 << 20;

    private record Pixels(String key, int[] argb, int average) {
    }

    private static volatile Pixels pending;
    private static NativeImageBackedTexture texture;
    private static String shownKey = "";
    private static int average = 0xFF808080;
    private static int version;

    private MediaArtwork() {
    }

    /**
     * Backend thread: decodes the cover of {@code trackKey}; empty data clears it. Sources may call
     * this from several threads (the PowerShell helper and MediaPlayerInfo); the last cover wins.
     */
    static void submit(String trackKey, byte[] data) {
        if (data == null || data.length == 0 || data.length > MAX_BYTES) {
            pending = new Pixels(trackKey, null, 0xFF808080);
            return;
        }
        BufferedImage image = decode(data);
        if (image == null || image.getWidth() < 2 || image.getHeight() < 2) {
            LOG.info("Cover art of \"{}\" could not be decoded ({} bytes, {})", trackKey.replace('\u001f', '/'), data.length, sniff(data));
            pending = new Pixels(trackKey, null, 0xFF808080);
            return;
        }
        pending = scale(trackKey, image);
    }

    /** ImageIO first (PNG, baseline JPEG, BMP, GIF); stb_image for what it refuses (progressive or odd JPEGs). */
    private static BufferedImage decode(byte[] data) {
        try {
            BufferedImage image = ImageIO.read(new ByteArrayInputStream(data));
            if (image != null) {
                return image;
            }
        } catch (Exception | LinkageError e) {
            LOG.debug("ImageIO could not decode cover art", e);
        }
        ByteBuffer buffer = MemoryUtil.memAlloc(data.length);
        try (MemoryStack stack = MemoryStack.stackPush()) {
            buffer.put(data).flip();
            IntBuffer w = stack.mallocInt(1);
            IntBuffer h = stack.mallocInt(1);
            IntBuffer n = stack.mallocInt(1);
            ByteBuffer rgba = STBImage.stbi_load_from_memory(buffer, w, h, n, 4);
            if (rgba == null) {
                return null;
            }
            try {
                int iw = w.get(0);
                int ih = h.get(0);
                int[] argb = new int[iw * ih];
                for (int i = 0; i < argb.length; i++) {
                    int r = rgba.get(i * 4) & 0xFF;
                    int g = rgba.get(i * 4 + 1) & 0xFF;
                    int b = rgba.get(i * 4 + 2) & 0xFF;
                    argb[i] = 0xFF000000 | r << 16 | g << 8 | b;
                }
                BufferedImage image = new BufferedImage(iw, ih, BufferedImage.TYPE_INT_ARGB);
                image.setRGB(0, 0, iw, ih, argb, 0, iw);
                return image;
            } finally {
                STBImage.stbi_image_free(rgba);
            }
        } catch (Exception | LinkageError e) {
            LOG.debug("stb_image could not decode cover art", e);
            return null;
        } finally {
            MemoryUtil.memFree(buffer);
        }
    }

    /** Names the format by its magic bytes, for the log line of a cover that failed. */
    private static String sniff(byte[] d) {
        if (d.length >= 4 && (d[0] & 0xFF) == 0x89 && d[1] == 'P' && d[2] == 'N' && d[3] == 'G') {
            return "PNG";
        }
        if (d.length >= 3 && (d[0] & 0xFF) == 0xFF && (d[1] & 0xFF) == 0xD8) {
            return "JPEG";
        }
        if (d.length >= 12 && d[0] == 'R' && d[1] == 'I' && d[2] == 'F' && d[3] == 'F' && d[8] == 'W' && d[9] == 'E') {
            return "WebP";
        }
        if (d.length >= 3 && d[0] == 'G' && d[1] == 'I' && d[2] == 'F') {
            return "GIF";
        }
        return String.format("unknown %02X %02X %02X %02X", d[0], d.length > 1 ? d[1] : 0, d.length > 2 ? d[2] : 0, d.length > 3 ? d[3] : 0);
    }

    /** Center square of the image, box-filtered down (or bilinear up) to SIZE x SIZE. */
    private static Pixels scale(String key, BufferedImage image) {
        int w = image.getWidth();
        int h = image.getHeight();
        int side = Math.min(w, h);
        int ox = (w - side) / 2;
        int oy = (h - side) / 2;
        int[] src = image.getRGB(ox, oy, side, side, null, 0, side);
        int[] dst = new int[SIZE * SIZE];
        long sr = 0, sg = 0, sb = 0;
        float step = side / (float) SIZE;
        for (int y = 0; y < SIZE; y++) {
            for (int x = 0; x < SIZE; x++) {
                int argb;
                if (step >= 1f) {
                    int x0 = (int) (x * step);
                    int y0 = (int) (y * step);
                    int x1 = Math.max(x0 + 1, Math.min(side, (int) ((x + 1) * step)));
                    int y1 = Math.max(y0 + 1, Math.min(side, (int) ((y + 1) * step)));
                    long r = 0, g = 0, b = 0;
                    int n = 0;
                    for (int yy = y0; yy < y1; yy++) {
                        int row = yy * side;
                        for (int xx = x0; xx < x1; xx++) {
                            int c = src[row + xx];
                            r += (c >> 16) & 0xFF;
                            g += (c >> 8) & 0xFF;
                            b += c & 0xFF;
                            n++;
                        }
                    }
                    argb = 0xFF000000 | (int) (r / n) << 16 | (int) (g / n) << 8 | (int) (b / n);
                } else {
                    float fx = Math.max(0f, (x + 0.5f) * step - 0.5f);
                    float fy = Math.max(0f, (y + 0.5f) * step - 0.5f);
                    int x0 = Math.min(side - 1, (int) fx);
                    int y0 = Math.min(side - 1, (int) fy);
                    int x1 = Math.min(side - 1, x0 + 1);
                    int y1 = Math.min(side - 1, y0 + 1);
                    float tx = fx - x0;
                    float ty = fy - y0;
                    argb = 0xFF000000;
                    for (int shift = 0; shift <= 16; shift += 8) {
                        float a = ((src[y0 * side + x0] >> shift) & 0xFF) * (1 - tx) + ((src[y0 * side + x1] >> shift) & 0xFF) * tx;
                        float b = ((src[y1 * side + x0] >> shift) & 0xFF) * (1 - tx) + ((src[y1 * side + x1] >> shift) & 0xFF) * tx;
                        argb |= (Math.round(a * (1 - ty) + b * ty) & 0xFF) << shift;
                    }
                }
                dst[y * SIZE + x] = argb;
                sr += (argb >> 16) & 0xFF;
                sg += (argb >> 8) & 0xFF;
                sb += argb & 0xFF;
            }
        }
        int n = SIZE * SIZE;
        int avg = 0xFF000000 | (int) (sr / n) << 16 | (int) (sg / n) << 8 | (int) (sb / n);
        return new Pixels(key, dst, avg);
    }

    /** Render thread, once per frame: uploads a freshly decoded cover. */
    public static void update() {
        Pixels p = pending;
        if (p == null) {
            return;
        }
        pending = null;
        shownKey = p.key;
        if (p.argb == null) {
            shownKey = "";
            return;
        }
        if (texture == null) {
            texture = new NativeImageBackedTexture(() -> "aquamarine2 cover art", new NativeImage(SIZE, SIZE, false));
        }
        NativeImage image = texture.getImage();
        if (image == null) {
            return;
        }
        for (int y = 0; y < SIZE; y++) {
            for (int x = 0; x < SIZE; x++) {
                image.setColorArgb(x, y, p.argb[y * SIZE + x]);
            }
        }
        texture.upload();
        average = p.average;
        version++;
    }

    /** Whether the texture currently holds the cover of this track. */
    public static boolean has(String trackKey) {
        return texture != null && !shownKey.isEmpty() && shownKey.equals(trackKey);
    }

    /** Changes whenever a new cover is uploaded, so blocks can play their fade-in. */
    public static int version() {
        return version;
    }

    /** Mean color of the cover. */
    public static int average() {
        return average;
    }

    /** The texture for the UI shader, or null before the first cover. */
    public static GpuTextureView view() {
        RenderSystem.assertOnRenderThread();
        return texture == null ? null : texture.getGlTextureView();
    }
}
