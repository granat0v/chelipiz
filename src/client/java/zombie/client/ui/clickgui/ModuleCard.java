package zombie.client.ui.clickgui;

import zombie.client.module.Module;
import zombie.client.module.ModuleManager;
import zombie.client.module.setting.BindSetting;
import zombie.client.module.setting.Setting;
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
import java.util.List;
import java.util.Locale;

/**
 * Module tile. Left click toggles the module, right click or the arrow unfolds its settings,
 * the middle button waits for a key: the next key press becomes the bind, Escape removes it.
 */
final class ModuleCard {
    static final float HEADER = 44f;
    /** Height of the detail-pane header drawn by {@link #renderDetailHeader}. */
    static final float DETAIL_H = 64f;
    private static final float PAD = 12f;
    private static final float SPACING = 7f;

    final Module module;
    private final List<SettingView> views = new ArrayList<>();
    private final Anim hover = new Anim(0f, 16f);
    private final Anim state;
    private final Anim expand = new Anim(0f, 11f);
    private final Anim chevronHover = new Anim(0f, 16f);
    private final Anim listen = new Anim(0f, 12f);
    private final Anim capWidth = new Anim(-1f, 18f);
    private final Anim capPresence;
    private boolean expanded;
    private boolean listening;
    private float listenTime;

    private float x;
    private float y;
    private float w;
    private float height = HEADER;
    private final Anim eyeHover = new Anim(0f, 16f);
    private final Anim eyePresence = new Anim(0f, 12f);

    /** The card shown alone over the world (the live preview), or null. Set by the screen. */
    static ModuleCard peeked;
    /** Asks the screen to show this card alone over the world, see {@link ClickGuiScreen}. */
    static java.util.function.Consumer<ModuleCard> peekHandler = card -> {
    };

    ModuleCard(Module module) {
        this.module = module;
        this.state = new Anim(module.isEnabled() ? 1f : 0f, 14f);
        this.capPresence = new Anim(module.bind().isBound() ? 1f : 0f, 14f);
        if (module instanceof zombie.client.module.impl.visual.Ambience amb) {
            for (Setting<?> setting : amb.cardOnlySettings()) {
                views.add(SettingView.of(setting));
            }
        } else {
            for (Setting<?> setting : module.settings()) {
                views.add(SettingView.of(setting));
            }
        }
    }

    boolean listening() {
        return listening;
    }

    boolean hasSettings() {
        return !views.isEmpty();
    }

    void setExpanded(boolean value) {
        expanded = value;
    }

    void startListening() {
        listening = true;
        listenTime = 0f;
    }

    /** Visual effects can be previewed: the menu steps aside and only this card stays, over the world. */
    boolean canPeek() {
        return module.category() == zombie.client.module.Category.VISUALS && hasSettings();
    }

    private float eyeX() {
        return chevronX() - 19f;
    }

    boolean expanded() {
        return expanded;
    }

    float height() {
        return height;
    }

    /** Updates animations and returns the current height for the given width. */
    float layout(float width, float dt) {
        float inner = width - PAD * 2f;
        float total = 10f;
        for (SettingView view : views) {
            float vis = view.visibility.update(dt, view.setting.isVisible() ? 1f : 0f);
            if (vis <= 0.001f) {
                continue;
            }
            total += (view.height(inner, dt) + SPACING) * Easing.inOutCubic(vis);
        }
        float settingsHeight = total + PAD - SPACING;
        float e = Easing.inOutCubic(expand.update(dt, expanded && hasSettings() ? 1f : 0f));
        height = HEADER + settingsHeight * e;
        return height;
    }

    private float switchX() {
        return x + w - PAD - Widgets.SWITCH_W;
    }

    private float chevronX() {
        return switchX() - 13f;
    }

    void render(Canvas c, float x, float y, float w, float mx, float my, float dt) {
        this.x = x;
        this.y = y;
        this.w = w;
        boolean over = Widgets.inside(mx, my, x, y, w, height);
        float hv = hover.update(dt, over ? 1f : 0f);
        float on = state.update(dt, module.isEnabled() ? 1f : 0f);
        float ls = listen.update(dt, listening ? 1f : 0f);
        if (listening) {
            listenTime += dt;
        }

        float e0 = expand.get();
        float bgA = Math.max(Math.max(hv * 0.75f, ls), e0 * 0.5f);
        if (bgA > 0.01f) {
            Shape row = Shape.rect(x + 2f, y + 1f, w - 4f, Math.max(HEADER, height - 2f), 10f);
            c.fill(row, Colors.alpha(Colors.lerp(Theme.SURFACE, Theme.SURFACE_HOVER, Math.max(hv, ls)), bgA));
        }
        if (ls > 0.01f) {
            Shape row = Shape.rect(x + 2f, y + 1f, w - 4f, Math.max(HEADER, height - 2f), 10f);
            c.stroke(row, 1f, Colors.alpha(Theme.accent, ls * 0.85f));
        }
        if (on > 0.01f) {
            c.rect(x + 2f, y + 11f, 2.5f, HEADER - 22f, 1.25f, Colors.alpha(Theme.accent, on));
        }
        c.rect(x + PAD, y + height - 1f, w - PAD * 2f, 1f, 0f, Colors.alpha(Theme.HAIRLINE, 0.65f));

        float cy = y + HEADER * 0.5f;
        float eye = eyePresence.update(dt, canPeek() && expanded && peeked != this ? 1f : 0f);
        float right = hasSettings() ? chevronX() - 10f - eye * 19f : switchX() - 10f;
        if (eye > 0.01f) {
            boolean overEye = Widgets.inside(mx, my, eyeX() - 9f, y + 8f, 18f, HEADER - 16f);
            float eh = eyeHover.update(dt, overEye ? 1f : 0f);
            c.pushAlpha(eye);
            if (eh > 0.01f) {
                c.circle(eyeX(), cy, 9f, Colors.alpha(Theme.SURFACE_ACTIVE, eh));
            }
            c.icon(Icons.EYE, eyeX(), cy, 10.5f, Colors.lerp(Theme.TEXT_FAINT, Theme.accent, Math.max(eh, 0.25f)));
            c.popAlpha();
        }

        // keycap: the bind, or three dots while waiting for a key
        String key = module.bind().isBound() ? KeyNames.name(module.bind().key()) : "";
        float capTarget = listening ? 30f : (key.isEmpty() ? 0f : Widgets.keycapWidth(key));
        if (capWidth.get() < 0f) {
            capWidth.snap(capTarget);
        }
        float capW = capWidth.update(dt, capTarget);
        float capVis = capPresence.update(dt, listening || !key.isEmpty() ? 1f : 0f);
        if (capVis > 0.01f && capW > 1f) {
            float capH = 13f;
            c.pushAlpha(capVis);
            c.rect(right - capW, cy - capH * 0.5f, capW, capH, 4f,
                    Colors.lerp(Theme.SURFACE_ACTIVE, Colors.withAlpha(Theme.accent, 0x33), ls));
            c.pushClip(right - capW, cy - capH * 0.5f, capW, capH);
            if (ls < 0.99f && !key.isEmpty()) {
                c.pushAlpha(1f - ls);
                c.textCentered(Fonts.TEXT_BOLD, key, right - capW * 0.5f, cy, 7.5f, Theme.TEXT_DIM);
                c.popAlpha();
            }
            if (ls > 0.01f) {
                for (int i = 0; i < 3; i++) {
                    float phase = listenTime * 6f - i * 0.9f;
                    float lift = Math.max(0f, (float) Math.sin(phase)) * 1.6f;
                    c.circle(right - capW * 0.5f + (i - 1) * 5f, cy - lift, 1.3f, Colors.alpha(Theme.accent, ls));
                }
            }
            c.popClip();
            c.popAlpha();
        }
        float textRight = right - (capVis > 0.01f ? capW + 8f : 0f);
        float textWidth = textRight - (x + PAD);

        int nameCol = Colors.lerp(Colors.lerp(Theme.TEXT_DIM, Theme.TEXT, Math.max(on, 0.35f + hv * 0.65f)),
                Theme.accent, on * 0.4f);
        c.text(Fonts.DISPLAY, Fonts.DISPLAY.trim(module.name(), 10f, textWidth), x + PAD, cy - 6f, 10f, nameCol);
        if (ls < 0.99f) {
            c.pushAlpha(1f - ls);
            c.text(Fonts.TEXT, Fonts.TEXT.trim(zombie.client.i18n.Lang.t(module.description()), Widgets.DESC, textWidth), x + PAD, cy + 7f,
                    Widgets.DESC, Theme.TEXT_FAINT);
            c.popAlpha();
        }
        if (ls > 0.01f) {
            c.pushAlpha(ls);
            String hint = Fonts.TEXT.trim("Нажмите клавишу · Esc убирает", Widgets.DESC, textWidth);
            c.text(Fonts.TEXT, hint, x + PAD, cy + 7f + 3f * (1f - ls), Widgets.DESC, Theme.accent);
            c.popAlpha();
        }

        float e = expand.get();
        if (hasSettings()) {
            float ch = chevronHover.update(dt, Widgets.inside(mx, my, chevronX() - 9f, y, 18f, HEADER) ? 1f : 0f);
            c.icon(Icons.CHEVRON_DOWN, chevronX(), cy, 11f, (float) Math.PI * Easing.inOutCubic(e),
                    Colors.lerp(Theme.TEXT_FAINT, Theme.TEXT, Math.max(ch, e * 0.6f)));
        }
        Widgets.drawSwitch(c, switchX(), cy - Widgets.SWITCH_H * 0.5f, on, over && my < y + HEADER ? hv : 0f);

        if (height <= HEADER + 0.5f) {
            return;
        }
        c.pushClip(x, y + HEADER, w, height - HEADER);
        c.pushAlpha(Easing.clamp01(e * 1.6f - 0.3f));
        c.rect(x + PAD, y + HEADER, w - PAD * 2f, 1f, 0f, Theme.HAIRLINE);
        c.rect(x + PAD - 7f, y + HEADER + 8f, 1f, Math.max(0f, height - HEADER - 16f), 0.5f,
                Colors.alpha(Theme.accent, 0.35f * e));
        float vy = y + HEADER + 10f;
        float inner = w - PAD * 2f;
        for (SettingView view : views) {
            float vis = view.visibility.get();
            if (vis <= 0.001f) {
                continue;
            }
            float vh = view.height(inner, 0f);
            float slot = (vh + SPACING) * Easing.inOutCubic(vis);
            view.x = x + PAD;
            view.y = vy;
            view.w = inner;
            c.pushClip(x, vy, w, slot);
            c.pushAlpha(vis);
            view.render(c, mx, my, dt);
            c.popAlpha();
            c.popClip();
            vy += slot;
        }
        c.popAlpha();
        c.popClip();
    }

    boolean contains(float mx, float my) {
        return Widgets.inside(mx, my, x, y, w, height);
    }

    /** Any click ends key waiting; returns true when the click was used by this card. */
    boolean mouseClicked(float mx, float my, int button) {
        boolean inside = contains(mx, my);
        if (listening) {
            listening = false;
            if (button >= 2 || (inside && my < y + HEADER && button == 1)) {
                if (button <= GLFW.GLFW_MOUSE_BUTTON_LAST) {
                    module.bind().set(BindSetting.mouseCode(button));
                    ModuleManager.save();
                }
                return true;
            }
            if (inside && my < y + HEADER) {
                return true;
            }
        }
        if (button >= 2) {
            for (SettingView view : views) {
                if (view instanceof BindView bind && bind.listening()) {
                    return bind.mouseClicked(mx, my, button);
                }
            }
        }
        if (!inside) {
            return false;
        }
        if (my < y + HEADER) {
            boolean onChevron = hasSettings() && mx >= chevronX() - 9f && mx < chevronX() + 9f;
            boolean onEye = canPeek() && expanded && peeked != this && eyePresence.get() > 0.5f
                    && mx >= eyeX() - 9f && mx < eyeX() + 9f;
            if (onEye && button == 0) {
                peekHandler.accept(this);
                return true;
            }
            if (button == 2) {
                listening = true;
                listenTime = 0f;
            } else if ((button == 1 || (button == 0 && onChevron)) && hasSettings()) {
                expanded = !expanded;
            } else if (button == 0) {
                module.toggle();
            }
            return true;
        }
        if (expand.get() < 0.95f) {
            return true;
        }
        for (SettingView view : views) {
            if (view.visibility.get() > 0.5f && view.mouseClicked(mx, my, button)) {
                return true;
            }
        }
        return true;
    }

    void cancelListening() {
        listening = false;
    }

    void mouseDragged(float mx, float my) {
        for (SettingView view : views) {
            view.mouseDragged(mx, my);
        }
    }

    void mouseReleased() {
        for (SettingView view : views) {
            view.mouseReleased();
        }
    }

    boolean keyPressed(int key) {
        if (listening) {
            listening = false;
            if (key == GLFW.GLFW_KEY_ESCAPE || key == GLFW.GLFW_KEY_BACKSPACE || key == GLFW.GLFW_KEY_DELETE) {
                module.bind().set(BindSetting.NONE);
            } else {
                module.bind().set(key);
            }
            ModuleManager.save();
            return true;
        }
        for (SettingView view : views) {
            if (view.keyPressed(key)) {
                return true;
            }
        }
        return false;
    }

    boolean charTyped(String text) {
        for (SettingView view : views) {
            if (view.charTyped(text)) {
                return true;
            }
        }
        return false;
    }

    boolean capturesKeys() {
        if (listening) {
            return true;
        }
        for (SettingView view : views) {
            if (view instanceof BindView bind && bind.listening() || view.capturesKeys()) {
                return true;
            }
        }
        return false;
    }

    // ------------------------------------------------------------------ detail pane (master-detail)

    private float detX;
    private float detY;
    private float detW;
    private float detSwitchX;
    private float detSwitchY;
    private float detSwitchW;
    private float detSwitchH;
    private float detEyeX;
    private float detEyeY;

    /** Height of the settings list alone, at the given width; updates visibility animations. */
    float detailSettingsHeight(float width, float dt) {
        float total = 0f;
        for (SettingView view : views) {
            float vis = view.visibility.update(dt, view.setting.isVisible() ? 1f : 0f);
            if (vis <= 0.001f) {
                continue;
            }
            total += (view.height(width, dt) + SPACING) * Easing.inOutCubic(vis);
        }
        return Math.max(0f, total - SPACING);
    }

    /** Draws only the settings views, stacked, starting at (x, y). */
    void renderSettingsList(Canvas c, float x, float y, float w, float mx, float my, float dt) {
        float vy = y;
        for (SettingView view : views) {
            float vis = view.visibility.get();
            if (vis <= 0.001f) {
                continue;
            }
            float vh = view.height(w, 0f);
            float slot = (vh + SPACING) * Easing.inOutCubic(vis);
            view.x = x;
            view.y = vy;
            view.w = w;
            c.pushClip(x, vy, w, slot);
            c.pushAlpha(vis);
            view.render(c, mx, my, dt);
            c.popAlpha();
            c.popClip();
            vy += slot;
        }
    }

    /**
     * Detail-pane header: category caption, the module name in the display face, its
     * description, the on/off switch at the right (and the preview eye for visuals).
     * Middle click anywhere on the header waits for a key to bind.
     */
    float renderDetailHeader(Canvas c, float x, float y, float w, float mx, float my, float dt) {
        detX = x;
        detY = y;
        detW = w;
        float on = state.update(dt, module.isEnabled() ? 1f : 0f);
        float ls = listen.update(dt, listening ? 1f : 0f);
        if (listening) {
            listenTime += dt;
        }
        detSwitchW = 38f;
        detSwitchH = 16f;
        detSwitchX = x + w - detSwitchW - 2f;
        detSwitchY = y + 26f;
        detEyeX = detSwitchX - 16f;
        detEyeY = y + 34f;

        String key = module.bind().isBound() ? KeyNames.name(module.bind().key()) : "";
        boolean showKey = !key.isEmpty() && ls < 0.5f;

        int catNum = module.category().ordinal() + 1;
        c.text(Fonts.MONO, module.category().title() + " · " + (catNum < 10 ? "0" : "") + catNum,
                x + 2f, y + 12f, 8f, Theme.TEXT_FAINT);
        float nameMaxW = w - 150f;
        c.text(Fonts.DISPLAY, Fonts.DISPLAY.trim(module.name(), 20f, nameMaxW), x + 1f, y + 34f, 20f, Theme.TEXT);
        if (ls > 0.01f) {
            c.pushAlpha(ls);
            c.text(Fonts.TEXT, "Нажмите клавишу · Esc — убрать бинд", x + 2f, y + 56f, 9.5f, Theme.accent);
            c.popAlpha();
        }
        if (ls < 0.99f) {
            c.pushAlpha(1f - ls);
            float descW = w - (showKey ? 120f : 24f);
            c.text(Fonts.TEXT, Fonts.TEXT.trim(zombie.client.i18n.Lang.t(module.description()), 9.5f, descW),
                    x + 2f, y + 56f, 9.5f, Theme.TEXT_DIM);
            c.popAlpha();
        }

        boolean onNow = module.isEnabled();
        String stateWord = onNow ? "вкл" : "выкл";
        float wordRight = detSwitchX - 10f - (canPeek() ? 26f : 0f);
        float wordW = Fonts.MONO.width(stateWord, 8.5f);
        c.text(Fonts.MONO, stateWord, wordRight - wordW, detEyeY, 8.5f,
                onNow ? Theme.accent : Theme.TEXT_FAINT);

        if (canPeek()) {
            boolean overEye = Math.abs(mx - detEyeX) < 11f && Math.abs(my - detEyeY) < 13f;
            float eh = eyeHover.update(dt, overEye ? 1f : 0f);
            if (eh > 0.01f) {
                c.pushAlpha(eh);
                c.rect(detEyeX - 10f, detEyeY - 10f, 20f, 20f, 2f, Theme.SURFACE_ACTIVE);
                c.popAlpha();
            }
            c.icon(Icons.EYE, detEyeX, detEyeY, 11f,
                    Colors.lerp(Theme.TEXT_FAINT, Theme.accent, Math.max(eh, 0.3f)));
        }

        boolean overSwitch = Widgets.inside(mx, my, detSwitchX - 4f, detSwitchY - 4f, detSwitchW + 8f, detSwitchH + 8f);
        int offTrack = Colors.lerp(Theme.CONTROL, Theme.SURFACE_ACTIVE, overSwitch ? 1f : 0f);
        int trackCol = on <= 0.001f ? offTrack : (on >= 0.999f ? Theme.accent : Colors.lerp(offTrack, Theme.accent, on));
        c.rect(detSwitchX, detSwitchY, detSwitchW, detSwitchH, 2f, trackCol);
        float knobW = 12f;
        float kx = detSwitchX + 2f + (detSwitchW - 4f - knobW) * on;
        c.rect(kx, detSwitchY + 2f, knobW, detSwitchH - 4f, 2f, Theme.KNOB);

        if (showKey) {
            c.pushAlpha(1f - ls);
            Widgets.keycap(c, key, detX + detW - 2f, y + 56f, Theme.SURFACE_ACTIVE, Theme.TEXT_DIM);
            c.popAlpha();
        }
        return DETAIL_H;
    }

    boolean detailHeaderClicked(float mx, float my, int button) {
        if (button == 0 && Widgets.inside(mx, my, detSwitchX - 4f, detSwitchY - 4f, detSwitchW + 8f, detSwitchH + 8f)) {
            module.toggle();
            return true;
        }
        if (button == 0 && canPeek() && Math.abs(mx - detEyeX) < 11f && Math.abs(my - detEyeY) < 13f) {
            peekHandler.accept(this);
            return true;
        }
        if (button == 2 && Widgets.inside(mx, my, detX, detY, detW, DETAIL_H)) {
            startListening();
            return true;
        }
        return false;
    }

    /** Settings clicks of the detail pane; mirrors the lower half of {@link #mouseClicked}. */
    boolean detailMouseClicked(float mx, float my, int button) {
        if (button >= 2) {
            for (SettingView view : views) {
                if (view instanceof BindView bind && bind.listening()) {
                    return bind.mouseClicked(mx, my, button);
                }
            }
        }
        for (SettingView view : views) {
            if (view.visibility.get() > 0.5f && view.mouseClicked(mx, my, button)) {
                return true;
            }
        }
        return false;
    }

    /** While waiting for a key, any click ends the wait; right/middle clicks bind that mouse button. */
    boolean bindClick(int button) {
        if (!listening) {
            return false;
        }
        listening = false;
        if ((button >= 2 || button == 1) && button <= GLFW.GLFW_MOUSE_BUTTON_LAST) {
            module.bind().set(BindSetting.mouseCode(button));
            ModuleManager.save();
        }
        return true;
    }
}
