package aquamarine.aquamarine2.client.render.item;

/** Extra fields on Minecraft's item entity render state (added by a mixin), filled by {@code ItemPhysic}. */
public interface ItemPhysicState {
    void aquamarine$setPhysic(boolean on, float pitch, float yaw, float scale);

    boolean aquamarine$physic();

    float aquamarine$pitch();

    float aquamarine$yaw();

    float aquamarine$scale();
}
