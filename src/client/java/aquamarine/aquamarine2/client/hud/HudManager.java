package aquamarine.aquamarine2.client.hud;

import aquamarine.aquamarine2.client.Aquamarine2Client;
import aquamarine.aquamarine2.client.module.modules.CombatModules;
import aquamarine.aquamarine2.client.module.modules.VisualModules;
import aquamarine.aquamarine2.client.render.RenderEngine;
import aquamarine.aquamarine2.client.theme.ClientTheme;
import aquamarine.aquamarine2.client.theme.VisualStyleSettings;
import aquamarine.aquamarine2.client.util.ColorUtil;
import net.minecraft.client.MinecraftClient;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class HudManager {
    private static final MinecraftClient mc = MinecraftClient.getInstance();

    private final List<HudWidget> widgets = new ArrayList<>();
    private boolean hudVisible = true;

    public final HudWidgets.WatermarkWidget watermark = register(new HudWidgets.WatermarkWidget());
    public final HudWidgets.ArrayListWidget arrayList = register(new HudWidgets.ArrayListWidget());
    public final HudWidgets.TargetHudWidget targetHud = register(new HudWidgets.TargetHudWidget());
    public final HudWidgets.KeystrokesWidget keystrokes = register(new HudWidgets.KeystrokesWidget());
    public final HudWidgets.CoordinatesWidget coordinates = register(new HudWidgets.CoordinatesWidget());
    public final HudWidgets.TelemetryWidget telemetry = register(new HudWidgets.TelemetryWidget());
    public final HudWidgets.CpsWidget cps = register(new HudWidgets.CpsWidget());
    public final HudWidgets.ArmorWidget armor = register(new HudWidgets.ArmorWidget());
    public final HudWidgets.PotionsWidget potions = register(new HudWidgets.PotionsWidget());
    public final HudWidgets.InventoryWidget inventory = register(new HudWidgets.InventoryWidget());
    public final HudWidgets.CombatCountersWidget combatCounters = register(new HudWidgets.CombatCountersWidget());
    public final HudWidgets.SessionWidget session = register(new HudWidgets.SessionWidget());
    public final HudWidgets.CompassTapeWidget compassTape = register(new HudWidgets.CompassTapeWidget());

    private <T extends HudWidget> T register(T widget) {
        widgets.add(widget);
        return widget;
    }

    public List<HudWidget> all() {
        return Collections.unmodifiableList(widgets);
    }

    public HudWidget byId(String id) {
        for (HudWidget w : widgets) {
            if (w.id().equals(id)) return w;
        }
        return null;
    }

    public boolean isHudVisible() {
        return hudVisible;
    }

    public void setHudVisible(boolean visible) {
        this.hudVisible = visible;
    }

    public void resetAllPositions() {
        for (HudWidget w : widgets) {
            w.resetPositionAndSettings();
        }
    }

    public void renderInGameHud(RenderEngine r, ClientTheme theme, VisualStyleSettings style, float dt, boolean editorMode) {
        if (!hudVisible && !editorMode) {
            return;
        }
        float sw = r.screenWidth();
        float sh = r.screenHeight();

        for (HudWidget w : widgets) {
            if (!w.isEnabled() && !editorMode) {
                continue;
            }
            if (!w.isEnabled()) {
                continue;
            }
            float wx = w.screenX(sw);
            float wy = w.screenY(sh);
            w.render(r, wx, wy, theme, style, dt, editorMode);
        }

        if (!editorMode && mc.currentScreen == null && mc.options != null && mc.options.getPerspective().isFirstPerson()) {
            renderCrosshairAndHitmarker(r, theme);
        }
    }

    private void renderCrosshairAndHitmarker(RenderEngine r, ClientTheme theme) {
        float cx = r.screenWidth() * 0.5f;
        float cy = r.screenHeight() * 0.5f;

        VisualModules.CrosshairModule ch = Aquamarine2Client.INSTANCE.modules().crosshair;
        if (ch.isEnabled()) {
            float len = ch.size.floatValue();
            float gap = ch.gap.floatValue();
            if (ch.dynamicGap.get() && mc.player != null) {
                float cd = 1.0f - mc.player.getAttackCooldownProgress(0.5f);
                gap += cd * 4.5f;
            }
            float th = ch.thickness.floatValue();
            int col = ch.useThemeColor.get() ? theme.accent1() : ch.customColor.get();

            r.drawRoundedRect(cx - gap - len, cy - th * 0.5f, len, th, th * 0.45f, col);
            r.drawRoundedRect(cx + gap, cy - th * 0.5f, len, th, th * 0.45f, col);
            r.drawRoundedRect(cx - th * 0.5f, cy - gap - len, th, len, th * 0.45f, col);
            r.drawRoundedRect(cx - th * 0.5f, cy + gap, th, len, th * 0.45f, col);
            if (ch.centerDot.get()) {
                r.drawCircle(cx, cy, th * 0.65f, col);
            }
        }

        CombatModules.HitFeedbackModule hf = Aquamarine2Client.INSTANCE.modules().hitFeedback;
        float markerA = hf.markerAlpha();
        if (markerA > 0.01f) {
            int mCol = ColorUtil.withAlphaF(theme.accent1(), markerA * 0.9f);
            float d = 5.5f + (1.0f - markerA) * 2.5f;
            for (int dx : new int[]{-1, 1}) {
                for (int dy : new int[]{-1, 1}) {
                    r.drawCircle(cx + dx * d, cy + dy * d, 1.35f, mCol);
                }
            }
        }
    }
}
