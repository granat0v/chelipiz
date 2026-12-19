package zombie.mixin.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import zombie.client.render.AquaRenderer;
import zombie.client.render.UiLayer;

/**
 * Gives every vanilla sub-screen (Options, Video, Sound, Controls, Language, Packs, Create/Edit World,
 * Disconnected, Connect, Stats, Advancements, etc.) the same living twilight PvZ lawn backdrop.
 */
@Mixin(Screen.class)
public abstract class PvzScreenThemeMixin {
    @Inject(method = "renderBackground", at = @At("HEAD"), cancellable = true)
    private void zombie$pvzSubscreenBg(DrawContext context, int mouseX, int mouseY, float deltaTicks, CallbackInfo ci) {
        Screen self = (Screen) (Object) this;
        if (self instanceof UiLayer || self instanceof HandledScreen<?>) {
            return;
        }
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.world != null) {
            // inside world: clean dark translucent emerald wash instead of plain gray
            context.fill(0, 0, context.getScaledWindowWidth(), context.getScaledWindowHeight(), 0x990A160E);
            ci.cancel();
            return;
        }
        AquaRenderer.queuePvzBackdrop();
        ci.cancel();
    }
}
