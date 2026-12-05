package net.minecraft.entity.ai.control;

import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import java.util.Optional;

public class LookControl implements Control {
	private static float RETURN_TO_BODY_SPEED;
	private static float LOOK_EPSILON;
	private static int LOOK_TIMER_RESET;
	protected MobEntity entity;
	protected float maxYawChange;
	protected float maxPitchChange;
	protected int lookAtTimer;
	protected double x;
	protected double y;
	protected double z;
	public LookControl(MobEntity entity) { throw new UnsupportedOperationException(); }
	public void lookAt(Vec3d direction) { throw new UnsupportedOperationException(); }
	public void lookAt(Entity target) { throw new UnsupportedOperationException(); }
	public void lookAt(Entity target, float maxYawChange, float maxPitchChange) { throw new UnsupportedOperationException(); }
	public void lookAt(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public void lookAt(double x, double y, double z, float maxYawChange, float maxPitchChange) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	protected void clampHeadYaw() { throw new UnsupportedOperationException(); }
	protected boolean shouldStayHorizontal() { throw new UnsupportedOperationException(); }
	public boolean isLookingAtSpecificPosition() { throw new UnsupportedOperationException(); }
	public double getLookX() { throw new UnsupportedOperationException(); }
	public double getLookY() { throw new UnsupportedOperationException(); }
	public double getLookZ() { throw new UnsupportedOperationException(); }
	protected Optional<Float> getTargetPitch() { throw new UnsupportedOperationException(); }
	protected Optional<Float> getTargetYaw() { throw new UnsupportedOperationException(); }
	public LookControl() {}
}
