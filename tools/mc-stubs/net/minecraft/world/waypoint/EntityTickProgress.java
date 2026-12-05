package net.minecraft.world.waypoint;

import net.minecraft.entity.Entity;

public interface EntityTickProgress {
	float getTickProgress(Entity entity);
}
