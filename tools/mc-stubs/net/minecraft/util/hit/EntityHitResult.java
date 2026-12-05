package net.minecraft.util.hit;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;

public class EntityHitResult extends HitResult {
	private Entity entity;
	public EntityHitResult(Entity entity) { throw new UnsupportedOperationException(); }
	public EntityHitResult(Entity entity, Vec3d pos) { throw new UnsupportedOperationException(); }
	public Entity getEntity() { throw new UnsupportedOperationException(); }
	public Type getType() { throw new UnsupportedOperationException(); }
	public EntityHitResult() {}
}
