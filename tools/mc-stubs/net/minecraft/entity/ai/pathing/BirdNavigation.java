package net.minecraft.entity.ai.pathing;

import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class BirdNavigation extends EntityNavigation {
	public BirdNavigation(MobEntity mobEntity, World world) { throw new UnsupportedOperationException(); }
	protected PathNodeNavigator createPathNodeNavigator(int range) { throw new UnsupportedOperationException(); }
	protected boolean canPathDirectlyThrough(Vec3d origin, Vec3d target) { throw new UnsupportedOperationException(); }
	protected boolean isAtValidPosition() { throw new UnsupportedOperationException(); }
	protected Vec3d getPos() { throw new UnsupportedOperationException(); }
	public Path findPathTo(Entity entity, int distance) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public boolean isValidPosition(BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean canControlOpeningDoors() { throw new UnsupportedOperationException(); }
	public BirdNavigation() {}
}
