package net.minecraft.entity.ai.brain;

import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public class BlockPosLookTarget implements LookTarget {
	private BlockPos blockPos;
	private Vec3d pos;
	public BlockPosLookTarget(BlockPos blockPos) { throw new UnsupportedOperationException(); }
	public BlockPosLookTarget(Vec3d pos) { throw new UnsupportedOperationException(); }
	public Vec3d getPos() { throw new UnsupportedOperationException(); }
	public BlockPos getBlockPos() { throw new UnsupportedOperationException(); }
	public boolean isSeenBy(LivingEntity entity) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public BlockPosLookTarget() {}
}
