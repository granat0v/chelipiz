package aquamarine.aquamarine2.client.ui.clickgui;

import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ColorSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import aquamarine.aquamarine2.client.module.setting.Setting;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.render.font.Icons;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Anim;
import aquamarine.aquamarine2.client.ui.theme.Presets;
import aquamarine.aquamarine2.client.ui.theme.ThemeColor;
import aquamarine.aquamarine2.client.ui.theme.ThemeData;
import aquamarine.aquamarine2.client.ui.theme.ThemeManager;
import aquamarine.aquamarine2.client.ui.theme.ThemeParam;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Theme gallery and editor. The gallery shows every theme as a small mockup of the interface in its own
 * colors; a click applies it. The editor works on the current user theme: every color role and parameter,
 * applied live, saved automatically; copy, export to JSON (clipboard and file), import from the clipboard,
 * rename and delete.
 */
final class ThemesPage extends Page {
    private static final float MIN_TILE = 112f;
    private static final float GAP = 8f;
    private static final float PREVIEW_H = 70f;
    private static final float TILE_H = PREVIEW_H + 24f;
    private static final float BAR_H = 26f;
    private static final float STATUS_TIME = 3.2f;
    private static final float SAVE_DELAY = 0.6f;

    private final Map<ThemeData, Anim> hover = new HashMap<>();
    private final Map<ThemeData, Anim> selected = new HashMap<>();
    private final List<Object[]> tiles = new ArrayList<>();
    private final List<Button> buttons = new ArrayList<>();
    private final Map<String, Anim> buttonHover = new HashMap<>();

    private Editor editor;
    private boolean scrollReset;
    private String status = "";
    private float statusTime = STATUS_TIME;

    /** Clickable text button laid out during the last frame. */
    private record Button(String label, float x, float y, float w, Runnable action) {
    }

    @Override
    String title() {
        return editor != null ? editor.theme.name : "Темы";
    }

    @Override
    int icon() {
        return Icons.PALETTE;
    }

    @Override
    String counter() {
        return editor != null ? null : String.valueOf(Presets.all().size() + ThemeManager.custom().size());
    }

    @Override
    boolean takeScrollReset() {
        boolean r = scrollReset;
        scrollReset = false;
        return r;
    }

    private void open(ThemeData theme) {
        editor = new Editor(theme);
        scrollReset = true;
    }

    private void close() {
        if (editor != null) {
            editor.commitName();
            ThemeManager.save();
        }
        editor = null;
        scrollReset = true;
    }

    private void say(String text) {
        status = text;
        statusTime = 0f;
    }

    // ------------------------------------------------------------------ render

    @Override
    float render(Canvas c, float x, float y, float w, float viewH, float mx, float my, float dt, boolean live) {
        tiles.clear();
        buttons.clear();
        statusTime += dt;
        if (editor != null && (ThemeManager.current() != editor.theme || !ThemeManager.custom().contains(editor.theme))) {
            editor = null;
            scrollReset = true;
        }
        return editor != null ? editor.render(c, x, y, w, mx, my, dt) : gallery(c, x, y, w, mx, my, dt);
    }

    private float gallery(Canvas c, float x, float y, float w, float mx, float my, float dt) {
        ThemeData current = ThemeManager.current();
        float cy = y + BAR_H * 0.5f;
        c.text(Fonts.TEXT_BOLD, current.name, x + 2f, cy, Widgets.NAME, Theme.TEXT);
        float right = x + w;
        right = button(c, current.builtin ? "Изменить копию" : "Изменить", right, y, true, mx, my, dt, () -> {
            ThemeData target = current.builtin ? ThemeManager.duplicate(current) : current;
            open(target);
        });
        right = button(c, "Импорт", right - 6f, y, false, mx, my, dt, () -> {
            String clip = MinecraftClient.getInstance().keyboard.getClipboard();
            ThemeData imported = clip == null ? null : ThemeManager.importJson(clip);
            say(imported == null ? "В буфере обмена нет темы" : "Добавлена тема " + imported.name);
        });
        drawStatus(c, x + 2f + Fonts.TEXT_BOLD.width(current.name, Widgets.NAME) + 12f, cy, right - 12f);

        int columns = Math.max(2, (int) ((w + GAP) / (MIN_TILE + GAP)));
        float tileW = (w - GAP * (columns - 1)) / columns;
        float top = y + BAR_H + 14f;
        List<ThemeData> dark = new ArrayList<>();
        List<ThemeData> light = new ArrayList<>();
        for (ThemeData theme : Presets.all()) {
            (theme.dark ? dark : light).add(theme);
        }
        if (!ThemeManager.custom().isEmpty()) {
            top = section(c, "Свои", ThemeManager.custom(), x, top, tileW, columns, mx, my, dt);
        }
        top = section(c, "Тёмные", dark, x, top, tileW, columns, mx, my, dt);
        top = section(c, "Светлые", light, x, top, tileW, columns, mx, my, dt);
        return top - y - 14f;
    }

    private void drawStatus(Canvas c, float x, float cy, float maxRight) {
        if (status.isEmpty() || statusTime >= STATUS_TIME) {
            return;
        }
        float a = Math.min(1f, Math.min(statusTime * 6f, (STATUS_TIME - statusTime) * 3f));
        String text = Fonts.TEXT.trim(status, Widgets.SMALL, Math.max(0f, maxRight - x));
        c.text(Fonts.TEXT, text, x, cy, Widgets.SMALL, Colors.alpha(Theme.TEXT_DIM, a));
    }

    /** Draws a button with its right edge at {@code right}; returns its left edge. */
    private float button(Canvas c, String label, float right, float y, boolean primary, float mx, float my, float dt, Runnable action) {
        float bw = Widgets.buttonWidth(label);
        float bx = right - bw;
        boolean over = Widgets.inside(mx, my, bx, y, bw, BAR_H);
        float hv = buttonHover.computeIfAbsent(label, k -> new Anim(0f, 16f)).update(dt, over ? 1f : 0f);
        Widgets.button(c, label, bx, y, bw, BAR_H, primary, hv);
        buttons.add(new Button(label, bx, y, bw, action));
        return bx;
    }

    private float section(Canvas c, String label, List<ThemeData> themes, float x, float y, float tileW, int columns,
                          float mx, float my, float dt) {
        c.text(Fonts.TEXT_BOLD, label, x + 2f, y + 7f, Widgets.LABEL, Theme.TEXT_DIM);
        float top = y + 20f;
        for (int i = 0; i < themes.size(); i++) {
            ThemeData theme = themes.get(i);
            float tx = x + (i % columns) * (tileW + GAP);
            float ty = top + (i / columns) * (TILE_H + GAP);
            tile(c, theme, tx, ty, tileW, mx, my, dt);
        }
        int rows = (themes.size() + columns - 1) / columns;
        return top + rows * (TILE_H + GAP) + 14f;
    }

    private void tile(Canvas c, ThemeData theme, float x, float y, float w, float mx, float my, float dt) {
        boolean over = Widgets.inside(mx, my, x, y, w, TILE_H);
        float hv = hover.computeIfAbsent(theme, t -> new Anim(0f, 16f)).update(dt, over ? 1f : 0f);
        boolean current = ThemeManager.current() == theme;
        float sel = selected.computeIfAbsent(theme, t -> new Anim(current ? 1f : 0f, 12f)).update(dt, current ? 1f : 0f);
        tiles.add(new Object[]{theme, x, y, w});

        c.rect(x, y, w, TILE_H, Theme.CARD_RADIUS, Colors.lerp(Theme.SURFACE, Theme.SURFACE_HOVER, hv));
        mockup(c, theme, x + 5f, y + 5f, w - 10f, PREVIEW_H - 5f);
        if (sel > 0.01f) {
            c.stroke(Shape.rect(x, y, w, TILE_H, Theme.CARD_RADIUS), 1.5f, Colors.alpha(Theme.accent, sel));
        }
        float ny = y + PREVIEW_H + 12f;
        String name = Fonts.TEXT.trim(theme.name, Widgets.LABEL, w - 30f);
        c.text(Fonts.TEXT, name, x + 9f, ny, Widgets.LABEL, Colors.lerp(Theme.TEXT_DIM, Theme.TEXT, Math.max(hv, sel)));
        if (sel > 0.01f) {
            c.icon(Icons.CHECK, x + w - 13f, ny, 10f, Colors.alpha(Theme.accent, sel));
        }
    }

    /** Miniature of the menu: panel, two cards with switches, a dock with the active page. */
    static void mockup(Canvas c, ThemeData t, float x, float y, float w, float h) {
        int bg = Colors.withAlpha(t.color(ThemeColor.BACKGROUND), 0xFF);
        int text = t.color(ThemeColor.TEXT);
        int dim = t.color(ThemeColor.TEXT_DIM);
        int accent = t.color(ThemeColor.ACCENT);
        int surface = t.color(ThemeColor.SURFACE);
        int control = t.color(ThemeColor.CONTROL);
        int knob = t.color(ThemeColor.KNOB);
        float r = Math.max(3f, t.param(ThemeParam.RADIUS) * 0.4f);
        float k = Math.max(1f, Math.min(1.6f, h / 65f));
        c.rect(x, y, w, h, r, bg);
        c.stroke(Shape.rect(x, y, w, h, r), 1f, t.color(ThemeColor.HAIRLINE));

        float pad = 5f * k;
        float cardW = (w - pad * 2f - 4f * k) * 0.5f;
        float cardH = h - 26f * k;
        for (int i = 0; i < 2; i++) {
            float cx = x + pad + i * (cardW + 4f * k);
            float cy = y + 6f * k;
            c.rect(cx, cy, cardW, cardH, Math.max(2f, t.param(ThemeParam.CARD_RADIUS) * 0.4f * k), surface);
            c.rect(cx + 5f * k, cy + 6f * k, cardW * 0.46f, 3f * k, 1.5f * k, text);
            c.rect(cx + 5f * k, cy + 12f * k, cardW * 0.62f, 2f * k, 1f * k, dim);
            float sw = 11f * k;
            float sx = cx + cardW - sw - 4f * k;
            boolean on = i == 0;
            c.rect(sx, cy + 5f * k, sw, 6f * k, 3f * k, on ? accent : control);
            c.circle(on ? sx + sw - 3f * k : sx + 3f * k, cy + 8f * k, 2f * k, on ? knob : dim);
            c.rect(cx + 5f * k, cy + cardH - 7f * k, cardW * 0.35f, 2f * k, 1f * k, dim);
        }
        float dw = Math.min(w * 0.6f, 64f * k);
        float dx = x + (w - dw) * 0.5f;
        float dy = y + h - 14f * k;
        c.rect(dx, dy, dw, 9f * k, 4.5f * k, t.color(ThemeColor.SURFACE_ACTIVE));
        for (int i = 0; i < 5; i++) {
            float ix = dx + 8f * k + i * (dw - 16f * k) / 4f;
            if (i == 1) {
                c.circle(ix, dy + 4.5f * k, 3.5f * k, Colors.withAlpha(accent, 0x55));
                c.circle(ix, dy + 4.5f * k, 1.6f * k, accent);
            } else {
                c.circle(ix, dy + 4.5f * k, 1.4f * k, dim);
            }
        }
    }

    // ------------------------------------------------------------------ input

    @Override
    boolean mouseClicked(float mx, float my, int button) {
        if (editor != null) {
            return editor.mouseClicked(mx, my, button);
        }
        if (button != 0) {
            return false;
        }
        if (clickButtons(mx, my)) {
            return true;
        }
        for (Object[] hit : tiles) {
            if (Widgets.inside(mx, my, (float) hit[1], (float) hit[2], (float) hit[3], TILE_H)) {
                ThemeManager.select((ThemeData) hit[0]);
                return true;
            }
        }
        return false;
    }

    private boolean clickButtons(float mx, float my) {
        for (Button b : List.copyOf(buttons)) {
            if (Widgets.inside(mx, my, b.x, b.y, b.w, BAR_H)) {
                b.action.run();
                return true;
            }
        }
        return false;
    }

    @Override
    void mouseDragged(float mx, float my) {
        if (editor != null) {
            editor.params.mouseDragged(mx, my);
            editor.colors.mouseDragged(mx, my);
        }
    }

    @Override
    void mouseReleased() {
        if (editor != null) {
            editor.params.mouseReleased();
            editor.colors.mouseReleased();
        }
    }

    @Override
    boolean keyPressed(int key, boolean ctrl) {
        if (editor == null) {
            return false;
        }
        if (editor.naming) {
            editor.nameKey(key, ctrl);
            return true;
        }
        if (key == GLFW.GLFW_KEY_ESCAPE) {
            close();
            return true;
        }
        return false;
    }

    @Override
    boolean charTyped(String text) {
        if (editor != null && editor.naming) {
            if (editor.name.length() < 28) {
                editor.name.append(text);
            }
            editor.caret = 0f;
            return true;
        }
        return false;
    }

    @Override
    boolean capturesKeys() {
        return editor != null && editor.naming;
    }

    @Override
    boolean wantsPointer(float mx, float my) {
        for (Button b : buttons) {
            if (Widgets.inside(mx, my, b.x, b.y, b.w, BAR_H)) {
                return true;
            }
        }
        if (editor != null) {
            return editor.overName(mx, my);
        }
        for (Object[] hit : tiles) {
            if (Widgets.inside(mx, my, (float) hit[1], (float) hit[2], (float) hit[3], TILE_H)) {
                return true;
            }
        }
        return false;
    }

    @Override
    void hidden() {
        if (editor != null) {
            editor.commitName();
            ThemeManager.save();
        }
    }

    // ------------------------------------------------------------------ editor

    /** Editing state for one user theme. Settings mirror the theme and are copied back every frame. */
    private final class Editor {
        final ThemeData theme;
        final BoolSetting dark;
        final ColorSetting[] colorSettings = new ColorSetting[ThemeColor.values().length];
        final NumberSetting[] paramSettings = new NumberSetting[ThemeParam.values().length];
        final SettingsCard params;
        final SettingsCard colors;
        final StringBuilder name = new StringBuilder();
        final Anim nameHover = new Anim(0f, 16f);
        final Anim backHover = new Anim(0f, 16f);
        boolean naming;
        float caret;
        float saveIn = -1f;
        float nameX, nameY, nameW;
        float backX, backY;

        Editor(ThemeData theme) {
            this.theme = theme;
            this.dark = new BoolSetting("Тёмная тема", theme.dark);
            List<Setting<?>> p = new ArrayList<>();
            for (ThemeParam param : ThemeParam.values()) {
                NumberSetting s = param.percent
                        ? new NumberSetting(param.label, Math.round(theme.param(param) * 100f), param.min * 100f, param.max * 100f, 1, " %")
                        : new NumberSetting(param.label, theme.param(param), param.min, param.max, param.step, " px");
                paramSettings[param.ordinal()] = s;
                p.add(s);
            }
            p.add(dark);
            List<Setting<?>> col = new ArrayList<>();
            for (ThemeColor role : ThemeColor.values()) {
                ColorSetting s = new ColorSetting(role.label, theme.color(role), true);
                colorSettings[role.ordinal()] = s;
                col.add(s);
            }
            params = new SettingsCard("Параметры", p);
            colors = new SettingsCard("Цвета", col);
            name.append(theme.name);
        }

        /** Copies edited values into the theme. The theme is current, so changes show at once. */
        private void sync(float dt) {
            boolean changed = false;
            for (ThemeColor role : ThemeColor.values()) {
                int v = colorSettings[role.ordinal()].argb();
                if (v != theme.color(role)) {
                    theme.color(role, v);
                    changed = true;
                }
            }
            for (ThemeParam param : ThemeParam.values()) {
                float v = paramSettings[param.ordinal()].get().floatValue();
                if (param.percent) {
                    v /= 100f;
                }
                if (Math.abs(v - theme.param(param)) > 1.0e-4f) {
                    theme.param(param, param.clamp(v));
                    changed = true;
                }
            }
            if (dark.enabled() != theme.dark) {
                theme.dark = dark.enabled();
                changed = true;
            }
            if (changed) {
                saveIn = SAVE_DELAY;
            } else if (saveIn > 0f) {
                saveIn -= dt;
                if (saveIn <= 0f) {
                    ThemeManager.save();
                }
            }
        }

        float render(Canvas c, float x, float y, float w, float mx, float my, float dt) {
            sync(dt);
            caret += dt;
            float cy = y + BAR_H * 0.5f;

            // back
            backX = x;
            backY = y;
            float bh = backHover.update(dt, Widgets.inside(mx, my, x, y, BAR_H, BAR_H) ? 1f : 0f);
            c.circle(x + BAR_H * 0.5f, cy, BAR_H * 0.5f, Colors.lerp(Theme.SURFACE, Theme.SURFACE_HOVER, bh));
            c.icon(Icons.CHEVRON_DOWN, x + BAR_H * 0.5f, cy, 11f, (float) (Math.PI * 0.5), Theme.TEXT);

            // buttons on the right
            float right = x + w;
            right = button(c, "Удалить", right, y, false, mx, my, dt, () -> {
                ThemeData t = theme;
                close();
                ThemeManager.delete(t);
                say("Тема " + t.name + " удалена");
            });
            right = button(c, "Экспорт", right - 6f, y, false, mx, my, dt, () -> {
                commitName();
                MinecraftClient.getInstance().keyboard.setClipboard(ThemeManager.export(theme));
                try {
                    ThemeManager.exportFile(theme);
                    say("JSON скопирован и сохранён в config/aquamarine2/themes");
                } catch (IOException e) {
                    say("JSON скопирован, файл записать не удалось");
                }
            });
            right = button(c, "Копия", right - 6f, y, false, mx, my, dt, () -> {
                commitName();
                ThemeData copy = ThemeManager.duplicate(theme);
                open(copy);
                say("Создана " + copy.name);
            });

            // name field
            nameX = x + BAR_H + 10f;
            nameY = y;
            nameW = Math.max(60f, right - 12f - nameX);
            boolean over = overName(mx, my);
            float nh = nameHover.update(dt, over || naming ? 1f : 0f);
            String shown = naming ? name.toString() : theme.name;
            float tw = Fonts.TEXT_BOLD.width(shown, Widgets.NAME);
            float fieldW = Math.min(nameW, tw + 20f);
            if (nh > 0.01f) {
                c.rect(nameX - 6f, y + 2f, fieldW, BAR_H - 4f, 7f, Colors.alpha(Theme.SURFACE_HOVER, nh));
            }
            float adv = c.text(Fonts.TEXT_BOLD, Fonts.TEXT_BOLD.trim(shown, Widgets.NAME, nameW - 16f), nameX, cy, Widgets.NAME, Theme.TEXT);
            if (naming && (caret % 1.0f) < 0.55f) {
                c.rect(nameX + adv + 1.5f, cy - 6f, 1f, 12f, 0.5f, Theme.accent);
            } else if (!naming && nh > 0.01f) {
                c.icon(Icons.EDIT, nameX + adv + 9f, cy, 9f, Colors.alpha(Theme.TEXT_FAINT, nh));
            }
            drawStatus(c, x, y + BAR_H + 10f, x + w);

            // content: preview and parameters on the left, colors on the right (stacked when narrow)
            float top = y + BAR_H + 22f;
            boolean twoColumns = w >= 470f;
            float colW = twoColumns ? (w - GAP) * 0.5f : w;
            float previewH = Math.min(104f, colW * 0.4f);
            mockup(c, theme, x, top, colW, previewH);
            float py = top + previewH + GAP;
            float ph = params.layout(colW, dt);
            params.render(c, x, py, colW, mx, my, dt);
            float leftBottom = py + ph;
            float cx = twoColumns ? x + colW + GAP : x;
            float cTop = twoColumns ? top : leftBottom + GAP;
            float ch = colors.layout(colW, dt);
            colors.render(c, cx, cTop, colW, mx, my, dt);
            return Math.max(leftBottom, cTop + ch) - y;
        }

        boolean overName(float mx, float my) {
            return Widgets.inside(mx, my, nameX - 6f, nameY, nameW, BAR_H);
        }

        boolean mouseClicked(float mx, float my, int button) {
            if (button == 0 && Widgets.inside(mx, my, backX, backY, BAR_H, BAR_H)) {
                close();
                return true;
            }
            if (button == 0 && clickButtons(mx, my)) {
                return true;
            }
            if (button == 0 && overName(mx, my)) {
                if (!naming) {
                    naming = true;
                    name.setLength(0);
                    name.append(theme.name);
                    caret = 0f;
                }
                return true;
            }
            commitName();
            boolean handled = params.mouseClicked(mx, my, button);
            if (!handled) {
                handled = colors.mouseClicked(mx, my, button);
            } else {
                colors.mouseClicked(-1.0e4f, -1.0e4f, button);
            }
            return handled;
        }

        void nameKey(int key, boolean ctrl) {
            caret = 0f;
            switch (key) {
                case GLFW.GLFW_KEY_ENTER, GLFW.GLFW_KEY_KP_ENTER -> commitName();
                case GLFW.GLFW_KEY_ESCAPE -> naming = false;
                case GLFW.GLFW_KEY_BACKSPACE -> {
                    if (ctrl) {
                        name.setLength(0);
                    } else if (name.length() > 0) {
                        name.setLength(name.offsetByCodePoints(name.length(), -1));
                    }
                }
                default -> {
                }
            }
        }

        void commitName() {
            if (!naming) {
                return;
            }
            naming = false;
            String n = name.toString().trim();
            if (!n.equals(theme.name) && !ThemeManager.rename(theme, n)) {
                say(n.isEmpty() ? "Имя не может быть пустым" : "Имя " + n + " уже занято");
            }
        }
    }
}
