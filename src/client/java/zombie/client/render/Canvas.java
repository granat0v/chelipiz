package zombie.client.render;

import zombie.client.render.font.Fonts;
import zombie.client.render.font.SdfFont;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.util.Atlases;
import org.lwjgl.system.MemoryUtil;

import java.nio.ByteBuffer;
import java.util.OptionalInt;

/**
 * Immediate-mode 2D canvas. Every call appends one quad to a CPU-side vertex buffer;
 * {@link #flush} uploads it and renders the whole frame with a single draw call.
 * Public methods take logical units, which are mapped to framebuffer pixels by the transform stack.
 */
public final class Canvas {
    public static final int KIND_FILL = 0;
    public static final int KIND_STROKE = 1;
    public static final int KIND_SHADOW = 2;
    public static final int KIND_BLUR = 3;
    public static final int KIND_TEXT = 4;
    public static final int KIND_SV = 5;
    public static final int KIND_HUE = 6;
    public static final int KIND_ALPHA = 7;
    public static final int KIND_TRIANGLE = 8;
    public static final int KIND_GLASS = 9;
    public static final int KIND_GLASS_RIM = 10;
    public static final int KIND_SPRITE = 11;
    public static final int KIND_DASHED = 12;
    public static final int KIND_ARTWORK = 13;
    public static final int KIND_VIGNETTE = 14;
    public static final int KIND_WAVE = 15;
    public static final int KIND_HAZE = 16;
    public static final int KIND_GRADIENT = 17;
    public static final int KIND_LINE = 18;
    private float softText;
    public static final int KIND_ARC = 19;
    public static final int KIND_WALLPAPER = 20;
    public static final int KIND_IMAGE = 22;

    private static final int STRIDE = 104;
    /** Every flush writes a buffer of its own (see {@link zombie.client.render.gl.BufferRing}). */
    private static final zombie.client.render.gl.BufferRing VERTICES =
            new zombie.client.render.gl.BufferRing("Zombie UI vertices", GpuBuffer.USAGE_VERTEX, 32);
    private static final int STACK = 64;
    private static final float NO_CLIP = 1.0e6f;

    private ByteBuffer buffer = MemoryUtil.memAlloc(STRIDE * 4 * 512);
    private long base = MemoryUtil.memAddress(buffer);
    private int quads;
    private boolean blurUsed;
    private boolean glassUsed;
    private int width;
    private int height;

    private float tx;
    private float ty;
    private float s = 1f;
    private final float[] transformStack = new float[STACK * 3];
    private int transformDepth;

    private float clipX0;
    private float clipY0;
    private float clipX1;
    private float clipY1;
    private final float[] clipStack = new float[STACK * 4];
    private int clipDepth;

    private float alpha = 1f;
    private final float[] alphaStack = new float[STACK];
    private int alphaDepth;

    /** Active text gradient: origin, direction / |direction|^2 (framebuffer px) and end color. */
    private boolean gradient;
    private float gx, gy, gdx, gdy;
    private int gradientColor;
    private boolean gradientLoop;

    // per-quad attribute scratch
    private int color;
    private float sh0, sh1, sh2, sh3;
    private float ra0, ra1, ra2, ra3;
    private float me0, me1, me2, me3;
    private float ex0, ex1, ex2, ex3;

    // texture segments: the art sampler is bound per run of quads, so images of any texture can be drawn
    private int[] segStart = new int[16];
    private GpuTextureView[] segView = new GpuTextureView[16];
    private int segCount;
    private GpuTextureView artNow;
    private boolean imageUv;
    private float iu0, iv0, iu1, iv1;

    public void begin(int width, int height) {
        this.width = width;
        this.height = height;
        quads = 0;
        blurUsed = false;
        glassUsed = false;
        tx = 0f;
        ty = 0f;
        s = 1f;
        transformDepth = 0;
        clipX0 = -NO_CLIP;
        clipY0 = -NO_CLIP;
        clipX1 = NO_CLIP;
        clipY1 = NO_CLIP;
        clipDepth = 0;
        alpha = 1f;
        alphaDepth = 0;
        gradient = false;
        segCount = 0;
        artNow = null;
    }

    /** The quads from here on sample {@code view} as their art texture (null: the current cover art). */
    private void useArt(GpuTextureView view) {
        if (view == artNow) {
            return;
        }
        if (segCount == segStart.length) {
            segStart = java.util.Arrays.copyOf(segStart, segCount * 2);
            segView = java.util.Arrays.copyOf(segView, segCount * 2);
        }
        if (segCount > 0 && segStart[segCount - 1] == quads) {
            segView[segCount - 1] = view;
        } else {
            segStart[segCount] = quads;
            segView[segCount] = view;
            segCount++;
        }
        artNow = view;
    }

    /**
     * A region (u0, v0)-(u1, v1) of a texture filling the shape, clipped to its rounded corners and tinted by argb.
     * {@code pixel} keeps pixel art crisp at any scale (nearest texels with an antialiased seam).
     */
    public void image(Shape shape, GpuTextureView view, float u0, float v0, float u1, float v1, int argb, boolean pixel) {
        if (view == null || shape == null) {
            return;
        }
        int tw = Math.max(1, view.texture().getWidth(0));
        int th = Math.max(1, view.texture().getHeight(0));
        useArt(view);
        imageUv = true;
        iu0 = u0;
        iv0 = v0;
        iu1 = u1;
        iv1 = v1;
        shape(shape, KIND_IMAGE, argb, tw, 0f, th, pixel ? 1f : 0f, true);
        imageUv = false;
    }

    public boolean isEmpty() {
        return quads == 0;
    }

    public boolean usesBlur() {
        return blurUsed;
    }

    public boolean usesGlass() {
        return glassUsed;
    }

    public int width() {
        return width;
    }

    public int height() {
        return height;
    }

    public float scale() {
        return s;
    }

    // ---------------------------------------------------------------- state stacks

    public void pushTranslate(float x, float y) {
        pushTransform(x, y, 1f);
    }

    public void pushScale(float cx, float cy, float k) {
        pushTransform(cx - cx * k, cy - cy * k, k);
    }

    /** Maps p to (x, y) + k * p in the current space. */
    public void pushTransform(float x, float y, float k) {
        int i = transformDepth++ * 3;
        transformStack[i] = tx;
        transformStack[i + 1] = ty;
        transformStack[i + 2] = s;
        tx += s * x;
        ty += s * y;
        s *= k;
    }

    public void popTransform() {
        int i = --transformDepth * 3;
        tx = transformStack[i];
        ty = transformStack[i + 1];
        s = transformStack[i + 2];
    }

    public void pushClip(float x, float y, float w, float h) {
        int i = clipDepth++ * 4;
        clipStack[i] = clipX0;
        clipStack[i + 1] = clipY0;
        clipStack[i + 2] = clipX1;
        clipStack[i + 3] = clipY1;
        clipX0 = Math.max(clipX0, tx + s * x);
        clipY0 = Math.max(clipY0, ty + s * y);
        clipX1 = Math.min(clipX1, tx + s * (x + w));
        clipY1 = Math.min(clipY1, ty + s * (y + h));
    }

    /**
     * Like {@link #pushClip} with the edges rounded to whole pixels: the clip edge is antialiased, so two clips
     * that meet on a pixel boundary join without a soft seam (every pixel centre is either in or out).
     */
    public void pushClipPixel(float x, float y, float w, float h) {
        int i = clipDepth++ * 4;
        clipStack[i] = clipX0;
        clipStack[i + 1] = clipY0;
        clipStack[i + 2] = clipX1;
        clipStack[i + 3] = clipY1;
        clipX0 = Math.max(clipX0, Math.round(tx + s * x));
        clipY0 = Math.max(clipY0, Math.round(ty + s * y));
        clipX1 = Math.min(clipX1, Math.round(tx + s * (x + w)));
        clipY1 = Math.min(clipY1, Math.round(ty + s * (y + h)));
    }

    public void popClip() {
        int i = --clipDepth * 4;
        clipX0 = clipStack[i];
        clipY0 = clipStack[i + 1];
        clipX1 = clipStack[i + 2];
        clipY1 = clipStack[i + 3];
    }

    public void pushAlpha(float a) {
        alphaStack[alphaDepth++] = alpha;
        alpha *= Math.max(0f, Math.min(1f, a));
    }

    public void popAlpha() {
        alpha = alphaStack[--alphaDepth];
    }

    /** Pixel position of a logical x under the current transform. */
    public float pixelX(float x) {
        return tx + s * x;
    }

    /** Pixel position of a logical y under the current transform. */
    public float pixelY(float y) {
        return ty + s * y;
    }

    /** Pixels per logical unit under the current transform. */
    public float pixelScale() {
        return s;
    }

    public float alpha() {
        return alpha;
    }

    // ---------------------------------------------------------------- shapes

    public void fill(Shape shape, int argb) {
        shape(shape, KIND_FILL, argb, 0f, 0f, 0f, 0f, true);
    }

    public void rect(float x, float y, float w, float h, float radius, int argb) {
        fill(Shape.rect(x, y, w, h, radius), argb);
    }

    public void circle(float cx, float cy, float radius, int argb) {
        fill(Shape.circle(cx, cy, radius), argb);
    }

    public void stroke(Shape shape, float lineWidth, int argb) {
        shape(shape, KIND_STROKE, argb, lineWidth * s, 0f, 0f, 0f, true);
    }

    /**
     * Dashed outline that marches clockwise as {@code phase} grows; {@code dash} is the length of one
     * dash plus gap, logical units.
     */
    public void dashed(Shape shape, float lineWidth, float dash, float phase, int argb) {
        shape(shape, KIND_DASHED, argb, lineWidth * s, 0f, phase * s, dash * s, true);
    }

    /** Soft gaussian shadow (or glow) of the shape. With cutout the inside of the shape stays clear. */
    public void shadow(Shape shape, float blur, int argb, boolean cutout) {
        float sigma = blur * s * 0.5f;
        shape(shape, KIND_SHADOW, argb, sigma, sigma * 3f, cutout ? 1f : 0f, 0f, true);
    }

    /** Fills the shape with the blurred frame behind it, tinted with the given color. */
    public void backdrop(Shape shape, int tint) {
        blurUsed = true;
        shape(shape, KIND_BLUR, tint, 0f, 0f, alpha, 0f, false);
    }

    /**
     * Liquid glass pane: the blurred backdrop refracted inside a bevel band along the edge, tinted,
     * then lit by a thin specular rim in {@code highlight}. {@code tint} alpha is the tint amount.
     *
     * @param bevel      width of the curved edge band, logical units
     * @param refraction how far the edge pulls in the content behind it, logical units
     */
    public void glass(Shape shape, int tint, float bevel, float refraction, int highlight) {
        blurUsed = true;
        glassUsed = true;
        float b = Math.max(1f, bevel * s);
        shape(shape, KIND_GLASS, tint, b, 0f, alpha, refraction * s, false);
        if ((highlight >>> 24) != 0) {
            shape(shape, KIND_GLASS_RIM, highlight, b, 0f, 0f, 0f, true);
        }
    }

    public void saturationValueField(Shape shape, int hueColor) {
        shape(shape, KIND_SV, hueColor | 0xFF000000, 0f, 0f, 0f, 0f, true);
    }

    public void hueBar(Shape shape) {
        shape(shape, KIND_HUE, 0xFFFFFFFF, 0f, 0f, 0f, 0f, true);
    }

    public void alphaBar(Shape shape, int rgb, float cell) {
        shape(shape, KIND_ALPHA, rgb | 0xFF000000, cell * s, 0f, 0f, 0f, true);
    }

    /** The current cover art ({@link zombie.client.media.MediaArtwork}) filling the shape; argb tints it. */
    public void artwork(Shape shape, int argb) {
        useArt(null);
        shape(shape, KIND_ARTWORK, argb, 0f, 0f, 0f, 0f, true);
    }

    /** The vanilla vignette over the box (the whole screen); the alpha of argb is its strength. */
    public void vignette(float x, float y, float w, float h, int argb) {
        shape(Shape.rect(x, y, w, h, 0f), KIND_VIGNETTE, argb, 0f, 0f, 0f, 0f, true);
    }

    /**
     * Sine wave through the box: the amplitude fills the box height and eases out at both ends, so
     * it starts and ends level. {@code phase} shifts it along, logical units.
     */
    public void wave(float x, float y, float w, float h, float lineWidth, float wavelength, float phase, int argb) {
        shape(Shape.rect(x, y, w, h, 0f), KIND_WAVE, argb, lineWidth * s, 0f, phase * s, wavelength * s, true);
    }

    /**
     * Live wallpaper over the box: 1 aurora, 2 liquid metal, 3 particles, in the two colours; {@code time} in
     * seconds drives it. The alpha of {@code argb} is the strength.
     */
    public void wallpaper(float x, float y, float w, float h, int mode, float time, int argb, int second) {
        shape(Shape.rect(x, y, w, h, 0f), KIND_WALLPAPER, argb, mode, 0f, time % 4096f, (float) (second & 0xFFFFFF), true);
    }

    /** Shape filled with slowly drifting haze between two colors; {@code time} drives the drift. */
    public void haze(Shape shape, int argb, int second, float time) {
        shape(shape, KIND_HAZE, argb, 0f, 0f, time, (float) (second & 0xFFFFFF), true);
    }

    /** Shape filled from {@code argb} at the top to {@code end} at the bottom (alpha included). */
    public void gradientV(Shape shape, int argb, int end) {
        gradientFill(shape, argb, end, 0f);
    }

    /** Shape filled from {@code argb} at the left to {@code end} at the right (alpha included). */
    public void gradientH(Shape shape, int argb, int end) {
        gradientFill(shape, argb, end, 1f);
    }

    /**
     * A soft diagonal band of light across the shape, from its top-left corner (pos 0) to the bottom-right (pos 1);
     * pos outside [0, 1] puts it off the shape. {@code argb} is the light at the band's middle.
     */
    public void sweep(Shape shape, int argb, float pos) {
        shape(shape, KIND_GRADIENT, argb, 5f, 0f, pos, 0f, true);
    }

    /** Shape in {@code argb} at its horizontal center, fading out toward both ends: soft dividers. */
    public void fadeLine(Shape shape, int argb) {
        gradientFill(shape, argb, argb, 2f);
    }

    private void gradientFill(Shape shape, int argb, int end, float mode) {
        if (mode < 1.5f && (argb >>> 24) == 0 && (end >>> 24) != 0) {
            // a clear start cannot carry the relative end alpha: drawn from the other end instead
            int t = argb;
            argb = end;
            end = t;
            mode += 3f;
        }
        float a0 = Math.max(1f, (argb >>> 24) & 0xFF);
        float a1 = ((end >>> 24) & 0xFF);
        shape(shape, KIND_GRADIENT, argb, mode, 0f, a1 / a0, (float) (end & 0xFFFFFF), true);
    }

    /** Straight line with round caps, {@code width} logical units thick, at any angle. */
    public void line(float x1, float y1, float x2, float y2, float width, int argb) {
        float ax = tx + s * x1;
        float ay = ty + s * y1;
        float bx = tx + s * x2;
        float by = ty + s * y2;
        float hw = Math.max(0.25f, width * s * 0.5f);
        float pad = hw + 1.5f;
        float x0 = Math.max(Math.min(ax, bx) - pad, clipX0);
        float y0 = Math.max(Math.min(ay, by) - pad, clipY0);
        float xe = Math.min(Math.max(ax, bx) + pad, clipX1);
        float ye = Math.min(Math.max(ay, by) + pad, clipY1);
        if (xe <= x0 || ye <= y0) {
            return;
        }
        float cx = (ax + bx) * 0.5f;
        float cy = (ay + by) * 0.5f;
        color = multiplyAlpha(argb, alpha);
        sh0 = sh1 = 0f;
        sh2 = KIND_LINE;
        sh3 = hw;
        ra0 = ra1 = ra2 = ra3 = 0f;
        me0 = ax - cx;
        me1 = ay - cy;
        me2 = bx - cx;
        me3 = by - cy;
        ex0 = ex1 = ex2 = ex3 = 0f;
        quad(x0, y0, xe, ye, x0 - cx, y0 - cy, xe - cx, ye - cy);
    }

    /**
     * Arc stroke with round caps around (cx, cy): angles in radians, clockwise on screen from +x, like
     * NanoVG's {@code nvgArc(..., NVG_CW)}.
     */
    public void arc(float cx, float cy, float radius, float from, float to, float width, int argb) {
        float sweep = to - from;
        if (sweep <= 1.0e-4f) {
            return;
        }
        float tau = (float) (Math.PI * 2);
        sweep = Math.min(sweep, tau);
        float sx = tx + s * cx;
        float sy = ty + s * cy;
        float r = radius * s;
        float hw = Math.max(0.25f, width * s * 0.5f);
        float ext = r + hw + 1.5f;
        float x0 = Math.max(sx - ext, clipX0);
        float y0 = Math.max(sy - ext, clipY0);
        float x1 = Math.min(sx + ext, clipX1);
        float y1 = Math.min(sy + ext, clipY1);
        if (x1 <= x0 || y1 <= y0) {
            return;
        }
        float start = (float) (from - Math.floor(from / tau) * tau);
        color = multiplyAlpha(argb, alpha);
        sh0 = sh1 = 0f;
        sh2 = KIND_ARC;
        sh3 = hw;
        ra0 = r;
        ra1 = start > Math.PI ? start - tau : start;
        ra2 = sweep;
        ra3 = 0f;
        me0 = me1 = me2 = me3 = 0f;
        ex0 = ex1 = ex2 = ex3 = 0f;
        quad(x0, y0, x1, y1, x0 - sx, y0 - sy, x1 - sx, y1 - sy);
    }

    /** A ring centred on the stroke (NanoVG style), unlike {@link #stroke} which strokes inside the edge. */
    public void ring(float cx, float cy, float radius, float width, int argb) {
        stroke(Shape.circle(cx, cy, radius + width * 0.5f), width, argb);
    }

    /** Text with a soft glow edge ({@code blur} logical units), for glows under numbers. */
    public float textSoft(SdfFont font, String str, float x, float cy, float size, int argb, float blur) {
        softText = Math.max(0.5f, blur * s);
        try {
            return text(font, str, x, cy, size, argb);
        } finally {
            softText = 0f;
        }
    }

    /** Right triangle filling the bottom-right half of the box, with rounded corners. */
    public void triangle(float x, float y, float w, float h, float radius, int argb) {
        shape(Shape.rect(x, y, w, h, radius), KIND_TRIANGLE, argb, 0f, 0f, 0f, 0f, true);
    }

    private void shape(Shape sh, int kind, int argb, float param, float margin, float e2, float e3, boolean applyAlpha) {
        float sx = tx + s * sh.x;
        float sy = ty + s * sh.y;
        float hw = s * sh.w * 0.5f;
        float hh = s * sh.h * 0.5f;
        if (hw <= 0f || hh <= 0f) {
            return;
        }
        float cx = sx + hw;
        float cy = sy + hh;
        float x0 = sx;
        float y0 = sy;
        float x1 = sx + hw * 2f;
        float y1 = sy + hh * 2f;

        float mhw = 0f;
        float mhh = 0f;
        float mcx = 0f;
        float mcy = 0f;
        if (sh.merged) {
            float msx = tx + s * sh.mx;
            float msy = ty + s * sh.my;
            mhw = s * sh.mw * 0.5f;
            mhh = s * sh.mh * 0.5f;
            mcx = msx + mhw;
            mcy = msy + mhh;
            x0 = Math.min(x0, msx);
            y0 = Math.min(y0, msy);
            x1 = Math.max(x1, msx + mhw * 2f);
            y1 = Math.max(y1, msy + mhh * 2f);
        }

        float pad = margin + 1.5f;
        x0 = Math.max(x0 - pad, clipX0);
        y0 = Math.max(y0 - pad, clipY0);
        x1 = Math.min(x1 + pad, clipX1);
        y1 = Math.min(y1 + pad, clipY1);
        if (x1 <= x0 || y1 <= y0) {
            return;
        }

        float maxR = Math.min(hw, hh);
        color = applyAlpha ? multiplyAlpha(argb, alpha) : argb;
        sh0 = hw;
        sh1 = hh;
        sh2 = kind;
        sh3 = param;
        ra0 = Math.min(sh.tl * s, maxR);
        ra1 = Math.min(sh.tr * s, maxR);
        ra2 = Math.min(sh.br * s, maxR);
        ra3 = Math.min(sh.bl * s, maxR);
        if (sh.merged) {
            me0 = mcx - cx;
            me1 = mcy - cy;
            me2 = mhw;
            me3 = mhh;
            ex0 = Math.min(sh.mr * s, Math.min(mhw, mhh));
            ex1 = sh.smooth * s;
        } else if (imageUv) {
            me0 = iu0;
            me1 = iv0;
            me2 = iu1;
            me3 = iv1;
            ex0 = ex1 = 0f;
        } else {
            me0 = me1 = me2 = me3 = 0f;
            ex0 = ex1 = 0f;
        }
        ex2 = e2;
        ex3 = e3;
        quad(x0, y0, x1, y1, x0 - cx, y0 - cy, x1 - cx, y1 - cy);
    }

    /**
     * Text and icons drawn until {@link #endGradient} blend linearly from their own color at
     * (x0, y0) to {@code endColor} at (x1, y1), alpha included (so text can fade out).
     */
    public void beginGradient(float x0, float y0, float x1, float y1, int endColor) {
        float sx0 = tx + s * x0;
        float sy0 = ty + s * y0;
        float dx = s * (x1 - x0);
        float dy = s * (y1 - y0);
        float len2 = Math.max(1.0e-4f, dx * dx + dy * dy);
        gradient = true;
        gx = sx0;
        gy = sy0;
        gdx = dx / len2;
        gdy = dy / len2;
        gradientColor = endColor;
    }

    /**
     * Looping variant: the colors run start, end, start across one span and repeat, and the whole
     * wave is shifted by {@code phase} spans, so a phase that grows with time makes the gradient flow.
     */
    public void beginGradientLoop(float x0, float y0, float x1, float y1, int endColor, float phase) {
        float p = phase - (float) Math.floor(phase);
        beginGradient(x0 - (x1 - x0) * p, y0 - (y1 - y0) * p, x1 - (x1 - x0) * p, y1 - (y1 - y0) * p, endColor);
        gradientLoop = true;
    }

    public void endGradient() {
        gradient = false;
        gradientLoop = false;
    }

    // ---------------------------------------------------------------- sprites

    /**
     * Draws a sprite of the vanilla GUI atlas (effect icons and the like) into the box, tinted by
     * {@code argb}. Pixel art stays sharp at any scale, see kind 11 in ui.fsh.
     */
    public void sprite(Sprite sprite, float x, float y, float w, float h, int argb) {
        if (sprite == null) {
            return;
        }
        float x0 = tx + s * x;
        float y0 = ty + s * y;
        float x1 = x0 + s * w;
        float y1 = y0 + s * h;
        if (x1 < clipX0 || x0 > clipX1 || y1 < clipY0 || y0 > clipY1) {
            return;
        }
        color = multiplyAlpha(argb, alpha);
        sh0 = sh1 = 0f;
        sh2 = KIND_SPRITE;
        sh3 = 0f;
        // atlas size in texels, recovered from the sprite's own size and its span in UV space
        ra0 = sprite.getContents().getWidth() / Math.max(1.0e-6f, sprite.getMaxU() - sprite.getMinU());
        ra1 = sprite.getContents().getHeight() / Math.max(1.0e-6f, sprite.getMaxV() - sprite.getMinV());
        ra2 = ra3 = 0f;
        me0 = sprite.getMinU();
        me1 = sprite.getMinV();
        me2 = sprite.getMaxU();
        me3 = sprite.getMaxV();
        ex0 = ex1 = ex2 = ex3 = 0f;
        quad(x0, y0, x1, y1, me0, me1, me2, me3);
    }

    /** The vanilla GUI atlas: GUI sprites and mob effect icons. */
    public static SpriteAtlasTexture spriteAtlas() {
        MinecraftClient client = MinecraftClient.getInstance();
        return client.getAtlasManager() == null ? null : client.getAtlasManager().getAtlasTexture(Atlases.GUI);
    }

    // ---------------------------------------------------------------- text

    /** Draws text with its cap height centered on cy. Returns the advance in logical units. */
    public float text(SdfFont font, String str, float x, float cy, float size, int argb) {
        if (str == null || str.isEmpty()) {
            return 0f;
        }
        float screenSize = size * s;
        float k = screenSize / font.base();
        float startX = tx + s * x;
        float baseline = ty + s * cy + font.capHeight() * k * 0.5f;
        float penX = startX;
        float bias = Math.max(0f, Math.min(0.22f, (15f - screenSize) * 0.03f)) + font.embolden();
        int col = multiplyAlpha(argb, alpha);
        SdfFont.Glyph prev = null;
        for (int i = 0; i < str.length(); ) {
            int cp = str.codePointAt(i);
            i += Character.charCount(cp);
            SdfFont.Glyph g = font.glyph(cp);
            boolean digit = cp >= '0' && cp <= '9';
            if (prev != null && !digit) {
                penX += font.kerning(prev, g) * k;
            }
            float advance = digit ? font.digitAdvance() : g.advance();
            float offset = digit ? (font.digitAdvance() - g.advance()) * 0.5f : 0f;
            if (!g.empty()) {
                glyph(font, g, penX + (g.xoff() + offset) * k, baseline + g.yoff() * k, k, col, bias);
            }
            penX += advance * k;
            prev = g;
        }
        return (penX - startX) / s;
    }

    public float textCentered(SdfFont font, String str, float cx, float cy, float size, int argb) {
        float w = font.width(str, size);
        text(font, str, cx - w * 0.5f, cy, size, argb);
        return w;
    }

    /** Text with explicit optical tracking, used for the lowercase wordmark. */
    public float textTracked(SdfFont font, String str, float x, float cy, float size,
                             float tracking, int argb) {
        if (str == null || str.isEmpty()) {
            return 0f;
        }
        float screenSize = size * s;
        float k = screenSize / font.base();
        float startX = tx + s * x;
        float baseline = ty + s * cy + font.capHeight() * k * 0.5f;
        float penX = startX;
        float bias = Math.max(0f, Math.min(0.22f, (15f - screenSize) * 0.03f)) + font.embolden();
        int col = multiplyAlpha(argb, alpha);
        float trackingX = tracking * s;
        SdfFont.Glyph prev = null;
        for (int i = 0; i < str.length(); ) {
            int cp = str.codePointAt(i);
            i += Character.charCount(cp);
            SdfFont.Glyph g = font.glyph(cp);
            boolean digit = cp >= '0' && cp <= '9';
            if (prev != null) {
                if (!digit) {
                    penX += font.kerning(prev, g) * k;
                }
                penX += trackingX;
            }
            float advance = digit ? font.digitAdvance() : g.advance();
            float offset = digit ? (font.digitAdvance() - g.advance()) * 0.5f : 0f;
            if (!g.empty()) {
                glyph(font, g, penX + (g.xoff() + offset) * k, baseline + g.yoff() * k, k, col, bias);
            }
            penX += advance * k;
            prev = g;
        }
        return (penX - startX) / s - tracking;
    }

    /** Advance of tracked text, including the spaces between its code points. */
    public float trackedWidth(SdfFont font, String str, float size, float tracking) {
        if (str == null || str.isEmpty()) {
            return 0f;
        }
        int count = str.codePointCount(0, str.length());
        return font.width(str, size) + Math.max(0, count - 1) * tracking;
    }

    public float textRight(SdfFont font, String str, float right, float cy, float size, int argb) {
        float w = font.width(str, size);
        text(font, str, right - w, cy, size, argb);
        return w;
    }

    public void icon(int codepoint, float cx, float cy, float size, int argb) {
        icon(codepoint, cx, cy, size, 0f, argb);
    }

    /** Draws an icon glyph centered on (cx, cy), rotated by the given angle in radians. */
    public void icon(int codepoint, float cx, float cy, float size, float angle, int argb) {
        SdfFont font = Fonts.ICONS;
        SdfFont.Glyph g;
        float baseSize;
        int spread;
        if (codepoint == zombie.client.render.font.Icons.LOGO) {
            g = Fonts.logoGlyph();
            baseSize = g.width() == Fonts.LOGO_SIZE ? Fonts.LOGO_SIZE : font.base();
            spread = g.width() == Fonts.LOGO_SIZE ? Fonts.LOGO_SPREAD : font.spread();
        } else {
            g = font.glyph(codepoint);
            baseSize = font.base();
            spread = font.spread();
        }
        if (g.empty()) {
            return;
        }
        float k = size * s / baseSize;
        float scx = tx + s * cx;
        float scy = ty + s * cy;
        float hw = g.width() * k * 0.5f;
        float hh = g.height() * k * 0.5f;
        if (angle == 0f) {
            glyph(spread, g, scx - hw, scy - hh, k, multiplyAlpha(argb, alpha), 0f);
            return;
        }
        if (scx + hw * 1.5f < clipX0 || scx - hw * 1.5f > clipX1 || scy + hh * 1.5f < clipY0 || scy - hh * 1.5f > clipY1) {
            return;
        }
        float cos = (float) Math.cos(angle);
        float sin = (float) Math.sin(angle);
        setGlyphAttributes(spread, k, multiplyAlpha(argb, alpha), 0f);
        ensureCapacity();
        long p = base + (long) quads * 4 * STRIDE;
        float[] lx = {-hw, -hw, hw, hw};
        float[] ly = {-hh, hh, hh, -hh};
        float[] u = {g.u0(), g.u0(), g.u1(), g.u1()};
        float[] v = {g.v0(), g.v1(), g.v1(), g.v0()};
        for (int i = 0; i < 4; i++) {
            float px = scx + lx[i] * cos - ly[i] * sin;
            float py = scy + lx[i] * sin + ly[i] * cos;
            vertex(p + (long) i * STRIDE, px, py, u[i], v[i]);
        }
        quads++;
    }

    private void glyph(SdfFont font, SdfFont.Glyph g, float x0, float y0, float k, int col, float bias) {
        glyph(font.spread(), g, x0, y0, k, col, bias);
    }

    private void glyph(int spread, SdfFont.Glyph g, float x0, float y0, float k, int col, float bias) {
        float x1 = x0 + g.width() * k;
        float y1 = y0 + g.height() * k;
        if (x1 < clipX0 || x0 > clipX1 || y1 < clipY0 || y0 > clipY1) {
            return;
        }
        setGlyphAttributes(spread, k, col, bias);
        quad(x0, y0, x1, y1, g.u0(), g.v0(), g.u1(), g.v1());
    }

    private void setGlyphAttributes(int spread, float k, int col, float bias) {
        color = col;
        sh0 = 0f;
        sh1 = 0f;
        sh2 = KIND_TEXT;
        sh3 = 255f * spread / 128f * k;
        ex0 = ex1 = 0f;
        ex2 = bias;
        if (gradient) {
            ra0 = ((gradientColor >> 16) & 0xFF) / 255f;
            ra1 = ((gradientColor >> 8) & 0xFF) / 255f;
            ra2 = (gradientColor & 0xFF) / 255f;
            // end alpha relative to the start color's, so text can also fade out along the gradient
            float startA = ((col >>> 24) & 0xFF) / 255f;
            float endA = ((gradientColor >>> 24) & 0xFF) / 255f * alpha;
            ra3 = startA <= 0.001f ? 1f : Math.min(4f, endA / startA);
            me0 = gx;
            me1 = gy;
            me2 = gdx;
            me3 = gdy;
            if (softText > 0f) {
                ex3 = (gradientLoop ? 200f : 100f) + Math.min(40f, softText);
            } else {
                ex3 = gradientLoop ? 2f : 1f;
            }
        } else if (softText > 0f) {
            ra0 = ra1 = ra2 = ra3 = 0f;
            me0 = me1 = me2 = me3 = 0f;
            ex3 = 10f + Math.min(40f, softText);
        } else {
            ra0 = ra1 = ra2 = ra3 = 0f;
            me0 = me1 = me2 = me3 = 0f;
            ex3 = 0f;
        }
    }

    // ---------------------------------------------------------------- vertex output

    private void quad(float x0, float y0, float x1, float y1, float u0, float v0, float u1, float v1) {
        ensureCapacity();
        long p = base + (long) quads * 4 * STRIDE;
        vertex(p, x0, y0, u0, v0);
        vertex(p + STRIDE, x0, y1, u0, v1);
        vertex(p + STRIDE * 2L, x1, y1, u1, v1);
        vertex(p + STRIDE * 3L, x1, y0, u1, v0);
        quads++;
    }

    private void vertex(long p, float x, float y, float u, float v) {
        MemoryUtil.memPutFloat(p, x);
        MemoryUtil.memPutFloat(p + 4, y);
        MemoryUtil.memPutFloat(p + 8, 0f);
        MemoryUtil.memPutFloat(p + 12, u);
        MemoryUtil.memPutFloat(p + 16, v);
        MemoryUtil.memPutByte(p + 20, (byte) (color >> 16));
        MemoryUtil.memPutByte(p + 21, (byte) (color >> 8));
        MemoryUtil.memPutByte(p + 22, (byte) color);
        MemoryUtil.memPutByte(p + 23, (byte) (color >>> 24));
        MemoryUtil.memPutFloat(p + 24, sh0);
        MemoryUtil.memPutFloat(p + 28, sh1);
        MemoryUtil.memPutFloat(p + 32, sh2);
        MemoryUtil.memPutFloat(p + 36, sh3);
        MemoryUtil.memPutFloat(p + 40, ra0);
        MemoryUtil.memPutFloat(p + 44, ra1);
        MemoryUtil.memPutFloat(p + 48, ra2);
        MemoryUtil.memPutFloat(p + 52, ra3);
        MemoryUtil.memPutFloat(p + 56, me0);
        MemoryUtil.memPutFloat(p + 60, me1);
        MemoryUtil.memPutFloat(p + 64, me2);
        MemoryUtil.memPutFloat(p + 68, me3);
        MemoryUtil.memPutFloat(p + 72, ex0);
        MemoryUtil.memPutFloat(p + 76, ex1);
        MemoryUtil.memPutFloat(p + 80, ex2);
        MemoryUtil.memPutFloat(p + 84, ex3);
        MemoryUtil.memPutFloat(p + 88, clipX0);
        MemoryUtil.memPutFloat(p + 92, clipY0);
        MemoryUtil.memPutFloat(p + 96, clipX1);
        MemoryUtil.memPutFloat(p + 100, clipY1);
    }

    private void ensureCapacity() {
        int needed = (quads + 1) * 4 * STRIDE;
        if (needed > buffer.capacity()) {
            buffer = MemoryUtil.memRealloc(buffer, Math.max(needed, buffer.capacity() * 2));
            base = MemoryUtil.memAddress(buffer);
        }
    }

    // ---------------------------------------------------------------- submission

    public void flush(GpuTextureView target, GpuBufferSlice frameUniforms, GpuTextureView fontAtlas,
                      GpuTextureView blurTexture) {
        flush(target, frameUniforms, fontAtlas, blurTexture, blurTexture);
    }

    public void flush(GpuTextureView target, GpuBufferSlice frameUniforms, GpuTextureView fontAtlas,
                      GpuTextureView blurTexture, GpuTextureView sceneTexture) {
        if (quads == 0) {
            return;
        }
        Pipelines.ensurePrecompiled();
        if (STRIDE != Pipelines.UI_FORMAT.getVertexSize()) {
            throw new IllegalStateException("Vertex stride mismatch: " + Pipelines.UI_FORMAT.getVertexSize());
        }
        buffer.position(0);
        buffer.limit(quads * 4 * STRIDE);
        GpuBuffer vertices = VERTICES.upload(buffer);
        buffer.clear();

        int indexCount = quads * 6;
        RenderSystem.ShapeIndexBuffer shapeIndices = RenderSystem.getSequentialBuffer(VertexFormat.DrawMode.QUADS);
        GpuBuffer indices = shapeIndices.getIndexBuffer(indexCount);
        GpuSampler linear = RenderSystem.getSamplerCache().get(FilterMode.LINEAR);

        try (RenderPass pass = RenderSystem.getDevice().createCommandEncoder()
                .createRenderPass(() -> "Zombie UI", target, OptionalInt.empty())) {
            pass.setPipeline(Pipelines.UI);
            pass.setUniform("AquaFrame", frameUniforms);
            pass.bindTexture("FontSampler", fontAtlas, linear);
            pass.bindTexture("BlurSampler", blurTexture, linear);
            pass.bindTexture("SceneSampler", sceneTexture != null ? sceneTexture : blurTexture, linear);
            SpriteAtlasTexture sprites = spriteAtlas();
            GpuTextureView spritesView = null;
            if (sprites != null) {
                try {
                    spritesView = sprites.getGlTextureView();
                } catch (IllegalStateException notReady) {
                    // the vanilla atlas is stitched during a resource reload: on the very first frames
                    // its GL view does not exist yet, fall back to the placeholder like for a missing atlas
                }
            }
            pass.bindTexture("SpriteSampler", spritesView != null ? spritesView : blurTexture, linear);
            GpuTextureView cover = null;
            try {
                cover = zombie.client.media.MediaArtwork.view();
            } catch (Throwable notReady) {
                // artwork textures are only created once the media session submits them
            }
            GpuTextureView fallbackArt = cover != null ? cover : blurTexture;
            pass.setVertexBuffer(0, vertices);
            pass.setIndexBuffer(indices, shapeIndices.getIndexType());
            int from = 0;
            GpuTextureView art = fallbackArt;
            for (int i = 0; i <= segCount; i++) {
                int to = i < segCount ? segStart[i] : quads;
                if (to > from) {
                    pass.bindTexture("ArtSampler", art, linear);
                    pass.drawIndexed(0, from * 6, (to - from) * 6, 1);
                }
                if (i < segCount) {
                    from = to;
                    art = segView[i] != null ? segView[i] : fallbackArt;
                }
            }
        } finally {
            segCount = 0;
            artNow = null;
            quads = 0;
        }
    }

    public static int multiplyAlpha(int argb, float a) {
        if (a >= 1f) {
            return argb;
        }
        int alphaValue = Math.round(((argb >>> 24) & 0xFF) * Math.max(0f, a));
        return (alphaValue << 24) | (argb & 0x00FFFFFF);
    }
}
