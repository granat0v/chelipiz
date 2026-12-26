package zombie.mixin.client;

import zombie.client.module.impl.Timer;
import it.unimi.dsi.fastutil.floats.FloatUnaryOperator;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/** Timer: a shorter tick length makes the client run more ticks per second. */
@Mixin(RenderTickCounter.Dynamic.class)
public abstract class RenderTickCounterMixin {
    @Redirect(method = "beginRenderTick(J)I", at = @At(value = "INVOKE",
            target = "Lit/unimi/dsi/fastutil/floats/FloatUnaryOperator;apply(F)F"))
    private float zombie$timer(FloatUnaryOperator operator, float msPerTick) {
        return operator.apply(msPerTick) / Timer.factor();
    }
}
