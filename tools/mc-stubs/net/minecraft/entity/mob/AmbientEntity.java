package net.minecraft.entity.mob;

import net.minecraft.entity.EntityType;
import net.minecraft.world.World;

public abstract class AmbientEntity extends MobEntity {
	public AmbientEntity(EntityType<? extends AmbientEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public boolean canBeLeashed() { throw new UnsupportedOperationException(); }
	public AmbientEntity() {}
}
