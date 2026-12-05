package net.minecraft.world.entity;

import net.minecraft.entity.Entity;

public interface EntityChangeListener {
	public static final EntityChangeListener NONE = null;
	void updateEntityPosition();
	void remove(Entity.RemovalReason reason);
}
