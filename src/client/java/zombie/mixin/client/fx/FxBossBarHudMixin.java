package zombie.mixin.client.fx;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.BossBarHud;
import net.minecraft.entity.boss.BossBar;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BossBarHud.class)
public abstract class FxBossBarHudMixin {
    /** FuckTrash: the bar line goes, the boss name above it is drawn separately and stays. */
    @Inject(method = "renderBossBar(Lnet/minecraft/client/gui/DrawContext;IILnet/minecraft/entity/boss/BossBar;)V",
            at = @At("HEAD"), cancellable = true)
    private void zombie$hideLine(DrawContext context, int x, int y, BossBar bossBar, CallbackInfo ci) {
        if (zombie.client.module.impl.render.FuckTrash.hideBossBar()) {
            ci.cancel();
        }
    }
}
