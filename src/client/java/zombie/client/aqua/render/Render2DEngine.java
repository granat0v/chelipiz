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
     * A flat, plain switch: dark pill track, white pill knob. No gloss, no
     * shadow, no border — the knob simply slides as {@code progress} animates.
     */
    public static void drawSwitch(
            DrawContext context,
            float x,
            float y,
            float w,
            float h,
            float progress,
            int onColor,
            int offColor,
            float masterAlpha
    ) {
        if (w <= 0.0f || h <= 0.0f || masterAlpha <= 0.005f) {
            return;
        }
        float p = MathUtil.clamp(progress, 0.0f, 1.0f);
        int track = ColorUtil.multiplyAlpha(ColorUtil.lerp(offColor, onColor, p), masterAlpha);
        drawRoundedRect(context, x, y, w, h, h * 0.5f, track);
        float inset = 2.0f;
        float knobD = Math.max(1.0f, h - inset * 2.0f);
        float travel = Math.max(0.0f, w - inset * 2.0f - knobD);
        float knobX = x + inset + travel * p;
        int knob = ColorUtil.withAlphaFloat(0xFFFFFFFF, masterAlpha);
        drawRoundedRect(context, knobX, y + inset, knobD, knobD, knobD * 0.5f, knob);
    }

    /**
     * An icon filled with a flowing gradient: colour waves between two tones
     * across the shape while a soft shine band sweeps over it, so a flat
     * silhouette (the zombie head) reads as a living, liquid logo.
     */
    public static void drawGradientIcon(
            DrawContext context,
            String iconName,
            float x,
            float y,
            float size,
            int colorA,
            int colorB,
            float timeSeconds,
            float masterAlpha
    ) {
        if (size <= 0.0f || masterAlpha <= 0.005f) {
            return;
        }
        int slices = 14;
        float sliceW = size / slices;
        float shinePhase = (timeSeconds * 0.14f) % 1.0f;
        for (int i = 0; i < slices; i++) {
            float f = (i + 0.5f) / slices;
            float wave = 0.5f + 0.5f * (float) Math.sin(f * 6.28318f - timeSeconds * 2.1f);
            float d = Math.abs(f - shinePhase);
            float shine = (float) Math.exp(-d * d * 16.0f);
            int col = ColorUtil.lerp(colorA, colorB, wave * 0.8f);
            col = ColorUtil.lerp(col, 0xFFFFFFFF, Math.min(0.85f, shine * 0.85f));
            col = ColorUtil.multiplyAlpha(col, masterAlpha);
            pushScissor(context, x + i * sliceW, y, sliceW + 1.0f, size);
            IconManager.drawIcon(context, iconName, x, y, size, col);
            popScissor(context);
        }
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
