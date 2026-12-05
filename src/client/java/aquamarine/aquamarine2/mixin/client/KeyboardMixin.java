package aquamarine.aquamarine2.mixin.client;

import aquamarine.aquamarine2.client.Aquamarine2Client;
import net.minecraft.client.Keyboard;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.KeyInput;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Keyboard.class)
public abstract class KeyboardMixin {
    @Shadow
    @Final
    private MinecraftClient client;

    @Inject(method = "onKey", at = @At("HEAD"))
    private void aquamarine$onKey(long window, int action, KeyInput input, CallbackInfo ci) {
        Aquamarine2Client app = Aquamarine2Client.INSTANCE;
        if (app == null || client == null || window != client.getWindow().getHandle()) {
            return;
        }
        int key = input.getKeycode();
        if (client.currentScreen == null) {
            if (action == GLFW.GLFW_PRESS && key == GLFW.GLFW_KEY_RIGHT_SHIFT && app.openGuiKey().isUnbound()) {
                client.setScreen(app.clickGui());
                return;
            }
            app.modules().handleKeyInput(key, action);
        } else if (action == GLFW.GLFW_RELEASE) {
            // Ensure HOLD keybinds release cleanly even if a screen opened
            app.modules().handleKeyInput(key, action);
        }
    }
}
