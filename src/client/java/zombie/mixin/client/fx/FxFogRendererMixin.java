package zombie.mixin.client.fx;

import zombie.client.module.impl.visual.CustomFog;
import net.minecraft.client.render.fog.FogRenderer;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.nio.ByteBuffer;

/** CustomFog: colour and distance of the world fog, written where the fog uniform buffer is filled. */
@Mixin(FogRenderer.class)
public abstract class FxFogRendererMixin {
    private static final String WRITE = "applyFog(Ljava/nio/ByteBuffer;ILorg/joml/Vector4f;FFFFFF)V";

    @Inject(method = WRITE, at = @At("HEAD"))
    private void zombie$fogColor(ByteBuffer buffer, int pos, Vector4f color, float environmentalStart,
                                     float environmentalEnd, float renderDistanceStart, float renderDistanceEnd,
                                     float skyEnd, float cloudEnd, CallbackInfo ci) {
        zombie.client.render.fx.NightSkyPass.captureFog(environmentalEnd);
        CustomFog module = CustomFog.active();
        if (module != null && renderDistanceEnd < 1.0e30f) {
            module.tint(color);
        }
        zombie.client.module.impl.visual.Ambience amb = zombie.client.module.impl.visual.Ambience.active();
        if (amb != null && renderDistanceEnd < 1.0e30f) {
            amb.tintFog(color, module != null);
        }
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
        CustomFog module = CustomFog.active();
        float v = module == null ? value : module.start(value);
        if (module == null) {
            zombie.client.module.impl.visual.Ambience amb = zombie.client.module.impl.visual.Ambience.active();
            if (amb != null) {
                v = amb.fogStart(v);
            }
        }
        return zombie.client.module.impl.render.FuckTrash.distanceFog(v);
    }

    @ModifyVariable(method = WRITE, at = @At("HEAD"), argsOnly = true, ordinal = 3)
    private float zombie$fogEnd(float value) {
        CustomFog module = CustomFog.active();
        float v = module == null ? value : module.end(value);
        if (module == null) {
            zombie.client.module.impl.visual.Ambience amb = zombie.client.module.impl.visual.Ambience.active();
            if (amb != null) {
                v = amb.fogEnd(v);
            }
        }
        return zombie.client.module.impl.render.FuckTrash.distanceFog(v);
    }
}
