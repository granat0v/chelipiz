package zombie.mixin.client.fx;

import zombie.client.module.impl.render.CustomHand;
import zombie.client.module.impl.render.SwingAnimation;
import zombie.client.render.hand.HandChamsRenderer;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * First-person hand hooks.
 * <ul>
 *     <li>HandChams "Hand only" / "Items only": arms and items draw in separate passes.</li>
 *     <li>CustomHand: pose/scale/rotation, equip style, eat smoothing, hide offhand/empty.</li>
 *     <li>SwingAnimation: 16 custom swing animations and classic 1.8 sword-block stance.</li>
 * </ul>
 */
@Mixin(HeldItemRenderer.class)
public abstract class FxHeldItemRendererMixin {
    @Unique
    private static Hand zombie$hand = Hand.MAIN_HAND;
    @Unique
    private static ItemStack zombie$stack = ItemStack.EMPTY;
    @Unique
    private static boolean zombie$inItem;
    @Unique
    private static boolean zombie$customApplied;
    @Unique
    private static boolean zombie$inCustomSwing;
    @Unique
    private static boolean zombie$activeUse;
    @Unique
    private static float zombie$tickProgress;
    @Unique
    private static boolean zombie$armPushed;

    @Inject(method = "renderFirstPersonItem", at = @At("HEAD"), cancellable = true)
    private void zombie$beginFirstPersonItem(AbstractClientPlayerEntity player, float tickProgress, float pitch,
                                             Hand hand, float swingProgress, ItemStack item, float equipProgress,
                                             MatrixStack matrices, OrderedRenderCommandQueue queue, int light,
                                             CallbackInfo ci) {
        if (CustomHand.shouldHide(hand, item)) {
            zombie$inItem = false;
            zombie$stack = ItemStack.EMPTY;
            zombie$customApplied = false;
            ci.cancel();
            return;
        }
        zombie$hand = hand;
        zombie$stack = item;
        zombie$inItem = true;
        zombie$customApplied = false;
        zombie$tickProgress = tickProgress;
        zombie$activeUse = player.isUsingItem() && player.getItemUseTimeLeft() > 0 && player.getActiveHand() == hand;
    }

    @Inject(method = "renderFirstPersonItem", at = @At("RETURN"))
    private void zombie$endFirstPersonItem(AbstractClientPlayerEntity player, float tickProgress, float pitch,
                                           Hand hand, float swingProgress, ItemStack item, float equipProgress,
                                           MatrixStack matrices, OrderedRenderCommandQueue queue, int light,
                                           CallbackInfo ci) {
        zombie$inItem = false;
        zombie$stack = ItemStack.EMPTY;
        zombie$customApplied = false;
        zombie$activeUse = false;
    }

    @ModifyVariable(method = "applyEquipOffset", at = @At("HEAD"), argsOnly = true)
    private float zombie$adjustEquipOffset(float equipProgress) {
        return CustomHand.adjustEquip(equipProgress);
    }

    @Inject(method = "applyEquipOffset", at = @At("RETURN"))
    private void zombie$applyCustomHand(MatrixStack matrices, Arm arm, float equipProgress, CallbackInfo ci) {
        if (zombie$inItem && !zombie$customApplied) {
            zombie$customApplied = true;
            CustomHand.applyPose(matrices, zombie$hand, arm, zombie$stack, zombie$activeUse, zombie$tickProgress);
            SwingAnimation.applyIdleBlock(matrices, zombie$hand, arm, zombie$stack, zombie$activeUse);
        }
    }

    @Inject(method = "swingArm", at = @At("HEAD"), cancellable = true)
    private void zombie$swingArm(float swingProgress, MatrixStack matrices, int armX, Arm arm, CallbackInfo ci) {
        if (zombie$inCustomSwing) {
            return;
        }
        zombie$inCustomSwing = true;
        try {
            if (SwingAnimation.applySwing(matrices, zombie$hand, armX, arm, swingProgress, zombie$stack)) {
                ci.cancel();
            }
        } finally {
            zombie$inCustomSwing = false;
        }
    }

    @Inject(method = "applySwingOffset", at = @At("HEAD"), cancellable = true)
    private void zombie$swingOffset(MatrixStack matrices, Arm arm, float swingProgress, CallbackInfo ci) {
        if (zombie$inCustomSwing) {
            return;
        }
        zombie$inCustomSwing = true;
        try {
            if (SwingAnimation.applyArmSwing(matrices, zombie$hand, arm, swingProgress, zombie$stack)) {
                ci.cancel();
            }
        } finally {
            zombie$inCustomSwing = false;
        }
    }

    @Inject(method = "applyEatOrDrinkTransformation", at = @At("HEAD"), cancellable = true)
    private void zombie$eatTransform(MatrixStack matrices, float tickProgress, Arm arm,
                                     ItemStack stack, PlayerEntity player, CallbackInfo ci) {
        if (CustomHand.applyEat(matrices, tickProgress, arm, stack, player)) {
            ci.cancel();
        }
    }

    @Inject(method = "renderArmHoldingItem", at = @At("HEAD"), cancellable = true)
    private void zombie$armHoldingItem(MatrixStack matrices, OrderedRenderCommandQueue queue, int light,
                                       float equipProgress, float swingProgress, Arm arm, CallbackInfo ci) {
        zombie$armPushed = false;
        if (!HandChamsRenderer.drawArms()) {
            ci.cancel();
            return;
        }
        if (CustomHand.active() != null) {
            matrices.push();
            zombie$armPushed = true;
            CustomHand.applyArmPose(matrices, arm);
        }
    }

    @Inject(method = "renderArmHoldingItem", at = @At("RETURN"))
    private void zombie$armHoldingItemEnd(MatrixStack matrices, OrderedRenderCommandQueue queue, int light,
                                          float equipProgress, float swingProgress, Arm arm, CallbackInfo ci) {
        if (zombie$armPushed) {
            zombie$armPushed = false;
            matrices.pop();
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
