package zombie.mixin.client;

import zombie.client.module.ModuleManager;
import net.minecraft.client.Keyboard;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.KeyInput;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Keyboard.class)
public abstract class KeyboardMixin {
    @Inject(method = "onKey", at = @At("HEAD"))
    private void zombie$onKey(long window, int action, KeyInput input, CallbackInfo ci) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (window != client.getWindow().getHandle()) {
            return;
        }
        if (action == GLFW.GLFW_RELEASE) {
            // released keys always reach the modules, so a held Zoom key never sticks behind a screen
            ModuleManager.onKeyRelease(input.key());
            return;
        }
        if (action != GLFW.GLFW_PRESS) {
            return;
        }
        if (client.currentScreen == null && input.key() != GLFW.GLFW_KEY_UNKNOWN) {
            ModuleManager.onKey(input.key());
        }
    }
}
