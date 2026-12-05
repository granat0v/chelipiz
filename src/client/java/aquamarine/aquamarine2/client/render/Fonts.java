package aquamarine.aquamarine2.client.render;

import aquamarine.aquamarine2.client.render.font.Font;
import aquamarine.aquamarine2.client.util.Color;
import org.lwjgl.BufferUtils;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/**
 * Font registry. Two families with real typefaces bundled with the client:
 *  - Inter        (main UI font)
 *  - JetBrains Mono (secondary / numeric font)
 * Each family bakes several atlas sizes for crisp rendering at any UI size.
 */
public class Fonts {
    private static final int[] MAIN_SIZES = {15, 20, 27, 36};
    private static final int[] SEMI_SIZES = {20, 27};
    private static final int[] MONO_SIZES = {15, 20, 27};
    private static final int[] MONO_BOLD_SIZES = {15, 20};

    private static List<Font> main;
    private static List<Font> semi;
    private static List<Font> mono;
    private static List<Font> monoBold;

    private Fonts() {}

    public static void init() {
        if (main == null) {
            main = bake("/assets/aquamarine2/fonts/Inter-Medium.ttf", MAIN_SIZES);
            semi = bake("/assets/aquamarine2/fonts/Inter-SemiBold.ttf", SEMI_SIZES);
            mono = bake("/assets/aquamarine2/fonts/JetBrainsMono-Regular.ttf", MONO_SIZES);
            monoBold = bake("/assets/aquamarine2/fonts/JetBrainsMono-Bold.ttf", MONO_BOLD_SIZES);
        }
    }

    /** True once the atlases are baked and it is safe to call job accessors. */
    public static boolean isReady() {
        return main != null;
    }

    private static List<Font> bake(String path, int[] sizes) {
        ByteBuffer buffer = readToBuffer(path);
        List<Font> fonts = new ArrayList<>(sizes.length);

        for (int size : sizes) {
            fonts.add(new Font(buffer, size));
        }

        return fonts;
    }

    private static ByteBuffer readToBuffer(String path) {
        try (InputStream in = Fonts.class.getResourceAsStream(path)) {
            if (in == null) throw new RuntimeException("Missing font resource: " + path);
            byte[] bytes = in.readAllBytes();
            return (ByteBuffer) BufferUtils.createByteBuffer(bytes.length).put(bytes).flip();
        } catch (Exception e) {
            throw new RuntimeException("Failed to read font: " + path, e);
        }
    }

    private static Font pick(List<Font> fonts, double size) {
        for (Font f : fonts) {
            if (f.getHeight() >= size) return f;
        }
        return fonts.get(fonts.size() - 1);
    }

    // Accessors

    public static Font main(double size) {
        return pick(main, size);
    }

    public static Font semi(double size) {
        return pick(semi, size);
    }

    public static Font mono(double size) {
        return pick(mono, size);
    }

    public static Font monoBold(double size) {
        return pick(monoBold, size);
    }

    /**
     * A rendering job bound to a specific font family and pixel size.
     */
    public static class FontJob {
        private final Font font;
        private final double size;
        private final double charScale;

        public FontJob(Font font, double size) {
            this.font = font;
            this.size = size;
            this.charScale = size / font.getHeight();
        }

        public double width(String text) {
            if (text == null || text.isEmpty()) return 0;
            return font.getWidth(text, charScale);
        }

        public double height() {
            return size;
        }

        /** Renders with the top-left corner at x, y. Returns end x. */
        public double render(MeshBuilder mesh, String text, double x, double y, Color color) {
            return font.render(mesh, text, x, y, color.r, color.g, color.b, color.a, charScale);
        }

        public double size() {
            return size;
        }
    }

    public static FontJob mainJob(double size) {
        return new FontJob(main(size), size);
    }

    public static FontJob semiJob(double size) {
        return new FontJob(semi(size), size);
    }

    public static FontJob monoJob(double size) {
        return new FontJob(mono(size), size);
    }

    public static FontJob monoBoldJob(double size) {
        return new FontJob(monoBold(size), size);
    }
}
