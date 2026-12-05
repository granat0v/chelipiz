package net.minecraft.entity.ai.goal;

import net.minecraft.entity.passive.DolphinEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class DolphinJumpGoal extends DiveJumpingGoal {
	private static int[] OFFSET_MULTIPLIERS;
	private static float JUMP_HORIZONTAL_IMPULSE;
	private static float JUMP_VERTICAL_IMPULSE;
	private static float PITCH_LERP_SPEED;
	private static float MIN_VELOCITY_SQ;
	private static float PITCH_LEVEL_THRESHOLD;
	private static double MIN_SPEED;
	private DolphinEntity dolphin;
	private int chance;
	private boolean inWater;
	public DolphinJumpGoal(DolphinEntity dolphin, int chance) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	private boolean isWater(BlockPos pos, int offsetX, int offsetZ, int multiplier) { throw new UnsupportedOperationException(); }
	private boolean isAirAbove(BlockPos pos, int offsetX, int offsetZ, int multiplier) { throw new UnsupportedOperationException(); }
	public boolean shouldContinue() { throw new UnsupportedOperationException(); }
	public boolean canStop() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public DolphinJumpGoal() {}
}
