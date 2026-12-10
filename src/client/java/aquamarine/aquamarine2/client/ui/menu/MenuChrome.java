package aquamarine.aquamarine2.client.ui.menu;

import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.UiLayer;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.render.font.Icons;
import aquamarine.aquamarine2.client.render.font.SdfFont;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Material;
import aquamarine.aquamarine2.client.ui.Switch;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Easing;
import aquamarine.aquamarine2.client.ui.mainmenu.MenuSkin;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.AlwaysSelectedEntryListWidget;
import net.minecraft.client.gui.widget.CheckboxWidget;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.CyclingButtonWidget;
import net.minecraft.client.gui.widget.EntryListWidget;
import net.minecraft.client.gui.widget.LockButtonWidget;
import net.minecraft.client.gui.widget.PressableWidget;
import net.minecraft.client.gui.widget.ScrollableWidget;
import net.minecraft.client.gui.widget.SliderWidget;
import net.minecraft.client.gui.widget.TabButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.OrderedText;
import net.minecraft.text.StyleSpriteSource;
import net.minecraft.text.TextColor;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2fc;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/**
 * Every vanilla menu (options, worlds, servers, languages, packs, the pause menu, the screens of other mods) drawn
 * by our renderer. The screens keep all their logic, layout and input; everything they would draw as the menu
 * itself is dropped and recorded instead, in drawing order: the menu background, list panels, separators and
 * selection boxes, buttons, sliders, fields, checkboxes, tabs, scroll bars, tooltips and the text. Right before the
 * vanilla GUI pass the record is painted in our design: our glass, our SDF font, option buttons split into name and
 * value, switches for on/off options, our sliders, hover and press animations, a soft entrance per screen. What
 * stays vanilla is only what has no counterpart in our design (item icons, world icons, faces, glyphs our font
 * does not have, text in fonts of resource packs), so nothing of a screen is ever lost.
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
    private static final int TEXT = 9;
    private static final int TOOLTIP = 10;
    private static final int SWITCH = 11;

    /** Em size of our font matching the 9 px line of the vanilla TrueType provider of the same face. */
    private static final float EM = 7.5f;

    private static final int INK = 0xFFF2F4F8;
    private static final int INK_DIM = 0xB4DCE1EA;

    /** One recorded piece, in GUI-scaled units. */
    private static final class Piece {
        int kind;
        Object key;
        float x, y, w, h;
        boolean hovered, focused, enabled = true;
        float value, v2, v3;
        float alpha = 1f;
        float cx0 = -1e5f, cy0 = -1e5f, cx1 = 1e5f, cy1 = 1e5f;
        Object owner;
        // text
        List<Run> runs;
        float scale = 1f;
        float vanillaWidth;
        boolean title;
        // option buttons
        String label;
        String valueText;
        boolean dropOwnText;

        boolean clipped() {
            return cx0 > -1e4f;
        }
    }

    private record Run(String text, int color, boolean bold) {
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
    private static final ArrayDeque<Object[]> OWNERS = new ArrayDeque<>();
    private static final Map<Object, float[]> ANIM = new WeakHashMap<>();
    private static boolean active;
    private static boolean inWorld;
    private static Screen screen;
    private static String titleText = "";
    private static Screen shownScreen;
    private static float entrance = 1f;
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
        titleText = s == null || s.getTitle() == null ? "" : s.getTitle().getString();
        inWorld = MinecraftClient.getInstance().world != null;
        PIECES.clear();
        CLIPS.clear();
        OWNERS.clear();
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

    private static Piece add(int kind, Object key, float x, float y, float w, float h) {
        float[] c = CLIPS.peek();
        if (c != null && (y + h < c[1] || y > c[3])) {
            return null;
        }
        Piece p = new Piece();
        p.kind = kind;
        p.key = key;
        p.x = x;
        p.y = y;
        p.w = w;
        p.h = h;
        if (c != null) {
            p.cx0 = c[0];
            p.cy0 = c[1];
            p.cx1 = c[2];
            p.cy1 = c[3];
        }
        Object[] owner = OWNERS.peek();
        p.owner = owner == null ? null : owner[0];
        PIECES.add(p);
        return p;
    }

    /**
     * At the start of {@link ClickableWidget#render}: lists put their panel under their rows and clip them, widgets
     * reserve their place so their text lands on top of them.
     */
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
            Piece p = add(LIST, list, left, list.getY(), width, list.getHeight());
            if (p != null) {
                p.focused = list.isFocused();
            }
            CLIPS.push(new float[]{list.getX(), list.getY(), list.getRight(), list.getBottom()});
            OWNERS.push(new Object[]{list, null});
            return;
        }
        int kind = kindOf(w);
        Piece p = null;
        if (kind >= 0) {
            p = add(kind, w, w.getX(), w.getY(), w.getWidth(), w.getHeight());
        }
        OWNERS.push(new Object[]{w, p});
    }

    private static int kindOf(ClickableWidget w) {
        if (w instanceof SliderWidget) {
            return SLIDER;
        }
        if (w instanceof TextFieldWidget field) {
            return field.drawsBackground() ? FIELD : -1;
        }
        if (w instanceof CheckboxWidget) {
            return CHECK;
        }
        if (w instanceof TabButtonWidget) {
            return TAB;
        }
        if (w instanceof LockButtonWidget) {
            return -1;
        }
        if (w instanceof PressableWidget) {
            return BUTTON;
        }
        return -1;
    }

    /** At the end of {@link ClickableWidget#render}: the widget with its state as it was drawn. */
    public static void widgetEnd(ClickableWidget w, float alpha, ScrollInfo scroll) {
        if (!active || !w.visible) {
            return;
        }
        Object[] owner = OWNERS.peek();
        if (owner == null || owner[0] != w) {
            return;
        }
        OWNERS.pop();
        if (w instanceof EntryListWidget<?>) {
            CLIPS.poll();
        }
        Piece p = (Piece) owner[1];
        if (p != null) {
            p.hovered = w.isHovered();
            p.focused = w.isFocused();
            p.enabled = w.active;
            p.alpha = alpha;
            switch (p.kind) {
                case SLIDER -> {
                    p.value = ((SliderValue) w).aquamarine$value();
                    split(p, w);
                }
                case CHECK -> {
                    p.value = ((CheckboxWidget) w).isChecked() ? 1f : 0f;
                    float size = CheckboxWidget.getCheckboxSize(MinecraftClient.getInstance().textRenderer);
                    p.w = size;
                    p.h = size;
                }
                case TAB -> p.value = ((TabButtonWidget) w).isCurrentTab() ? 1f : 0f;
                case BUTTON -> {
                    if (w instanceof CyclingButtonWidget<?> cycling && cycling.getValue() instanceof Boolean on) {
                        split(p, w);
                        if (p.label != null) {
                            p.kind = SWITCH;
                            p.value = on ? 1f : 0f;
                            p.valueText = null;
                        }
                    } else {
                        split(p, w);
                    }
                }
                default -> {
                }
            }
        }
        if (w instanceof ScrollableWidget && scroll != null && scroll.aquamarine$overflows()) {
            Piece bar = add(SCROLLBAR, w, scroll.aquamarine$scrollbarX(), w.getY(), 6f, w.getHeight());
            if (bar != null) {
                bar.hovered = scroll.aquamarine$dragging();
                bar.v2 = scroll.aquamarine$thumbY();
                bar.v3 = scroll.aquamarine$thumbHeight();
            }
        }
    }

    /** "Name: Value" messages become a name on the left and the value on the right. */
    private static void split(Piece p, ClickableWidget w) {
        if (w.getMessage() == null || w.getWidth() < 90) {
            return;
        }
        String s = w.getMessage().getString();
        int i = s.indexOf(": ");
        if (i <= 0 || i >= s.length() - 2 || !renderable(s)) {
            return;
        }
        p.label = s.substring(0, i);
        p.valueText = s.substring(i + 2);
        if (Fonts.TEXT.width(p.label + "  " + p.valueText, EM) > w.getWidth() - 18f) {
            p.label = null;
            p.valueText = null;
            return;
        }
        p.dropOwnText = true;
        PIECES.removeIf(t -> t.kind == TEXT && t.owner == w);
    }

    /** The selection box of a list row, instead of the vanilla white frame. */
    public static void selection(Object entry, float x, float y, float w, float h, boolean focused) {
        if (active) {
            Piece p = add(SELECTED, entry, x, y, w, h);
            if (p != null) {
                p.focused = focused;
            }
        }
    }

    /** A row of a selectable list under the cursor. */
    public static void hoverRow(EntryListWidget<?> list, Object entry, float x, float y, float w, float h) {
        if (active && list instanceof AlwaysSelectedEntryListWidget<?>) {
            Piece p = add(HOVER_ROW, entry, x, y, w, h);
            if (p != null) {
                p.hovered = true;
            }
        }
    }

    /** A tooltip background (x, y, w, h of its content); true when it is ours to draw. */
    public static boolean tooltip(int x, int y, int w, int h) {
        if (!active) {
            return false;
        }
        Piece p = new Piece();
        p.kind = TOOLTIP;
        p.key = TOOLTIP;
        p.x = x - 5f;
        p.y = y - 5f;
        p.w = w + 10f;
        p.h = h + 10f;
        PIECES.add(p);
        return true;
    }

    /**
     * A text of the screen about to be added to the GUI pass. Returns true when it is ours to draw: everything in
     * the default font that our font can show. Anything else (resource pack fonts, special glyphs, obfuscated text)
     * stays vanilla so no symbol is ever lost.
     */
    public static boolean text(TextRenderer renderer, OrderedText text, Matrix3x2fc m, int x, int y, int color,
                               ScreenRect clip) {
        if (!active || text == null) {
            return false;
        }
        Object[] owner = OWNERS.peek();
        if (owner != null && owner[1] instanceof Piece op && op.dropOwnText) {
            return true;
        }
        List<Run> runs = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        StringBuilder plain = new StringBuilder();
        int base = color;
        int[] state = {Integer.MIN_VALUE, 0};
        boolean[] ok = {true};
        text.accept((index, style, cp) -> {
            StyleSpriteSource font = style.getFont();
            if (style.isObfuscated() || font != null && font != StyleSpriteSource.DEFAULT
                    && !StyleSpriteSource.DEFAULT.equals(font) || cp != ' ' && !Fonts.TEXT.has(cp)) {
                ok[0] = false;
                return false;
            }
            TextColor tc = style.getColor();
            int c = tc == null ? base : (base & 0xFF000000) | tc.getRgb();
            int bold = style.isBold() ? 1 : 0;
            if (!current.isEmpty() && (c != state[0] || bold != state[1])) {
                runs.add(new Run(current.toString(), state[0], state[1] == 1));
                current.setLength(0);
            }
            state[0] = c;
            state[1] = bold;
            current.appendCodePoint(cp);
            plain.appendCodePoint(cp);
            return true;
        });
        if (!ok[0]) {
            return false;
        }
        if (!current.isEmpty()) {
            runs.add(new Run(current.toString(), state[0], state[1] == 1));
        }
        if (runs.isEmpty()) {
            return true;
        }
        float k = (float) Math.sqrt(m.m00() * m.m00() + m.m01() * m.m01());
        float sx = m.m00() * x + m.m10() * y + m.m20();
        float sy = m.m01() * x + m.m11() * y + m.m21();
        Piece p = new Piece();
        p.kind = TEXT;
        p.key = TEXT;
        p.x = sx;
        p.y = sy;
        p.scale = k;
        p.runs = runs;
        p.vanillaWidth = renderer.getWidth(text) * k;
        p.alpha = 1f;
        p.owner = owner == null ? null : owner[0];
        p.title = sy < 48f && !titleText.isEmpty() && titleText.contentEquals(plain);
        if (clip != null) {
            p.cx0 = clip.getLeft();
            p.cy0 = clip.getTop();
            p.cx1 = clip.getRight();
            p.cy1 = clip.getBottom();
        }
        PIECES.add(p);
        return true;
    }

    private static boolean renderable(String s) {
        for (int i = 0; i < s.length(); ) {
            int cp = s.codePointAt(i);
            i += Character.charCount(cp);
            if (cp != ' ' && !Fonts.TEXT.has(cp)) {
                return false;
            }
        }
        return true;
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
        if (screen != shownScreen) {
            boolean fromMenu = shownScreen != null && handles(shownScreen);
            shownScreen = screen;
            entrance = fromMenu ? 0.35f : 0f;
        }
        // BetterMinecraft: without smooth screens the menu appears at once, without the ease
        if (!aquamarine.aquamarine2.client.module.impl.render.BetterMinecraft.easingScreens()) {
            entrance = 1f;
        }
        entrance = Math.min(1f, entrance + dt / 0.22f);
        float e = Easing.clamp01(1f - (1f - entrance) * (1f - entrance) * (1f - entrance));
        float sw = fbWidth / gui;
        float sh = fbHeight / gui;
        c.pushTransform(0f, 0f, gui);
        if (inWorld) {
            // the world behind the menu, blurred and dimmed by us (the HUD is not drawn under it)
            Shape all = Shape.rect(0f, 0f, sw, sh, 0f);
            if (Material.blurOn()) {
                c.backdrop(all, Colors.withAlpha(0x0A0B0E, (int) (40 + 80 * e)));
            } else {
                c.fill(all, Colors.withAlpha(0x0A0B0E, (int) (160 * e)));
            }
            c.gradientV(Shape.rect(0f, 0f, sw, sh, 0f), 0x00000000, 0x40000000);
        } else {
            // a soft shade behind the content so the panels read over the backdrop
            c.fadeLine(Shape.rect(0f, 0f, sw, sh, 0f), 0x30000000);
        }
        c.pushAlpha(0.25f + 0.75f * e);
        c.pushTransform(0f, (1f - e) * 6f, 1f);
        if (!inWorld) {
            header(c, e);
        }
        sheet(c, sh);
        float k = 1f - (float) Math.exp(-dt * 16f);
        for (Piece p : PIECES) {
            boolean clip = p.clipped();
            if (clip) {
                c.pushClip(p.cx0, p.cy0, p.cx1 - p.cx0, p.cy1 - p.cy0);
            }
            float[] a = null;
            if (p.kind != TEXT && p.kind != TOOLTIP) {
                a = ANIM.computeIfAbsent(p.key, key -> new float[]{p.hovered ? 1f : 0f, p.focused ? 1f : 0f, p.value, 0f});
                if (p.kind != SCROLLBAR && p.kind != LIST) {
                    a[0] += ((p.hovered ? 1f : 0f) - a[0]) * k;
                    a[1] += ((p.focused ? 1f : 0f) - a[1]) * k;
                    a[2] += (p.value - a[2]) * (p.kind == SLIDER ? Math.min(1f, k * 2.2f) : k);
                }
            }
            c.pushAlpha(p.alpha);
            if (p.title) {
                // drawn by our own header
                continue;
            }
            switch (p.kind) {
                case BUTTON -> button(c, p, a);
                case SWITCH -> switchButton(c, p, a);
                case SLIDER -> slider(c, p, a);
                case FIELD -> field(c, p, a);
                case CHECK -> check(c, p, a);
                case TAB -> tab(c, p, a);
                case LIST -> list(c, p);
                case SCROLLBAR -> scrollbar(c, p);
                case SELECTED -> selected(c, p);
                case HOVER_ROW -> c.fill(Shape.rect(p.x + 1f, p.y, p.w - 2f, p.h, 6f), 0x0EFFFFFF);
                case TEXT -> text(c, p);
                case TOOLTIP -> tooltip(c, p);
                default -> {
                }
            }
            c.popAlpha();
            if (clip) {
                c.popClip();
            }
        }
        c.popTransform();
        c.popAlpha();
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
            if (p.kind == TEXT || p.kind == TOOLTIP || p.kind == SELECTED || p.kind == HOVER_ROW || p.kind == SCROLLBAR) {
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

    private static void body(Canvas c, Piece p, float[] a) {
        float r = Math.min(6f, p.h * 0.32f);
        // pressing sinks the button a little
        boolean down = p.hovered && p.enabled && MinecraftClient.getInstance().mouse.wasLeftButtonClicked();
        float inset = down ? 0.6f : 0f;
        Shape s = Shape.rect(p.x + inset, p.y + inset, p.w - inset * 2f, p.h - inset * 2f, r);
        if (p.enabled) {
            c.shadow(s, 6f, Colors.withAlpha(0x000000, (int) (40 + 30 * a[0])), true);
        }
        c.fill(s, surface(p.enabled, a[0]));
        c.gradientV(Shape.rect(p.x + 1f, p.y + 1f, p.w - 2f, p.h * 0.5f).radii(r - 1f, r - 1f, 0f, 0f),
                Colors.withAlpha(0xFFFFFF, (int) (p.enabled ? 10 + 10 * a[0] : 4)), 0x00FFFFFF);
        c.stroke(s, 1f, edge(p.enabled, a[0], a[1] * (p.hovered ? 0.6f : 1f)));
    }

    private static void button(Canvas c, Piece p, float[] a) {
        body(c, p, a);
        if (p.label != null) {
            labelValue(c, p);
        }
    }

    private static void labelValue(Canvas c, Piece p) {
        float cy = p.y + p.h * 0.5f;
        int ink = p.enabled ? INK : 0x70DCE1EA;
        c.text(Fonts.TEXT, p.label, p.x + 9f, cy, EM, ink);
        if (p.valueText != null) {
            c.textRight(Fonts.TEXT_BOLD, p.valueText, p.x + p.w - 9f, cy, EM,
                    p.enabled ? Colors.lerp(INK_DIM, INK, 0.25f) : 0x50DCE1EA);
        }
    }

    private static void switchButton(Canvas c, Piece p, float[] a) {
        body(c, p, a);
        float cy = p.y + p.h * 0.5f;
        c.text(Fonts.TEXT, p.label, p.x + 9f, cy, EM, p.enabled ? INK : 0x70DCE1EA);
        float sw = 20f;
        float sh = 11f;
        c.pushAlpha(p.enabled ? 1f : 0.45f);
        Switch.draw(c, p.x + p.w - 9f - sw, cy - sh * 0.5f, sw, sh, a[2], a[0]);
        c.popAlpha();
    }

    private static void slider(Canvas c, Piece p, float[] a) {
        body(c, p, a);
        float v = Easing.clamp01(a[2]);
        if (p.label != null) {
            float cy = p.y + p.h * 0.5f - 1.5f;
            c.text(Fonts.TEXT, p.label, p.x + 9f, cy, EM, p.enabled ? INK : 0x70DCE1EA);
            c.textRight(Fonts.TEXT_BOLD, p.valueText, p.x + p.w - 9f, cy, EM,
                    p.enabled ? Colors.lerp(INK_DIM, INK, 0.25f) : 0x50DCE1EA);
        }
        // a slim track along the bottom with the filled part and a round knob
        float tx = p.x + 9f;
        float tw = p.w - 18f;
        float ty = p.label != null ? p.y + p.h - 5.5f : p.y + p.h * 0.5f;
        c.rect(tx, ty - 1f, tw, 2f, 1f, 0x1EFFFFFF);
        float fill = tw * v;
        int fillColor = Colors.withAlpha(Theme.accent, p.enabled ? 230 : 90);
        float waveW = fill - 5f;
        if (waveW > 10f && p.enabled) {
            // the filled part flows as a gentle wave like the ClickGui sliders; it ends level before the knob
            float amp = 1.5f + 0.5f * a[0];
            float phase = (float) ((System.nanoTime() / 1.0e9 * (11.0 + 8.0 * a[0])) % 1000.0);
            c.wave(tx, ty - amp - 1f, waveW, amp * 2f + 2f, 1.9f, 11f, phase, fillColor);
            c.rect(tx + waveW - 1f, ty - 0.95f, fill - waveW + 1f, 1.9f, 0.95f, fillColor);
        } else if (fill > 0.5f) {
            c.rect(tx, ty - 1f, fill, 2f, 1f, fillColor);
        }
        float knob = 2.6f + 0.7f * a[0] + 0.5f * a[1];
        c.shadow(Shape.circle(tx + fill, ty, knob), 4f, 0x55000000, false);
        c.fill(Shape.circle(tx + fill, ty, knob), p.enabled ? INK : 0x80DCE1EA);
        if (a[0] > 0.01f) {
            c.fill(Shape.circle(tx + fill, ty, knob + 3f), Colors.withAlpha(Theme.accent, (int) (40 * a[0])));
        }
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
        float x = p.x + 2f;
        c.rect(x, p.y + 2f, 2.5f, p.h - 4f, 1.25f, 0x10FFFFFF);
        c.rect(x - 0.25f, p.v2 + 1f, 3f, Math.max(8f, p.v3 - 2f), 1.5f, p.hovered ? 0xA0FFFFFF : 0x60FFFFFF);
    }

    private static void selected(Canvas c, Piece p) {
        Shape s = Shape.rect(p.x + 1f, p.y, p.w - 2f, p.h, 6f);
        c.fill(s, 0x1CFFFFFF);
        c.stroke(s, 1f, p.focused ? Colors.withAlpha(Theme.accent, 170) : 0x30FFFFFF);
        c.rect(p.x + 3f, p.y + p.h * 0.5f - 4f, 2f, 8f, 1f, Colors.withAlpha(Theme.accent, p.focused ? 255 : 150));
    }

    private static void tooltip(Canvas c, Piece p) {
        Shape s = Shape.rect(p.x, p.y, p.w, p.h, 7f);
        c.shadow(s, 10f, 0x60000000, false);
        c.fill(s, 0xF0141518);
        c.stroke(s, 1f, 0x1CFFFFFF);
    }

    private static void text(Canvas c, Piece p) {
        float size = EM * p.scale;
        SdfFont display = Fonts.DISPLAY;
        if (p.title) {
            size = 10.5f * p.scale;
            float w = 0f;
            for (Run r : p.runs) {
                w += display.width(r.text, size);
            }
            float x = p.x + (p.vanillaWidth - w) * 0.5f;
            float cy = p.y + 4.5f * p.scale;
            for (Run r : p.runs) {
                x += c.text(display, r.text, x, cy, size, ink(r.color));
            }
            return;
        }
        float w = 0f;
        for (Run r : p.runs) {
            w += (r.bold ? Fonts.TEXT_BOLD : Fonts.TEXT).width(r.text, size);
        }
        float x = p.x + (p.vanillaWidth - w) * 0.5f;
        float cy = p.y + 4.5f * p.scale;
        for (Run r : p.runs) {
            x += c.text(r.bold ? Fonts.TEXT_BOLD : Fonts.TEXT, r.text, x, cy, size, ink(r.color));
        }
    }

    /** Pure white of vanilla becomes the ink of the interface. */
    private static int ink(int color) {
        return (color & 0xFFFFFF) == 0xFFFFFF ? (color & 0xFF000000) | (INK & 0xFFFFFF) : color;
    }

    /**
     * The shell of every menu we paint: a small tile with the page's icon, the screen title in our display face and a
     * quiet rule under it, so each menu reads as its own page. Drawn for menus outside a world (in a world the
     * content fills the screen and the vanilla title is dropped as well).
     */
    private static void header(Canvas c, float e) {
        int icon = pageIcon(screen);
        float h = 46f;
        float x = 34f;
        float y = 30f;
        float bw = Math.min(420f, c.width() - x * 2f);
        Shape bar = Shape.rect(x, y, bw, h, 14f);
        c.shadow(bar, 18f, Colors.withAlpha(0x000000, (int) (46 * e)), true);
        // a solid, slightly lifted surface (not glass: the icon tile and the rule sit on top and stay crisp)
        c.fill(bar, Colors.withAlpha(Theme.SURFACE, (int) (220 * e)));
        c.gradientV(Shape.rect(x + 1f, y + 1f, bw - 2f, h * 0.45f).radii(13f, 13f, 0f, 0f),
                Colors.withAlpha(0xFFFFFF, (int) (24 * e)), 0x00FFFFFF);
        c.stroke(bar, 1f, Colors.withAlpha(0x2EFFFFFF, (int) (180 * e)));
        // the icon tile
        float t = 30f;
        float tcx = x + 15f;
        float tcy = y + (h - t) * 0.5f;
        Shape tile = Shape.rect(tcx, tcy, t, t, 9f);
        c.shadow(tile, 8f, Colors.withAlpha(Theme.accent, (int) (60 * e)), true);
        c.fill(tile, Colors.withAlpha(Theme.accent, (int) (150 * e)));
        c.stroke(tile, 1.4f, Colors.withAlpha(Theme.accent, (int) (235 * e)));
        c.icon(icon, tcx + t * 0.5f, tcy + t * 0.5f, t * 0.58f,
                Colors.lerp(0xFFFFFFFF, Theme.accent, 0.1f));
        // the title: the screen's own title, or a name derived from the page
        c.text(Fonts.DISPLAY, headerTitle(screen), tcx + t + 13f, y + h * 0.5f + 3.5f, 10.5f, Theme.TEXT);
        // a soft accent rule under the bar
        float rw = Math.min(420f, c.width() - x * 2f);
        c.gradientH(Shape.rect(x + 6f, y + h - 0.5f, rw * (0.35f + 0.15f * e), 1.4f, 0.7f),
                Colors.withAlpha(Theme.accent, (int) (120 * e)), Colors.withAlpha(Theme.accent, 0));
    }

    /** The page title: the screen's own title when it has one, otherwise a name derived from the class. */
    private static String headerTitle(Screen s) {
        if (s != null && !titleText.isEmpty()) {
            return titleText;
        }
        String n = s == null ? "" : s.getClass().getSimpleName();
        if (n.contains("Options") || n.contains("VideoSettings") || n.contains("Controls") || n.contains("Mouse")
                || n.contains("Keybindings") || n.contains("Language") || n.contains("Sound") || n.contains("ChatSettings")
                || n.contains("Accessibility")) {
            return "Options";
        }
        if (n.contains("ResourcePack") || n.contains("PackScreen") || n.contains("Mods")) {
            return "Resource Packs";
        }
        if (n.contains("WorldList") || n.contains("SelectWorld") || n.contains("LevelSelect") || n.contains("CreateWorld")
                || n.contains("EditWorld") || n.contains("WorldOptions") || n.contains("DeleteWorld")) {
            return n.contains("Create") ? "Create World" : n.contains("Edit") ? "Edit World" : "Worlds";
        }
        if (n.contains("ServerList") || n.contains("Connect") || n.contains("AddServer")) {
            return "Servers";
        }
        if (n.contains("Pause") || n.contains("GameMenu")) {
            return "Pause";
        }
        if (n.contains("IntegratedServer") || n.contains("ShareToLan")) {
            return "Server";
        }
        if (n.contains("Text") || n.contains("Credits") || n.contains("License") || n.contains("Warning")
                || n.contains("Confirm")) {
            return "Notice";
        }
        return "";
    }

    /** The page icon of a screen: a stable, recognisable glyph for what the menu is. */
    private static int pageIcon(Screen s) {
        if (s == null) {
            return Icons.SETTINGS;
        }
        String n = s.getClass().getSimpleName();
        if (n.contains("Title") || n.contains("MainMenu")) {
            return Icons.LOGO;
        }
        if (n.contains("WorldList") || n.contains("SelectWorld") || n.contains("LevelSelect") || n.contains("CreateWorld")
                || n.contains("EditWorld") || n.contains("WorldOptions") || n.contains("DeleteWorld")) {
            return n.contains("Create") || n.contains("Edit") ? Icons.CUBE : Icons.GLOBE;
        }
        if (n.contains("ServerList") || n.contains("Connect") || n.contains("AddServer")) {
            return Icons.SIGNAL;
        }
        if (n.contains("Pause") || n.contains("GameMenu")) {
            return Icons.POWER;
        }
        if (n.contains("Options") || n.contains("VideoSettings") || n.contains("Controls") || n.contains("Mouse")
                || n.contains("Keybindings") || n.contains("Language") || n.contains("Sound") || n.contains("ChatSettings")
                || n.contains("Accessibility") || n.contains("Accessibility")) {
            return Icons.SETTINGS;
        }
        if (n.contains("ResourcePack") || n.contains("Pack") || n.contains("Mods")) {
            return Icons.LAYERS;
        }
        if (n.contains("IntegratedServer") || n.contains("ShareToLan")) {
            return Icons.COMPASS;
        }
        if (n.contains("Text") || n.contains("Credits") || n.contains("License") || n.contains("Warning")
                || n.contains("Confirm")) {
            return Icons.SEARCH;
        }
        if (n.contains("Chat") || n.contains("Command")) {
            return Icons.KEYBOARD;
        }
        return Icons.SETTINGS;
    }
}
