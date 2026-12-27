package zombie.mixin.client;

import net.minecraft.client.input.Input;
import net.minecraft.util.math.Vec2f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Gives the movement corrector access to the same vector vanilla uses for this tick's physics. */
@Mixin(Input.class)
public interface CombatInputAccessor {

    @Accessor("movementVector")
    void zombie$setMovementVector(Vec2f value);
}
