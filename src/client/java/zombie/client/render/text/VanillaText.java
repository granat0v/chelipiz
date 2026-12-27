package zombie.client.render.text;

import zombie.client.render.Canvas;
import zombie.mixin.client.DrawContextAccessor;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.text.OrderedText;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/**
 * Text our SDF font cannot show (glyphs of server resource packs, rank icons, special symbols, obfuscated text) is
 * drawn by the vanilla text renderer at exactly the place it has in our layout, so nothing a server sends is lost.
 * <p>
 * Our layers are painted right before the vanilla GUI pass; their vanilla pieces have to join that pass. A layer that
 * records while the GUI is being built (the effects overlay with the tags) draws straight into its context. The HUD,
 * which paints later, queues its pieces and they are added afterwards into the GUI layer the HUD had, so screens
 * still cover them.
 */
public final class VanillaText {
    private record Piece(OrderedText text, float x, float y, float scale, int color) {
    }

    private static final List<Piece> QUEUE = new ArrayList<>();
    private static DrawContext direct;
    private static DrawContext hudContext;
    private static Object hudLayer;
    private static Field layerField;
    private static boolean layerFieldMissing;

    private static boolean muted;

    private VanillaText() {
    }

    /** While muted, no vanilla pieces are added (the place is covered by a HUD block). */
    public static void mute(boolean value) {
        muted = value;
    }

    public static boolean muted() {
        return muted;
    }

    /** While set, pieces go straight into this context (the overlay recording in the GUI pass). */
    public static void direct(DrawContext context) {
        direct = context;
    }

    /** End of the vanilla HUD pass: remembers where the HUD lives in the GUI pass. */
    public static void captureHud(DrawContext context) {
        QUEUE.clear();
        hudContext = context;
        hudLayer = layer(((DrawContextAccessor) context).zombie$state());
    }

    /**
     * Draws vanilla text with its cap height centred on {@code cy} (canvas units), {@code scale} vanilla pixels per
     * canvas unit. Returns the advance in canvas units.
     */
    public static float draw(Canvas c, OrderedText text, float x, float cy, float scale, int color) {
        MinecraftClient mc = MinecraftClient.getInstance();
        text = zombie.client.util.NameProtectText.transform(text); // NameProtect
        float width = mc.textRenderer.getWidth(text) * scale;
        float gui = (float) mc.getWindow().getScaleFactor();
        float k = c.pixelScale() * scale / gui;
        float gx = c.pixelX(x) / gui;
        float gy = c.pixelY(cy - 3.5f * scale) / gui;
        int a = Math.round(((color >>> 24) & 0xFF) * c.alpha());
        if (a <= 3 || muted) {
            return width;
        }
        int col = (a << 24) | (color & 0xFFFFFF);
        if (direct != null) {
            put(direct, new Piece(text, gx, gy, k, col));
        } else if (hudContext != null) {
            QUEUE.add(new Piece(text, gx, gy, k, col));
        }
        return width;
    }

    /** After the HUD has painted: its vanilla pieces join the GUI pass in the HUD's own layer. */
    public static void flushHud() {
        if (QUEUE.isEmpty() || hudContext == null) {
            QUEUE.clear();
            hudContext = null;
            return;
        }
        GuiRenderState state = ((DrawContextAccessor) hudContext).zombie$state();
        Object current = layer(state);
        boolean moved = hudLayer != null && setLayer(state, hudLayer);
        try {
            for (Piece p : QUEUE) {
                put(hudContext, p);
            }
        } finally {
            if (moved) {
                setLayer(state, current);
            }
            QUEUE.clear();
            hudContext = null;
        }
    }

    private static void put(DrawContext context, Piece p) {
        var m = context.getMatrices();
        m.pushMatrix();
        m.translate(p.x, p.y);
        m.scale(p.scale, p.scale);
        context.drawText(MinecraftClient.getInstance().textRenderer, p.text, 0, 0, p.color, false);
        m.popMatrix();
    }

    // the current layer of the GUI state; its class is package private, so it is reached by reflection, found by type
    private static Field field() {
        if (layerField == null && !layerFieldMissing) {
            for (Field f : GuiRenderState.class.getDeclaredFields()) {
                if (f.getType().getDeclaringClass() == GuiRenderState.class && !java.lang.reflect.Modifier.isStatic(f.getModifiers())) {
                    f.setAccessible(true);
                    layerField = f;
                    break;
                }
            }
            layerFieldMissing = layerField == null;
        }
        return layerField;
    }

    private static Object layer(GuiRenderState state) {
        Field f = field();
        try {
            return f == null ? null : f.get(state);
        } catch (IllegalAccessException e) {
            return null;
        }
    }

    private static boolean setLayer(GuiRenderState state, Object layer) {
        Field f = field();
        if (f == null || layer == null) {
            return false;
        }
        try {
            f.set(state, layer);
            return true;
        } catch (IllegalAccessException e) {
            return false;
        }
    }
}
