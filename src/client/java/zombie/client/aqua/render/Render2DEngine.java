package zombie.client.aqua.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Hardware-accelerated subpixel 2D vector UI renderer built natively on Minecraft 1.21.11's GuiRenderState.
 */
public final class Render2DEngine {
    private static final Deque<ScreenRect> SCISSOR_STACK = new ArrayDeque<>();

    private Render2DEngine() {
    }

    public static void clearScissors() {
        SCISSOR_STACK.clear();
    }

    public static void pushScissor(DrawContext context, float x, float y, float width, float height) {
        int ix0 = (int) Math.floor(x);
        int iy0 = (int) Math.floor(y);
        int ix1 = (int) Math.ceil(x + Math.max(0.0f, width));
        int iy1 = (int) Math.ceil(y + Math.max(0.0f, height));

        ScreenRect local = new ScreenRect(ix0, iy0, Math.max(0, ix1 - ix0), Math.max(0, iy1 - iy0))
                .transform(context.getMatrices());
        ScreenRect parent = SCISSOR_STACK.peekLast();
        if (parent != null) {
            ScreenRect inter = parent.intersection(local);
            local = inter != null ? inter : ScreenRect.empty();
        }
        SCISSOR_STACK.addLast(local);
        context.enableScissor(ix0, iy0, ix1, iy1);
    }

    public static void popScissor(DrawContext context) {
        if (!SCISSOR_STACK.isEmpty()) {
            SCISSOR_STACK.removeLast();
        }
        context.disableScissor();
    }

    public static ScreenRect currentScissor() {
        return SCISSOR_STACK.peekLast();
    }

    public static void drawRoundedRect(DrawContext context, float x, float y, float w, float h, float radius, int argbColor) {
        if (w <= 0.0f || h <= 0.0f || ColorUtil.alpha(argbColor) <= 0) {
            return;
        }
        submitSdfQuad(context, AquaPipelines.SDF_SHAPE, TextureSetup.empty(), x, y, w, h, 0.0f, radius, 0.0f, 0, argbColor);
    }

    public static void drawRoundedOutline(DrawContext context, float x, float y, float w, float h, float radius, float thickness, int argbColor) {
        if (w <= 0.0f || h <= 0.0f || thickness <= 0.0f || ColorUtil.alpha(argbColor) <= 0) {
            return;
        }
        submitSdfQuad(context, AquaPipelines.SDF_SHAPE, TextureSetup.empty(), x, y, w, h, 0.0f, radius, thickness, 1, argbColor);
    }

    public static void drawSoftShadow(DrawContext context, float x, float y, float w, float h, float radius, float spread, int argbColor) {
        if (w <= 0.0f || h <= 0.0f || spread <= 0.0f || ColorUtil.alpha(argbColor) <= 0) {
            return;
        }
        float pad = spread * 1.85f;
        submitSdfQuad(context, AquaPipelines.SDF_SHAPE, TextureSetup.empty(), x, y, w, h, pad, radius, spread, 2, argbColor);
    }

    public static void drawResizeTriangle(DrawContext context, float x, float y, float size, float filletRadius, int argbColor) {
        if (size <= 0.0f || ColorUtil.alpha(argbColor) <= 0) {
            return;
        }
        submitSdfQuad(context, AquaPipelines.SDF_SHAPE, TextureSetup.empty(), x, y, size, size, 0.0f, filletRadius, 0.0f, 3, argbColor);
    }

    public static void drawHsbCanvas(DrawContext context, float x, float y, float w, float h, float radius, float hueDegrees, float alpha) {
        int col = ColorUtil.withAlphaFloat(0xFFFFFFFF, alpha);
        submitSdfQuad(context, AquaPipelines.SDF_SHAPE, TextureSetup.empty(), x, y, w, h, 0.0f, radius, hueDegrees, 4, col);
    }

    public static void drawHueBar(DrawContext context, float x, float y, float w, float h, float radius, float alpha) {
        int col = ColorUtil.withAlphaFloat(0xFFFFFFFF, alpha);
        submitSdfQuad(context, AquaPipelines.SDF_SHAPE, TextureSetup.empty(), x, y, w, h, 0.0f, radius, 0.0f, 5, col);
    }

    public static void drawAlphaBar(DrawContext context, float x, float y, float w, float h, float radius, int baseRgb, float alpha) {
        int col = ColorUtil.withAlphaFloat(baseRgb, alpha);
        submitSdfQuad(context, AquaPipelines.SDF_SHAPE, TextureSetup.empty(), x, y, w, h, 0.0f, radius, 0.0f, 6, col);
    }

    public static void drawRoundedBlur(
            DrawContext context,
            GpuTextureView blurredTexture,
            float x,
            float y,
            float w,
            float h,
            float radius,
            int tintArgb
    ) {
        if (blurredTexture == null || w <= 0.0f || h <= 0.0f) {
            drawRoundedRect(context, x, y, w, h, radius, tintArgb);
            return;
        }
        GpuSampler sampler = RenderSystem.getSamplerCache().get(FilterMode.LINEAR);
        TextureSetup texSetup = TextureSetup.of(blurredTexture, sampler);
        submitSdfQuad(context, AquaPipelines.ROUNDED_BLUR, texSetup, x, y, w, h, 0.0f, radius, 0.0f, 0, tintArgb);
    }

    private static int packHudTab(float tabW, float tabH) {
        int tw2 = MathUtil.clamp(Math.round(tabW * 2.0f), 0, 511);
        int th2 = MathUtil.clamp(Math.round(tabH * 2.0f), 0, 63);
        return (tw2 << 6) | th2;
    }

    public static void drawHudPanelShadow(DrawContext context, float x, float y, float w, float h, float radius, float tabW, float tabH, int argbColor) {
        if (w <= 0.0f || h <= 0.0f || ColorUtil.alpha(argbColor) <= 0) {
            return;
        }
        submitSdfQuadRawParam(context, AquaPipelines.SDF_SHAPE, TextureSetup.empty(), x, y, w, h, 16.5f, radius, packHudTab(tabW, tabH), 9, argbColor);
    }

    public static void drawHudPanelBlur(
            DrawContext context,
            GpuTextureView blurredTexture,
            float x,
            float y,
            float w,
            float h,
            float radius,
            float tabW,
            float tabH,
            int tintArgb
    ) {
        if (w <= 0.0f || h <= 0.0f) {
            return;
        }
        int packed = packHudTab(tabW, tabH);
        if (blurredTexture == null) {
            submitSdfQuadRawParam(context, AquaPipelines.SDF_SHAPE, TextureSetup.empty(), x, y, w, h, 0.0f, radius, packed, 7, tintArgb);
            return;
        }
        GpuSampler sampler = RenderSystem.getSamplerCache().get(FilterMode.LINEAR);
        TextureSetup texSetup = TextureSetup.of(blurredTexture, sampler);
        submitSdfQuadRawParam(context, AquaPipelines.ROUNDED_BLUR, texSetup, x, y, w, h, 0.0f, radius, packed, 7, tintArgb);
    }

    public static void drawHudPanelFill(DrawContext context, float x, float y, float w, float h, float radius, float tabW, float tabH, int argbColor) {
        if (w <= 0.0f || h <= 0.0f || ColorUtil.alpha(argbColor) <= 0) {
            return;
        }
        submitSdfQuadRawParam(context, AquaPipelines.SDF_SHAPE, TextureSetup.empty(), x, y, w, h, 0.0f, radius, packHudTab(tabW, tabH), 7, argbColor);
    }

    public static void drawHudPanelOutline(DrawContext context, float x, float y, float w, float h, float radius, float tabW, float tabH, int argbColor) {
        if (w <= 0.0f || h <= 0.0f || ColorUtil.alpha(argbColor) <= 0) {
            return;
        }
        submitSdfQuadRawParam(context, AquaPipelines.SDF_SHAPE, TextureSetup.empty(), x, y, w, h, 0.0f, radius, packHudTab(tabW, tabH), 8, argbColor);
    }

    /**
     * A quiet square checkbox: hairline border when off, flat accent fill with a
     * growing check when on. No pill, no thumb, no press stretch.
     */
    public static void drawCheckbox(
            DrawContext context,
            float x,
            float y,
            float size,
            float progress,
            int accentColor,
            int offFillColor,
            int borderColor,
            float masterAlpha
    ) {
        if (size <= 0.0f || masterAlpha <= 0.005f) {
            return;
        }
        float p = MathUtil.clamp(progress, 0.0f, 1.0f);
        float r = size * 0.27f;
        int fill = ColorUtil.multiplyAlpha(ColorUtil.lerp(offFillColor, accentColor, p), masterAlpha);
        drawRoundedRect(context, x, y, size, size, r, fill);
        int rim = ColorUtil.multiplyAlpha(ColorUtil.lerp(borderColor, accentColor, p * 0.85f), masterAlpha);
        drawRoundedOutline(context, x, y, size, size, r, 1.0f, rim);

        if (p <= 0.02f) {
            return;
        }
        float cx = x + size * 0.5f;
        float cy = y + size * 0.5f;
        float grow = 0.55f + 0.45f * (1.0f - (float) Math.pow(1.0f - p, 3.0));
        int checkCol = ColorUtil.withAlphaFloat(0xFFFFFFFF, masterAlpha * Math.min(1.0f, p * 1.7f));
        drawCheckArm(context, cx, cy, -0.27f, 0.03f, -0.06f, 0.25f, size, grow, checkCol);
        drawCheckArm(context, cx, cy, -0.06f, 0.25f, 0.29f, -0.27f, size, grow, checkCol);
    }

    private static void drawCheckArm(
            DrawContext context,
            float cx, float cy,
            float x0, float y0, float x1, float y1,
            float size, float grow, int argbColor
    ) {
        float ax = cx + x0 * size * grow;
        float ay = cy + y0 * size * grow;
        float bx = cx + x1 * size * grow;
        float by = cy + y1 * size * grow;
        float mx = (ax + bx) * 0.5f;
        float my = (ay + by) * 0.5f;
        float len = (float) Math.hypot(bx - ax, by - ay);
        float th = Math.max(1.6f, size * 0.115f);
        float ang = (float) Math.atan2(by - ay, bx - ax);
        context.getMatrices().pushMatrix();
        context.getMatrices().translate(mx, my);
        context.getMatrices().rotate(ang);
        drawRoundedRect(context, -len * 0.5f, -th * 0.5f, len, th, th * 0.5f, argbColor);
        context.getMatrices().popMatrix();
    }

    /**
     * A panel filled with slowly drifting haze (SDF mode 10): fog lightens the
     * surface and thickens towards the border. {@code phase01} wraps every
     * 240 s of drift phase provided by the caller, so the motion never jumps.
     */
    public static void drawHazePanel(
            DrawContext context,
            float x, float y, float w, float h,
            float radius, int argbColor, int seed, float phase01
    ) {
        if (w <= 0.0f || h <= 0.0f || ColorUtil.alpha(argbColor) <= 0) {
            return;
        }
        int phase = MathUtil.clamp(Math.round(phase01 * 2047.0f), 0, 2047);
        int raw = ((seed & 15) << 11) | phase;
        submitSdfQuadRawParam(context, AquaPipelines.SDF_SHAPE, TextureSetup.empty(), x, y, w, h, 0.0f, radius, raw, 10, argbColor);
    }

    /**
     * Soft outer glow under a panel (SDF mode 11): the glow colour starts as
     * given at the border and dissolves into pale fog colour as it fades out
     * over {@code range} pixels, so the halo reads as light under haze rather
     * than a hard neon rim.
     */
    public static void drawHazeGlow(
            DrawContext context,
            float x, float y, float w, float h,
            float radius, float range, int argbColor
    ) {
        if (w <= 0.0f || h <= 0.0f || range <= 0.0f || ColorUtil.alpha(argbColor) <= 0) {
            return;
        }
        submitSdfQuad(context, AquaPipelines.SDF_SHAPE, TextureSetup.empty(), x, y, w, h, range, radius, range, 11, argbColor);
    }

    public static void drawTexturedQuad(
            DrawContext context,
            RenderPipeline pipeline,
            TextureSetup textureSetup,
            float x0, float y0, float x1, float y1,
            float u0, float v0, float u1, float v1,
            int argbColor
    ) {
        drawTexturedQuadGradient(context, pipeline, textureSetup, x0, y0, x1, y1, u0, v0, u1, v1, argbColor, argbColor, argbColor, argbColor);
    }

    public static void drawTexturedQuadGradient(
            DrawContext context,
            RenderPipeline pipeline,
            TextureSetup textureSetup,
            float x0, float y0, float x1, float y1,
            float u0, float v0, float u1, float v1,
            int cTopLeft, int cBottomLeft, int cBottomRight, int cTopRight
    ) {
        Matrix3x2f pose = new Matrix3x2f(context.getMatrices());
        ScreenRect scissor = currentScissor();
        ScreenRect bounds = computeBounds(pose, x0, y0, x1, y1, scissor);
        if (bounds.width() <= 0 || bounds.height() <= 0) {
            return;
        }
        context.state.addSimpleElement(new FloatTexturedQuadState(
                pipeline, textureSetup, pose,
                x0, y0, x1, y1,
                u0, v0, u1, v1,
                cTopLeft, cBottomLeft, cBottomRight, cTopRight,
                scissor, bounds
        ));
    }

    private static void submitSdfQuad(
            DrawContext context,
            RenderPipeline pipeline,
            TextureSetup textureSetup,
            float x,
            float y,
            float w,
            float h,
            float pad,
            float radius,
            float param,
            int mode,
            int argbColor
    ) {
        int param64 = MathUtil.clamp(Math.round(param * 64.0f), -32768, 32767);
        submitSdfQuadRawParam(context, pipeline, textureSetup, x, y, w, h, pad, radius, param64, mode, argbColor);
    }

    private static void submitSdfQuadRawParam(
            DrawContext context,
            RenderPipeline pipeline,
            TextureSetup textureSetup,
            float x,
            float y,
            float w,
            float h,
            float pad,
            float radius,
            int rawParam,
            int mode,
            int argbColor
    ) {
        Matrix3x2f pose = new Matrix3x2f(context.getMatrices());
        ScreenRect scissor = currentScissor();
        float qx0 = x - pad;
        float qy0 = y - pad;
        float qx1 = x + w + pad;
        float qy1 = y + h + pad;

        ScreenRect bounds = computeBounds(pose, qx0, qy0, qx1, qy1, scissor);
        if (bounds.width() <= 0 || bounds.height() <= 0) {
            return;
        }

        int sizeW16 = MathUtil.clamp(Math.round(w * 16.0f), 1, 32767);
        int sizeH16 = MathUtil.clamp(Math.round(h * 16.0f), 1, 32767);

        context.state.addSimpleElement(new SdfElementState(
                pipeline, textureSetup, pose,
                qx0, qy0, qx1, qy1,
                -pad, -pad, w + pad, h + pad,
                sizeW16, sizeH16,
                rawParam, mode,
                Math.max(0.0f, radius),
                argbColor,
                scissor, bounds
        ));
    }

    private static ScreenRect computeBounds(Matrix3x2fc pose, float x0, float y0, float x1, float y1, ScreenRect scissor) {
        int ix0 = (int) Math.floor(x0);
        int iy0 = (int) Math.floor(y0);
        int ix1 = (int) Math.ceil(x1);
        int iy1 = (int) Math.ceil(y1);
        ScreenRect rect = new ScreenRect(ix0, iy0, Math.max(0, ix1 - ix0), Math.max(0, iy1 - iy0))
                .transformEachVertex(pose);
        if (scissor != null) {
            ScreenRect inter = rect.intersection(scissor);
            return inter != null ? inter : ScreenRect.empty();
        }
        return rect;
    }

    private record SdfElementState(
            RenderPipeline pipeline,
            TextureSetup textureSetup,
            Matrix3x2fc pose,
            float x0, float y0, float x1, float y1,
            float lu0, float lv0, float lu1, float lv1,
            int sizeW16, int sizeH16,
            int param64, int mode,
            float radius,
            int color,
            ScreenRect scissorArea,
            ScreenRect bounds
    ) implements SimpleGuiElementRenderState {
        @Override
        public void setupVertices(VertexConsumer vertices) {
            vertices.vertex(pose, x0, y0).texture(lu0, lv0).color(color).overlay(sizeW16, sizeH16).light(param64, mode).lineWidth(radius);
            vertices.vertex(pose, x0, y1).texture(lu0, lv1).color(color).overlay(sizeW16, sizeH16).light(param64, mode).lineWidth(radius);
            vertices.vertex(pose, x1, y1).texture(lu1, lv1).color(color).overlay(sizeW16, sizeH16).light(param64, mode).lineWidth(radius);
            vertices.vertex(pose, x1, y0).texture(lu1, lv0).color(color).overlay(sizeW16, sizeH16).light(param64, mode).lineWidth(radius);
        }
    }

    private record FloatTexturedQuadState(
            RenderPipeline pipeline,
            TextureSetup textureSetup,
            Matrix3x2fc pose,
            float x0, float y0, float x1, float y1,
            float u0, float v0, float u1, float v1,
            int cTopLeft, int cBottomLeft, int cBottomRight, int cTopRight,
            ScreenRect scissorArea,
            ScreenRect bounds
    ) implements SimpleGuiElementRenderState {
        @Override
        public void setupVertices(VertexConsumer vertices) {
            vertices.vertex(pose, x0, y0).texture(u0, v0).color(cTopLeft);
            vertices.vertex(pose, x0, y1).texture(u0, v1).color(cBottomLeft);
            vertices.vertex(pose, x1, y1).texture(u1, v1).color(cBottomRight);
            vertices.vertex(pose, x1, y0).texture(u1, v0).color(cTopRight);
        }
    }
}
