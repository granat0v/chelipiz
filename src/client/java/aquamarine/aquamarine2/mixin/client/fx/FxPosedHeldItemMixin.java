package aquamarine.aquamarine2.mixin.client.fx;

import aquamarine.aquamarine2.client.module.impl.visual.KillPoses;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.feature.HeldItemFeatureRenderer;
import net.minecraft.client.render.entity.state.ArmedEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Harakiri: the blade in the fists turns from pointing ahead to pointing at the belly. */
@Mixin(HeldItemFeatureRenderer.class)
public abstract class FxPosedHeldItemMixin {
    @Inject(method = "renderItem", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/util/math/MatrixStack;multiply(Lorg/joml/Quaternionfc;)V", ordinal = 0))
    private void aquamarine$turnBlade(ArmedEntityRenderState state, ItemRenderState itemState, ItemStack stack,
                                      Arm arm, MatrixStack matrices, OrderedRenderCommandQueue queue, int light,
                                      CallbackInfo ci) {
        KillPoses.Body body = KillPoses.posed(state);
        if (body != null) {
            KillPoses.applyItem(matrices, body, arm);
        }
    }
}
