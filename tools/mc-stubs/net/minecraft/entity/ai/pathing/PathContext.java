package net.minecraft.entity.ai.pathing;

import net.minecraft.block.BlockState;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.CollisionView;
import org.jspecify.annotations.Nullable;

public class PathContext {
	private CollisionView world;
	private PathNodeTypeCache nodeTypeCache;
	private BlockPos entityPos;
	private BlockPos.Mutable lastNodePos;
	public PathContext(CollisionView world, MobEntity entity) { throw new UnsupportedOperationException(); }
	public PathNodeType getNodeType(int x, int y, int z) { throw new UnsupportedOperationException(); }
	public BlockState getBlockState(BlockPos pos) { throw new UnsupportedOperationException(); }
	public CollisionView getWorld() { throw new UnsupportedOperationException(); }
	public BlockPos getEntityPos() { throw new UnsupportedOperationException(); }
	public PathContext() {}
}
