package net.minecraft.entity.ai.pathing;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class SwimNavigation extends EntityNavigation {
	private boolean canJumpOutOfWater;
	public SwimNavigation(MobEntity mobEntity, World world) { throw new UnsupportedOperationException(); }
	protected PathNodeNavigator createPathNodeNavigator(int range) { throw new UnsupportedOperationException(); }
	protected boolean isAtValidPosition() { throw new UnsupportedOperationException(); }
	protected Vec3d getPos() { throw new UnsupportedOperationException(); }
	protected double adjustTargetY(Vec3d pos) { throw new UnsupportedOperationException(); }
	protected boolean canPathDirectlyThrough(Vec3d origin, Vec3d target) { throw new UnsupportedOperationException(); }
	public boolean isValidPosition(BlockPos pos) { throw new UnsupportedOperationException(); }
	public void setCanSwim(boolean canSwim) { throw new UnsupportedOperationException(); }
	public boolean canControlOpeningDoors() { throw new UnsupportedOperationException(); }
	public SwimNavigation() {}
}
