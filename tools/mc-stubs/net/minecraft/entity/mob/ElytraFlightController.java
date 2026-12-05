package net.minecraft.entity.mob;

import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class ElytraFlightController {
	private static float WING_PITCH_IDLE;
	private static float WING_ROLL_IDLE;
	private float leftWingPitch;
	private float leftWingYaw;
	private float leftWingRoll;
	private float lastLeftWingPitch;
	private float lastLeftWingYaw;
	private float lastLeftWingRoll;
	private LivingEntity entity;
	public ElytraFlightController(LivingEntity entity) { throw new UnsupportedOperationException(); }
	public void update() { throw new UnsupportedOperationException(); }
	public float leftWingPitch(float tickProgress) { throw new UnsupportedOperationException(); }
	public float leftWingYaw(float tickProgress) { throw new UnsupportedOperationException(); }
	public float leftWingRoll(float tickProgress) { throw new UnsupportedOperationException(); }
	public ElytraFlightController() {}
}
