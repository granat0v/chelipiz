package aquamarine.aquamarine2.mixin.client;

import aquamarine.aquamarine2.client.Aquamarine;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Hooks right after Minecraft blits its main Framebuffer to the default window backbuffer (FBO 0).
 * At this exact point FBO 0 holds the complete 3D world + vanilla HUD, allowing BlurManager to
 * hardware-downsample and Gaussian-blur FBO 0 and Renderer to composite our custom OpenGL shaders
 * right before glfwSwapBuffers().
 */
@Mixin(Framebuffer.class)
public class FramebufferMixin {

    @Inject(method = "blitToScreen()V", at = @At("TAIL"))
    private void aquamarine$onPostBlitToScreen(CallbackInfo ci) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc == null || (Object) this != mc.getFramebuffer()) return;
        Aquamarine aq = Aquamarine.peek();
        if (aq != null && aq.isInitialized()) {
            aq.onRenderFrame();
        }
    }
}
