package aquamarine.aquamarine2.client.render;

import aquamarine.aquamarine2.client.font.FontAq;
import aquamarine.aquamarine2.client.font.FontManagerAq;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.client.gl.GpuSampler;
import org.joml.Matrix4f;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

/**
 * Immediate-mode drawing session in scaled GUI coordinates (origin top-left).
 *
 * <p>All shape calls share one SDF mesh, all glyphs of one atlas share one text
 * mesh. Everything is flushed as a handful of render passes at
 * {@link #end()} or at a scissor change.
 */
public final class Draw {
    private static MeshBuilderAq shapes;
    private static final Map<FontAq, MeshBuilderAq> textMeshes = new HashMap<>();

    private static GpuBufferSlice meshSlice;
    private static GpuBufferSlice frameSlice;
    private static GpuTextureView target;
    private static float screenW;
    private static float screenH;
    private static float time;

    private static float[] scissor; // x, y, w, h in GUI coords, null = off
    private static final Deque<float[]> scissorStack = new ArrayDeque<>();
    private static boolean active;
    private static GpuSampler linearClamp;

    private Draw() {
    }

    // ------------------------------------------------------------------ session

    public static void begin(GpuTextureView colorTarget, float scaledWidth, float scaledHeight, float tickDelta) {
        if (active) throw new IllegalStateException("Draw session already active");
        active = true;

        ClientPipelines.ensurePrecompiled();
        MeshUniformsAq.beginFrame();

        Matrix4f proj = new Matrix4f()
            .m00(2f / scaledWidth)
            .m11(-2f / scaledHeight)
            .m03(-1f)
            .m13(1f);

        meshSlice = MeshUniformsAq.writeMesh(proj, new Matrix4f());

        target = colorTarget;
        screenW = scaledWidth;
        screenH = scaledHeight;
        time = tickDelta;

        scissor = null;
        scissorStack.clear();
        frameSlice = MeshUniformsAq.writeFrame(screenW, screenH, time, 0, 0, 0, 0, false);

        if (shapes == null) shapes = new MeshBuilderAq(VertexFormatsAq.SDF, com.mojang.blaze3d.vertex.VertexFormat.DrawMode.TRIANGLES);
        shapes.begin();
        textMeshes.clear();
    }

    public static void end() {
        if (!active) return;
        flush();
        // flush() restarts builders so drawing can continue after a scissor
        // change; a session end must leave them idle for the next begin().
        if (shapes != null && shapes.isBuilding()) shapes.end();
        for (MeshBuilderAq mesh : textMeshes.values()) {
            if (mesh.isBuilding()) mesh.end();
        }
        scissorStack.clear();
        scissor = null;
        active = false;
        target = null;
        meshSlice = null;
        frameSlice = null;
    }

    private static void flush() {
        if (linearClamp == null) {
            linearClamp = RenderSystem.getSamplerCache()
                .get(AddressMode.CLAMP_TO_EDGE, AddressMode.CLAMP_TO_EDGE,
                    FilterMode.LINEAR, FilterMode.LINEAR, false);
        }

        if (shapes != null && !shapes.isEmpty()) {
            MeshRendererAq.begin()
                .target(target)
                .pipeline(ClientPipelines.SDF)
                .mesh(shapes)
                .uniform("MeshData", meshSlice)
                .uniform("FrameData", frameSlice)
                .end();
            shapes.begin();
        }

        if (!textMeshes.isEmpty()) {
            for (var entry : textMeshes.entrySet()) {
                MeshBuilderAq mesh = entry.getValue();
                if (mesh.isEmpty()) continue;

                FontAq font = entry.getKey();
                MeshRendererAq.begin()
                    .target(target)
                    .pipeline(ClientPipelines.TEXT)
                    .mesh(mesh)
                    .uniform("MeshData", meshSlice)
                    .uniform("FrameData", frameSlice)
                    .sampler("u_Texture", font.getTexture().getView(), linearClamp)
                    .end();
                mesh.begin();
            }
        }
    }

    // ------------------------------------------------------------------ scissor

    public static void pushScissor(double x, double y, double w, double h) {
        if (!active) return;

        flush();

        float[] next;
        if (scissor == null) {
            next = new float[]{(float) x, (float) y, (float) w, (float) h};
        } else {
            float x0 = Math.max(scissor[0], (float) x);
            float y0 = Math.max(scissor[1], (float) y);
            float x1 = Math.min(scissor[0] + scissor[2], (float) (x + w));
            float y1 = Math.min(scissor[1] + scissor[3], (float) (y + h));
            next = new float[]{x0, y0, Math.max(0f, x1 - x0), Math.max(0f, y1 - y0)};
        }

        scissorStack.push(scissor);
        scissor = next;
        frameSlice = MeshUniformsAq.writeFrame(screenW, screenH, time,
            next[0], next[1], next[2], next[3], true);
    }

    public static void popScissor() {
        if (!active || scissorStack.isEmpty()) return;

        flush();
        scissor = scissorStack.pop();
        if (scissor == null) {
            frameSlice = MeshUniformsAq.writeFrame(screenW, screenH, time, 0, 0, 0, 0, false);
        } else {
            frameSlice = MeshUniformsAq.writeFrame(screenW, screenH, time,
                scissor[0], scissor[1], scissor[2], scissor[3], true);
        }
    }

    // ------------------------------------------------------------------ shapes

    public static void roundRect(double x, double y, double w, double h, double radius, int argb) {
        if (w <= 0 || h <= 0 || (argb >>> 24) == 0) return;
        emitQuad(x, y, w, h, 3, radius, 0, 0, 0, 0, 0, argb);
    }

    /** Square fill without rounding. */
    public static void rect(double x, double y, double w, double h, int argb) {
        if (w <= 0 || h <= 0 || (argb >>> 24) == 0) return;
        emitQuad(x, y, w, h, 3, 0, 0, 8, 0, 0, 0, argb);
    }

    /** Soft drop shadow / glow behind the shape (falloff measured from the shape edge). */
    public static void shadow(double x, double y, double w, double h, double radius, double size, int argb) {
        if (w <= 0 || h <= 0 || (argb >>> 24) == 0 || size <= 0) return;
        double m = size + 1;
        ensureShapes();
        int i1 = vertex(x - m, y - m, -m, -m, argb, w, h, radius, 0, 2, size, 0, 1);
        int i2 = vertex(x - m, y + h + m, -m, h + m, argb, w, h, radius, 0, 2, size, 0, 1);
        int i3 = vertex(x + w + m, y + h + m, w + m, h + m, argb, w, h, radius, 0, 2, size, 0, 1);
        int i4 = vertex(x + w + m, y - m, w + m, -m, argb, w, h, radius, 0, 2, size, 0, 1);
        shapes.quad(i1, i2, i3, i4);
    }

    public static void stroke(double x, double y, double w, double h, double radius, double thickness, int argb) {
        if (w <= 0 || h <= 0 || (argb >>> 24) == 0 || thickness <= 0) return;
        emitQuad(x, y, w, h, thickness * 0.5 + 3, radius, thickness, 1, 0, 0, 0, argb);
    }

    /**
     * Animated neon wave along the border of a rounded rect (no fill).
     *
     * @param phase     animation phase in radians
     * @param intensity wave brightness multiplier
     */
    public static void waveBorder(double x, double y, double w, double h, double radius,
                                  double thickness, double phase, double intensity, int argb) {
        if (w <= 0 || h <= 0 || (argb >>> 24) == 0 || thickness <= 0) return;
        emitQuad(x, y, w, h, thickness * 0.5 + 3, radius, thickness, 3, 0, (float) phase, (float) intensity, argb);
    }

    public static void circle(double cx, double cy, double radius, int argb) {
        if (radius <= 0 || (argb >>> 24) == 0) return;
        double bounds = (radius + 2) * 2;
        emitQuad(cx - bounds / 2, cy - bounds / 2, bounds, bounds, 1, radius, 0, 4, 0, 0, 0, argb);
    }

    public static void circleStroke(double cx, double cy, double radius, double thickness, int argb) {
        if (radius <= 0 || (argb >>> 24) == 0 || thickness <= 0) return;
        double bounds = (radius + thickness * 0.5 + 2) * 2;
        emitQuad(cx - bounds / 2, cy - bounds / 2, bounds, bounds, 1, radius, thickness, 5, 0, 0, 0, argb);
    }

    /** Thick line with round caps. */
    public static void line(double x1, double y1, double x2, double y2, double thickness, int argb) {
        if ((argb >>> 24) == 0 || thickness <= 0) return;

        double dx = x2 - x1;
        double dy = y2 - y1;
        double len = Math.sqrt(dx * dx + dy * dy);
        if (len < 0.0001) {
            circle(x1, y1, thickness * 0.5, argb);
            return;
        }

        double angle = Math.atan2(dy, dx);
        double cos = Math.cos(angle);
        double sin = Math.sin(angle);
        double halfThick = thickness * 0.5;
        double margin = 2.0;

        double lx0 = -len * 0.5 - margin;
        double lx1 = len * 0.5 + margin;
        double ly0 = -halfThick - margin;
        double ly1 = halfThick + margin;

        double cx = (x1 + x2) * 0.5;
        double cy = (y1 + y2) * 0.5;

        ensureShapes();
        int i1 = capsuleVert(cx, cy, cos, sin, lx0, ly0, len, thickness, halfThick, argb);
        int i2 = capsuleVert(cx, cy, cos, sin, lx0, ly1, len, thickness, halfThick, argb);
        int i3 = capsuleVert(cx, cy, cos, sin, lx1, ly1, len, thickness, halfThick, argb);
        int i4 = capsuleVert(cx, cy, cos, sin, lx1, ly0, len, thickness, halfThick, argb);
        shapes.quad(i1, i2, i3, i4);
    }

    private static int capsuleVert(double cx, double cy, double cos, double sin,
                                   double lx, double ly, double len, double thickness,
                                   double halfThick, int argb) {
        double wx = cx + lx * cos - ly * sin;
        double wy = cy + lx * sin + ly * cos;
        double u = lx + len * 0.5;
        double v = ly + halfThick;
        shapes.ensureQuadCapacity();
        return shapes.pos(wx, wy).uv(u, v).color(argb)
            .shape((float) len, (float) thickness, (float) halfThick, 0f)
            .params(6f, 0f, 0f, 0f)
            .next();
    }

    /**
     * Triangle. {@code rotation} in radians, 0 = pointing down.
     * Bounding box is centered on (cx, cy).
     */
    public static void triangle(double cx, double cy, double width, double height,
                                double rotation, int argb) {
        if (width <= 0 || height <= 0 || (argb >>> 24) == 0) return;
        double m = 2.0;
        double x = cx - width * 0.5 - m;
        double y = cy - height * 0.5 - m;
        double w = width + 2 * m;
        double h = height + 2 * m;

        ensureShapes();
        // uv = localPos - margin, so p = uv - shape/2 is zero at the triangle center
        int i1 = vertex(x, y, -m, -m, argb, width, height, 0, 0, 7, 0, (float) rotation, 0);
        int i2 = vertex(x, y + h, -m, height + m, argb, width, height, 0, 0, 7, 0, (float) rotation, 0);
        int i3 = vertex(x + w, y + h, width + m, height + m, argb, width, height, 0, 0, 7, 0, (float) rotation, 0);
        int i4 = vertex(x + w, y, width + m, -m, argb, width, height, 0, 0, 7, 0, (float) rotation, 0);
        shapes.quad(i1, i2, i3, i4);
    }

    /**
     * Draws a quad covering the rect expanded by {@code margin} (for AA and
     * stroke falloff). UVs equal the position relative to the rect origin, so
     * {@code p = uv - shape/2} is zero at the rect center.
     */
    private static void emitQuad(double x, double y, double w, double h, double margin,
                                 double radius, double stroke, float mode,
                                 double glow, double phase, double intensity, int argb) {
        ensureShapes();
        double m = margin;
        int i1 = vertex(x - m, y - m, -m, -m, argb, w, h, radius, stroke, mode, glow, phase, intensity);
        int i2 = vertex(x - m, y + h + m, -m, h + m, argb, w, h, radius, stroke, mode, glow, phase, intensity);
        int i3 = vertex(x + w + m, y + h + m, w + m, h + m, argb, w, h, radius, stroke, mode, glow, phase, intensity);
        int i4 = vertex(x + w + m, y - m, w + m, -m, argb, w, h, radius, stroke, mode, glow, phase, intensity);
        shapes.quad(i1, i2, i3, i4);
    }

    private static int vertex(double x, double y, double u, double v, int argb,
                              double sw, double sh, double radius, double stroke,
                              float mode, double glow, double phase, double intensity) {
        shapes.ensureQuadCapacity();
        return shapes.pos(x, y).uv(u, v).color(argb)
            .shape((float) sw, (float) sh, (float) radius, (float) stroke)
            .params(mode, (float) glow, (float) phase, (float) intensity)
            .next();
    }

    private static void ensureShapes() {
        if (!active) throw new IllegalStateException("Draw.begin not called");
        if (shapes.isBuilding()) return;
        shapes.begin();
    }

    // ------------------------------------------------------------------ text

    public static double text(FontManagerAq.Family family, FontManagerAq.Weight weight,
                              String value, double x, double y, double size, int argb) {
        if (value == null || value.isEmpty() || (argb >>> 24) == 0) return x;

        FontAq font = FontManagerAq.get(family, weight, (int) Math.ceil(size));
        FontAq fallback = FontManagerAq.fallback(family, weight, (int) Math.ceil(size));
        double scale = size / font.getBucketSize();

        MeshBuilderAq mesh = textMeshes.computeIfAbsent(font, f -> {
            MeshBuilderAq m = new MeshBuilderAq(VertexFormatsAq.TEXT, com.mojang.blaze3d.vertex.VertexFormat.DrawMode.TRIANGLES);
            m.begin();
            return m;
        });

        return font.draw(mesh, value, x, y, scale, argb, fallback);
    }

    public static double textWidth(FontManagerAq.Family family, FontManagerAq.Weight weight,
                                   String value, double size) {
        if (value == null || value.isEmpty()) return 0;
        FontAq font = FontManagerAq.get(family, weight, (int) Math.ceil(size));
        FontAq fallback = FontManagerAq.fallback(family, weight, (int) Math.ceil(size));
        double scale = size / font.getBucketSize();

        double w = font.width(value, value.length(), scale);
        // fallback coverage rarely changes width; approximate with primary metrics
        if (fallback != null && containsCyrillic(value)) {
            w = fallback.width(value, value.length(), scale);
        }
        return w;
    }

    private static boolean containsCyrillic(String s) {
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= 'А' && c <= 'я' || c == 'ё' || c == 'Ё') return true;
        }
        return false;
    }

    public static double textCentered(FontManagerAq.Family family, FontManagerAq.Weight weight,
                                      String value, double centerX, double y, double size, int argb) {
        double w = textWidth(family, weight, value, size);
        return text(family, weight, value, centerX - w * 0.5, y, size, argb);
    }

    public static double textRight(FontManagerAq.Family family, FontManagerAq.Weight weight,
                                   String value, double rightX, double y, double size, int argb) {
        double w = textWidth(family, weight, value, size);
        return text(family, weight, value, rightX - w, y, size, argb);
    }

    public static double lineHeight(double size) {
        return size * 1.25;
    }

    /** Trims the string with an ellipsis so it fits the given width. */
    public static String fit(FontManagerAq.Family family, FontManagerAq.Weight weight,
                             String value, double size, double maxWidth) {
        if (value == null || value.isEmpty()) return "";
        if (textWidth(family, weight, value, size) <= maxWidth) return value;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < value.length(); i++) {
            String next = sb.toString() + value.charAt(i) + "...";
            if (textWidth(family, weight, next, size) > maxWidth) break;
            sb.append(value.charAt(i));
        }
        return sb.isEmpty() ? "..." : sb + "...";
    }
}
