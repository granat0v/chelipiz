package net.minecraft.entity.ai.control;

import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.math.MathHelper;

public class BodyControl implements Control {
	private static int BODY_KEEP_UP_THRESHOLD;
	private static int ROTATE_BODY_START_TICK;
	private static int ROTATION_INCREMENTS;
	private MobEntity entity;
	private int bodyAdjustTicks;
	private float lastHeadYaw;
	public BodyControl(MobEntity entity) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private void keepUpBody() { throw new UnsupportedOperationException(); }
	private void keepUpHead() { throw new UnsupportedOperationException(); }
	private void slowlyAdjustBody() { throw new UnsupportedOperationException(); }
	private boolean isIndependent() { throw new UnsupportedOperationException(); }
	private boolean isMoving() { throw new UnsupportedOperationException(); }
	public BodyControl() {}
}
