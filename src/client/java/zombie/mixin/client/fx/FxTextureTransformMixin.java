package zombie.mixin.client.fx;

import zombie.client.module.impl.visual.Glint;
import net.minecraft.client.render.TextureTransform;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Glint: our own speed and pattern for the enchantment shimmer. */
@Mixin(TextureTransform.class)
public abstract class FxTextureTransformMixin {
    @Inject(method = "getGlintTransformation", at = @At("HEAD"), cancellable = true, require = 0)
    private static void zombie$glint(float scale, CallbackInfoReturnable<Matrix4f> cir) {
        Matrix4f m = Glint.transform(scale);
        if (m != null) {
            cir.setReturnValue(m);
        }
    }
}
