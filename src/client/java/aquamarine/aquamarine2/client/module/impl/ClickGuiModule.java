package aquamarine.aquamarine2.client.module.impl;

import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import aquamarine.aquamarine2.client.ui.clickgui.ClickGuiScreen;
import aquamarine.aquamarine2.client.ui.mainmenu.MainMenuScreen;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;

public final class ClickGuiModule extends Module {
    public final BoolSetting titles = add(new BoolSetting("Заголовки страниц", false));
    public final BoolSetting rememberPage = add(new BoolSetting("Открывать последнюю вкладку", true));
    public final ModeSetting wallpaper = add(new ModeSetting("Живые обои", "Аврора", "Нет", "Аврора", "Жидкий металл", "Частицы")
            .describe("Медленный фон под стеклом меню"));
    public final NumberSetting wallpaperStrength = add(new NumberSetting("Яркость обоев", 60, 10, 100, 1, "%")
            .visibleWhen(() -> !wallpaper.is("Нет")));
    public final NumberSetting wallpaperSpeed = add(new NumberSetting("Скорость обоев", 100, 20, 250, 5, "%")
            .visibleWhen(() -> !wallpaper.is("Нет")));

    /** 0 none, 1 aurora, 2 liquid metal, 3 particles. */
    public int wallpaperMode() {
        return wallpaper.index();
    }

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
            } else if (client.currentScreen instanceof MainMenuScreen menu) {
                client.setScreen(new ClickGuiScreen(menu));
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
