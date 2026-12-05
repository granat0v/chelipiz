package net.minecraft.entity.ai.control;

import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.math.MathHelper;

public class YawAdjustingLookControl extends LookControl {
	private static int ADDED_PITCH;
	private static int ADDED_YAW;
	private static float BODY_ADJUST_SPEED;
	private static float IDLE_PITCH_RETURN_SPEED;
	private int yawAdjustThreshold;
	public YawAdjustingLookControl(MobEntity entity, int yawAdjustThreshold) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public YawAdjustingLookControl() {}
}
