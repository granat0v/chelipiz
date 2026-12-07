package aquamarine.aquamarine2.mixin.client.fx;

import net.minecraft.client.render.GameRenderer;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

/** HandChams draws the parts of the hand it does not change in a second hand pass. */
@Mixin(GameRenderer.class)
public interface FxGameRendererInvoker {
    @Invoker("renderHand")
    void aquamarine$renderHand(float tickProgress, boolean sleeping, Matrix4f positionMatrix);
}
