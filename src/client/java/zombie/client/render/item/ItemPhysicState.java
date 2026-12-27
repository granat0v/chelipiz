package zombie.client.render.item;

/** Extra fields on Minecraft's item entity render state (added by a mixin), filled by {@code ItemPhysic}. */
public interface ItemPhysicState {
    void zombie$setPhysic(boolean on, float pitch, float yaw, float scale);

    boolean zombie$physic();

    float zombie$pitch();

    float zombie$yaw();

    float zombie$scale();
}
