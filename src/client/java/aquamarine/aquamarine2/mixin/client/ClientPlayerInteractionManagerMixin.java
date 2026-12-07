package aquamarine.aquamarine2.mixin.client;

import aquamarine.aquamarine2.client.module.impl.AutoTool;
import aquamarine.aquamarine2.client.module.impl.Criticals;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import aquamarine.aquamarine2.client.hud.HudEvents;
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
    private void aquamarine$onAttack(PlayerEntity player, Entity target, CallbackInfo ci) {
        HudEvents.onAttack(target);
        aquamarine.aquamarine2.client.render.fx.FxEvents.onAttack(target);
        // hits on the FakePlayer dummy stay on the client: the server has never heard of that entity id
        if (aquamarine.aquamarine2.client.module.impl.combat.FakePlayer.attack(player, target)) {
            ci.cancel();
            return;
        }
        Criticals.beforeAttack(target);
    }

    @Inject(method = "attackBlock", at = @At("HEAD"))
    private void aquamarine$startMining(BlockPos pos, Direction direction, CallbackInfoReturnable<Boolean> cir) {
        AutoTool.onMine(pos);
    }

    @Inject(method = "updateBlockBreakingProgress", at = @At("HEAD"))
    private void aquamarine$keepMining(BlockPos pos, Direction direction, CallbackInfoReturnable<Boolean> cir) {
        AutoTool.onMine(pos);
    }
}
