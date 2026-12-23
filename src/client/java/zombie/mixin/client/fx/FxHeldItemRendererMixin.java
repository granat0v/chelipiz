package zombie.mixin.client.fx;

import zombie.client.render.hand.HandChamsRenderer;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * First-person hand hooks.
 * <ul>
 *     <li>HandChams "Hand only" / "Items only": the arms and the items are drawn in separate passes, so the effect
 *     only reaches the chosen part.</li>
 * </ul>
 */
@Mixin(HeldItemRenderer.class)
public abstract class FxHeldItemRendererMixin {
    @Inject(method = "renderArmHoldingItem", at = @At("HEAD"), cancellable = true)
    private void zombie$armHoldingItem(MatrixStack matrices, OrderedRenderCommandQueue queue, int light,
                                           float equipProgress, float swingProgress, Arm arm, CallbackInfo ci) {
        if (!HandChamsRenderer.drawArms()) {
            ci.cancel();
        }
    }

    @Inject(method = "renderArm", at = @At("HEAD"), cancellable = true)
    private void zombie$arm(MatrixStack matrices, OrderedRenderCommandQueue queue, int light, Arm arm,
                                CallbackInfo ci) {
        if (!HandChamsRenderer.drawArms()) {
            ci.cancel();
        }
    }

    @Inject(method = "renderFirstPersonMap", at = @At("HEAD"), cancellable = true)
    private void zombie$map(MatrixStack matrices, OrderedRenderCommandQueue queue, int light, ItemStack stack,
                                CallbackInfo ci) {
        if (!HandChamsRenderer.drawItems()) {
            ci.cancel();
        }
    }

    @Inject(method = "renderItem(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/item/ItemStack;"
            + "Lnet/minecraft/item/ItemDisplayContext;Lnet/minecraft/client/util/math/MatrixStack;"
            + "Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;I)V",
            at = @At("HEAD"), cancellable = true)
    private void zombie$item(LivingEntity entity, ItemStack stack, ItemDisplayContext context,
                                 MatrixStack matrices, OrderedRenderCommandQueue queue, int light, CallbackInfo ci) {
        zombie.client.replay.ReplayRenderer.captureHeldItemRenderer((HeldItemRenderer) (Object) this);
        if (!HandChamsRenderer.drawItems()) {
            ci.cancel();
        }
    }
}
