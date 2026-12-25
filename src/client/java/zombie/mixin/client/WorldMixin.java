package zombie.mixin.client;

import zombie.client.module.impl.visual.Ambience;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Ambience weather/time: the client world reports Ambience's forced rain, thunder and own time of day (former Weather module). */
@Mixin(World.class)
public abstract class WorldMixin {
    @Inject(method = "getRainGradient", at = @At("HEAD"), cancellable = true)
    private void zombie$rain(float delta, CallbackInfoReturnable<Float> cir) {
        if ((Object) this instanceof ClientWorld) {
            float rain = Ambience.weatherRainOverride();
            if (!Float.isNaN(rain)) {
                cir.setReturnValue(rain);
            }
        }
    }

    @Inject(method = "getThunderGradient", at = @At("HEAD"), cancellable = true)
    private void zombie$thunder(float delta, CallbackInfoReturnable<Float> cir) {
        if ((Object) this instanceof ClientWorld) {
            float thunder = Ambience.weatherThunderOverride();
            if (!Float.isNaN(thunder)) {
                cir.setReturnValue(thunder);
            }
        }
    }

    @Inject(method = "getTimeOfDay", at = @At("HEAD"), cancellable = true)
    private void zombie$time(CallbackInfoReturnable<Long> cir) {
        if ((Object) this instanceof ClientWorld) {
            long time = Ambience.ambienceTimeOverride();
            if (time >= 0L) {
                cir.setReturnValue(time);
            }
        }
    }
}
