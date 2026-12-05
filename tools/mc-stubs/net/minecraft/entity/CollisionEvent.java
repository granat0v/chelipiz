package net.minecraft.entity;

import net.minecraft.block.AbstractFireBlock;
import java.util.function.Consumer;

public enum CollisionEvent {
	FREEZE, CLEAR_FREEZE, FIRE_IGNITE, LAVA_IGNITE, EXTINGUISH;
	CollisionEvent() {}
	private Consumer<Entity> action;
	CollisionEvent(Consumer<Entity> action) { throw new UnsupportedOperationException(); }
	public Consumer<Entity> getAction() { throw new UnsupportedOperationException(); }
}
