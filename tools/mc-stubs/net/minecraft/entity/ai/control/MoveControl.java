package net.minecraft.entity.ai.control;

import net.minecraft.block.BlockState;
import net.minecraft.entity.ai.pathing.EntityNavigation;
import net.minecraft.entity.ai.pathing.PathNodeMaker;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.shape.VoxelShape;

public class MoveControl implements Control {
	public static float MIN_SPEED_THRESHOLD;
	public static float REACHED_DESTINATION_DISTANCE_SQUARED;
	private static double STRAFE_SPEED;
	protected static int MAX_TURN_DEGREES;
	protected MobEntity entity;
	protected double targetX;
	protected double targetY;
	protected double targetZ;
	protected double speed;
	protected float forwardMovement;
	protected float sidewaysMovement;
	protected MoveControl.State state;
	public MoveControl(MobEntity entity) { throw new UnsupportedOperationException(); }
	public boolean isMoving() { throw new UnsupportedOperationException(); }
	public double getSpeed() { throw new UnsupportedOperationException(); }
	public void moveTo(double x, double y, double z, double speed) { throw new UnsupportedOperationException(); }
	public void strafeTo(float forward, float sideways) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private void tickStrafe() { throw new UnsupportedOperationException(); }
	private void tickMoveTo() { throw new UnsupportedOperationException(); }
	private void tickJumping() { throw new UnsupportedOperationException(); }
	private boolean isPosWalkable(float x, float z) { throw new UnsupportedOperationException(); }
	protected float wrapDegrees(float from, float to, float max) { throw new UnsupportedOperationException(); }
	public double getTargetX() { throw new UnsupportedOperationException(); }
	public double getTargetY() { throw new UnsupportedOperationException(); }
	public double getTargetZ() { throw new UnsupportedOperationException(); }
	public void setWaiting() { throw new UnsupportedOperationException(); }
	protected enum State {
		WAIT, MOVE_TO, STRAFE, JUMPING;
	}
	public MoveControl() {}
}
