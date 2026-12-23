package zombie.mixin.client.fx;

import zombie.client.module.ModuleManager;
import zombie.client.module.impl.render.Zoom;
import zombie.client.module.setting.BindSetting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.Mouse;
import net.minecraft.client.input.MouseInput;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Mouse wheel zooms while Zoom is active; mouse buttons dispatch module/setting binds. */
@Mixin(Mouse.class)
public abstract class FxMouseMixin {
    @Inject(method = "onMouseScroll", at = @At("HEAD"), cancellable = true)
    private void zombie$zoomWheel(long window, double horizontal, double vertical, CallbackInfo ci) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (window != client.getWindow().getHandle() || client.currentScreen != null || client.getOverlay() != null
                || client.player == null) {
            return;
        }
        if (Zoom.scroll(vertical)) {
            ci.cancel();
        }
    }

    @Inject(method = "onMouseButton", at = @At("HEAD"))
    private void zombie$mouseBind(long window, MouseInput input, int action, CallbackInfo ci) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (window != client.getWindow().getHandle()) {
            return;
        }
        int button = input.button();
        if (button < 0 || button > GLFW.GLFW_MOUSE_BUTTON_LAST) {
            return;
        }
        int code = BindSetting.mouseCode(button);
        if (action == GLFW.GLFW_RELEASE) {
            ModuleManager.onKeyRelease(code);
            return;
        }
        if (action == GLFW.GLFW_PRESS && client.currentScreen == null) {
            ModuleManager.onKey(code);
        }
    }
}
