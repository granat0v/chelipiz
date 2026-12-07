package aquamarine.aquamarine2.mixin.client.fx;

import aquamarine.aquamarine2.client.module.impl.render.Zoom;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.Mouse;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** While zooming, the mouse wheel changes the zoom instead of the hotbar slot. */
@Mixin(Mouse.class)
public abstract class FxMouseMixin {
    @Inject(method = "onMouseScroll", at = @At("HEAD"), cancellable = true)
    private void aquamarine$zoomWheel(long window, double horizontal, double vertical, CallbackInfo ci) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (window != client.getWindow().getHandle() || client.currentScreen != null || client.getOverlay() != null
                || client.player == null) {
            return;
        }
        if (Zoom.scroll(vertical)) {
            ci.cancel();
        }
    }
}
