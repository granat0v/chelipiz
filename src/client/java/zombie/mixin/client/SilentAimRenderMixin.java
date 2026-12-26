package zombie.mixin.client;

import zombie.client.util.Rotations;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Silent rotations live in the packets only — the first-person camera never moves, by design.
 * So the local player's THIRD-PERSON model is drawn with the very look the packets carry: in F5
 * you see yourself aiming at the target (body and head turned on him), while your own view stays
 * exactly where you left it. Purely client-side drawing — nothing about the packets changes.
 */
@Mixin(EntityRenderer.class)
public abstract class SilentAimRenderMixin {
    @Inject(method = "getAndUpdateRenderState", at = @At("RETURN"))
    private void zombie$silentAim(Entity entity, float tickProgress, CallbackInfoReturnable<EntityRenderState> cir) {
        if (!(cir.getReturnValue() instanceof LivingEntityRenderState state)) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || entity != client.player) {
            return;
        }
        float[] look = Rotations.silentLook();
        if (look == null) {
            return;
        }
        state.bodyYaw = look[0];
        state.relativeHeadYaw = 0f; // head right with the body — the whole model faces the target
        state.pitch = look[1];
    }
}
