package zombie.client.ui.clickgui;

import zombie.client.config.ConfigManager;
import zombie.client.module.ModuleManager;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.Icons;
import zombie.client.ui.Colors;
import zombie.client.ui.Theme;
import zombie.client.ui.anim.Anim;
import zombie.client.ui.anim.Easing;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Saved configs ({@code .ac} files in {@code Zombie/configs}). The bar on top saves the current
 * state under a name and opens the folder; every row loads, overwrites with the current state,
 * renames in place or deletes (after a second click).
 */
final class ConfigsPage extends Page {
    private static final float BAR_H = 40f;
    private static final float ROW_H = 46f;
    private static final float GAP = 8f;
    private static final float BTN = 24f;
    private static final float CONFIRM_TIME = 2.5f;

    private final StringBuilder newName = new StringBuilder();
    private boolean typingNew;
    private String renaming;
    private final StringBuilder renameText = new StringBuilder();
    private String confirmDelete;
    private float confirmTime;
    private boolean confirmReset;
    private float confirmResetTime;
    private float caret;
    private final TextSel sel = new TextSel();
    private boolean selecting;
    private float barTextX;
    private float barFieldX;
    private float barFieldY;
    private float barFieldW;
    private String status = "";
    private float statusTime = 10f;

    private final Anim fieldHover = new Anim(0f, 16f);
    private final Anim saveHover = new Anim(0f, 16f);
    private final Anim folderHover = new Anim(0f, 16f);
    private final Anim resetHover = new Anim(0f, 16f);
    private final Map<String, Row> rows = new HashMap<>();
    private final List<Hit> hits = new ArrayList<>();

    private record Hit(float x, float y, float w, float h, Runnable action) {
    }

    private static final class Row {
        final Anim appear = new Anim(0f, 12f);
        final Anim hover = new Anim(0f, 16f);
        final Anim[] buttons = {new Anim(0f, 16f), new Anim(0f, 16f), new Anim(0f, 16f), new Anim(0f, 16f)};
    }

    @Override
    String title() {
        return "Конфиги";
    }

    @Override
    int icon() {
        return Icons.FILE;
    }

    @Override
    String counter() {
        return String.valueOf(ConfigManager.list().size());
    }

    private static String prefix(StringBuilder buf, int cpIndex) {
        return buf.substring(0, TextSel.offset(buf, cpIndex));
    }

    private int indexAtBar(float mx) {
        int n = TextSel.count(newName);
        int bestIdx = n;
        float best = Float.MAX_VALUE;
        for (int i = 0; i <= n; i++) {
            float px = barTextX + Fonts.TEXT.width(prefix(newName, i), Widgets.LABEL);
            float d = Math.abs(mx - px);
            if (d < best) {
                best = d;
                bestIdx = i;
            }
        }
        return bestIdx;
    }

    private void say(String text) {
        status = text;
        statusTime = 0f;
    }

    @Override
    float render(Canvas c, float x, float y, float w, float viewH, float mx, float my, float dt, boolean live) {
        hits.clear();
        caret += dt;
        statusTime += dt;
        if (confirmDelete != null) {
            confirmTime += dt;
            if (confirmTime > CONFIRM_TIME) {
                confirmDelete = null;
            }
        }
        if (confirmReset) {
            confirmResetTime += dt;
            if (confirmResetTime > 3.5f) {
                confirmReset = false;
            }
        }

        // ---- bar: name field, save, folder
        c.rect(x, y, w, BAR_H, Theme.CARD_RADIUS, Theme.SURFACE);
        float cy = y + BAR_H * 0.5f;
        String save = "Сохранить";
        float sw = Widgets.buttonWidth(save);
        float folderX = x + w - 8f - 28f;
        float saveX = folderX - 6f - sw;
        float fx = x + 8f;
        float fw = saveX - 8f - fx;
        boolean overField = Widgets.inside(mx, my, fx, y + 6f, fw, BAR_H - 12f);
        float fh = fieldHover.update(dt, overField || typingNew ? 1f : 0f);
        Shape field = Shape.rect(fx, y + 6f, fw, BAR_H - 12f, 8f);
        c.fill(field, Colors.lerp(Theme.WELL, Theme.SURFACE_HOVER, fh * 0.5f));
        if (typingNew) {
            c.stroke(field, 1f, Colors.alpha(Theme.accent, 0.6f));
        }
        c.icon(Icons.EDIT, fx + 14f, cy, 10f, Theme.TEXT_FAINT);
        float tx = fx + 26f;
        barTextX = tx;
        barFieldX = fx;
        barFieldY = y + 6f;
        barFieldW = fw;
        c.pushClip(tx, y, fw - 32f, BAR_H);
        if (typingNew && sel.has()) {
            float x1 = tx + Fonts.TEXT.width(prefix(newName, sel.start()), Widgets.LABEL);
            float x2 = tx + Fonts.TEXT.width(prefix(newName, sel.end()), Widgets.LABEL);
            c.rect(x1, y + 10f, Math.max(1f, x2 - x1), BAR_H - 20f, 0f, Colors.alpha(Theme.accent, 0.35f));
        }
        if (newName.length() == 0) {
            c.text(Fonts.TEXT, ConfigManager.suggestName(), tx, cy, Widgets.LABEL, Theme.TEXT_FAINT);
        }
        c.text(Fonts.TEXT, newName.toString(), tx, cy, Widgets.LABEL, Theme.TEXT);
        if (typingNew && (caret % 1f) < 0.55f) {
            float caretX = tx + Fonts.TEXT.width(prefix(newName, sel.caret), Widgets.LABEL);
            c.rect(caretX + 1f, cy - 5.5f, 1f, 11f, 0.5f, Theme.accent);
        }
        c.popClip();
        hits.add(new Hit(fx, y + 6f, fw, BAR_H - 12f, () -> {
            typingNew = true;
            caret = 0f;
            sel.reset(TextSel.count(newName));
        }));

        float svh = saveHover.update(dt, Widgets.inside(mx, my, saveX, y + 7f, sw, BAR_H - 14f) ? 1f : 0f);
        Widgets.button(c, save, saveX, y + 7f, sw, BAR_H - 14f, true, svh);
        hits.add(new Hit(saveX, y + 7f, sw, BAR_H - 14f, this::saveNew));

        boolean overFolder = Widgets.inside(mx, my, folderX, y + 6f, 28f, 28f);
        float foh = folderHover.update(dt, overFolder ? 1f : 0f);
        c.rect(folderX, y + 6f, 28f, 28f, 8f, Colors.lerp(Theme.SURFACE_HOVER, Theme.SURFACE_ACTIVE, foh));
        c.icon(Icons.FOLDER, folderX + 14f, cy, 12f, Colors.lerp(Theme.TEXT_DIM, Theme.TEXT, foh));
        hits.add(new Hit(folderX, y + 6f, 28f, 28f, () -> {
            ConfigManager.openFolder();
            say("Папка Zombie/configs открыта");
        }));

        float top = y + BAR_H + GAP;
        // status line under the bar, only while there is something to say
        float sa = statusTime < 2.6f ? Easing.clamp01((2.6f - statusTime) * 3f) * Easing.clamp01(statusTime * 8f) : 0f;
        if (sa > 0.01f) {
            c.pushAlpha(sa);
            c.text(Fonts.TEXT, status, x + 4f, top + 6f, Widgets.SMALL, Theme.TEXT_DIM);
            c.popAlpha();
            top += 18f * Easing.clamp01(statusTime < 2.2f ? 1f : (2.6f - statusTime) * 2.5f);
        }

        // ---- list
        List<ConfigManager.Entry> entries = ConfigManager.list();
        if (entries.isEmpty()) {
            float ey = top + 26f;
            c.icon(Icons.FILE, x + w * 0.5f, ey, 22f, Theme.TEXT_FAINT);
            c.textCentered(Fonts.TEXT_BOLD, "Конфигов пока нет", x + w * 0.5f, ey + 26f, Widgets.NAME, Theme.TEXT_DIM);
            c.textCentered(Fonts.TEXT, "Файлы .ac из папки Zombie/configs появятся здесь", x + w * 0.5f, ey + 42f,
                    Widgets.DESC, Theme.TEXT_FAINT);
            float resetY = ey + 60f;
            drawResetRow(c, x, resetY, w, mx, my, dt);
            return resetY + 6f + ROW_H - y;
        }
        float ry = top;
        for (ConfigManager.Entry entry : entries) {
            Row row = rows.computeIfAbsent(entry.name(), k -> new Row());
            float ap = Easing.outCubic(row.appear.update(dt, 1f));
            c.pushAlpha(ap);
            drawRow(c, entry, row, x, ry + 6f * (1f - ap), w, mx, my, dt);
            c.popAlpha();
            ry += ROW_H + 6f;
        }
        ry += GAP;
        drawResetRow(c, x, ry + 6f, w, mx, my, dt);
        return ry + 6f + ROW_H - y;
    }

    /**
     * Factory-reset row under the list. The first click arms the {@code Вы уверены?} state
     * (danger fill, a few seconds to decide); only the second click actually resets.
     */
    private void drawResetRow(Canvas c, float x, float y, float w, float mx, float my, float dt) {
        boolean over = Widgets.inside(mx, my, x, y, w, ROW_H);
        float hv = resetHover.update(dt, over ? 1f : 0f);
        Shape card = Shape.rect(x, y, w, ROW_H, Theme.CARD_RADIUS);
        c.fill(card, Colors.lerp(Theme.SURFACE, Theme.SURFACE_HOVER, hv));
        float cy = y + ROW_H * 0.5f;

        c.circle(x + 23f, cy, 13f, confirmReset ? Colors.withAlpha(Theme.WARN, 0x2E) : Theme.WELL);
        c.icon(Icons.REFRESH, x + 23f, cy, 11f, confirmReset ? Theme.WARN : Theme.TEXT_DIM);

        String title = confirmReset ? "Вы уверены?" : "Сбросить конфиг";
        String sub = confirmReset
                ? "Нажмите ещё раз, чтобы сбросить все настройки и клавиши"
                : "Все модули вернутся к заводским настройкам";
        c.text(Fonts.TEXT_BOLD, title, x + 44f, cy - 6f, Widgets.NAME, confirmReset ? Theme.WARN : Theme.TEXT);
        c.text(Fonts.TEXT, sub, x + 44f, cy + 8f, Widgets.DESC, confirmReset ? Theme.WARN : Theme.TEXT_FAINT);

        String label = confirmReset ? "Да, сбросить" : "Сбросить конфиг";
        float bw = Widgets.buttonWidth(label);
        float bx = x + w - 10f - bw;
        float by = cy - 12f;
        float bh = hv;
        if (confirmReset) {
            int fill = Colors.lerp(Theme.WARN, Theme.TEXT, bh * 0.12f);
            c.rect(bx, by, bw, 24f, 8f, fill);
            c.textCentered(Fonts.TEXT_BOLD, label, bx + bw * 0.5f, cy, Widgets.LABEL, Theme.ON_ACCENT);
        } else {
            Widgets.button(c, label, bx, by, bw, 24f, false, bh);
        }
        hits.add(new Hit(bx, by, bw, 24f, () -> {
            if (confirmReset) {
                ModuleManager.resetAll();
                ConfigManager.forgetActive();
                confirmReset = false;
                say("Конфиг сброшен к заводским настройкам");
            } else {
                confirmReset = true;
                confirmResetTime = 0f;
            }
        }));
    }

    private void drawRow(Canvas c, ConfigManager.Entry entry, Row row, float x, float y, float w, float mx, float my, float dt) {
        String name = entry.name();
        boolean active = name.equals(ConfigManager.active());
        boolean over = Widgets.inside(mx, my, x, y, w, ROW_H);
        float hv = row.hover.update(dt, over ? 1f : 0f);
        Shape card = Shape.rect(x, y, w, ROW_H, Theme.CARD_RADIUS);
        c.fill(card, Colors.lerp(Theme.SURFACE, Theme.SURFACE_HOVER, hv));
        float cy = y + ROW_H * 0.5f;

        c.circle(x + 23f, cy, 13f, active ? Colors.withAlpha(Theme.accent, 0x2E) : Theme.WELL);
        c.icon(Icons.FILE, x + 23f, cy, 11f, active ? Theme.accent : Theme.TEXT_DIM);

        // buttons, right to left: delete, rename, overwrite, load
        float bx = x + w - 10f;
        String load = active ? "Загрузить снова" : "Загрузить";
        float lw = Widgets.buttonWidth(load) - 6f;
        String hint = null;
        int[] icons = {Icons.DELETE, Icons.EDIT, Icons.REFRESH};
        String[] hints = {"Удалить", "Переименовать", "Перезаписать текущими настройками"};
        boolean confirming = name.equals(confirmDelete);
        for (int i = 0; i < 3; i++) {
            bx -= BTN;
            float by = cy - BTN * 0.5f;
            boolean ob = Widgets.inside(mx, my, bx, by, BTN, BTN);
            float bh = row.buttons[i].update(dt, ob ? 1f : 0f);
            boolean danger = i == 0 && confirming;
            if (bh > 0.01f || danger) {
                int fill = danger ? Colors.withAlpha(Theme.WARN, 0x33) : Colors.alpha(Theme.SURFACE_ACTIVE, bh);
                c.rect(bx, by, BTN, BTN, 7f, fill);
            }
            int color = danger ? Theme.WARN : Colors.lerp(Theme.TEXT_FAINT, Theme.TEXT, bh);
            c.icon(icons[i], bx + BTN * 0.5f, cy, 11f, color);
            if (ob) {
                hint = hints[i];
            }
            final int index = i;
            hits.add(new Hit(bx, by, BTN, BTN, () -> rowAction(name, index)));
            bx -= 2f;
        }
        bx -= 6f + lw;
        float lh = row.buttons[3].update(dt, Widgets.inside(mx, my, bx, cy - 12f, lw, 24f) ? 1f : 0f);
        Widgets.button(c, load, bx, cy - 12f, lw, 24f, !active, lh);
        hits.add(new Hit(bx, cy - 12f, lw, 24f, () -> {
            if (ConfigManager.load(name)) {
                say("Загружен " + name);
            } else {
                say("Не удалось прочитать " + name);
            }
        }));

        float tx = x + 44f;
        float textW = bx - 12f - tx;
        if (name.equals(renaming)) {
            Shape field = Shape.rect(tx - 5f, cy - 15f, textW + 5f, 16f, 5f);
            c.fill(field, Theme.WELL);
            c.stroke(field, 1f, Colors.alpha(Theme.accent, 0.6f));
            c.pushClip(tx - 4f, cy - 16f, textW + 2f, 18f);
            if (sel.has()) {
                float x1 = tx + Fonts.TEXT_BOLD.width(prefix(renameText, sel.start()), Widgets.NAME);
                float x2 = tx + Fonts.TEXT_BOLD.width(prefix(renameText, sel.end()), Widgets.NAME);
                c.rect(x1, cy - 13f, Math.max(1f, x2 - x1), 13f, 0f, Colors.alpha(Theme.accent, 0.35f));
            }
            float adv = c.text(Fonts.TEXT_BOLD, renameText.toString(), tx, cy - 7f, Widgets.NAME, Theme.TEXT);
            if ((caret % 1f) < 0.55f) {
                c.rect(tx + adv + 1f, cy - 12.5f, 1f, 11f, 0.5f, Theme.accent);
            }
            c.popClip();
        } else {
            c.text(Fonts.TEXT_BOLD, Fonts.TEXT_BOLD.trim(name, Widgets.NAME, textW), tx, cy - 6f, Widgets.NAME, Theme.TEXT);
        }
        String sub;
        int subColor = Theme.TEXT_FAINT;
        if (confirming) {
            sub = "Нажмите ещё раз, чтобы удалить";
            subColor = Theme.WARN;
        } else if (name.equals(renaming)) {
            sub = "Enter сохраняет имя, Esc отменяет";
        } else if (hint != null) {
            sub = hint;
            subColor = Theme.TEXT_DIM;
        } else {
            sub = (active ? "Текущий · " : "") + ConfigManager.describeTime(entry.modified());
        }
        c.text(Fonts.TEXT, Fonts.TEXT.trim(sub, Widgets.DESC, textW), tx, cy + 8f, Widgets.DESC, subColor);
    }

    private void rowAction(String name, int index) {
        switch (index) {
            case 0 -> {
                if (name.equals(confirmDelete)) {
                    ConfigManager.delete(name);
                    rows.remove(name);
                    confirmDelete = null;
                    say("Удалён " + name);
                } else {
                    confirmDelete = name;
                    confirmTime = 0f;
                }
            }
            case 1 -> {
                commitRename();
                renaming = name;
                renameText.setLength(0);
                renameText.append(name);
                caret = 0f;
                sel.reset(TextSel.count(renameText));
            }
            default -> {
                if (ConfigManager.save(name)) {
                    say("Перезаписан " + name);
                }
            }
        }
    }

    private void saveNew() {
        String name = newName.length() == 0 ? ConfigManager.suggestName() : ConfigManager.clean(newName.toString());
        if (name.isEmpty()) {
            say("Имя не подходит для файла");
            return;
        }
        boolean existed = ConfigManager.exists(name);
        if (ConfigManager.save(name)) {
            say(existed ? "Перезаписан " + name : "Сохранён " + name);
            newName.setLength(0);
            typingNew = false;
        } else {
            say(ConfigManager.refusal(name));
        }
    }

    private void commitRename() {
        if (renaming == null) {
            return;
        }
        String from = renaming;
        String to = ConfigManager.clean(renameText.toString());
        renaming = null;
        if (to.isEmpty() || to.equals(from)) {
            return;
        }
        if (ConfigManager.rename(from, to)) {
            Row row = rows.remove(from);
            if (row != null) {
                rows.put(to, row);
            }
            say("Переименован в " + to);
        } else {
            say(ConfigManager.exists(to) ? "Имя " + to + " уже занято" : ConfigManager.refusal(to));
        }
    }

    @Override
    void mouseDragged(float mx, float my) {
        if (selecting && typingNew) {
            sel.caret = indexAtBar(mx);
            caret = 0f;
        }
    }

    @Override
    void mouseReleased() {
        selecting = false;
    }

    @Override
    boolean mouseClicked(float mx, float my, int button) {
        if (button != 0) {
            return false;
        }
        if (typingNew && Widgets.inside(mx, my, barFieldX, barFieldY, barFieldW, BAR_H - 12f)) {
            sel.reset(indexAtBar(mx));
            selecting = true;
            caret = 0f;
            return true;
        }
        for (Hit hit : hits) {
            if (Widgets.inside(mx, my, hit.x, hit.y, hit.w, hit.h)) {
                if (hit != hits.get(0)) {
                    typingNew = false;
                }
                hit.action.run();
                return true;
            }
        }
        typingNew = false;
        commitRename();
        return false;
    }

    @Override
    boolean keyPressed(int key, boolean ctrl) {
        if (!typingNew && renaming == null) {
            return false;
        }
        caret = 0f;
        StringBuilder text = typingNew ? newName : renameText;
        if (sel.editKeys(text, key, null)) {
            return true;
        }
        int cpCount = TextSel.count(text);
        if (key == GLFW.GLFW_KEY_LEFT || key == GLFW.GLFW_KEY_RIGHT || key == GLFW.GLFW_KEY_HOME || key == GLFW.GLFW_KEY_END) {
            if (key == GLFW.GLFW_KEY_LEFT) sel.caret = Math.max(0, sel.caret - 1);
            else if (key == GLFW.GLFW_KEY_RIGHT) sel.caret = Math.min(cpCount, sel.caret + 1);
            else if (key == GLFW.GLFW_KEY_HOME) sel.caret = 0;
            else sel.caret = cpCount;
            sel.anchor = sel.caret;
            return true;
        }
        switch (key) {
            case GLFW.GLFW_KEY_ENTER, GLFW.GLFW_KEY_KP_ENTER -> {
                if (typingNew) {
                    saveNew();
                } else {
                    commitRename();
                }
            }
            case GLFW.GLFW_KEY_ESCAPE -> {
                typingNew = false;
                renaming = null;
            }
            case GLFW.GLFW_KEY_BACKSPACE -> {
                if (ctrl) {
                    text.setLength(0);
                    sel.reset(0);
                } else {
                    sel.backspace(text);
                }
            }
            case GLFW.GLFW_KEY_DELETE -> sel.deleteForward(text);
            default -> {
            }
        }
        return true;
    }

    @Override
    boolean charTyped(String chars) {
        if (!typingNew && renaming == null) {
            return false;
        }
        StringBuilder text = typingNew ? newName : renameText;
        chars.codePoints().forEach(cp -> {
            int len = TextSel.count(text) - (sel.has() ? sel.end() - sel.start() : 0);
            if (len < 32) {
                sel.insert(text, cp);
            }
        });
        caret = 0f;
        return true;
    }

    @Override
    boolean capturesKeys() {
        return typingNew || renaming != null;
    }

    @Override
    boolean wantsPointer(float mx, float my) {
        for (Hit hit : hits) {
            if (Widgets.inside(mx, my, hit.x, hit.y, hit.w, hit.h)) {
                return true;
            }
        }
        return false;
    }

    @Override
    void hidden() {
        typingNew = false;
        commitRename();
        confirmDelete = null;
        confirmReset = false;
        selecting = false;
    }
}
