package zombie.client.hud;

import zombie.client.module.ModuleManager;
import zombie.client.module.impl.HudModule;
import zombie.client.module.setting.Setting;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.Icons;
import zombie.client.ui.Colors;
import zombie.client.ui.Theme;
import zombie.client.ui.anim.Anim;
import zombie.client.ui.clickgui.SettingsPanel;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.cursor.Cursor;
import net.minecraft.client.gui.cursor.StandardCursors;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.List;

/**
 * Layout editing shared by the HUD editor screen and the open chat.
 * <ul>
 *   <li>Blocks are dragged on springs: they trail the cursor, snap to the screen margins and center
 *       and to the edges and centers of other blocks (the guide is shown), and settle with a little
 *       give when released. Shift drags without snapping.</li>
 *   <li>The hovered block gets a marching dashed outline and a rounded triangle in its corner that
 *       scales it.</li>
 *   <li>A left drag moves a block; a right click slides out its settings, a right click on empty
 *       space opens the HUD-wide settings. Every element has a single unified view (no click-to-cycle
 *       view switching).</li>
 * </ul>
 */
public final class HudEditor {
    /** Instance used while the chat is open. */
    public static final HudEditor CHAT = new HudEditor(true);

    private static final float SNAP = 5f;
    private static final float DRAG_START = 3f;
    /** Holding a block still this long hands the gesture to the block (e.g. to move a card inside it). */
    private static final float HOLD_TIME = 0.22f;
    private static final float HANDLE = 9f;
    private static final float OUTLINE = 4f;

    private final boolean chat;
    private final SettingsPanel panel = new SettingsPanel();
    private final Anim guideXAlpha = new Anim(0f, 18f);
    private final Anim guideYAlpha = new Anim(0f, 18f);

    private HudElement hovered;
    private HudElement pressed;
    private HudElement dragging;
    private HudElement resizing;
    /** Block whose own control (a button, a slider) has the mouse. */
    private HudElement interacting;
    private boolean panelDrag;
    private boolean chatMouseDown;
    private float pressX;
    private float pressY;
    /** Wall-clock seconds of the press (frame time is capped, holds must not depend on the frame rate). */
    private double pressTime;
    private float grabX;
    private float grabY;
    private float resizeLeft;
    private float resizeTop;
    private float resizeStartScale;
    private float resizeStartDist;
    private float guideX = Float.NaN;
    private float guideY = Float.NaN;
    private float shownGuideX;
    private float shownGuideY;
    private float screenW = 960f;
    private float screenH = 540f;
    private float time;
    private Cursor cursor = StandardCursors.ARROW;

    public HudEditor(boolean chat) {
        this.chat = chat;
    }

    public static boolean chatEnabled() {
        return ModuleManager.get(HudModule.class).chatEditing.enabled();
    }

    public Cursor cursor() {
        return cursor;
    }

    public HudElement dragging() {
        return dragging;
    }

    // ------------------------------------------------------------------ geometry

    private static float ex(HudElement e) {
        return e.drawX.get();
    }

    private static float ey(HudElement e) {
        return e.drawY.get();
    }

    private static float ew(HudElement e) {
        return e.width * e.scale();
    }

    private static float eh(HudElement e) {
        return e.height * e.scale();
    }

    private boolean pickable(HudElement e) {
        return e.placed && (!chat || e.visible() && e.presence.get() > 0.3f && e.editableInChat());
    }

    private HudElement pick(float mx, float my) {
        List<HudElement> elements = HudManager.elements();
        for (int i = elements.size() - 1; i >= 0; i--) {
            HudElement e = elements.get(i);
            if (!pickable(e)) {
                continue;
            }
            if (mx >= ex(e) - OUTLINE && my >= ey(e) - OUTLINE && mx <= ex(e) + ew(e) + OUTLINE && my <= ey(e) + eh(e) + OUTLINE
                    && e.hit(e.localX(mx), e.localY(my))) {
                return e;
            }
        }
        return null;
    }

    private static boolean overHandle(HudElement e, float mx, float my) {
        float hx = ex(e) + ew(e) + OUTLINE - HANDLE + 1f;
        float hy = ey(e) + eh(e) + OUTLINE - HANDLE + 1f;
        return mx >= hx - 4f && my >= hy - 4f && mx <= hx + HANDLE + 4f && my <= hy + HANDLE + 4f;
    }

    // ------------------------------------------------------------------ rendering

    /**
     * Draws outlines, guides, labels and the panel over the HUD.
     *
     * @param all also mark blocks that are not hovered (editor screen)
     */
    public void render(Canvas c, HudFrame frame, float mx, float my, float dt, float alpha, boolean all) {
        time += dt;
        screenW = frame.screenW;
        screenH = frame.screenH;
        if (chat) {
            pollChatMouse(mx, my);
        } else if (pressed != null && dragging == null && System.nanoTime() / 1.0e9 - pressTime >= HOLD_TIME
                && Math.hypot(mx - pressX, my - pressY) <= DRAG_START
                && pressed.hold(pressed.localX(mx), pressed.localY(my))) {
            // Trigger hold-drag (e.g. reordering Island cards or Info rows) even when the mouse stays perfectly still
            interacting = pressed;
            pressed = null;
            interacting.clickDrag(interacting.localX(mx), interacting.localY(my));
        }
        hovered = dragging != null ? dragging : resizing != null ? resizing : panel.contains(mx, my) ? null : pick(mx, my);
        cursor = StandardCursors.ARROW;
        if (dragging == null && resizing == null && (interacting != null
                || (chat && hovered != null && hovered.overControl(hovered.localX(mx), hovered.localY(my))))) {
            // over a block's own control: it behaves like a button, not like something to move
            hovered = null;
            cursor = StandardCursors.POINTING_HAND;
        } else if (resizing != null || hovered != null && overHandle(hovered, mx, my)) {
            cursor = StandardCursors.RESIZE_ALL;
        } else if (dragging != null) {
            cursor = StandardCursors.RESIZE_ALL;
        } else if (hovered != null) {
            cursor = StandardCursors.POINTING_HAND;
        }

        c.pushAlpha(alpha);
        // guides: the line the dragged block currently snaps to
        if (!Float.isNaN(guideX)) {
            shownGuideX = guideX;
        }
        if (!Float.isNaN(guideY)) {
            shownGuideY = guideY;
        }
        float gx = guideXAlpha.update(dt, dragging != null && !Float.isNaN(guideX) ? 1f : 0f);
        float gy = guideYAlpha.update(dt, dragging != null && !Float.isNaN(guideY) ? 1f : 0f);
        if (gx > 0.01f) {
            c.rect(shownGuideX - 0.5f, 0f, 1f, screenH, 0f, Colors.alpha(Theme.accent, 0.7f * gx));
        }
        if (gy > 0.01f) {
            c.rect(0f, shownGuideY - 0.5f, screenW, 1f, 0f, Colors.alpha(Theme.accent, 0.7f * gy));
        }

        Object open = panel.key();
        panel.setChatMode(chat);
        if (open instanceof HudElement oe && oe.placed) {
            panel.anchor(ex(oe), ey(oe), ew(oe), eh(oe));
        }
        for (HudElement e : HudManager.elements()) {
            boolean active = e == hovered || e == open;
            float hv = e.hover.update(dt, active ? 1f : 0f);
            e.lift.update(dt, e == dragging ? 1f : 0f);
            if (!e.placed || !all && hv < 0.01f) {
                continue;
            }
            float x = ex(e) - OUTLINE;
            float y = ey(e) - OUTLINE;
            float w = ew(e) + OUTLINE * 2f;
            float h = eh(e) + OUTLINE * 2f;
            Shape box = Shape.rect(x, y, w, h, HudChrome.R_FRAME);
            if (all && hv < 0.99f) {
                c.pushAlpha(1f - hv);
                c.stroke(box, 1f, Theme.HAIRLINE);
                if (!e.visible()) {
                    c.icon(Icons.EYE_OFF, ex(e) + ew(e) * 0.5f, ey(e) + eh(e) * 0.5f, 14f, Theme.TEXT_DIM);
                }
                c.popAlpha();
            }
            if (hv > 0.01f) {
                c.pushAlpha(hv);
                // Clean Figma-like selection frame (no noisy marching ants)
                c.stroke(Shape.rect(x, y, w, h, HudChrome.radius() + 2f), 0.9f,
                        Colors.alpha(Theme.DARK ? 0xFFFFFFFF : Theme.accent, 0.48f));
                float hs = HANDLE + (e == resizing ? 2f : 0f);
                float hx = x + w - hs - 3f;
                float hy = y + h - hs - 3f;
                boolean overH = overHandle(e, mx, my) || e == resizing;
                c.triangle(hx, hy, hs, hs, 2f,
                        overH ? Theme.accent : Colors.alpha(Theme.DARK ? 0xFFFFFFFF : Theme.TEXT_DIM, 0.55f));
                if (e != open) {
                    drawLabel(c, e, hv);
                }
                c.popAlpha();
            }
        }

        panel.render(c, screenW, screenH, mx, my, dt);
        // Subtle floating hint pill in standalone editor mode
        if (!chat && !panel.isOpen() && dragging == null && resizing == null) {
            String hint = "ПКМ — настройки   ·   Колесо — масштаб   ·   Shift — без сетки";
            float hw = Fonts.TEXT.width(hint, 6.8f) + 20f;
            float hh = 17f;
            float hx = (screenW - hw) * 0.5f;
            float hy = screenH - hh - 10f;
            HudChrome.plate(c, Shape.rect(hx, hy, hw, hh, hh * 0.5f), true);
            c.textCentered(Fonts.TEXT, hint, screenW * 0.5f, hy + hh * 0.5f + 0.1f, 6.8f,
                    Colors.alpha(Theme.TEXT, 0.78f));
        }
        c.popAlpha();
    }

    private void drawLabel(Canvas c, HudElement e, float hv) {
        String text = e.title() + (e.visible() ? "" : " · скрыт");
        float tw = Fonts.TEXT_BOLD.width(text, 8.5f) + 28f;
        float x = ex(e) + ew(e) * 0.5f - tw * 0.5f;
        boolean above = ey(e) - 18f - 10f > 0f;
        float y = above ? ey(e) - OUTLINE - 18f - 6f : ey(e) + eh(e) + OUTLINE + 6f;
        drawPill(c, text, e.icon(), x + tw * 0.5f, y, hv);
    }

    private void drawPill(Canvas c, String text, int icon, float cx, float y, float a) {
        float tw = Fonts.TEXT_BOLD.width(text, 7.6f);
        float w = tw + 24f;
        float h = 16.5f;
        float x = Math.max(4f, Math.min(screenW - w - 4f, cx - w * 0.5f));
        c.pushAlpha(a);
        Shape s = Shape.rect(x, y, w, h, h * 0.5f);
        HudChrome.plate(c, s, true);
        c.icon(icon, x + 9.5f, y + h * 0.5f, 8.0f, Theme.accent);
        c.text(Fonts.TEXT_BOLD, text, x + 17.5f, y + h * 0.5f, 7.6f, Theme.TEXT);
        c.popAlpha();
    }

    // ------------------------------------------------------------------ panels

    private void openElement(HudElement e) {
        if (panel.isOpen() && panel.key() == e) {
            panel.hide();
            return;
        }
        List<SettingsPanel.Section> sections = new ArrayList<>();
        List<Setting<?>> own = new ArrayList<>(e.settings());
        sections.add(new SettingsPanel.Section("Настройки", own));
        if (e == HudManager.ISLAND && HudManager.TARGET.inIsland()) {
            // the target block has no box of its own while it lives in the island: its settings are here
            sections.add(new SettingsPanel.Section(HudManager.TARGET.title(), HudManager.TARGET.islandSettings()));
        }
        if (e == HudManager.ISLAND && HudManager.NOTIFICATIONS.inIsland()) {
            sections.add(new SettingsPanel.Section(HudManager.NOTIFICATIONS.title(), HudManager.NOTIFICATIONS.islandSettings()));
        }
        sections.add(new SettingsPanel.Section("Блок", List.of(e.shownSetting())));
        SettingsPanel.Action reset = new SettingsPanel.Action("Сбросить настройки", () -> {
            e.resetSettings();
            HudManager.save();
        });
        panel.show(e, e.title(), e.icon(), sections, reset, null, ex(e), ey(e), ew(e), eh(e), false);
    }

    private void openGeneral(float mx, float my) {
        if (panel.isOpen() && panel.key() == this) {
            panel.hide();
            return;
        }
        List<Setting<?>> blocks = new ArrayList<>();
        for (HudElement e : HudManager.elements()) {
            blocks.add(e.shownSetting());
        }
        List<SettingsPanel.Section> sections = List.of(
                new SettingsPanel.Section("Блоки", blocks),
                new SettingsPanel.Section("Оформление", ModuleManager.get(HudModule.class).settings()));
        SettingsPanel.Action resetLayout = new SettingsPanel.Action("Вернуть расположение", () -> {
            HudManager.resetLayout();
            HudManager.save();
        });
        panel.show(this, "HUD", Icons.LAYOUT, sections, null, resetLayout, mx, my, 0f, 0f, true);
    }

    public boolean panelOpen() {
        return panel.isOpen();
    }

    public void closePanel() {
        panel.hide();
    }

    // ------------------------------------------------------------------ input

    /** Mouse press in logical units. Returns whether the editor used it. */
    public boolean press(float mx, float my, int button) {
        if (panel.contains(mx, my)) {
            panelDrag = true;
            panel.mouseClicked(mx, my, button);
            return true;
        }
        HudElement hit = pick(mx, my);
        if (chat && hit != null && button == 0 && hit.click(hit.localX(mx), hit.localY(my))) {
            interacting = hit;
            return true;
        }
        if (hit == null) {
            if (panel.isOpen()) {
                panel.hide();
                return true;
            }
            // right click on empty space: the HUD-wide settings (block list, behaviour)
            if (button == 1 || !chat && button == 0) {
                openGeneral(mx, my);
                return true;
            }
            return false;
        }
        if (button == 1) {
            openElement(hit);
            return true;
        }
        if (button != 0) {
            return true;
        }
        if (overHandle(hit, mx, my)) {
            resizing = hit;
            resizeLeft = ex(hit);
            resizeTop = ey(hit);
            resizeStartScale = hit.targetScale();
            resizeStartDist = Math.max(8f, (float) Math.hypot(mx - resizeLeft, my - resizeTop));
            return true;
        }
        pressed = hit;
        pressX = mx;
        pressY = my;
        pressTime = System.nanoTime() / 1.0e9;
        grabX = mx - hit.targetX(screenW);
        grabY = my - hit.targetY(screenH);
        return true;
    }

    public void drag(float mx, float my) {
        if (interacting != null) {
            interacting.clickDrag(interacting.localX(mx), interacting.localY(my));
            return;
        }
        if (panelDrag) {
            panel.mouseDragged(mx, my);
            return;
        }
        if (resizing != null) {
            float dist = (float) Math.hypot(mx - resizeLeft, my - resizeTop);
            double next = resizeStartScale * dist / resizeStartDist * 100.0;
            resizing.scale.set(next);
            // keep the top-left corner where it was while the block grows or shrinks
            resizing.setFromPosition(resizeLeft, resizeTop, screenW, screenH);
            return;
        }
        if (pressed != null && dragging == null && System.nanoTime() / 1.0e9 - pressTime >= HOLD_TIME
                && Math.hypot(mx - pressX, my - pressY) <= DRAG_START && pressed.hold(pressed.localX(mx), pressed.localY(my))) {
            interacting = pressed;
            pressed = null;
            interacting.clickDrag(interacting.localX(mx), interacting.localY(my));
            return;
        }
        if (pressed != null && dragging == null && pressed.movable() && Math.hypot(mx - pressX, my - pressY) > DRAG_START) {
            dragging = pressed;
            dragging.drawX.tune(520f, 24f);
            dragging.drawY.tune(520f, 24f);
        }
        if (dragging == null) {
            return;
        }
        float x = mx - grabX;
        float y = my - grabY;
        boolean free = MinecraftClient.getInstance().isShiftPressed();
        guideX = Float.NaN;
        guideY = Float.NaN;
        if (!free) {
            float[] sx = snap(x, dragging.boxW(), true);
            x = sx[0];
            guideX = sx[1];
            float[] sy = snap(y, dragging.boxH(), false);
            y = sy[0];
            guideY = sy[1];
        }
        dragging.setFromPosition(x, y, screenW, screenH);
    }

    /** Snaps the start, center or end of a span to the nearest guide. Returns {position, guide or NaN}. */
    private float[] snap(float pos, float size, boolean horizontal) {
        float full = horizontal ? screenW : screenH;
        float best = SNAP;
        float result = pos;
        float guide = Float.NaN;
        float[] own = {0f, size * 0.5f, size};
        float m = HudElement.MARGIN;
        float[] targets = new float[3 + HudManager.elements().size() * 3];
        int n = 0;
        targets[n++] = m;
        targets[n++] = full * 0.5f;
        targets[n++] = full - m;
        for (HudElement other : HudManager.elements()) {
            if (other == dragging || !other.visible() || !other.placed) {
                continue;
            }
            float start = horizontal ? other.targetX(screenW) : other.targetY(screenH);
            float length = horizontal ? other.boxW() : other.boxH();
            targets[n++] = start;
            targets[n++] = start + length * 0.5f;
            targets[n++] = start + length;
        }
        for (int i = 0; i < n; i++) {
            for (float offset : own) {
                float d = Math.abs(pos + offset - targets[i]);
                if (d < best) {
                    best = d;
                    result = targets[i] - offset;
                    guide = targets[i];
                }
            }
        }
        return new float[]{result, guide};
    }

    public void release(float mx, float my) {
        if (interacting != null) {
            HudElement e = interacting;
            interacting = null;
            e.clickRelease(e.localX(mx), e.localY(my));
            return;
        }
        if (panelDrag) {
            panelDrag = false;
            panel.mouseReleased();
            HudManager.save();
            ModuleManager.save();
            return;
        }
        if (resizing != null) {
            resizing = null;
            HudManager.save();
            return;
        }
        if (dragging != null) {
            dragging.drawX.tune(260f, 32f);
            dragging.drawY.tune(260f, 32f);
            // keep the motion of the throw, the softer spring lets it settle with a little overshoot
            dragging = null;
            pressed = null;
            guideX = Float.NaN;
            guideY = Float.NaN;
            HudManager.save();
            return;
        }
        if (pressed != null) {
            // plain left click does not switch views (each HUD element has one unified design)
            pressed = null;
        }
    }

    public boolean scroll(float mx, float my, double amount) {
        if (chat && !chatEnabled()) {
            return false;
        }
        if (panel.contains(mx, my)) {
            return panel.scroll(mx, my, amount);
        }
        // Quick ergonomic scaling: scroll mouse wheel directly over any HUD element
        HudElement hit = pick(mx, my);
        if (hit != null && amount != 0.0) {
            double step = amount > 0 ? 5.0 : -5.0;
            hit.scale.set(hit.targetScale() * 100.0 + step);
            HudManager.save();
            return true;
        }
        return panel.scroll(mx, my, amount);
    }

    public boolean keyPressed(int key) {
        return panel.keyPressed(key);
    }

    /** Nudges the block whose settings are open. */
    public boolean nudge(float dx, float dy) {
        if (panel.key() instanceof HudElement e) {
            e.setFromPosition(e.targetX(screenW) + dx, e.targetY(screenH) + dy, screenW, screenH);
            HudManager.save();
            return true;
        }
        return false;
    }

    // ------------------------------------------------------------------ chat

    /** Click while the chat is open. The chat gets every click the editor does not use. */
    public boolean chatClick(float mx, float my, int button) {
        if (!chatEnabled() || !HudManager.isActive()) {
            return false;
        }
        boolean used = press(mx, my, button);
        chatMouseDown = used;
        return used;
    }

    /** The chat screen does not forward drags and releases, so the button state is polled. */
    private void pollChatMouse(float mx, float my) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (!chatMouseDown) {
            return;
        }
        long handle = client.getWindow().getHandle();
        boolean down = GLFW.glfwGetMouseButton(handle, GLFW.GLFW_MOUSE_BUTTON_LEFT) == GLFW.GLFW_PRESS;
        if (down) {
            drag(mx, my);
        } else {
            chatMouseDown = false;
            release(mx, my);
        }
    }

    /** Called when the chat closes: finishes any drag and slides the panel away. */
    public void reset() {
        if (interacting != null) {
            // the chat closed mid-gesture: cancel it rather than apply it at some arbitrary point
            HudElement e = interacting;
            interacting = null;
            e.clickRelease(Float.NaN, Float.NaN);
        }
        if (dragging != null || resizing != null || pressed != null || panelDrag) {
            if (pressed != null && dragging == null) {
                pressed = null;
            }
            release(0f, 0f);
        }
        chatMouseDown = false;
        panel.hide();
        hovered = null;
        cursor = StandardCursors.ARROW;
    }
}
