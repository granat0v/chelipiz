package aquamarine.aquamarine2.client;

import aquamarine.aquamarine2.client.module.ClickGuiModule;
import aquamarine.aquamarine2.client.ui.clickgui.ClickGuiScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public class Aquamarine2Client implements ClientModInitializer {

    private static KeyBinding openGuiBinding;
    private static boolean customBindLatch = false;

    @Override
    public void onInitializeClient() {
        KeyBinding.Category category = KeyBinding.Category.create(Identifier.of("aquamarine2", "general"));
        openGuiBinding = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.aquamarine2.open_gui",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                category
        ));

        ClientLifecycleEvents.CLIENT_STARTED.register(client -> Aquamarine.get().finishInit());
        ClientLifecycleEvents.CLIENT_STOPPING.register(client -> {
            if (Aquamarine.peek() != null && Aquamarine.peek().isInitialized()) {
                Aquamarine.peek().config().save();
            }
        });

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            Aquamarine aq = Aquamarine.get();
            if (!aq.isInitialized()) aq.finishInit();

            while (openGuiBinding.wasPressed()) {
                if (client.currentScreen instanceof ClickGuiScreen gui) {
                    gui.requestClose();
                } else if (client.currentScreen == null) {
                    aq.openClickGui();
                }
            }

            // Also honor custom ClickGuiModule keybind if rebound inside ClickGUI
            ClickGuiModule guiMod = aq.modules().get(ClickGuiModule.class);
            if (guiMod != null && client.getWindow() != null && client.currentScreen == null) {
                int customKey = guiMod.bind.key;
                if (customKey != GLFW.GLFW_KEY_UNKNOWN && customKey != GLFW.GLFW_KEY_RIGHT_SHIFT && customKey > 0) {
                    boolean pressed = InputUtil.isKeyPressed(client.getWindow(), customKey);
                    if (pressed && !customBindLatch) {
                        aq.openClickGui();
                    }
                    customBindLatch = pressed;
                } else {
                    customBindLatch = false;
                }
            } else {
                customBindLatch = false;
            }

            aq.onClientTick(client);
        });
    }
}
