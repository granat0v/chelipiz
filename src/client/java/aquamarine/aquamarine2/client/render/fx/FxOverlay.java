package aquamarine.aquamarine2.client.render.fx;

import aquamarine.aquamarine2.client.render.AquaRenderer;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.world.WorldProjection;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.Window;
import net.minecraft.item.ItemStack;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

/**
 * Screen-space part of the visual effects (crosshair, damage numbers, projectile tags). The sources are recorded
 * into their own {@link Canvas} while the in-game HUD is being built ({@link #record}, so game item icons can be
 * placed in the same vanilla GUI pass), and the canvas is drawn right before that GUI pass, under the HUD, chat
 * and screens ({@link #flushInto}).
 */
public final class FxOverlay {
    private static final Logger LOGGER = LoggerFactory.getLogger("Aquamarine/FxOverlay");

    public interface Source {
        boolean overlayActive();

        void renderOverlay(float width, float height, float tickDelta);
    }

    private record QueuedItem(ItemStack stack, float x, float y, float size) {
    }

    private static final List<Source> SOURCES = new ArrayList<>();
    private static final List<QueuedItem> ITEMS = new ArrayList<>();
    private static final Canvas CANVAS = new Canvas();
    private static final float[] NDC = new float[3];
    private static float canvasW = 1f;
    private static float canvasH = 1f;
    private static boolean pending;

    private FxOverlay() {
    }

    public static void register(Source source) {
        if (!SOURCES.contains(source)) {
            SOURCES.add(source);
        }
    }

    /** Start of {@code InGameHud.render}: records the active sources for this frame. */
    public static void record(DrawContext context) {
        pending = false;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.world == null || mc.player == null || mc.options.hudHidden) {
            return;
        }
        boolean any = false;
        for (Source source : SOURCES) {
            if (source.overlayActive()) {
                any = true;
                break;
            }
        }
        if (!any) {
            return;
        }
        Window window = mc.getWindow();
        int fbW = window.getFramebufferWidth();
        int fbH = window.getFramebufferHeight();
        if (fbW <= 0 || fbH <= 0) {
            return;
        }
        float scale = AquaRenderer.scaleNow();
        canvasW = fbW / scale;
        canvasH = fbH / scale;
        CANVAS.begin(fbW, fbH);
        CANVAS.pushTransform(0f, 0f, scale);
        ITEMS.clear();
        Render2D.begin(CANVAS);
        float delta = WorldProjection.tickDelta();
        aquamarine.aquamarine2.client.render.text.VanillaText.direct(context);
        try {
            for (Source source : SOURCES) {
                if (source.overlayActive()) {
                    try {
                        source.renderOverlay(canvasW, canvasH, delta);
                    } catch (RuntimeException e) {
                        LOGGER.error("Overlay {} failed", source.getClass().getSimpleName(), e);
                    }
                }
            }
        } finally {
            aquamarine.aquamarine2.client.render.text.VanillaText.direct(null);
            aquamarine.aquamarine2.client.render.text.VanillaText.mute(false);
            Render2D.end();
            CANVAS.popTransform();
        }
        pending = !CANVAS.isEmpty();
        if (!ITEMS.isEmpty()) {
            float k = scale / (float) window.getScaleFactor();
            var m = context.getMatrices();
            for (QueuedItem item : ITEMS) {
                m.pushMatrix();
                m.translate(item.x * k, item.y * k);
                float s = item.size * k / 16f;
                m.scale(s, s);
                context.drawItem(item.stack, 0, 0);
                m.popMatrix();
            }
            ITEMS.clear();
        }
    }

    static void queueItem(ItemStack stack, float x, float y, float size) {
        if (stack != null && !stack.isEmpty() && !aquamarine.aquamarine2.client.render.text.VanillaText.muted()) {
            ITEMS.add(new QueuedItem(stack, x, y, size));
        }
    }

    /** The recorded canvas of this frame, or null; consumed by the call. */
    public static Canvas take() {
        if (!pending) {
            return null;
        }
        pending = false;
        return aquamarine.aquamarine2.client.replay.ReplayRenderer.active() ? null : CANVAS;
    }

    /**
     * World position -> canvas of this layer.
     *
     * @param out x, y on the canvas and the view depth
     * @return false behind the camera
     */
    public static boolean toScreen(double x, double y, double z, float[] out) {
        if (!WorldProjection.project(x, y, z, NDC)) {
            return false;
        }
        out[0] = (NDC[0] * 0.5f + 0.5f) * canvasW;
        out[1] = (0.5f - NDC[1] * 0.5f) * canvasH;
        out[2] = NDC[2];
        return true;
    }
}
