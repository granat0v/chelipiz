package net.minecraft.entity.vehicle;

import net.minecraft.block.enums.RailShape;
import net.minecraft.entity.PositionInterpolator;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public abstract class MinecartController {
	protected AbstractMinecartEntity minecart;
	public MinecartController(AbstractMinecartEntity minecart) { throw new UnsupportedOperationException(); }
	public PositionInterpolator getInterpolator() { throw new UnsupportedOperationException(); }
	public void setLerpTargetVelocity(Vec3d velocity) { throw new UnsupportedOperationException(); }
	public abstract void tick();
	public World getWorld() { throw new UnsupportedOperationException(); }
	public abstract void moveOnRail(ServerWorld world);
	public abstract double moveAlongTrack(BlockPos blockPos, RailShape railShape, double remainingMovement);
	public abstract boolean handleCollision();
	public Vec3d getVelocity() { throw new UnsupportedOperationException(); }
	public void setVelocity(Vec3d velocity) { throw new UnsupportedOperationException(); }
	public void setVelocity(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public Vec3d getPos() { throw new UnsupportedOperationException(); }
	public double getX() { throw new UnsupportedOperationException(); }
	public double getY() { throw new UnsupportedOperationException(); }
	public double getZ() { throw new UnsupportedOperationException(); }
	public void setPos(Vec3d pos) { throw new UnsupportedOperationException(); }
	public void setPos(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public float getPitch() { throw new UnsupportedOperationException(); }
	public void setPitch(float pitch) { throw new UnsupportedOperationException(); }
	public float getYaw() { throw new UnsupportedOperationException(); }
	public void setYaw(float yaw) { throw new UnsupportedOperationException(); }
	public Direction getHorizontalFacing() { throw new UnsupportedOperationException(); }
	public Vec3d limitSpeed(Vec3d velocity) { throw new UnsupportedOperationException(); }
	public abstract double getMaxSpeed(ServerWorld world);
	public abstract double getSpeedRetention();
	public MinecartController() {}
}
