package zombie.mixin.client;

import zombie.client.module.impl.AutoTool;
import zombie.client.module.impl.Criticals;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import zombie.client.hud.HudEvents;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Melee hits feed the island, the effects, the FakePlayer dummy and Criticals; block breaking feeds AutoTool. */
@Mixin(ClientPlayerInteractionManager.class)
public abstract class ClientPlayerInteractionManagerMixin {
    @Inject(method = "attackEntity", at = @At("HEAD"), cancellable = true)
    private void zombie$onAttack(PlayerEntity player, Entity target, CallbackInfo ci) {
        HudEvents.onAttack(target);
        zombie.client.render.fx.FxEvents.onAttack(target);
        // hits on the FakePlayer dummy stay on the client: the server has never heard of that entity id
        if (zombie.client.module.impl.combat.FakePlayer.attack(player, target)) {
            ci.cancel();
            return;
        }
        // Criticals may HOLD a manual hit (crit setup) — then the attack packet never leaves.
        if (!Criticals.beforeAttack(target)) {
            ci.cancel();
        }
    }

    @Inject(method = "attackBlock", at = @At("HEAD"))
    private void zombie$startMining(BlockPos pos, Direction direction, CallbackInfoReturnable<Boolean> cir) {
        AutoTool.onMine(pos);
    }

    @Inject(method = "updateBlockBreakingProgress", at = @At("HEAD"))
    private void zombie$keepMining(BlockPos pos, Direction direction, CallbackInfoReturnable<Boolean> cir) {
        AutoTool.onMine(pos);
    }
}
