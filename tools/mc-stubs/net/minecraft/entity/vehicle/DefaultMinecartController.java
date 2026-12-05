package net.minecraft.entity.vehicle;

import com.mojang.datafixers.util.Pair;
import net.minecraft.block.AbstractRailBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.PoweredRailBlock;
import net.minecraft.block.enums.RailShape;
import net.minecraft.entity.Entity;
import net.minecraft.entity.MovementType;
import net.minecraft.entity.PositionInterpolator;
import net.minecraft.entity.passive.IronGolemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.*;
import org.jspecify.annotations.Nullable;
import java.util.List;

public class DefaultMinecartController extends MinecartController {
	private static double MIN_VELOCITY_THRESHOLD;
	private static double MAX_SPEED_NORMAL;
	private static double MAX_SPEED_IN_WATER;
	private static double COLLISION_BOX_EXPAND;
	private static double SLOPE_GRAVITY;
	private static double SLOPE_GRAVITY_IN_WATER_FACTOR;
	private static double BRAKE_STOP_THRESHOLD;
	private static double POWERED_RAIL_BOOST;
	private static double POWERED_RAIL_NUDGE;
	private static double PASSENGER_SLOWDOWN;
	private static double SPEED_RETENTION_WITH_PASSENGERS;
	private static double SPEED_RETENTION_EMPTY;
	private static double YAW_FLIP_THRESHOLD_LOW;
	private static double YAW_FLIP_THRESHOLD_HIGH;
	private static double MIN_MOVEMENT_SQ;
	private static double RAIL_SURFACE_OFFSET;
	private static double RAIL_AXIS_Y_SCALE;
	private PositionInterpolator interpolator;
	private Vec3d velocity;
	public DefaultMinecartController(AbstractMinecartEntity minecart) { throw new UnsupportedOperationException(); }
	public PositionInterpolator getInterpolator() { throw new UnsupportedOperationException(); }
	public void onLerp(PositionInterpolator interpolator) { throw new UnsupportedOperationException(); }
	public void setLerpTargetVelocity(Vec3d vec3d) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public void moveOnRail(ServerWorld world) { throw new UnsupportedOperationException(); }
	public Vec3d simulateMovement(double x, double y, double z, double movement) { throw new UnsupportedOperationException(); }
	public Vec3d snapPositionToRail(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public double moveAlongTrack(BlockPos blockPos, RailShape railShape, double remainingMovement) { throw new UnsupportedOperationException(); }
	public boolean handleCollision() { throw new UnsupportedOperationException(); }
	public Direction getHorizontalFacing() { throw new UnsupportedOperationException(); }
	public Vec3d limitSpeed(Vec3d velocity) { throw new UnsupportedOperationException(); }
	public double getMaxSpeed(ServerWorld world) { throw new UnsupportedOperationException(); }
	public double getSpeedRetention() { throw new UnsupportedOperationException(); }
	public DefaultMinecartController() {}
}
