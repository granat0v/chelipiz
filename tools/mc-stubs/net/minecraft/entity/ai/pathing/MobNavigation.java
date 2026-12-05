package net.minecraft.entity.ai.pathing;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.math.*;
import net.minecraft.world.World;
import net.minecraft.world.chunk.WorldChunk;

public class MobNavigation extends EntityNavigation {
	private boolean avoidSunlight;
	private boolean skipRetarget;
	public MobNavigation(MobEntity mobEntity, World world) { throw new UnsupportedOperationException(); }
	protected PathNodeNavigator createPathNodeNavigator(int range) { throw new UnsupportedOperationException(); }
	protected boolean isAtValidPosition() { throw new UnsupportedOperationException(); }
	protected Vec3d getPos() { throw new UnsupportedOperationException(); }
	public Path findPathTo(BlockPos target, int distance) { throw new UnsupportedOperationException(); }
	final BlockPos retargetToSolidBlock(WorldChunk chunk, BlockPos pos, int distance) { throw new UnsupportedOperationException(); }
	public Path findPathTo(Entity entity, int distance) { throw new UnsupportedOperationException(); }
	private int getPathfindingY() { throw new UnsupportedOperationException(); }
	protected void adjustPath() { throw new UnsupportedOperationException(); }
	public boolean canControlOpeningDoors() { throw new UnsupportedOperationException(); }
	protected boolean canWalkOnPath(PathNodeType pathType) { throw new UnsupportedOperationException(); }
	public void setAvoidSunlight(boolean avoidSunlight) { throw new UnsupportedOperationException(); }
	public void setCanWalkOverFences(boolean canWalkOverFences) { throw new UnsupportedOperationException(); }
	public void setSkipRetarget(boolean skipRetarget) { throw new UnsupportedOperationException(); }
	public MobNavigation() {}
}
