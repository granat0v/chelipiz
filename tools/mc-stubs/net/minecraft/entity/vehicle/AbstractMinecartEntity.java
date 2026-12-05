package net.minecraft.entity.vehicle;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.mojang.datafixers.util.Pair;
import net.minecraft.block.AbstractRailBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.PoweredRailBlock;
import net.minecraft.block.enums.RailShape;
import net.minecraft.entity.*;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.entity.passive.WanderingTraderEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.Util;
import net.minecraft.util.math.*;
import net.minecraft.world.BlockLocating;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.util.Map;
import java.util.Optional;

public abstract class AbstractMinecartEntity extends VehicleEntity {
	private static Vec3d VILLAGER_PASSENGER_ATTACHMENT_POS;
	private static TrackedData<Optional<BlockState>> CUSTOM_BLOCK_STATE;
	private static TrackedData<Integer> BLOCK_OFFSET;
	private static ImmutableMap<EntityPose, ImmutableList<Integer>> DISMOUNT_FREE_Y_SPACES_NEEDED;
	protected static float VELOCITY_SLOWDOWN_MULTIPLIER;
	private static int DEFAULT_BLOCK_OFFSET;
	private static double PUSH_SCALE;
	private static double PUSH_HALF;
	private static double PUSH_MIN_DIST_SQ;
	private static double PUSH_ENTITY_FRACTION;
	private static double PUSH_ALIGNMENT_THRESHOLD;
	private static double FALL_DISTANCE_LAVA_FACTOR;
	private static double ADJUSTED_Y_OFFSET;
	private static double ADJUSTED_Y_EPSILON;
	private static Map<RailShape, Pair<Vec3i, Vec3i>> ADJACENT_RAIL_POSITIONS_BY_SHAPE;
	private boolean onRail;
	private boolean yawFlipped;
	private MinecartController controller;
	public AbstractMinecartEntity(EntityType<?> entityType, World world) { throw new UnsupportedOperationException(); }
	public AbstractMinecartEntity(EntityType<?> type, World world, double x, double y, double z) { throw new UnsupportedOperationException(); }
	public void initPosition(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public static <T extends AbstractMinecartEntity>T create(World world, double x, double y, double z, EntityType<T> type, SpawnReason reason, ItemStack stack, PlayerEntity player) { throw new UnsupportedOperationException(); }
	public MinecartController getController() { throw new UnsupportedOperationException(); }
	protected Entity.MoveEffect getMoveEffect() { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public boolean collidesWith(Entity other) { throw new UnsupportedOperationException(); }
	public boolean isPushable() { throw new UnsupportedOperationException(); }
	public Vec3d positionInPortal(Direction.Axis portalAxis, BlockLocating.Rectangle portalRect) { throw new UnsupportedOperationException(); }
	protected Vec3d getPassengerAttachmentPos(Entity passenger, EntityDimensions dimensions, float scaleFactor) { throw new UnsupportedOperationException(); }
	public Vec3d updatePassengerForDismount(LivingEntity passenger) { throw new UnsupportedOperationException(); }
	protected float getVelocityMultiplier() { throw new UnsupportedOperationException(); }
	public void animateDamage(float yaw) { throw new UnsupportedOperationException(); }
	public boolean canHit() { throw new UnsupportedOperationException(); }
	public static Pair<Vec3i, Vec3i> getAdjacentRailPositionsByShape(RailShape shape) { throw new UnsupportedOperationException(); }
	public Direction getMovementDirection() { throw new UnsupportedOperationException(); }
	protected double getGravity() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public boolean isFirstUpdate() { throw new UnsupportedOperationException(); }
	public BlockPos getRailOrMinecartPos() { throw new UnsupportedOperationException(); }
	protected double getMaxSpeed(ServerWorld world) { throw new UnsupportedOperationException(); }
	public void onActivatorRail(ServerWorld serverWorld, int x, int y, int z, boolean powered) { throw new UnsupportedOperationException(); }
	public void lerpPosAndRotation(int step, double x, double y, double z, double yaw, double pitch) { throw new UnsupportedOperationException(); }
	public void applyGravity() { throw new UnsupportedOperationException(); }
	public void refreshPosition() { throw new UnsupportedOperationException(); }
	public boolean updateWaterState() { throw new UnsupportedOperationException(); }
	public Vec3d getMovement() { throw new UnsupportedOperationException(); }
	public PositionInterpolator getInterpolator() { throw new UnsupportedOperationException(); }
	public void onSpawnPacket(EntitySpawnS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void setVelocityClient(Vec3d clientVelocity) { throw new UnsupportedOperationException(); }
	protected void moveOnRail(ServerWorld world) { throw new UnsupportedOperationException(); }
	protected void moveOffRail(ServerWorld world) { throw new UnsupportedOperationException(); }
	protected double moveAlongTrack(BlockPos pos, RailShape shape, double remainingMovement) { throw new UnsupportedOperationException(); }
	public void move(MovementType type, Vec3d movement) { throw new UnsupportedOperationException(); }
	public void tickBlockCollision() { throw new UnsupportedOperationException(); }
	public boolean isOnRail() { throw new UnsupportedOperationException(); }
	public void setOnRail(boolean onRail) { throw new UnsupportedOperationException(); }
	public boolean isYawFlipped() { throw new UnsupportedOperationException(); }
	public void setYawFlipped(boolean yawFlipped) { throw new UnsupportedOperationException(); }
	public Vec3d getLaunchDirection(BlockPos railPos) { throw new UnsupportedOperationException(); }
	public boolean willHitBlockAt(BlockPos pos) { throw new UnsupportedOperationException(); }
	protected Vec3d applySlowdown(Vec3d velocity) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	public void pushAwayFrom(Entity entity) { throw new UnsupportedOperationException(); }
	private void pushAwayFromMinecart(AbstractMinecartEntity other, double xDiff, double zDiff) { throw new UnsupportedOperationException(); }
	public BlockState getContainedBlock() { throw new UnsupportedOperationException(); }
	private Optional<BlockState> getCustomBlockState() { throw new UnsupportedOperationException(); }
	public BlockState getDefaultContainedBlock() { throw new UnsupportedOperationException(); }
	public int getBlockOffset() { throw new UnsupportedOperationException(); }
	public int getDefaultBlockOffset() { throw new UnsupportedOperationException(); }
	public void setCustomBlockState(Optional<BlockState> customBlockState) { throw new UnsupportedOperationException(); }
	public void setBlockOffset(int offset) { throw new UnsupportedOperationException(); }
	public static boolean areMinecartImprovementsEnabled(World world) { throw new UnsupportedOperationException(); }
	public abstract ItemStack getPickBlockStack();
	public boolean isRideable() { throw new UnsupportedOperationException(); }
	public boolean isSelfPropelling() { throw new UnsupportedOperationException(); }
	public AbstractMinecartEntity() {}
}
