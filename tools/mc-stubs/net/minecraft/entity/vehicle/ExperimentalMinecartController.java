package net.minecraft.entity.vehicle;

import com.mojang.datafixers.util.Pair;
import io.netty.buffer.ByteBuf;
import net.minecraft.block.AbstractRailBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.PoweredRailBlock;
import net.minecraft.block.enums.RailShape;
import net.minecraft.entity.Entity;
import net.minecraft.entity.MovementType;
import net.minecraft.entity.passive.IronGolemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.*;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import java.util.LinkedList;
import java.util.List;

public class ExperimentalMinecartController extends MinecartController {
	public static int REFRESH_FREQUENCY;
	public static double RAIL_VERTICAL_OFFSET;
	public static double MIN_VELOCITY_SQUARED_THRESHOLD;
	private static double MIN_VELOCITY_LENGTH;
	private static double PLAYER_INPUT_SPEED_THRESHOLD;
	private static double PLAYER_INPUT_NUDGE;
	private static double POWERED_RAIL_BOOST;
	private static double POWERED_RAIL_LAUNCH;
	private static double POWERED_RAIL_STOP_THRESHOLD;
	private static double BRAKE_STOP_THRESHOLD;
	private static double SLOPE_GRAVITY_BASE;
	private static double SLOPE_GRAVITY_SPEED_FACTOR;
	private static double SLOPE_GRAVITY_WATER_FACTOR;
	private static double YAW_FLIP_RANGE_LOW;
	private static double YAW_FLIP_RANGE_HIGH;
	private static double COLLISION_BOX_EXPAND_PICKUP;
	private static double COLLISION_BOX_EXPAND_PUSH;
	private static float PITCH_LERP_FACTOR;
	private static float LERP_STEPS_TOTAL;
	private InterpolatedStep lastReturnedInterpolatedStep;
	private int lastQueriedTicksToNextRefresh;
	private float lastQueriedTickProgress;
	private int ticksToNextRefresh;
	public List<Step> stagingLerpSteps;
	public List<Step> currentLerpSteps;
	public double totalWeight;
	public Step initialStep;
	public ExperimentalMinecartController(AbstractMinecartEntity minecart) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private void tickClient() { throw new UnsupportedOperationException(); }
	public void setInitialStep() { throw new UnsupportedOperationException(); }
	public boolean hasCurrentLerpSteps() { throw new UnsupportedOperationException(); }
	public float getLerpedPitch(float tickProgress) { throw new UnsupportedOperationException(); }
	public float getLerpedYaw(float tickProgress) { throw new UnsupportedOperationException(); }
	public Vec3d getLerpedPosition(float tickProgress) { throw new UnsupportedOperationException(); }
	public Vec3d getLerpedVelocity(float tickProgress) { throw new UnsupportedOperationException(); }
	private InterpolatedStep getLerpedStep(float tickProgress) { throw new UnsupportedOperationException(); }
	public void adjustToRail(BlockPos pos, BlockState blockState, boolean ignoreWeight) { throw new UnsupportedOperationException(); }
	private void setAngles(float yaw, float pitch) { throw new UnsupportedOperationException(); }
	public void moveOnRail(ServerWorld world) { throw new UnsupportedOperationException(); }
	private Vec3d calcNewHorizontalVelocity(ServerWorld world, Vec3d horizontalVelocity, MoveIteration iteration, BlockPos pos, BlockState railState, RailShape railShape) { throw new UnsupportedOperationException(); }
	private Vec3d applySlopeVelocity(Vec3d horizontalVelocity, RailShape railShape) { throw new UnsupportedOperationException(); }
	private Vec3d applyInitialVelocity(Vec3d horizontalVelocity) { throw new UnsupportedOperationException(); }
	private Vec3d decelerateFromPoweredRail(Vec3d velocity, BlockState railState) { throw new UnsupportedOperationException(); }
	private Vec3d accelerateFromPoweredRail(Vec3d velocity, BlockPos railPos, BlockState railState) { throw new UnsupportedOperationException(); }
	public double moveAlongTrack(BlockPos blockPos, RailShape railShape, double remainingMovement) { throw new UnsupportedOperationException(); }
	private boolean restOnVShapedTrack(RailShape currentShape, RailShape newShape) { throw new UnsupportedOperationException(); }
	public double getMaxSpeed(ServerWorld world) { throw new UnsupportedOperationException(); }
	private boolean ascends(Vec3d velocity, RailShape railShape) { throw new UnsupportedOperationException(); }
	public double getSpeedRetention() { throw new UnsupportedOperationException(); }
	public boolean handleCollision() { throw new UnsupportedOperationException(); }
	public boolean pickUpEntities(Box box) { throw new UnsupportedOperationException(); }
	public boolean pushAwayFromEntities(Box box) { throw new UnsupportedOperationException(); }
	record InterpolatedStep(float partialTicksInStep, Step currentStep, Step previousStep) {
	}
	static class MoveIteration {
		public double remainingMovement;
		public boolean initial;
		public boolean slopeVelocityApplied;
		public boolean decelerated;
		public boolean accelerated;
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
	}
	public record Step(Vec3d position, Vec3d movement, float yRot, float xRot, float weight) {
		public static PacketCodec<ByteBuf, Step> PACKET_CODEC;
		public static Step ZERO;
	}
	public ExperimentalMinecartController() {}
}
