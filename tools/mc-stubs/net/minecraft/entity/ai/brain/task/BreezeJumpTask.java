package net.minecraft.entity.ai.brain.task;

import com.google.common.annotations.VisibleForTesting;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.command.argument.EntityAnchorArgumentType;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.BreezeEntity;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Unit;
import net.minecraft.util.Util;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.LongJumpUtil;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.RaycastContext;
import org.jspecify.annotations.Nullable;
import java.util.Map;
import java.util.Optional;

public class BreezeJumpTask extends MultiTickTask<BreezeEntity> {
	private static int REQUIRED_SPACE_ABOVE;
	private static int JUMP_COOLDOWN_EXPIRY;
	private static int JUMP_COOLDOWN_EXPIRY_WHEN_HURT;
	private static int JUMP_INHALING_EXPIRY;
	private static float MAX_JUMP_RANGE;
	private static float MAX_JUMP_VELOCITY;
	private static float FOLLOW_RANGE_MULTIPLIER_FOR_VELOCITY;
	private static long SHOOT_AFTER_JUMP_EXPIRY;
	private static double RAYCAST_VERTICAL_REACH;
	private static float MIN_ATTACK_DISTANCE;
	private static int MAX_RUN_TIME;
	private static ObjectArrayList<Integer> POSSIBLE_JUMP_ANGLES;
	public BreezeJumpTask() { throw new UnsupportedOperationException(); }
	public static boolean shouldJump(ServerWorld world, BreezeEntity breeze) { throw new UnsupportedOperationException(); }
	protected boolean shouldRun(ServerWorld world, BreezeEntity entity) { throw new UnsupportedOperationException(); }
	protected boolean shouldKeepRunning(ServerWorld world, BreezeEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void run(ServerWorld world, BreezeEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void keepRunning(ServerWorld world, BreezeEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void finishRunning(ServerWorld world, BreezeEntity entity, long time) { throw new UnsupportedOperationException(); }
	private static boolean shouldStopInhalingPose(BreezeEntity breeze) { throw new UnsupportedOperationException(); }
	private static boolean shouldStopLongJumpingPose(BreezeEntity breeze) { throw new UnsupportedOperationException(); }
	private static BlockPos getPosToJumpTo(LivingEntity breeze, Vec3d pos) { throw new UnsupportedOperationException(); }
	private static boolean isTargetOutOfRange(BreezeEntity breeze, LivingEntity target) { throw new UnsupportedOperationException(); }
	private static boolean isTargetTooClose(BreezeEntity breeze, LivingEntity target) { throw new UnsupportedOperationException(); }
	private static boolean hasRoomToJump(ServerWorld world, BreezeEntity breeze) { throw new UnsupportedOperationException(); }
	private static Optional<Vec3d> getJumpingVelocity(BreezeEntity breeze, Random random, Vec3d jumpTarget) { throw new UnsupportedOperationException(); }
}
