package zombie.client.module.impl;

import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.ui.clickgui.ClickGuiScreen;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;

public final class ClickGuiModule extends Module {
    public final BoolSetting titles = add(new BoolSetting("Заголовки страниц", false));
    /** ClickGui layout variant (concepts process: Рейл / Док / Сайдбар / Табы / Палитра). */
    public final ModeSetting layout = add(new ModeSetting("Раскладка меню", "Боковой бар", "Боковой бар", "Рейл", "Док", "Сайдбар", "Табы", "Палитра"));
    public final BoolSetting rememberPage = add(new BoolSetting("Открывать последнюю вкладку", true));
    public final NumberSetting scale = add(new NumberSetting("Размер ClickGui", 100, 60, 150, 5).suffix("%")
            .describe("Общий масштаб всего меню ClickGui"));

    public ClickGuiModule() {
        super("ClickGui", "Меню клиента", Category.CLIENT, GLFW.GLFW_KEY_RIGHT_SHIFT);
    }

    public float scaleFactor() {
        return Math.max(0.6f, Math.min(1.5f, scale.getFloat() / 100f));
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
