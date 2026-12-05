package aquamarine.aquamarine2.mixin.client;

import aquamarine.aquamarine2.client.Aquamarine2Client;
import aquamarine.aquamarine2.client.util.CpsTracker;
import aquamarine.aquamarine2.client.util.KeyNameUtil;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.Mouse;
import net.minecraft.client.input.MouseInput;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Mouse.class)
public abstract class MouseMixin {
    @Shadow
    @Final
    private MinecraftClient client;

    @Inject(method = "onMouseButton", at = @At("HEAD"))
    private void aquamarine$onMouseButton(long window, MouseInput input, int action, CallbackInfo ci) {
        if (Aquamarine2Client.INSTANCE == null || client == null || window != client.getWindow().getHandle()) {
            return;
        }
        int button = input.button();
        if (client.currentScreen == null) {
            if (action == GLFW.GLFW_PRESS) {
                if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
                    CpsTracker.recordLeft();
                } else if (button == GLFW.GLFW_MOUSE_BUTTON_RIGHT) {
                    CpsTracker.recordRight();
                } else if (button == GLFW.GLFW_MOUSE_BUTTON_MIDDLE) {
                    Aquamarine2Client.INSTANCE.modules().middleClickFriend.onMiddleClick();
                }
            }
            if (button >= 2) {
                Aquamarine2Client.INSTANCE.modules().handleKeyInput(KeyNameUtil.encodeMouseButton(button), action);
            }
        }
    }

    @Inject(method = "onMouseScroll", at = @At("HEAD"), cancellable = true)
    private void aquamarine$onMouseScroll(long window, double horizontal, double vertical, CallbackInfo ci) {
        if (Aquamarine2Client.INSTANCE == null || client == null || window != client.getWindow().getHandle()) {
            return;
        }
        if (Aquamarine2Client.INSTANCE.modules().zoom.onScroll(vertical)) {
            ci.cancel();
        }
    }
}
