package aquamarine.aquamarine2.client.module;

import aquamarine.aquamarine2.client.module.modules.CombatModules;
import aquamarine.aquamarine2.client.module.modules.MovementModules;
import aquamarine.aquamarine2.client.module.modules.PlayerModules;
import aquamarine.aquamarine2.client.module.modules.VisualModules;
import aquamarine.aquamarine2.client.setting.KeybindSetting;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public final class ModuleManager {
    private final List<Module> modules = new ArrayList<>();

    // Direct typed handles for mixins & HUD
    public final CombatModules.TriggerBotModule triggerBot = register(new CombatModules.TriggerBotModule());
    public final CombatModules.AimAssistModule aimAssist = register(new CombatModules.AimAssistModule());
    public final CombatModules.SprintResetModule sprintReset = register(new CombatModules.SprintResetModule());
    public final CombatModules.AutoTotemModule autoTotem = register(new CombatModules.AutoTotemModule());
    public final CombatModules.NoFriendHitModule noFriendHit = register(new CombatModules.NoFriendHitModule());
    public final CombatModules.HitFeedbackModule hitFeedback = register(new CombatModules.HitFeedbackModule());

    public final MovementModules.SprintModule sprint = register(new MovementModules.SprintModule());
    public final MovementModules.GuiMoveModule guiMove = register(new MovementModules.GuiMoveModule());
    public final MovementModules.SafeBridgeModule safeBridge = register(new MovementModules.SafeBridgeModule());
    public final MovementModules.AutoWalkModule autoWalk = register(new MovementModules.AutoWalkModule());
    public final MovementModules.FastStopModule fastStop = register(new MovementModules.FastStopModule());

    public final VisualModules.FullbrightModule fullbright = register(new VisualModules.FullbrightModule());
    public final VisualModules.EntityEspModule entityEsp = register(new VisualModules.EntityEspModule());
    public final VisualModules.ZoomModule zoom = register(new VisualModules.ZoomModule());
    public final VisualModules.ViewModelModule viewModel = register(new VisualModules.ViewModelModule());
    public final VisualModules.NoHurtCamModule noHurtCam = register(new VisualModules.NoHurtCamModule());
    public final VisualModules.CleanOverlayModule cleanOverlay = register(new VisualModules.CleanOverlayModule());
    public final VisualModules.TimeChangerModule timeChanger = register(new VisualModules.TimeChangerModule());
    public final VisualModules.CrosshairModule crosshair = register(new VisualModules.CrosshairModule());

    public final PlayerModules.MiddleClickFriendModule middleClickFriend = register(new PlayerModules.MiddleClickFriendModule());
    public final PlayerModules.AutoToolModule autoTool = register(new PlayerModules.AutoToolModule());
    public final PlayerModules.FastPlaceModule fastPlace = register(new PlayerModules.FastPlaceModule());
    public final PlayerModules.AutoRespawnModule autoRespawn = register(new PlayerModules.AutoRespawnModule());
    public final PlayerModules.FreelookModule freelook = register(new PlayerModules.FreelookModule());

    private <T extends Module> T register(T module) {
        modules.add(module);
        return module;
    }

    public List<Module> all() {
        return Collections.unmodifiableList(modules);
    }

    public List<Module> byCategory(Category category) {
        List<Module> out = new ArrayList<>();
        for (Module m : modules) {
            if (m.category() == category) {
                out.add(m);
            }
        }
        return out;
    }

    public int countEnabledInCategory(Category category) {
        int c = 0;
        for (Module m : modules) {
            if (m.category() == category && m.isEnabled()) {
                c++;
            }
        }
        return c;
    }

    public List<Module> search(String query) {
        if (query == null || query.isBlank()) {
            return all();
        }
        String q = query.trim().toLowerCase(Locale.ROOT);
        List<Module> out = new ArrayList<>();
        for (Module m : modules) {
            if (m.nameRu().toLowerCase(Locale.ROOT).contains(q)
                    || m.nameEn().toLowerCase(Locale.ROOT).contains(q)
                    || m.description().toLowerCase(Locale.ROOT).contains(q)) {
                out.add(m);
            }
        }
        return out;
    }

    public Module byId(String id) {
        for (Module m : modules) {
            if (m.id().equals(id)) {
                return m;
            }
        }
        return null;
    }

    public void onTick() {
        for (Module m : modules) {
            if (m.isEnabled()) {
                m.onTick();
            }
        }
    }

    public void onRenderFrame(float dtSeconds) {
        zoom.updateAnimation(dtSeconds);
        for (Module m : modules) {
            if (m.isEnabled()) {
                m.onRenderFrame(dtSeconds);
            }
        }
    }

    public void handleKeyInput(int keyCode, int action) {
        if (keyCode == GLFW.GLFW_KEY_UNKNOWN || keyCode == 0) {
            return;
        }
        for (Module m : modules) {
            KeybindSetting kb = m.keybind();
            if (!kb.isBound() || kb.get() != keyCode) {
                continue;
            }
            if (kb.bindMode() == KeybindSetting.BindMode.TOGGLE) {
                if (action == GLFW.GLFW_PRESS) {
                    m.toggle();
                }
            } else {
                if (action == GLFW.GLFW_PRESS) {
                    m.setEnabledSilent(true, false);
                } else if (action == GLFW.GLFW_RELEASE) {
                    m.setEnabledSilent(false, false);
                }
            }
        }
    }
}
