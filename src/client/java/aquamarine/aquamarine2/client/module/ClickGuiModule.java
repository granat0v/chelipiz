package aquamarine.aquamarine2.client.module;

import aquamarine.aquamarine2.client.api.Category;
import aquamarine.aquamarine2.client.api.Module;
import aquamarine.aquamarine2.client.api.settings.BooleanSetting;
import aquamarine.aquamarine2.client.api.settings.KeybindSetting;
import org.lwjgl.glfw.GLFW;

/** Opens and configures the Aquamarine ClickGUI. */
public final class ClickGuiModule extends Module {
    public final KeybindSetting bind = new KeybindSetting("Open Key", GLFW.GLFW_KEY_RIGHT_SHIFT);
    public final BooleanSetting pauseGame = new BooleanSetting("Pause Singleplayer", false);

    public ClickGuiModule() {
        super("ClickGui", Category.RENDER, "Interactive shader ClickGUI with circular dock and themes");
        addSetting(bind);
        addSetting(pauseGame);
        enabled = false;
    }
}
