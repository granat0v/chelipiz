package aquamarine.aquamarine2.client.ui.menu;

import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.UiLayer;
import aquamarine.aquamarine2.client.render.font.Icons;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Material;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.mainmenu.MenuSkin;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.AlwaysSelectedEntryListWidget;
import net.minecraft.client.gui.widget.CheckboxWidget;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.EntryListWidget;
import net.minecraft.client.gui.widget.LockButtonWidget;
import net.minecraft.client.gui.widget.PressableWidget;
import net.minecraft.client.gui.widget.ScrollableWidget;
import net.minecraft.client.gui.widget.SliderWidget;
import net.minecraft.client.gui.widget.TabButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.util.Identifier;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/**
 * Every vanilla menu (options, worlds, servers, languages, packs, the pause menu, the screens of other mods) drawn by
 * our renderer. The screens keep all their logic and layout, and still draw their text and icons; what Minecraft
 * would draw as the menu itself (the dark menu background, the list panels and separators, the selection boxes,
 * buttons, sliders, fields, checkboxes, tabs and scroll bars, the in-game blur and darkening) is dropped, and each
 * of those is recorded instead, in drawing order, with its state. Right before the vanilla GUI pass the record is
 * painted with our shapes, glass and animations, so the text and icons of the screen land on top of it.
 * <p>
 * In a world the HUD is not drawn under such a menu: our blur of the world replaces the vanilla one.
 */
public final class MenuChrome {
    private static final int BUTTON = 0;
    private static final int SLIDER = 1;
    private static final int FIELD = 2;
    private static final int CHECK = 3;
    private static final int TAB = 4;
    private static final int LIST = 5;
    private static final int SCROLLBAR = 6;
    private static final int SELECTED = 7;
    private static final int HOVER_ROW = 8;

    /** One recorded piece, in GUI-scaled units. */
    private record Piece(int kind, Object key, float x, float y, float w, float h, boolean hovered, boolean focused,
                         boolean enabled, float value, float v2, float v3, float clipX0, float clipY0, float clipX1,
                         float clipY1, float alpha) {
    }

    private static final Set<Identifier> SPRITES = new HashSet<>();
    private static final Set<Identifier> TEXTURES = new HashSet<>();

    static {
        for (String name : new String[]{"button", "button_highlighted", "button_disabled", "slider", "slider_highlighted",
                "slider_handle", "slider_handle_highlighted", "text_field", "text_field_highlighted", "checkbox",
                "checkbox_highlighted", "checkbox_selected", "checkbox_selected_highlighted", "scroller",
                "scroller_background", "tab", "tab_highlighted", "tab_selected", "tab_selected_highlighted"}) {
            SPRITES.add(Identifier.ofVanilla("widget/" + name));
        }
        for (String name : new String[]{"menu_list_background", "inworld_menu_list_background", "menu_background",
                "inworld_menu_background", "header_separator", "inworld_header_separator", "footer_separator",
                "inworld_footer_separator", "tab_header_background"}) {
            TEXTURES.add(Identifier.ofVanilla("textures/gui/" + name + ".png"));
        }
    }

    private static final List<Piece> PIECES = new ArrayList<>();
    private static final ArrayDeque<float[]> CLIPS = new ArrayDeque<>();
    private static final Map<Object, float[]> ANIM = new WeakHashMap<>();
    private static boolean active;
    private static boolean inWorld;
    private static Screen screen;
    private static long lastNanos;

    private MenuChrome() {
    }

    // ------------------------------------------------------------------ deciding

    /** Whether {@code s} is a menu we draw. Our own screens draw themselves. */
    public static boolean handles(Screen s) {
        if (s == null || s instanceof UiLayer || !MenuSkin.on()) {
            return false;
        }
        MinecraftClient mc = MinecraftClient.getInstance();
        return mc.world == null || MenuSkin.menuInWorld(s);
    }

    /** The screen starts drawing this frame. */
    public static void beginScreen(Screen s) {
        active = handles(s);
        screen = s;
        inWorld = MinecraftClient.getInstance().world != null;
        PIECES.clear();
        CLIPS.clear();
    }

    /** True while the current screen is one of ours to draw. */
    public static boolean active() {
        return active;
    }

    /** No HUD under a menu we draw in a world (our blur of the world stands in for the vanilla one). */
    public static boolean hidesHud(MinecraftClient mc) {
        return mc.world != null && handles(mc.currentScreen);
    }

    public static boolean dropsSprite(Identifier id) {
        return active && id != null && SPRITES.contains(id);
    }

    public static boolean dropsTexture(Identifier id) {
        return active && id != null && TEXTURES.contains(id);
    }

    // ------------------------------------------------------------------ recording

    private static void add(int kind, Object key, float x, float y, float w, float h, boolean hovered, boolean focused,
                            boolean enabled, float value, float alpha) {
        add(kind, key, x, y, w, h, hovered, focused, enabled, value, 0f, 0f, alpha);
    }

    private static void add(int kind, Object key, float x, float y, float w, float h, boolean hovered, boolean focused,
                            boolean enabled, float value, float v2, float v3, float alpha) {
        float[] c = CLIPS.peek();
        if (c == null) {
            PIECES.add(new Piece(kind, key, x, y, w, h, hovered, focused, enabled, value, v2, v3, -1e5f, -1e5f, 1e5f, 1e5f, alpha));
        } else {
            if (y + h < c[1] || y > c[3]) {
                return;
            }
            PIECES.add(new Piece(kind, key, x, y, w, h, hovered, focused, enabled, value, v2, v3, c[0], c[1], c[2], c[3], alpha));
        }
    }

    /** At the start of {@link ClickableWidget#render}: lists put their panel under their rows and clip them. */
    public static void widgetStart(ClickableWidget w) {
        if (!active || !w.visible) {
            return;
        }
        if (w instanceof EntryListWidget<?> list) {
            float left = list.getRowLeft() - 8f;
            float width = list.getRowWidth() + 16f;
            // option lists are wider than their rows say: keep the panel inside the list either way
            left = Math.max(list.getX() + 2f, left);
            width = Math.min(list.getRight() - 2f - left, width);
            if ((Object) list instanceof ScrollInfo info && info.aquamarine$overflows()) {
                width = Math.max(width, info.aquamarine$scrollbarX() + 10f - left);
            }
            add(LIST, list, left, list.getY(), width, list.getHeight(), false, list.isFocused(), true, 0f, 1f);
            CLIPS.push(new float[]{list.getX(), list.getY(), list.getRight(), list.getBottom()});
        }
    }

    /** At the end of {@link ClickableWidget#render}: the widget with its state as it was drawn. */
    public static void widgetEnd(ClickableWidget w, float alpha, ScrollInfo scroll) {
        if (!active || !w.visible) {
            return;
        }
        if (w instanceof EntryListWidget<?>) {
            CLIPS.poll();
        }
        boolean hovered = w.isHovered();
        boolean focused = w.isFocused();
        boolean enabled = w.active;
        int kind = -1;
        float value = 0f;
        if (w instanceof SliderWidget slider) {
            kind = SLIDER;
            value = ((SliderValue) slider).aquamarine$value();
        } else if (w instanceof TextFieldWidget field) {
            if (field.drawsBackground()) {
                kind = FIELD;
            }
        } else if (w instanceof CheckboxWidget box) {
            kind = CHECK;
            value = box.isChecked() ? 1f : 0f;
        } else if (w instanceof TabButtonWidget tab) {
            kind = TAB;
            value = tab.isCurrentTab() ? 1f : 0f;
        } else if (w instanceof LockButtonWidget) {
            kind = -1;
        } else if (w instanceof PressableWidget) {
            kind = BUTTON;
        }
        if (kind == CHECK) {
            float size = CheckboxWidget.getCheckboxSize(MinecraftClient.getInstance().textRenderer);
            add(kind, w, w.getX(), w.getY(), size, size, hovered, focused, enabled, value, alpha);
        } else if (kind >= 0) {
            add(kind, w, w.getX(), w.getY(), w.getWidth(), w.getHeight(), hovered, focused, enabled, value, alpha);
        }
        if (w instanceof ScrollableWidget && scroll != null && scroll.aquamarine$overflows()) {
            add(SCROLLBAR, w, scroll.aquamarine$scrollbarX(), w.getY(), 6f, w.getHeight(), scroll.aquamarine$dragging(), focused, true,
                    0f, scroll.aquamarine$thumbY(), scroll.aquamarine$thumbHeight(), 1f);
        }
    }

    /** The selection box of a list row, instead of the vanilla white frame. */
    public static void selection(Object entry, float x, float y, float w, float h, boolean focused) {
        if (active) {
            add(SELECTED, entry, x, y, w, h, false, focused, true, 0f, 1f);
        }
    }

    /** A row of a selectable list under the cursor. */
    public static void hoverRow(EntryListWidget<?> list, Object entry, float x, float y, float w, float h) {
        if (active && list instanceof AlwaysSelectedEntryListWidget<?>) {
            add(HOVER_ROW, entry, x, y, w, h, true, false, true, 0f, 1f);
        }
    }

    /** What a scrollable widget knows about its bar. */
    public interface ScrollInfo {
        boolean aquamarine$overflows();

        int aquamarine$scrollbarX();

        int aquamarine$thumbY();

        int aquamarine$thumbHeight();

        boolean aquamarine$dragging();
    }

    /** The value of a slider (mixed into SliderWidget). */
    public interface SliderValue {
        float aquamarine$value();
    }

    // ------------------------------------------------------------------ painting

    /** Paints the record of this frame; {@code gui} is the GUI scale (pixels per GUI unit). */
    public static void paint(Canvas c, float gui, int fbWidth, int fbHeight) {
        if (!active) {
            return;
        }
        active = false;
        long now = System.nanoTime();
        float dt = lastNanos == 0L ? 0f : Math.min(0.1f, (now - lastNanos) / 1.0e9f);
        lastNanos = now;
        float sw = fbWidth / gui;
        float sh = fbHeight / gui;
        c.pushTransform(0f, 0f, gui);
        if (inWorld) {
            // the world behind the menu, blurred and dimmed by us (the HUD is not drawn under it)
            Shape all = Shape.rect(0f, 0f, sw, sh, 0f);
            if (Material.blurOn()) {
                c.backdrop(all, Colors.withAlpha(0x0A0B0E, 120));
            } else {
                c.fill(all, 0xA00A0B0E);
            }
            c.gradientV(Shape.rect(0f, 0f, sw, sh, 0f), 0x00000000, 0x40000000);
        }
        sheet(c, sh);
        for (Piece p : PIECES) {
            boolean clip = p.clipX0 > -1e4f;
            if (clip) {
                c.pushClip(p.clipX0, p.clipY0, p.clipX1 - p.clipX0, p.clipY1 - p.clipY0);
            }
            float[] a = ANIM.computeIfAbsent(p.key, k -> new float[]{p.hovered ? 1f : 0f, p.focused ? 1f : 0f, p.value, 0f});
            if (p.kind != SCROLLBAR && p.kind != LIST) {
                float k = 1f - (float) Math.exp(-dt * 16f);
                a[0] += ((p.hovered ? 1f : 0f) - a[0]) * k;
                a[1] += ((p.focused ? 1f : 0f) - a[1]) * k;
                a[2] += (p.value - a[2]) * (p.kind == SLIDER ? 1f : k);
            }
            c.pushAlpha(p.alpha);
            switch (p.kind) {
                case BUTTON -> button(c, p, a);
                case SLIDER -> slider(c, p, a);
                case FIELD -> field(c, p, a);
                case CHECK -> check(c, p, a);
                case TAB -> tab(c, p, a);
                case LIST -> list(c, p);
                case SCROLLBAR -> scrollbar(c, p);
                case SELECTED -> selected(c, p);
                case HOVER_ROW -> c.fill(Shape.rect(p.x + 1f, p.y, p.w - 2f, p.h, 5f), 0x0DFFFFFF);
                default -> {
                }
            }
            c.popAlpha();
            if (clip) {
                c.popClip();
            }
        }
        c.popTransform();
        PIECES.clear();
    }

    /** Screens without a list get one quiet glass sheet behind their controls, from the title down. */
    private static void sheet(Canvas c, float sh) {
        float x0 = 1e9f, y0 = 1e9f, x1 = -1e9f, y1 = -1e9f;
        for (Piece p : PIECES) {
            if (p.kind == LIST) {
                return;
            }
            if (p.kind == SELECTED || p.kind == HOVER_ROW || p.kind == SCROLLBAR) {
                continue;
            }
            x0 = Math.min(x0, p.x);
            y0 = Math.min(y0, p.y);
            x1 = Math.max(x1, p.x + p.w);
            y1 = Math.max(y1, p.y + p.h);
        }
        if (x1 <= x0) {
            return;
        }
        float top = Math.max(4f, y0 - 70f);
        float bottom = Math.min(sh - 4f, y1 + 12f);
        Shape s = Shape.rect(x0 - 14f, top, x1 - x0 + 28f, bottom - top, 14f);
        c.shadow(s, 22f, 0x50000000, true);
        Material.menu(c, s, inWorld ? Colors.withAlpha(0x101114, 140) : Colors.withAlpha(Theme.PANEL_TINT, 50));
        c.stroke(s, 1f, 0x12FFFFFF);
    }

    private static int surface(boolean enabled, float hover) {
        if (!enabled) {
            return inWorld ? 0x30101114 : 0x0AFFFFFF;
        }
        return inWorld ? Colors.lerp(0x5A16181C, 0x7022252B, hover) : Colors.lerp(0x14FFFFFF, 0x24FFFFFF, hover);
    }

    private static int edge(boolean enabled, float hover, float focus) {
        int base = enabled ? Colors.lerp(0x16FFFFFF, 0x2EFFFFFF, hover) : 0x0CFFFFFF;
        return Colors.lerp(base, Colors.withAlpha(Theme.accent, 170), focus);
    }

    private static void button(Canvas c, Piece p, float[] a) {
        float r = Math.min(6f, p.h * 0.32f);
        Shape s = Shape.rect(p.x, p.y, p.w, p.h, r);
        if (p.enabled) {
            c.shadow(s, 6f, Colors.withAlpha(0x000000, (int) (40 + 30 * a[0])), true);
        }
        c.fill(s, surface(p.enabled, a[0]));
        // a soft top light, like the panels of the ClickGui
        c.gradientV(Shape.rect(p.x + 1f, p.y + 1f, p.w - 2f, p.h * 0.5f).radii(r - 1f, r - 1f, 0f, 0f),
                Colors.withAlpha(0xFFFFFF, (int) (p.enabled ? 10 + 10 * a[0] : 4)), 0x00FFFFFF);
        c.stroke(s, 1f, edge(p.enabled, a[0], a[1] * (p.hovered ? 0.6f : 1f)));
    }

    private static void slider(Canvas c, Piece p, float[] a) {
        float r = Math.min(6f, p.h * 0.32f);
        Shape s = Shape.rect(p.x, p.y, p.w, p.h, r);
        c.fill(s, surface(p.enabled, a[0]));
        float v = Math.max(0f, Math.min(1f, a[2]));
        float knob = p.x + 4f + v * (p.w - 8f);
        // the filled part, in the accent, fading towards the knob
        if (knob - p.x > 2f) {
            c.pushClip(p.x, p.y, knob - p.x, p.h);
            c.gradientH(s, Colors.withAlpha(Theme.accent, p.enabled ? 34 : 14), Colors.withAlpha(Theme.accent, p.enabled ? 70 : 24));
            c.popClip();
        }
        c.stroke(s, 1f, edge(p.enabled, a[0], a[1]));
        // a slim accent line under the label, so it never covers the text
        float kh = p.h - 10f;
        Shape k = Shape.rect(knob - 1f, p.y + 5f, 2f, kh, 1f);
        c.fill(k, Colors.withAlpha(Theme.accent, p.enabled ? (int) (150 + 80 * a[0]) : 70));
    }

    private static void field(Canvas c, Piece p, float[] a) {
        float r = Math.min(5f, p.h * 0.3f);
        Shape s = Shape.rect(p.x, p.y, p.w, p.h, r);
        c.fill(s, inWorld ? 0x7A0C0D10 : Colors.lerp(0x38000000, 0x48000000, a[0]));
        c.stroke(s, 1f, edge(p.enabled, a[0] * 0.6f, a[1]));
        if (a[1] > 0.01f) {
            c.shadow(s, 6f, Colors.withAlpha(Theme.accent, (int) (40 * a[1])), true);
        }
    }

    private static void check(Canvas c, Piece p, float[] a) {
        float on = a[2];
        Shape s = Shape.rect(p.x + 1f, p.y + 1f, p.w - 2f, p.h - 2f, 5f);
        c.fill(s, Colors.lerp(surface(p.enabled, a[0]), Colors.withAlpha(Theme.accent, p.enabled ? 230 : 90), on));
        c.stroke(s, 1f, Colors.lerp(edge(p.enabled, a[0], a[1]), Colors.withAlpha(Theme.accent, 255), on * 0.6f));
        if (on > 0.02f) {
            c.icon(Icons.CHECK, p.x + p.w * 0.5f, p.y + p.h * 0.5f, p.h * 0.62f * (0.7f + 0.3f * on),
                    Colors.alpha(Theme.ON_ACCENT, on));
        }
    }

    private static void tab(Canvas c, Piece p, float[] a) {
        float sel = a[2];
        Shape s = Shape.rect(p.x + 2f, p.y + 2f, p.w - 4f, p.h - 4f, 7f);
        c.fill(s, Colors.lerp(Colors.withAlpha(0xFFFFFF, (int) (14 * a[0])), 0x1CFFFFFF, sel));
        if (sel > 0.01f) {
            float w = (p.w - 24f) * (0.4f + 0.6f * sel);
            c.rect(p.x + (p.w - w) * 0.5f, p.y + p.h - 3.5f, w, 2f, 1f, Colors.alpha(Theme.accent, sel));
        }
        if (a[1] > 0.01f && sel < 0.5f) {
            c.stroke(s, 1f, Colors.withAlpha(Theme.accent, (int) (120 * a[1])));
        }
    }

    private static void list(Canvas c, Piece p) {
        Shape s = Shape.rect(p.x, p.y, p.w, p.h, 10f);
        c.shadow(s, 14f, 0x40000000, true);
        Material.menu(c, s, inWorld ? Colors.withAlpha(0x101114, 150) : Colors.withAlpha(Theme.PANEL_TINT, 60));
        c.stroke(s, 1f, 0x14FFFFFF);
    }

    private static void scrollbar(Canvas c, Piece p) {
        // v2 / v3 carry the thumb (y, height); the track is the widget's height
        float x = p.x + 2f;
        float thumbY = p.v2;
        float thumbH = p.v3;
        c.rect(x, p.y + 2f, 2.5f, p.h - 4f, 1.25f, 0x10FFFFFF);
        c.rect(x - 0.25f, thumbY + 1f, 3f, Math.max(8f, thumbH - 2f), 1.5f, p.hovered ? 0xA0FFFFFF : 0x60FFFFFF);
    }

    private static void selected(Canvas c, Piece p) {
        Shape s = Shape.rect(p.x + 1f, p.y, p.w - 2f, p.h, 6f);
        c.fill(s, 0x1CFFFFFF);
        c.stroke(s, 1f, p.focused ? Colors.withAlpha(Theme.accent, 170) : 0x30FFFFFF);
        c.rect(p.x + 3f, p.y + p.h * 0.5f - 4f, 2f, 8f, 1f, Colors.withAlpha(Theme.accent, p.focused ? 255 : 150));
    }
}
