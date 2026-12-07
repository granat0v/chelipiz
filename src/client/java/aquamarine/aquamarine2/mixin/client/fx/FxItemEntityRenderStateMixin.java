package aquamarine.aquamarine2.mixin.client.fx;

import aquamarine.aquamarine2.client.render.item.ItemPhysicState;
import net.minecraft.client.render.entity.state.ItemEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(ItemEntityRenderState.class)
public abstract class FxItemEntityRenderStateMixin implements ItemPhysicState {
    @Unique
    private boolean aquamarine$on;
    @Unique
    private float aquamarine$pitch;
    @Unique
    private float aquamarine$yaw;
    @Unique
    private float aquamarine$scale = 1f;

    @Override
    public void aquamarine$setPhysic(boolean on, float pitch, float yaw, float scale) {
        aquamarine$on = on;
        aquamarine$pitch = pitch;
        aquamarine$yaw = yaw;
        aquamarine$scale = scale;
    }

    @Override
    public boolean aquamarine$physic() {
        return aquamarine$on;
    }

    @Override
    public float aquamarine$pitch() {
        return aquamarine$pitch;
    }

    @Override
    public float aquamarine$yaw() {
        return aquamarine$yaw;
    }

    @Override
    public float aquamarine$scale() {
        return aquamarine$scale;
    }
}
