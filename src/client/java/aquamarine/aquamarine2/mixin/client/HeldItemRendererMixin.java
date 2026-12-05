package aquamarine.aquamarine2.mixin.client;

import aquamarine.aquamarine2.client.Aquamarine2Client;
import aquamarine.aquamarine2.client.module.modules.VisualModules;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HeldItemRenderer.class)
public abstract class HeldItemRendererMixin {
    @Inject(method = "renderFirstPersonItem", at = @At("HEAD"))
    private void aquamarine$transformHeldItem(
            AbstractClientPlayerEntity player, float tickProgress, float pitch,
            Hand hand, float swingProgress, ItemStack item, float equipProgress,
            MatrixStack matrices, OrderedRenderCommandQueue orderedRenderCommandQueue, int light,
            CallbackInfo ci
    ) {
        if (Aquamarine2Client.INSTANCE == null) return;
        VisualModules.ViewModelModule vm = Aquamarine2Client.INSTANCE.modules().viewModel;
        if (!vm.isEnabled()) return;

        if (hand == Hand.MAIN_HAND) {
            matrices.translate(vm.mainX.floatValue(), vm.mainY.floatValue(), vm.mainZ.floatValue());
        } else {
            matrices.translate(-vm.mainX.floatValue() * 0.6f, vm.offY.floatValue(), vm.mainZ.floatValue());
        }
        float s = vm.scale.floatValue();
        matrices.scale(s, s, s);
    }
}
