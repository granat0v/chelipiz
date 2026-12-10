package aquamarine.aquamarine2.mixin.client.fx;

import aquamarine.aquamarine2.client.module.impl.render.BetterMinecraft;
import aquamarine.aquamarine2.client.module.impl.visual.Glint;
import net.minecraft.client.render.RenderLayer;
import org.joml.Matrix4fc;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

import static org.lwjgl.opengl.GL11.GL_BLEND;
import static org.lwjgl.opengl.GL11.GL_DEPTH_TEST;
import static org.lwjgl.opengl.GL14.GL_CONSTANT_ALPHA;
import static org.lwjgl.opengl.GL14.GL_ONE_MINUS_CONSTANT_ALPHA;

/**
 * Glint: the colour of the enchantment shimmer through the colour modulator of its draw. BetterMinecraft: in F5 the
 * solid layers are drawn through walls - the depth test and the depth write are dropped and a constant-alpha blend
 * is forced, so a block between the camera and the player turns faint instead of hiding the view.
 */
@Mixin(RenderLayer.class)
public abstract class FxRenderLayerMixin {
    /** How faint a through-wall block is. */
    private static final float XRAY_ALPHA = 0.42f;

    @ModifyArgs(method = "draw", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/gl/DynamicUniforms;write(Lorg/joml/Matrix4fc;Lorg/joml/Vector4fc;Lorg/joml/Vector3fc;Lorg/joml/Matrix4fc;)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;"), require = 0)
    private void aquamarine$glintColour(Args args) {
        Vector4f colour = Glint.modulator(args.<Matrix4fc>get(3));
        if (colour != null) {
            args.set(1, colour);
        }
    }

    /** BetterMinecraft: never turn the depth test back on while the F5 x-ray is active. */
    @Redirect(method = "draw", at = @At(value = "INVOKE", target = "Lorg/lwjgl/opengl/GL11;glEnable(I)V"), require = 0)
    private void aquamarine$xrayNoDepth(int cap) {
        if (cap == GL_DEPTH_TEST && xray()) {
            return;
        }
        org.lwjgl.opengl.GL11.glEnable(cap);
    }

    /** BetterMinecraft: never write depth while the F5 x-ray is active, so the layers keep drawing over each other. */
    @Redirect(method = "draw", at = @At(value = "INVOKE", target = "Lorg/lwjgl/opengl/GL11;glDepthMask(Z)V"), require = 0)
    private void aquamarine$xrayNoWrite(boolean write) {
        if (xray()) {
            return;
        }
        org.lwjgl.opengl.GL11.glDepthMask(write);
    }

    /** BetterMinecraft: keep the blend on and force a constant alpha, so solid blocks turn translucent. */
    @Redirect(method = "draw", at = @At(value = "INVOKE", target = "Lorg/lwjgl/opengl/GL11;glDisable(I)V"), require = 0)
    private void aquamarine$xrayBlend(int cap) {
        if (cap == GL_BLEND && xray()) {
            org.lwjgl.opengl.GL11.glEnable(GL_BLEND);
            org.lwjgl.opengl.GL11.glBlendFunc(GL_CONSTANT_ALPHA, GL_ONE_MINUS_CONSTANT_ALPHA);
            org.lwjgl.opengl.GL14.glBlendColor(1f, 1f, 1f, XRAY_ALPHA);
            return;
        }
        org.lwjgl.opengl.GL11.glDisable(cap);
    }

    /** BetterMinecraft: the blend function may be reset for translucent layers; keep the constant alpha while active. */
    @Redirect(method = "draw", at = @At(value = "INVOKE", target = "Lorg/lwjgl/opengl/GL11;glBlendFunc(II)V"), require = 0)
    private void aquamarine$xrayBlendFunc(int s, int d) {
        if (xray()) {
            org.lwjgl.opengl.GL11.glBlendFunc(GL_CONSTANT_ALPHA, GL_ONE_MINUS_CONSTANT_ALPHA);
            return;
        }
        org.lwjgl.opengl.GL11.glBlendFunc(s, d);
    }

    private static boolean xray() {
        BetterMinecraft bm = BetterMinecraft.active();
        return bm != null && bm.xrayInF5();
    }
}
