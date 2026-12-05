package net.minecraft.util.hit;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;

public abstract class HitResult {
	protected Vec3d pos;
	public HitResult(Vec3d pos) { throw new UnsupportedOperationException(); }
	public abstract Type getType();
	public Vec3d getPos() { throw new UnsupportedOperationException(); }
	public double squaredDistanceTo(Entity entity) { throw new UnsupportedOperationException(); }
	public enum Type {
		MISS, BLOCK, ENTITY;
	}
	public HitResult() {}
}
