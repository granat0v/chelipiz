package aquamarine.aquamarine2.client.ui.clickgui;

import aquamarine.aquamarine2.client.hud.HudElement;
import aquamarine.aquamarine2.client.hud.HudManager;
import aquamarine.aquamarine2.client.module.ModuleManager;
import aquamarine.aquamarine2.client.module.impl.ClickGuiModule;
import aquamarine.aquamarine2.client.module.impl.HudModule;
import aquamarine.aquamarine2.client.module.impl.InterfaceModule;
import aquamarine.aquamarine2.client.module.setting.BindSetting;
import aquamarine.aquamarine2.client.module.setting.Setting;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.render.font.Icons;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Anim;
import net.minecraft.client.gui.screen.Screen;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Pages of the client itself: HUD and settings. */
final class ClientPages {
    private static final float GAP = 8f;

    private ClientPages() {
    }

    /** Two columns of settings cards on wide panels, one column otherwise. */
    private static float column(Canvas c, List<SettingsCard> cards, float x, float y, float w, float mx, float my, float dt) {
        int columns = w >= 470f && cards.size() > 1 ? 2 : 1;
        float colW = (w - GAP * (columns - 1)) / columns;
        float[] heights = new float[columns];
        for (int i = 0; i < cards.size(); i++) {
            int col = columns == 1 ? 0 : (heights[0] <= heights[1] ? 0 : 1);
            SettingsCard card = cards.get(i);
            float h = card.layout(colW, dt);
            card.render(c, x + col * (colW + GAP), y + heights[col], colW, mx, my, dt);
            heights[col] += h + GAP;
        }
        float content = 0f;
        for (float value : heights) {
            content = Math.max(content, value - GAP);
        }
        return content;
    }

    private abstract static class CardsPage extends Page {
        final List<SettingsCard> cards = new ArrayList<>();

        @Override
        boolean mouseClicked(float mx, float my, int button) {
            boolean handled = false;
            for (SettingsCard card : cards) {
                if (!handled && card.contains(mx, my)) {
                    handled = card.mouseClicked(mx, my, button);
                } else {
                    card.mouseClicked(-1.0e4f, -1.0e4f, button);
                }
            }
            return handled;
        }

        @Override
        void mouseDragged(float mx, float my) {
            for (SettingsCard card : cards) {
                card.mouseDragged(mx, my);
            }
        }

        @Override
        void mouseReleased() {
            for (SettingsCard card : cards) {
                card.mouseReleased();
            }
        }

        @Override
        boolean keyPressed(int key, boolean ctrl) {
            for (SettingsCard card : cards) {
                if (card.capturesKeys()) {
                    card.keyPressed(key);
                    return true;
                }
            }
            return false;
        }

        @Override
        boolean capturesKeys() {
            for (SettingsCard card : cards) {
                if (card.capturesKeys()) {
                    return true;
                }
            }
            return false;
        }
    }

    /**
     * HUD page: the blocks on the left (a switch each, a click selects), the settings of the selected
     * block on the right. Placing the blocks happens in the open chat, a hint at the top says how.
     */
    static final class HudPage extends CardsPage {
        private static final float ROW = 26f;
        private static final float LIST_W = 196f;
        private static final float HINT_H = 40f;
        private final Map<Object, SettingsCard> cardOf = new HashMap<>();
        private final Map<Object, Anim> rowHover = new HashMap<>();
        private final Map<Object, Anim> rowState = new HashMap<>();
        private final Map<Object, Anim> rowSelected = new HashMap<>();
        private final Anim resetHover = new Anim(0f, 16f);
        private final Anim layoutHover = new Anim(0f, 16f);
        private final Anim selectionY = new Anim(-1f, 16f);
        /** The selected block, or this page for the HUD-wide settings. */
        private Object selected = this;
        private float listX;
        private float listY;
        private float listW;
        private float detailX;
        private float detailY;
        private float detailW;
        private float detailButtonsY;

        HudPage(Screen owner) {
            cardOf.put(this, new SettingsCard("Общие", ModuleManager.get(HudModule.class).settings()));
            for (HudElement element : HudManager.elements()) {
                cardOf.put(element, new SettingsCard(element.title(), element.settings()));
            }
            select(this);
        }

        private void select(Object key) {
            selected = key;
            cards.clear();
            cards.add(cardOf.get(key));
        }

        @Override
        void mouseReleased() {
            super.mouseReleased();
            HudManager.save();
        }

        @Override
        String title() {
            return "HUD";
        }

        @Override
        int icon() {
            return Icons.LAYOUT;
        }

        private List<Object> rows() {
            List<Object> rows = new ArrayList<>();
            rows.add(this);
            rows.addAll(HudManager.elements());
            return rows;
        }

        @Override
        float render(Canvas c, float x, float y, float w, float viewH, float mx, float my, float dt, boolean live) {
            hint(c, x, y, w);
            float top = y + HINT_H + GAP;
            boolean wide = w >= 470f;
            float lw = wide ? Math.min(LIST_W, w * 0.4f) : w;
            float lh = list(c, x, top, lw, mx, my, dt);
            float dx = wide ? x + lw + GAP : x;
            float dy = wide ? top : top + lh + GAP;
            float dw = wide ? w - lw - GAP : w;
            float dh = detail(c, dx, dy, dw, mx, my, dt);
            return HINT_H + GAP + (wide ? Math.max(lh, dh) : lh + GAP + dh);
        }

        /** How to place the blocks: in the open chat. */
        private void hint(Canvas c, float x, float y, float w) {
            c.rect(x, y, w, HINT_H, Theme.CARD_RADIUS, Colors.alpha(Theme.accent, 0.1f));
            float cy = y + HINT_H * 0.5f;
            c.circle(x + 20f, cy, 10f, Colors.alpha(Theme.accent, 0.18f));
            c.icon(Icons.CHAT, x + 20f, cy, 10f, Theme.accent);
            c.text(Fonts.TEXT_BOLD, "Блоки расставляются в открытом чате", x + 38f, cy - 6f, Widgets.LABEL, Theme.TEXT);
            c.text(Fonts.TEXT, "ЛКМ — перетащить или сменить вид  ·  ПКМ — настройки блока  ·  уголок — размер",
                    x + 38f, cy + 6f, Widgets.SMALL, Theme.TEXT_DIM);
        }

        private float list(Canvas c, float x, float y, float w, float mx, float my, float dt) {
            List<Object> rows = rows();
            float h = 8f + rows.size() * ROW + 4f + 8f + 26f + 10f;
            listX = x;
            listY = y;
            listW = w;
            c.rect(x, y, w, h, Theme.CARD_RADIUS, Theme.SURFACE);
            float ry = y + 8f;
            int index = rows.indexOf(selected);
            float selTarget = y + 8f + index * ROW + (index > 0 ? 4f : 0f);
            if (selectionY.get() < 0f) {
                selectionY.snap(selTarget);
            }
            float sy = selectionY.update(dt, selTarget);
            c.rect(x + 4f, sy, w - 8f, ROW, 7f, Colors.alpha(Theme.accent, 0.14f));
            c.rect(x + 4f, sy + 7f, 2.5f, ROW - 14f, 1.25f, Theme.accent);
            for (int i = 0; i < rows.size(); i++) {
                Object key = rows.get(i);
                if (i == 1) {
                    c.rect(x + 12f, ry + 1.5f, w - 24f, 1f, 0f, Theme.HAIRLINE);
                    ry += 4f;
                }
                boolean over = Widgets.inside(mx, my, x + 4f, ry, w - 8f, ROW);
                float hv = rowHover.computeIfAbsent(key, e -> new Anim(0f, 16f)).update(dt, over ? 1f : 0f);
                float sel = rowSelected.computeIfAbsent(key, e -> new Anim(0f, 14f)).update(dt, key == selected ? 1f : 0f);
                if (hv > 0.01f && key != selected) {
                    c.rect(x + 4f, ry, w - 8f, ROW, 7f, Colors.alpha(Theme.SURFACE_HOVER, hv));
                }
                float cy = ry + ROW * 0.5f;
                if (key instanceof HudElement element) {
                    float on = rowState.computeIfAbsent(key, e -> new Anim(element.visible() ? 1f : 0f, 14f))
                            .update(dt, element.visible() ? 1f : 0f);
                    int iconColor = Colors.lerp(Colors.lerp(Theme.TEXT_FAINT, Theme.TEXT_DIM, on), Theme.accent, sel);
                    c.icon(element.icon(), x + 20f, cy, 11f, iconColor);
                    c.text(Fonts.TEXT, element.title(), x + 34f, cy, Widgets.LABEL, Colors.lerp(Theme.TEXT_DIM, Theme.TEXT, Math.max(on, sel)));
                    Widgets.drawSwitch(c, x + w - 10f - Widgets.SWITCH_W, cy - Widgets.SWITCH_H * 0.5f, on,
                            Widgets.inside(mx, my, x + w - 14f - Widgets.SWITCH_W, ry, Widgets.SWITCH_W + 10f, ROW) ? 1f : 0f);
                } else {
                    c.icon(Icons.SETTINGS, x + 20f, cy, 11f, Colors.lerp(Theme.TEXT_DIM, Theme.accent, sel));
                    c.text(Fonts.TEXT_BOLD, "Общие", x + 34f, cy, Widgets.LABEL, Theme.TEXT);
                }
                ry += ROW;
            }
            float by = ry + 8f;
            String reset = "Вернуть расположение";
            float rw = w - 16f;
            float lh = layoutHover.update(dt, Widgets.inside(mx, my, x + 8f, by, rw, 26f) ? 1f : 0f);
            Widgets.button(c, reset, x + 8f, by, rw, 26f, false, lh);
            return h;
        }

        private float detail(Canvas c, float x, float y, float w, float mx, float my, float dt) {
            detailX = x;
            detailY = y;
            detailW = w;
            SettingsCard card = cardOf.get(selected);
            float h = card.layout(w, dt);
            card.render(c, x, y, w, mx, my, dt);
            detailButtonsY = -1f;
            if (selected instanceof HudElement) {
                detailButtonsY = y + h + GAP;
                String reset = "Сбросить настройки блока";
                float bw = Widgets.buttonWidth(reset);
                float rh = resetHover.update(dt, Widgets.inside(mx, my, x, detailButtonsY, bw, 26f) ? 1f : 0f);
                Widgets.button(c, reset, x, detailButtonsY, bw, 26f, false, rh);
                h += GAP + 26f;
            }
            return h;
        }

        @Override
        boolean mouseClicked(float mx, float my, int button) {
            if (super.mouseClicked(mx, my, button)) {
                return true;
            }
            if (button != 0) {
                return false;
            }
            float ry = listY + 8f;
            List<Object> rows = rows();
            for (int i = 0; i < rows.size(); i++) {
                Object key = rows.get(i);
                if (i == 1) {
                    ry += 4f;
                }
                if (Widgets.inside(mx, my, listX + 4f, ry, listW - 8f, ROW)) {
                    boolean onSwitch = mx >= listX + listW - 14f - Widgets.SWITCH_W;
                    if (key instanceof HudElement element && (onSwitch || key == selected)) {
                        element.setVisible(!element.visible());
                        HudManager.save();
                    } else {
                        select(key);
                    }
                    return true;
                }
                ry += ROW;
            }
            if (Widgets.inside(mx, my, listX + 8f, ry + 8f, listW - 16f, 26f)) {
                HudManager.resetLayout();
                HudManager.save();
                return true;
            }
            if (selected instanceof HudElement element && detailButtonsY >= 0f
                    && Widgets.inside(mx, my, detailX, detailButtonsY, Widgets.buttonWidth("Сбросить настройки блока"), 26f)) {
                element.resetSettings();
                HudManager.save();
                return true;
            }
            return false;
        }

        @Override
        boolean wantsPointer(float mx, float my) {
            return Widgets.inside(mx, my, listX, listY, listW, 8f + (HudManager.elements().size() + 1) * ROW + 4f + 8f + 26f)
                    || detailButtonsY >= 0f && Widgets.inside(mx, my, detailX, detailButtonsY, detailW, 26f);
        }
    }

    /** Menu behaviour and the key that opens it. */
    static final class SettingsPage extends CardsPage {
        SettingsPage() {
            ClickGuiModule gui = ModuleManager.get(ClickGuiModule.class);
            List<Setting<?>> menu = new ArrayList<>(gui.settings());
            BindSetting key = gui.bind();
            menu.add(0, key);
            cards.add(new SettingsCard("Меню", menu));
            InterfaceModule ui = ModuleManager.get(InterfaceModule.class);
            List<Setting<?>> material = new ArrayList<>(ui.settings());
            material.removeAll(ui.accentSettings());
            cards.add(new SettingsCard("Материал", material));
            cards.add(new SettingsCard("Цвет", ui.accentSettings()));
            cards.add(new SettingsCard("Главное меню",
                    new ArrayList<>(ModuleManager.get(aquamarine.aquamarine2.client.module.impl.MainMenu.class).settings())));
            cards.add(new SettingsCard("Команды",
                    new ArrayList<>(ModuleManager.get(aquamarine.aquamarine2.client.module.impl.Commands.class).settings())));
        }

        @Override
        String title() {
            return "Настройки";
        }

        @Override
        int icon() {
            return Icons.SETTINGS;
        }

        // history of changes: the latest steps and the undo / redo buttons
        private final Anim undoHover = new Anim(0f, 16f);
        private final Anim redoHover = new Anim(0f, 16f);
        private float undoX;
        private float redoX;
        private float buttonsY;
        private float buttonW;

        @Override
        float render(Canvas c, float x, float y, float w, float viewH, float mx, float my, float dt, boolean live) {
            float content = column(c, cards, x, y, w, mx, my, dt);
            float hy = y + content + GAP;
            return content + GAP + history(c, x, hy, w, mx, my, dt);
        }

        private float history(Canvas c, float x, float y, float w, float mx, float my, float dt) {
            List<SettingsHistory.Entry> list = SettingsHistory.recent(8);
            float pad = 12f;
            float row = 22f;
            float h = 30f + Math.max(1, list.size()) * row + pad;
            c.rect(x, y, w, h, Theme.CARD_RADIUS, Theme.SURFACE);
            c.text(Fonts.TEXT_BOLD, "История изменений", x + pad, y + 16f, Widgets.NAME, Theme.TEXT);
            String hint = "Ctrl+Z · Ctrl+Shift+Z";
            buttonW = Widgets.buttonWidth("Повторить");
            redoX = x + w - pad - buttonW;
            undoX = redoX - 6f - buttonW;
            buttonsY = y + 7f;
            float hintW = Fonts.TEXT.width(hint, Widgets.SMALL);
            if (undoX - hintW - 12f > x + pad + Fonts.TEXT_BOLD.width("История изменений", Widgets.NAME) + 10f) {
                c.text(Fonts.TEXT, hint, undoX - 10f - hintW, y + 16f, Widgets.SMALL, Theme.TEXT_FAINT);
            }
            float uh = undoHover.update(dt, SettingsHistory.canUndo() && Widgets.inside(mx, my, undoX, buttonsY, buttonW, 18f) ? 1f : 0f);
            float rh = redoHover.update(dt, SettingsHistory.canRedo() && Widgets.inside(mx, my, redoX, buttonsY, buttonW, 18f) ? 1f : 0f);
            c.pushAlpha(SettingsHistory.canUndo() ? 1f : 0.4f);
            Widgets.button(c, "Отменить", undoX, buttonsY, buttonW, 18f, false, uh);
            c.popAlpha();
            c.pushAlpha(SettingsHistory.canRedo() ? 1f : 0.4f);
            Widgets.button(c, "Повторить", redoX, buttonsY, buttonW, 18f, false, rh);
            c.popAlpha();
            float ry = y + 30f;
            if (list.isEmpty()) {
                c.text(Fonts.TEXT, "Пока ничего не менялось", x + pad, ry + row * 0.5f, Widgets.LABEL, Theme.TEXT_FAINT);
                return h;
            }
            long now = System.currentTimeMillis();
            for (int i = 0; i < list.size(); i++) {
                SettingsHistory.Entry e = list.get(i);
                float cy = ry + row * 0.5f;
                if (i > 0) {
                    c.rect(x + pad, ry, w - pad * 2f, 1f, 0f, Theme.HAIRLINE);
                }
                c.circle(x + pad + 3f, cy, 2.5f, i == 0 ? Theme.accent : Colors.alpha(Theme.TEXT_FAINT, 0.7f));
                float ox = x + pad + 12f;
                float ow = c.text(Fonts.TEXT_BOLD, e.owner(), ox, cy, Widgets.LABEL, Theme.TEXT);
                String ago = ago(now - e.at());
                float agoW = Fonts.TEXT.width(ago, Widgets.SMALL);
                float room = w - pad * 2f - 12f - ow - 10f - agoW - 10f;
                c.text(Fonts.TEXT, Fonts.TEXT.trim(e.what(), Widgets.SMALL, Math.max(10f, room)), ox + ow + 8f, cy,
                        Widgets.SMALL, Theme.TEXT_DIM);
                c.text(Fonts.TEXT, ago, x + w - pad - agoW, cy, Widgets.SMALL, Theme.TEXT_FAINT);
                ry += row;
            }
            return h;
        }

        private static String ago(long ms) {
            long s = ms / 1000L;
            if (s < 5) {
                return "только что";
            }
            if (s < 60) {
                return s + " с назад";
            }
            long m = s / 60;
            return m < 60 ? m + " мин назад" : (m / 60) + " ч назад";
        }

        @Override
        boolean mouseClicked(float mx, float my, int button) {
            if (button == 0 && Widgets.inside(mx, my, undoX, buttonsY, buttonW, 18f) && SettingsHistory.canUndo()) {
                SettingsHistory.undo();
                aquamarine.aquamarine2.client.module.impl.Sounds.undo();
                return true;
            }
            if (button == 0 && Widgets.inside(mx, my, redoX, buttonsY, buttonW, 18f) && SettingsHistory.canRedo()) {
                SettingsHistory.redo();
                aquamarine.aquamarine2.client.module.impl.Sounds.undo();
                return true;
            }
            return super.mouseClicked(mx, my, button);
        }
    }
}
