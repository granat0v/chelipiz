package aquamarine.aquamarine2.mixin.client.fx;

import aquamarine.aquamarine2.client.module.impl.visual.Glint;
import net.minecraft.client.render.RenderLayer;
import org.joml.Matrix4fc;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

/** Glint: the colour of the enchantment shimmer, through the colour modulator of its draw. */
@Mixin(RenderLayer.class)
public abstract class FxRenderLayerMixin {
    @ModifyArgs(method = "draw", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/gl/DynamicUniforms;write(Lorg/joml/Matrix4fc;Lorg/joml/Vector4fc;Lorg/joml/Vector3fc;Lorg/joml/Matrix4fc;)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;"), require = 0)
    private void aquamarine$glintColour(Args args) {
        Vector4f colour = Glint.modulator(args.<Matrix4fc>get(3));
        if (colour != null) {
            args.set(1, colour);
        }
    }
}
