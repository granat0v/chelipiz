package net.minecraft.entity.ai.goal;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.MovementType;
import net.minecraft.entity.ai.pathing.NavigationType;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.WorldView;
import java.util.EnumSet;

public class BreatheAirGoal extends Goal {
	private static int MIN_AIR_LEVEL;
	private PathAwareEntity mob;
	public BreatheAirGoal(PathAwareEntity mob) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	public boolean shouldContinue() { throw new UnsupportedOperationException(); }
	public boolean canStop() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	private void moveToAir() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private boolean isAirPos(WorldView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public BreatheAirGoal() {}
}
