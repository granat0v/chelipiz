package net.minecraft.entity.ai.control;

import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.math.MathHelper;

public class AquaticMoveControl extends MoveControl {
	private static float MIN_ANGLE_FOR_SPEED_REDUCTION;
	private static float ANGLE_SPEED_REDUCTION_RANGE;
	private static float BUOYANCY_FORCE;
	private static float PITCH_ADJUST_SPEED;
	private int pitchChange;
	private int yawChange;
	private float speedInWater;
	private float speedInAir;
	private boolean buoyant;
	public AquaticMoveControl(MobEntity entity, int pitchChange, int yawChange, float speedInWater, float speedInAir, boolean buoyant) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private static float calculateSpeedFactor(float angleDiff) { throw new UnsupportedOperationException(); }
	public AquaticMoveControl() {}
}
