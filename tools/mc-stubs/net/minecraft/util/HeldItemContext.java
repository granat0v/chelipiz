package net.minecraft.util;

import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

public interface HeldItemContext {
	World getEntityWorld();
	Vec3d getEntityPos();
	float getBodyYaw();
	default LivingEntity getEntity() { throw new UnsupportedOperationException(); }
	static HeldItemContext offseted(HeldItemContext context, Vec3d offset) { throw new UnsupportedOperationException(); }
	record Offset(HeldItemContext owner, Vec3d offset) implements HeldItemContext {
		public World getEntityWorld() { throw new UnsupportedOperationException(); }
		public Vec3d getEntityPos() { throw new UnsupportedOperationException(); }
		public float getBodyYaw() { throw new UnsupportedOperationException(); }
		public LivingEntity getEntity() { throw new UnsupportedOperationException(); }
	}
}
