package net.minecraft.entity.ai.brain;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import java.util.Optional;

public class EntityLookTarget implements LookTarget {
	private Entity entity;
	private boolean useEyeHeight;
	private boolean blockPosAtEye;
	public EntityLookTarget(Entity entity, boolean useEyeHeight) { throw new UnsupportedOperationException(); }
	public EntityLookTarget(Entity entity, boolean useEyeHeight, boolean blockPosAtEye) { throw new UnsupportedOperationException(); }
	public Vec3d getPos() { throw new UnsupportedOperationException(); }
	public BlockPos getBlockPos() { throw new UnsupportedOperationException(); }
	public boolean isSeenBy(LivingEntity observer) { throw new UnsupportedOperationException(); }
	public Entity getEntity() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public EntityLookTarget() {}
}
