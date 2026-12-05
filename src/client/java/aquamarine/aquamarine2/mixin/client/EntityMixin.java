package aquamarine.aquamarine2.mixin.client;

import aquamarine.aquamarine2.client.Aquamarine2Client;
import aquamarine.aquamarine2.client.module.modules.PlayerModules;
import aquamarine.aquamarine2.client.module.modules.VisualModules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public abstract class EntityMixin {
    @Inject(method = "getTeamColorValue", at = @At("HEAD"), cancellable = true)
    private void aquamarine$onGetTeamColorValue(CallbackInfoReturnable<Integer> cir) {
        if (Aquamarine2Client.INSTANCE == null) return;
        Entity self = (Entity) (Object) this;
        VisualModules.EntityEspModule esp = Aquamarine2Client.INSTANCE.modules().entityEsp;
        if (esp.shouldHighlight(self)) {
            cir.setReturnValue(esp.resolveColor(self, Aquamarine2Client.INSTANCE.themes().getActiveTheme()));
        }
    }

    @Inject(method = "changeLookDirection", at = @At("HEAD"), cancellable = true)
    private void aquamarine$onChangeLookDirection(double cursorDeltaX, double cursorDeltaY, CallbackInfo ci) {
        if (Aquamarine2Client.INSTANCE == null) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        if ((Object) this == mc.player) {
            PlayerModules.FreelookModule freelook = Aquamarine2Client.INSTANCE.modules().freelook;
            if (freelook.isEnabled()) {
                freelook.consumeMouseDelta(cursorDeltaX, cursorDeltaY);
                ci.cancel();
            }
        }
    }
}
