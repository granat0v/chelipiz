package zombie.mixin.client.fx;

import net.minecraft.client.render.fog.FogRenderer;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import zombie.client.module.impl.visual.Ambience;

import java.nio.ByteBuffer;

/** Unified fog hook driven by {@link Ambience} (replaces standalone CustomFog). */
@Mixin(FogRenderer.class)
public abstract class FxFogRendererMixin {
    private static final String WRITE = "applyFog(Ljava/nio/ByteBuffer;ILorg/joml/Vector4f;FFFFFF)V";

    @Inject(method = WRITE, at = @At("HEAD"))
    private void zombie$fogColor(ByteBuffer buffer, int pos, Vector4f color, float environmentalStart,
                                 float environmentalEnd, float renderDistanceStart, float renderDistanceEnd,
                                 float skyEnd, float cloudEnd, CallbackInfo ci) {
        zombie.client.render.fx.NightSkyPass.captureFog(environmentalEnd);
        Ambience amb = Ambience.active();
        if (amb != null && renderDistanceEnd < 1.0e30f) {
            amb.tintFog(color);
        }
        zombie.client.render.fx.AmbienceSkyPass.captureFogColor(color.x, color.y, color.z);
    }

    /** FuckTrash: weather / biome haze and the liquid fog pushed out of sight; also clears flat haze for volumetric shader fog. */
    @ModifyVariable(method = WRITE, at = @At("HEAD"), argsOnly = true, ordinal = 0)
    private float zombie$envStart(float value) {
        float v = zombie.client.module.impl.render.FuckTrash.environmentalFog(value);
        Ambience amb = Ambience.active();
        if (amb != null && amb.volumetricShaderOwnsFog() && v > 18f && v < 1.0e30f) {
            return v * 3.2f;
        }
        return v;
    }

    @ModifyVariable(method = WRITE, at = @At("HEAD"), argsOnly = true, ordinal = 1)
    private float zombie$envEnd(float value) {
        float v = zombie.client.module.impl.render.FuckTrash.environmentalFog(value);
        Ambience amb = Ambience.active();
        if (amb != null && amb.volumetricShaderOwnsFog() && v > 18f && v < 1.0e30f) {
            return v * 4.5f;
        }
        return v;
    }

    @ModifyVariable(method = WRITE, at = @At("HEAD"), argsOnly = true, ordinal = 2)
    private float zombie$fogStart(float value) {
        Ambience amb = Ambience.active();
        float v = amb == null ? value : amb.fogStart(vOr(value));
        return zombie.client.module.impl.render.FuckTrash.distanceFog(v);
    }

    @ModifyVariable(method = WRITE, at = @At("HEAD"), argsOnly = true, ordinal = 3)
    private float zombie$fogEnd(float value) {
        Ambience amb = Ambience.active();
        float v = amb == null ? value : amb.fogEnd(vOr(value));
        return zombie.client.module.impl.render.FuckTrash.distanceFog(v);
    }

    private static float vOr(float v) {
        return v;
    }
}
