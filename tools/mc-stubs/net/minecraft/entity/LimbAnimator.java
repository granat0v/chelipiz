package net.minecraft.entity;

import net.minecraft.util.math.MathHelper;

public class LimbAnimator {
	private static float LIMB_MOVING_THRESHOLD;
	private float lastSpeed;
	private float speed;
	private float animationProgress;
	private float timeScale;
	public void setSpeed(float speed) { throw new UnsupportedOperationException(); }
	public void updateLimbs(float targetSpeed, float speedChangeRate, float timeScale) { throw new UnsupportedOperationException(); }
	public void reset() { throw new UnsupportedOperationException(); }
	public float getSpeed() { throw new UnsupportedOperationException(); }
	public float getAmplitude(float tickProgress) { throw new UnsupportedOperationException(); }
	public float getAnimationProgress() { throw new UnsupportedOperationException(); }
	public float getAnimationProgress(float tickProgress) { throw new UnsupportedOperationException(); }
	public boolean isLimbMoving() { throw new UnsupportedOperationException(); }
}
