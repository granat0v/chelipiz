package aquamarine.aquamarine2.client.render;

import net.minecraft.client.MinecraftClient;
import org.joml.Matrix4f;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Immediate-mode 2D renderer for all Aquamarine UI (GUI + HUD).
 *
 * Drawing is accumulated into per-pipeline meshes and flushed with render(..).
 * Flush order inside one call: shadows -> flat base -> sdf base -> waves ->
 * flat fg -> sdf foreground -> fonts -> images.
 */
public class Renderer2D {
    public static final Renderer2D INSTANCE = new Renderer2D();

    public double alpha = 1;

    private final MeshBuilder shadows = new MeshBuilder(Pipelines.UI_SDF);
    private final MeshBuilder flatBase = new MeshBuilder(Pipelines.UI_FLAT);
    private final MeshBuilder sdfBase = new MeshBuilder(Pipelines.UI_SDF);
    private final MeshBuilder waves = new MeshBuilder(Pipelines.UI_WAVES);
    private final MeshBuilder flatFg = new MeshBuilder(Pipelines.UI_FLAT);
    private final MeshBuilder sdfFg = new MeshBuilder(Pipelines.UI_SDF);
    private final MeshBuilder fonts = new MeshBuilder(Pipelines.UI_FONT);
    private final Map<Texture, MeshBuilder> images = new LinkedHashMap<>();

    private Renderer2D() {}

    public void begin() {
        setAlpha(1);
        shadows.begin();
        flatBase.begin();
        sdfBase.begin();
        waves.begin();
        flatFg.begin();
        sdfFg.begin();
        fonts.begin();
        for (MeshBuilder b : images.values()) b.begin();
    }

    /** Multiplies the alpha of all subsequent color writes in every mesh. */
    public void setAlpha(double a) {
        alpha = a;
        shadows.alpha = a;
        flatBase.alpha = a;
        sdfBase.alpha = a;
        waves.alpha = a;
        flatFg.alpha = a;
        sdfFg.alpha = a;
        fonts.alpha = a;
        for (MeshBuilder b : images.values()) b.alpha = a;
    }

    // ---------------------------------------------------------------------
    // SDF base shapes (fills, borders, shadows, glows)
    // ---------------------------------------------------------------------

    /** Rounded rectangle fill. */
    public void roundRect(double x, double y, double w, double h, double r, aquamarine.aquamarine2.client.util.Color color) {
        r = Math.min(r, Math.min(w, h) / 2.0);
        sdfBase.ensureQuadCapacity();
        double cx = x + w / 2.0, cy = y + h / 2.0;
        double hw = w / 2.0, hh = h / 2.0;
        sdfBase.quad(
            sdfBase.vec2(x, y).vec4(cx, cy, hw, hh).vec4(r, 0, 0, 0).color(color).next(),
            sdfBase.vec2(x, y + h).vec4(cx, cy, hw, hh).vec4(r, 0, 0, 0).color(color).next(),
            sdfBase.vec2(x + w, y + h).vec4(cx, cy, hw, hh).vec4(r, 0, 0, 0).color(color).next(),
            sdfBase.vec2(x + w, y).vec4(cx, cy, hw, hh).vec4(r, 0, 0, 0).color(color).next()
        );
    }

    public void rect(double x, double y, double w, double h, aquamarine.aquamarine2.client.util.Color color) {
        roundRect(x, y, w, h, 0, color);
    }

    /** Rounded rectangle drawn in the foreground layer (above waves). */
    public void fgRect(double x, double y, double w, double h, double r, aquamarine.aquamarine2.client.util.Color color) {
        r = Math.min(r, Math.min(w, h) / 2.0);
        sdfFg.ensureQuadCapacity();
        double cx = x + w / 2.0, cy = y + h / 2.0;
        double hw = w / 2.0, hh = h / 2.0;
        sdfFg.quad(
            sdfFg.vec2(x, y).vec4(cx, cy, hw, hh).vec4(r, 0, 0, 0).color(color).next(),
            sdfFg.vec2(x, y + h).vec4(cx, cy, hw, hh).vec4(r, 0, 0, 0).color(color).next(),
            sdfFg.vec2(x + w, y + h).vec4(cx, cy, hw, hh).vec4(r, 0, 0, 0).color(color).next(),
            sdfFg.vec2(x + w, y).vec4(cx, cy, hw, hh).vec4(r, 0, 0, 0).color(color).next()
        );
    }

    /** Inside border of a rounded rectangle. */
    public void border(double x, double y, double w, double h, double r, double width, aquamarine.aquamarine2.client.util.Color color) {
        r = Math.min(r, Math.min(w, h) / 2.0);
        sdfBase.ensureQuadCapacity();
        double cx = x + w / 2.0, cy = y + h / 2.0;
        double hw = w / 2.0, hh = h / 2.0;
        sdfBase.quad(
            sdfBase.vec2(x, y).vec4(cx, cy, hw, hh).vec4(r, 1, width, 0).color(color).next(),
            sdfBase.vec2(x, y + h).vec4(cx, cy, hw, hh).vec4(r, 1, width, 0).color(color).next(),
            sdfBase.vec2(x + w, y + h).vec4(cx, cy, hw, hh).vec4(r, 1, width, 0).color(color).next(),
            sdfBase.vec2(x + w, y).vec4(cx, cy, hw, hh).vec4(r, 1, width, 0).color(color).next()
        );
    }

    /** Soft outer shadow. sigma: falloff radius in px (bigger = softer). */
    public void shadow(double x, double y, double w, double h, double r, double sigma, aquamarine.aquamarine2.client.util.Color color) {
        sigma = Math.max(sigma, 2);
        r = Math.min(r, Math.min(w, h) / 2.0);
        double inflate = sigma * 4.0;
        double sx = x - inflate, sy = y - inflate, sw = w + inflate * 2, sh = h + inflate * 2;

        shadows.ensureQuadCapacity();
        double cx = sx + sw / 2.0, cy = sy + sh / 2.0;
        double hr = r + inflate;
        shadows.quad(
            shadows.vec2(sx, sy).vec4(cx, cy, sw / 2.0, sh / 2.0).vec4(hr, 2, sigma, 2 * sigma * sigma).color(color).next(),
            shadows.vec2(sx, sy + sh).vec4(cx, cy, sw / 2.0, sh / 2.0).vec4(hr, 2, sigma, 2 * sigma * sigma).color(color).next(),
            shadows.vec2(sx + sw, sy + sh).vec4(cx, cy, sw / 2.0, sh / 2.0).vec4(hr, 2, sigma, 2 * sigma * sigma).color(color).next(),
            shadows.vec2(sx + sw, sy).vec4(cx, cy, sw / 2.0, sh / 2.0).vec4(hr, 2, sigma, 2 * sigma * sigma).color(color).next()
        );
    }

    /** Outer glow that fades exponentially. intensity: brightness (1..3 recommended). */
    public void glow(double x, double y, double w, double h, double r, double intensity, aquamarine.aquamarine2.client.util.Color color) {
        double inflate = 24;
        double sx = x - inflate, sy = y - inflate, sw = w + inflate * 2, sh = h + inflate * 2;

        sdfBase.ensureQuadCapacity();
        double cx = sx + sw / 2.0, cy = sy + sh / 2.0;
        double hr = r + inflate;
        double falloff = 0.011 / Math.max(intensity, 0.05);
        aquamarine.aquamarine2.client.util.Color glowCol = new aquamarine.aquamarine2.client.util.Color(
            (int) Math.min(255, color.r * intensity),
            (int) Math.min(255, color.g * intensity),
            (int) Math.min(255, color.b * intensity),
            color.a
        );
        sdfBase.quad(
            sdfBase.vec2(sx, sy).vec4(cx, cy, sw / 2.0, sh / 2.0).vec4(hr, 3, inflate, falloff).color(glowCol).next(),
            sdfBase.vec2(sx, sy + sh).vec4(cx, cy, sw / 2.0, sh / 2.0).vec4(hr, 3, inflate, falloff).color(glowCol).next(),
            sdfBase.vec2(sx + sw, sy + sh).vec4(cx, cy, sw / 2.0, sh / 2.0).vec4(hr, 3, inflate, falloff).color(glowCol).next(),
            sdfBase.vec2(sx + sw, sy).vec4(cx, cy, sw / 2.0, sh / 2.0).vec4(hr, 3, inflate, falloff).color(glowCol).next()
        );
    }

    public void circle(double cx, double cy, double r, aquamarine.aquamarine2.client.util.Color color) {
        roundRect(cx - r, cy - r, r * 2, r * 2, r, color);
    }

    public void fgCircle(double cx, double cy, double r, aquamarine.aquamarine2.client.util.Color color) {
        fgRect(cx - r, cy - r, r * 2, r * 2, r, color);
    }

    // ---------------------------------------------------------------------
    // Flat geometry (triangles, plain quads)
    // ---------------------------------------------------------------------

    public void tri(double x1, double y1, double x2, double y2, double x3, double y3, aquamarine.aquamarine2.client.util.Color color) {
        flatBase.ensureTriCapacity();
        flatBase.tri(
            flatBase.vec2(x1, y1).color(color).next(),
            flatBase.vec2(x2, y2).color(color).next(),
            flatBase.vec2(x3, y3).color(color).next()
        );
    }

    public void fgTri(double x1, double y1, double x2, double y2, double x3, double y3, aquamarine.aquamarine2.client.util.Color color) {
        flatFg.ensureTriCapacity();
        flatFg.tri(
            flatFg.vec2(x1, y1).color(color).next(),
            flatFg.vec2(x2, y2).color(color).next(),
            flatFg.vec2(x3, y3).color(color).next()
        );
    }

    public void triQuad(double x1, double y1, double x2, double y2, double x3, double y3, double x4, double y4, aquamarine.aquamarine2.client.util.Color color) {
        flatBase.ensureQuadCapacity();
        flatBase.quad(
            flatBase.vec2(x1, y1).color(color).next(),
            flatBase.vec2(x2, y2).color(color).next(),
            flatBase.vec2(x3, y3).color(color).next(),
            flatBase.vec2(x4, y4).color(color).next()
        );
    }

    /** Arbitrary thin line between two points (sliders, separators, small strokes). */
    public void line(double x1, double y1, double x2, double y2, double width, aquamarine.aquamarine2.client.util.Color color) {
        double dx = x2 - x1, dy = y2 - y1;
        double len = Math.sqrt(dx * dx + dy * dy);
        if (len < 0.0001) return;
        double nx = -dy / len * width / 2.0;
        double ny = dx / len * width / 2.0;
        triQuad(x1 + nx, y1 + ny, x1 - nx, y1 - ny, x2 - nx, y2 - ny, x2 + nx, y2 + ny, color);
    }

    // ---------------------------------------------------------------------
    // Neon waves (drawn under foreground content, over panel fill)
    // ---------------------------------------------------------------------

    public void waves(double x, double y, double w, double h, double r, int count, double speed, double amplitude, aquamarine.aquamarine2.client.util.Color color) {
        waves.ensureQuadCapacity();
        double cx = x + w / 2.0, cy = y + h / 2.0;
        double hw = w / 2.0, hh = h / 2.0;
        waves.quad(
            waves.vec2(x, y).vec4(cx, cy, hw, hh).vec4(r, count, speed, amplitude).color(color).next(),
            waves.vec2(x, y + h).vec4(cx, cy, hw, hh).vec4(r, count, speed, amplitude).color(color).next(),
            waves.vec2(x + w, y + h).vec4(cx, cy, hw, hh).vec4(r, count, speed, amplitude).color(color).next(),
            waves.vec2(x + w, y).vec4(cx, cy, hw, hh).vec4(r, count, speed, amplitude).color(color).next()
        );
    }

    // ---------------------------------------------------------------------
    // Text
    // ---------------------------------------------------------------------

    public double text(Fonts.FontJob job, String text, double x, double y, aquamarine.aquamarine2.client.util.Color color, boolean shadow) {
        if (text == null || text.isEmpty()) return x;
        if (shadow) {
            aquamarine.aquamarine2.client.util.Color sc = new aquamarine.aquamarine2.client.util.Color(0, 0, 0, (int) (color.a * 0.5));
            double off = Math.max(1, job.size() / 11.0);
            job.render(fonts, text, x + off, y + off, sc);
        }
        return job.render(fonts, text, x, y, color);
    }

    public double textWidth(Fonts.FontJob job, String text) {
        return job.width(text);
    }

    // ---------------------------------------------------------------------
    // Textures
    // ---------------------------------------------------------------------

    /** Draws a sub-region of a texture. */
    public void texRegion(Texture texture, double x, double y, double w, double h,
                          float u0, float v0, float u1, float v1, aquamarine.aquamarine2.client.util.Color color) {
        MeshBuilder b = images.computeIfAbsent(texture, t -> new MeshBuilder(Pipelines.UI_TEX));
        b.ensureQuadCapacity();
        b.quad(
            b.vec2(x, y).vec2(u0, v0).color(color).next(),
            b.vec2(x, y + h).vec2(u0, v1).color(color).next(),
            b.vec2(x + w, y + h).vec2(u1, v1).color(color).next(),
            b.vec2(x + w, y).vec2(u1, v0).color(color).next()
        );
    }

    public void texture(Texture texture, double x, double y, double w, double h, aquamarine.aquamarine2.client.util.Color color) {
        texRegion(texture, x, y, w, h, 0, 0, 1, 1, color);
    }

    // ---------------------------------------------------------------------
    // Flush
    // ---------------------------------------------------------------------

    public void render() {
        render(null);
    }

    /**
     * Flushes everything accumulated so far. When scissorRect is non-null
     * ({x, y, w, h} in scaled UI pixels) foreground content is clipped to it.
     */
    public void render(int[] scissorRect) {
        Matrix4f proj = MeshRenderer.projectionOf(MinecraftClient.getInstance());

        // When a scissor is passed, EVERYTHING accumulated right now is clipped:
        // the background batches were already flushed by an earlier render(null).
        int[] clip = scissorRect;
        flush(shadows, Pipelines.UI_SDF, clip, proj);
        flush(flatBase, Pipelines.UI_FLAT, clip, proj);
        flush(sdfBase, Pipelines.UI_SDF, clip, proj);
        flush(waves, Pipelines.UI_WAVES, clip, proj);
        flush(flatFg, Pipelines.UI_FLAT, clip, proj);
        flush(sdfFg, Pipelines.UI_SDF, clip, proj);
        flush(fonts, Pipelines.UI_FONT, clip, proj);
        for (Map.Entry<Texture, MeshBuilder> e : images.entrySet()) {
            flush(e.getValue(), Pipelines.UI_TEX, clip, proj, e.getKey());
        }
    }

    private void flush(MeshBuilder mesh, com.mojang.blaze3d.pipeline.RenderPipeline pipeline, int[] scissor, Matrix4f proj) {
        flush(mesh, pipeline, scissor, proj, null);
    }

    private void flush(MeshBuilder mesh, com.mojang.blaze3d.pipeline.RenderPipeline pipeline, int[] scissor, Matrix4f proj, Texture texture) {
        if (mesh.getIndicesCount() == 0) return;

        MeshRenderer mr = MeshRenderer.begin()
            .attachments(MinecraftClient.getInstance().getFramebuffer())
            .pipeline(pipeline)
            .mesh(mesh)
            .projection(proj);

        if (texture != null) {
            mr.sampler("u_Texture", texture.view(), texture.sampler());
        }

        if (scissor != null) {
            mr.scissor(scissor);
        }

        mr.end();
        mesh.begin();
    }
}
