package net.minecraft.client.network;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class ClientPlayerLikeState {
	private static double TELEPORT_THRESHOLD;
	private static float MOVEMENT_LERP_FACTOR;
	private Vec3d velocity;
	private float distanceMoved;
	private float lastDistanceMoved;
	private double x;
	private double y;
	private double z;
	private double lastX;
	private double lastY;
	private double lastZ;
	private float movement;
	private float lastMovement;
	public void tick(Vec3d pos, Vec3d velocity) { throw new UnsupportedOperationException(); }
	public void addDistanceMoved(float delta) { throw new UnsupportedOperationException(); }
	public Vec3d getVelocity() { throw new UnsupportedOperationException(); }
	public double lerpX(float tickProgress) { throw new UnsupportedOperationException(); }
	public double lerpY(float tickProgress) { throw new UnsupportedOperationException(); }
	public double lerpZ(float tickProgress) { throw new UnsupportedOperationException(); }
	public void tickMovement(float movement) { throw new UnsupportedOperationException(); }
	public void tickRiding() { throw new UnsupportedOperationException(); }
	public float lerpMovement(float tickProgress) { throw new UnsupportedOperationException(); }
	public float getReverseLerpedDistanceMoved(float tickProgress) { throw new UnsupportedOperationException(); }
	public float getLerpedDistanceMoved(float tickProgress) { throw new UnsupportedOperationException(); }
	private void setPos(Vec3d pos) { throw new UnsupportedOperationException(); }
}
