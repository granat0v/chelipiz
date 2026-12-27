package zombie.mixin.client.fx;

import zombie.client.render.item.ItemPhysicState;
import net.minecraft.client.render.entity.state.ItemEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(ItemEntityRenderState.class)
public abstract class FxItemEntityRenderStateMixin implements ItemPhysicState {
    @Unique
    private boolean zombie$on;
    @Unique
    private float zombie$pitch;
    @Unique
    private float zombie$yaw;
    @Unique
    private float zombie$scale = 1f;

    @Override
    public void zombie$setPhysic(boolean on, float pitch, float yaw, float scale) {
        zombie$on = on;
        zombie$pitch = pitch;
        zombie$yaw = yaw;
        zombie$scale = scale;
    }

    @Override
    public boolean zombie$physic() {
        return zombie$on;
    }

    @Override
    public float zombie$pitch() {
        return zombie$pitch;
    }

    @Override
    public float zombie$yaw() {
        return zombie$yaw;
    }

    @Override
    public float zombie$scale() {
        return zombie$scale;
    }
}
