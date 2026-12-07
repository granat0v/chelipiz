package aquamarine.aquamarine2.mixin.client.fx;

import aquamarine.aquamarine2.client.module.impl.render.ItemPhysic;
import aquamarine.aquamarine2.client.render.item.ItemPhysicState;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.ItemEntityRenderer;
import net.minecraft.client.render.entity.state.ItemEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.ItemEntity;
import net.minecraft.util.math.random.Random;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** ItemPhysic: dropped items tumble while they fly and lie flat on the ground. */
@Mixin(ItemEntityRenderer.class)
public abstract class FxItemEntityRendererMixin {
    @Shadow
    @Final
    private Random random;

    @Inject(method = "updateRenderState(Lnet/minecraft/entity/ItemEntity;Lnet/minecraft/client/render/entity/state/ItemEntityRenderState;F)V",
            at = @At("TAIL"))
    private void aquamarine$physicState(ItemEntity entity, ItemEntityRenderState state, float tickDelta,
                                        CallbackInfo ci) {
        ItemPhysic.update(entity, (ItemPhysicState) state, tickDelta);
    }

    @Inject(method = "render(Lnet/minecraft/client/render/entity/state/ItemEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/render/state/CameraRenderState;)V",
            at = @At("HEAD"), cancellable = true)
    private void aquamarine$physicRender(ItemEntityRenderState state, MatrixStack matrices,
                                         OrderedRenderCommandQueue queue, CameraRenderState camera, CallbackInfo ci) {
        if (((ItemPhysicState) state).aquamarine$physic() && ItemPhysic.render(state, matrices, queue, random)) {
            ci.cancel();
        }
    }
}
