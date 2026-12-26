package zombie.mixin.client.fx;

import net.minecraft.client.render.fog.FogRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.nio.ByteBuffer;

/** FuckTrash fog hooks: weather/biome haze trimming and distance fog shaping. */
@Mixin(FogRenderer.class)
public abstract class FxFogRendererMixin {
    private static final String WRITE = "applyFog(Ljava/nio/ByteBuffer;ILorg/joml/Vector4f;FFFFFF)V";

    /** Feeds the sky dome's horizon haze with the exact vanilla fog colour. */
    @Inject(method = WRITE, at = @At("HEAD"))
    private void zombie$fogColor(ByteBuffer buffer, int pos, Vector4f color, float environmentalStart,
                                 float environmentalEnd, float renderDistanceStart, float renderDistanceEnd,
                                 float skyEnd, float cloudEnd, CallbackInfo ci) {
        zombie.client.render.fx.AmbienceSkyPass.captureFogColor(color.x, color.y, color.z);
    }

    /** FuckTrash: weather / biome haze and the liquid fog pushed out of sight. */
    @ModifyVariable(method = WRITE, at = @At("HEAD"), argsOnly = true, ordinal = 0)
    private float zombie$envStart(float value) {
        return zombie.client.module.impl.render.FuckTrash.environmentalFog(value);
    }

    @ModifyVariable(method = WRITE, at = @At("HEAD"), argsOnly = true, ordinal = 1)
    private float zombie$envEnd(float value) {
        return zombie.client.module.impl.render.FuckTrash.environmentalFog(value);
    }

    @ModifyVariable(method = WRITE, at = @At("HEAD"), argsOnly = true, ordinal = 2)
    private float zombie$fogStart(float value) {
        return zombie.client.module.impl.render.FuckTrash.distanceFog(value);
    }

    @ModifyVariable(method = WRITE, at = @At("HEAD"), argsOnly = true, ordinal = 3)
    private float zombie$fogEnd(float value) {
        return zombie.client.module.impl.render.FuckTrash.distanceFog(value);
    }
}
