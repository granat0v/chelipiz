package zombie.client.module.impl;

import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.setting.BoolSetting;
import zombie.client.ui.clickgui.ClickGuiScreen;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;

public final class ClickGuiModule extends Module {
    public final BoolSetting titles = add(new BoolSetting("Заголовки страниц", false));
    public final BoolSetting rememberPage = add(new BoolSetting("Открывать последнюю вкладку", true));

    public ClickGuiModule() {
        super("ClickGui", "Меню клиента", Category.CLIENT, GLFW.GLFW_KEY_RIGHT_SHIFT);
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
    public boolean isSettingsOnly() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return MinecraftClient.getInstance().currentScreen instanceof ClickGuiScreen;
    }
}
