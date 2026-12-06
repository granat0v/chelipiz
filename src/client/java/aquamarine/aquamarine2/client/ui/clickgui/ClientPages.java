package aquamarine.aquamarine2.client.ui.clickgui;

import aquamarine.aquamarine2.client.hud.HudEditorScreen;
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
import net.minecraft.client.MinecraftClient;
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

    /** HUD settings, which blocks are shown, and the way into the layout editor. */
    static final class HudPage extends CardsPage {
        private static final float ROW = 24f;
        private final Screen owner;
        private final Map<HudElement, Anim> rowHover = new HashMap<>();
        private final Map<HudElement, Anim> rowState = new HashMap<>();
        private final Anim editorHover = new Anim(0f, 16f);
        private final Anim resetHover = new Anim(0f, 16f);
        private float blocksX;
        private float blocksY;
        private float blocksW;
        private float buttonsY;

        HudPage(Screen owner) {
            this.owner = owner;
            cards.add(new SettingsCard("Отображение", ModuleManager.get(HudModule.class).settings()));
            for (HudElement element : HudManager.elements()) {
                cards.add(new SettingsCard(element.title(), element.settings()));
            }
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

        @Override
        float render(Canvas c, float x, float y, float w, float viewH, float mx, float my, float dt, boolean live) {
            boolean wide = w >= 470f;
            float colW = wide ? (w - GAP) * 0.5f : w;
            float left = column(c, cards, x, y, colW, mx, my, dt);
            float bx = wide ? x + colW + GAP : x;
            float by = wide ? y : y + left + GAP;
            float bh = blocks(c, bx, by, colW, mx, my, dt);
            return wide ? Math.max(left, bh) : left + GAP + bh;
        }

        private float blocks(Canvas c, float x, float y, float w, float mx, float my, float dt) {
            List<HudElement> elements = HudManager.elements();
            float h = 30f + elements.size() * ROW + 12f + 26f + 12f;
            blocksX = x;
            blocksY = y;
            blocksW = w;
            c.rect(x, y, w, h, Theme.CARD_RADIUS, Theme.SURFACE);
            c.text(Fonts.TEXT_BOLD, "Блоки", x + 12f, y + 16f, Widgets.NAME, Theme.TEXT);
            float ry = y + 30f;
            for (HudElement element : elements) {
                boolean over = Widgets.inside(mx, my, x + 4f, ry, w - 8f, ROW);
                float hv = rowHover.computeIfAbsent(element, e -> new Anim(0f, 16f)).update(dt, over ? 1f : 0f);
                float on = rowState.computeIfAbsent(element, e -> new Anim(e.visible() ? 1f : 0f, 14f))
                        .update(dt, element.visible() ? 1f : 0f);
                if (hv > 0.01f) {
                    c.rect(x + 4f, ry, w - 8f, ROW, 6f, Colors.alpha(Theme.SURFACE_HOVER, hv));
                }
                float cy = ry + ROW * 0.5f;
                c.icon(element.icon(), x + 20f, cy, 11f, Colors.lerp(Theme.TEXT_FAINT, Theme.TEXT_DIM, on));
                c.text(Fonts.TEXT, element.title(), x + 34f, cy, Widgets.LABEL, Colors.lerp(Theme.TEXT_DIM, Theme.TEXT, on));
                Widgets.drawSwitch(c, x + w - 12f - Widgets.SWITCH_W, cy - Widgets.SWITCH_H * 0.5f, on, hv);
                ry += ROW;
            }
            buttonsY = ry + 12f;
            String edit = "Расставить блоки";
            String reset = "Сбросить";
            float ew = Widgets.buttonWidth(edit);
            float rw = Widgets.buttonWidth(reset);
            float eh = editorHover.update(dt, Widgets.inside(mx, my, x + 12f, buttonsY, ew, 26f) ? 1f : 0f);
            float rh = resetHover.update(dt, Widgets.inside(mx, my, x + 12f + ew + 6f, buttonsY, rw, 26f) ? 1f : 0f);
            Widgets.button(c, edit, x + 12f, buttonsY, ew, 26f, true, eh);
            Widgets.button(c, reset, x + 12f + ew + 6f, buttonsY, rw, 26f, false, rh);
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
            float ry = blocksY + 30f;
            for (HudElement element : HudManager.elements()) {
                if (Widgets.inside(mx, my, blocksX + 4f, ry, blocksW - 8f, ROW)) {
                    element.setVisible(!element.visible());
                    HudManager.save();
                    return true;
                }
                ry += ROW;
            }
            float ew = Widgets.buttonWidth("Расставить блоки");
            if (Widgets.inside(mx, my, blocksX + 12f, buttonsY, ew, 26f)) {
                MinecraftClient client = MinecraftClient.getInstance();
                client.setScreen(new HudEditorScreen(owner));
                return true;
            }
            if (Widgets.inside(mx, my, blocksX + 12f + ew + 6f, buttonsY, Widgets.buttonWidth("Сбросить"), 26f)) {
                HudManager.resetLayout();
                HudManager.save();
                return true;
            }
            return false;
        }

        @Override
        boolean wantsPointer(float mx, float my) {
            return Widgets.inside(mx, my, blocksX, blocksY + 30f, blocksW, buttonsY + 26f - blocksY - 30f);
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
            cards.add(new SettingsCard("Материал", ModuleManager.get(InterfaceModule.class).settings()));
        }

        @Override
        String title() {
            return "Настройки";
        }

        @Override
        int icon() {
            return Icons.SETTINGS;
        }

        @Override
        float render(Canvas c, float x, float y, float w, float viewH, float mx, float my, float dt, boolean live) {
            return column(c, cards, x, y, w, mx, my, dt);
        }
    }
}
