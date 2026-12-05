package aquamarine.aquamarine2.client.mixin;

import aquamarine.aquamarine2.client.gui.HudRenderer;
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

    @Shadow
    public abstract double getX();

    @Shadow
    public abstract double getY();

    @Inject(method = "lockCursor", at = @At("HEAD"), cancellable = true)
    private void onLockCursor(CallbackInfo ci) {
        // Keep the cursor free while the HUD editor is active (vanilla re-locks every tick)
        if (client.currentScreen == null && HudRenderer.INSTANCE.isEditorMode()) {
            ci.cancel();
        }
    }

    @Inject(method = "onMouseButton", at = @At("HEAD"), cancellable = true)
    private void onMouseButton(long window, MouseInput input, int action, CallbackInfo ci) {
        if (client.currentScreen != null) return;
        if (!HudRenderer.INSTANCE.isEditorMode()) return;

        Mouse self = (Mouse) (Object) this;
        double x = Mouse.scaleX(client.getWindow(), self.getX());
        double y = Mouse.scaleY(client.getWindow(), self.getY());

        if (action == GLFW.GLFW_PRESS) {
            HudRenderer.INSTANCE.mouseClicked(x, y, input.button());
        } else if (action == GLFW.GLFW_RELEASE) {
            HudRenderer.INSTANCE.mouseReleased();
        }

        ci.cancel();
    }

    @Inject(method = "onCursorPos", at = @At("TAIL"))
    private void onCursorPos(long window, double x, double y, CallbackInfo ci) {
        if (client.currentScreen != null) return;
        if (!HudRenderer.INSTANCE.isEditorMode()) return;

        Mouse self = (Mouse) (Object) this;
        double sx = Mouse.scaleX(client.getWindow(), self.getX());
        double sy = Mouse.scaleY(client.getWindow(), self.getY());

        HudRenderer.INSTANCE.mouseMoved(sx, sy);
        HudRenderer.INSTANCE.mouseDragged(sx, sy);
    }
}
