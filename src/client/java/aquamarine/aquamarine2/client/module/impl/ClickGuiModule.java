package aquamarine.aquamarine2.client.module.impl;

import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ColorSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.clickgui.ClickGuiScreen;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;

public final class ClickGuiModule extends Module {
    public final ColorSetting accent = add(new ColorSetting("Акцент", Theme.accent, false));
    public final BoolSetting blur = add(new BoolSetting("Размытие под панелью", true));
    public final NumberSetting tint = add(new NumberSetting("Плотность фона", 76, 30, 100, 1, "%"));
    public final BoolSetting rememberPage = add(new BoolSetting("Запоминать вкладку", true));

    public ClickGuiModule() {
        super("ClickGui", "Это меню. Цвет акцента и вид панели", Category.CLIENT, GLFW.GLFW_KEY_RIGHT_SHIFT);
    }

    public void open() {
        MinecraftClient client = MinecraftClient.getInstance();
        // Deferred: opening inside the key callback would hand the same press to the new
        // screen, and the bind key closes it again before the first frame.
        client.send(() -> {
            if (client.currentScreen == null) {
                client.setScreen(new ClickGuiScreen());
            }
        });
    }

    @Override
    public void toggle() {
        open();
    }

    @Override
    public boolean isEnabled() {
        return MinecraftClient.getInstance().currentScreen instanceof ClickGuiScreen;
    }
}
