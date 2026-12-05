package net.minecraft.entity.ai.pathing;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.CampfireBlock;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.chunk.ChunkCache;

public abstract class PathNodeMaker {
	protected PathContext context;
	protected MobEntity entity;
	protected Int2ObjectMap<PathNode> pathNodeCache;
	protected int entityBlockXSize;
	protected int entityBlockYSize;
	protected int entityBlockZSize;
	protected boolean canEnterOpenDoors;
	protected boolean canOpenDoors;
	protected boolean canSwim;
	protected boolean canWalkOverFences;
	public void init(ChunkCache cachedWorld, MobEntity entity) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	protected PathNode getNode(BlockPos pos) { throw new UnsupportedOperationException(); }
	protected PathNode getNode(int x, int y, int z) { throw new UnsupportedOperationException(); }
	public abstract PathNode getStart();
	public abstract TargetPathNode getNode(double x, double y, double z);
	protected TargetPathNode createNode(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public abstract int getSuccessors(PathNode[] successors, PathNode node);
	public abstract PathNodeType getNodeType(PathContext context, int x, int y, int z, MobEntity mob);
	public abstract PathNodeType getDefaultNodeType(PathContext context, int x, int y, int z);
	public PathNodeType getDefaultNodeType(MobEntity entity, BlockPos pos) { throw new UnsupportedOperationException(); }
	public void setCanEnterOpenDoors(boolean canEnterOpenDoors) { throw new UnsupportedOperationException(); }
	public void setCanOpenDoors(boolean canOpenDoors) { throw new UnsupportedOperationException(); }
	public void setCanSwim(boolean canSwim) { throw new UnsupportedOperationException(); }
	public void setCanWalkOverFences(boolean canWalkOverFences) { throw new UnsupportedOperationException(); }
	public boolean canEnterOpenDoors() { throw new UnsupportedOperationException(); }
	public boolean canOpenDoors() { throw new UnsupportedOperationException(); }
	public boolean canSwim() { throw new UnsupportedOperationException(); }
	public boolean canWalkOverFences() { throw new UnsupportedOperationException(); }
	public static boolean isFireDamaging(BlockState state) { throw new UnsupportedOperationException(); }
}
