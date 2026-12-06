package aquamarine.aquamarine2.mixin.client;

import aquamarine.aquamarine2.client.module.impl.Weather;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Weather: the client world reports the chosen rain, thunder and time of day. */
@Mixin(World.class)
public abstract class WorldMixin {
    @Inject(method = "getRainGradient", at = @At("HEAD"), cancellable = true)
    private void aquamarine$rain(float delta, CallbackInfoReturnable<Float> cir) {
        if ((Object) this instanceof ClientWorld) {
            float rain = Weather.rain();
            if (!Float.isNaN(rain)) {
                cir.setReturnValue(rain);
            }
        }
    }

    @Inject(method = "getThunderGradient", at = @At("HEAD"), cancellable = true)
    private void aquamarine$thunder(float delta, CallbackInfoReturnable<Float> cir) {
        if ((Object) this instanceof ClientWorld) {
            float thunder = Weather.thunder();
            if (!Float.isNaN(thunder)) {
                cir.setReturnValue(thunder);
            }
        }
    }

    @Inject(method = "getTimeOfDay", at = @At("HEAD"), cancellable = true)
    private void aquamarine$time(CallbackInfoReturnable<Long> cir) {
        if ((Object) this instanceof ClientWorld) {
            long time = Weather.timeOfDay();
            if (time >= 0L) {
                cir.setReturnValue(time);
            }
        }
    }
}
