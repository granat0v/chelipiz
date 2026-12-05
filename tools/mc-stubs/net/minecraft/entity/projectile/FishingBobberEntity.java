package net.minecraft.entity.projectile;

import com.mojang.logging.LogUtils;
import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.*;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.LootTables;
import net.minecraft.loot.context.LootContextParameters;
import net.minecraft.loot.context.LootContextTypes;
import net.minecraft.loot.context.LootWorldContext;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.server.network.EntityTrackerEntry;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.stat.Stats;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.Collections;
import java.util.List;

public class FishingBobberEntity extends ProjectileEntity {
	private static Logger LOGGER;
	private static TrackedData<Integer> HOOK_ENTITY_ID;
	private static TrackedData<Boolean> CAUGHT_FISH;
	private static int MAX_OUT_OF_WATER_TICKS;
	private static int MAX_GROUND_TICKS;
	private static byte PULL_STATUS;
	private static float RAIN_SPEED_BONUS_CHANCE;
	private static float SKY_SPEED_PENALTY_CHANCE;
	private static double BOBBING_VELOCITY_DAMPING;
	private static float BOBBING_VERTICAL_RANDOM_FACTOR;
	private static double BOBBING_SNAP_THRESHOLD;
	private static double BOBBING_SNAP_CORRECTION;
	private static double AIR_VELOCITY_DAMPING;
	private static double AIR_GRAVITY;
	private static float CAUGHT_FISH_PULL_FACTOR;
	private static double MAX_PLAYER_DISTANCE_SQUARED;
	private static double PULL_VELOCITY_FACTOR;
	private static double PULL_VERTICAL_BOOST_FACTOR;
	private static float BITE_BASE_CHANCE;
	private static int WAIT_MIN;
	private static int WAIT_MAX;
	private static int TRAVEL_MIN;
	private static int TRAVEL_MAX;
	private static int HOOK_MIN;
	private static int HOOK_MAX;
	private static double FISH_ANGLE_SPREAD;
	private static float FISH_TRAVEL_SCALE;
	private static float BUBBLE_CHANCE;
	private static float FISHING_PARTICLE_SCALE;
	private static float SPLASH_ANGLE_MAX;
	private static float SPLASH_DISTANCE_MIN;
	private static float SPLASH_DISTANCE_MAX;
	private static float SPLASH_SCALE;
	private Random velocityRandom;
	private boolean caughtFish;
	private int outOfOpenWaterTicks;
	private int removalTimer;
	private int hookCountdown;
	private int waitCountdown;
	private int fishTravelCountdown;
	private float fishAngle;
	private boolean inOpenWater;
	private Entity hookedEntity;
	private State state;
	private int luckBonus;
	private int waitTimeReductionTicks;
	private PositionInterpolator positionInterpolator;
	public FishingBobberEntity(EntityType<? extends FishingBobberEntity> type, World world, int luckBonus, int waitTimeReductionTicks) { throw new UnsupportedOperationException(); }
	public FishingBobberEntity(EntityType<? extends FishingBobberEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public FishingBobberEntity(PlayerEntity thrower, World world, int luckBonus, int waitTimeReductionTicks) { throw new UnsupportedOperationException(); }
	public PositionInterpolator getInterpolator() { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	protected boolean deflectsAgainstWorldBorder() { throw new UnsupportedOperationException(); }
	public void onTrackedDataSet(TrackedData<?> data) { throw new UnsupportedOperationException(); }
	public boolean shouldRender(double distance) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private void tickGroundTimer() { throw new UnsupportedOperationException(); }
	private void tickStateLogic() { throw new UnsupportedOperationException(); }
	private void tickFlying(boolean inWater) { throw new UnsupportedOperationException(); }
	private void tickHookedInEntity() { throw new UnsupportedOperationException(); }
	private void tickBobbing(BlockPos blockPos, FluidState fluidState, boolean inWater, float waterHeight) { throw new UnsupportedOperationException(); }
	private boolean removeIfInvalid(PlayerEntity player) { throw new UnsupportedOperationException(); }
	private void checkForCollision() { throw new UnsupportedOperationException(); }
	protected boolean canHit(Entity entity) { throw new UnsupportedOperationException(); }
	protected void onEntityHit(EntityHitResult entityHitResult) { throw new UnsupportedOperationException(); }
	protected void onBlockHit(BlockHitResult blockHitResult) { throw new UnsupportedOperationException(); }
	private void updateHookedEntityId(Entity entity) { throw new UnsupportedOperationException(); }
	private void tickFishingLogic(BlockPos pos) { throw new UnsupportedOperationException(); }
	private void tickFishTravel(ServerWorld serverWorld, int speedModifier) { throw new UnsupportedOperationException(); }
	private void tickWaiting(ServerWorld serverWorld, int speedModifier) { throw new UnsupportedOperationException(); }
	private boolean isOpenOrWaterAround(BlockPos pos) { throw new UnsupportedOperationException(); }
	private PositionType getPositionType(BlockPos start, BlockPos end) { throw new UnsupportedOperationException(); }
	private PositionType getPositionType(BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean isInOpenWater() { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public int use(ItemStack usedItem) { throw new UnsupportedOperationException(); }
	private int generateLoot(PlayerEntity player, ItemStack usedItem) { throw new UnsupportedOperationException(); }
	public void handleStatus(byte status) { throw new UnsupportedOperationException(); }
	protected void pullHookedEntity(Entity entity) { throw new UnsupportedOperationException(); }
	protected Entity.MoveEffect getMoveEffect() { throw new UnsupportedOperationException(); }
	public void remove(Entity.RemovalReason reason) { throw new UnsupportedOperationException(); }
	public void onRemoved() { throw new UnsupportedOperationException(); }
	public void setOwner(Entity owner) { throw new UnsupportedOperationException(); }
	private void setPlayerFishHook(FishingBobberEntity fishingBobber) { throw new UnsupportedOperationException(); }
	public PlayerEntity getPlayerOwner() { throw new UnsupportedOperationException(); }
	public Entity getHookedEntity() { throw new UnsupportedOperationException(); }
	public boolean canUsePortals(boolean allowVehicles) { throw new UnsupportedOperationException(); }
	public Packet<ClientPlayPacketListener> createSpawnPacket(EntityTrackerEntry entityTrackerEntry) { throw new UnsupportedOperationException(); }
	public void onSpawnPacket(EntitySpawnS2CPacket packet) { throw new UnsupportedOperationException(); }
	enum PositionType {
		ABOVE_WATER, INSIDE_WATER, INVALID;
	}
	enum State {
		FLYING, HOOKED_IN_ENTITY, BOBBING;
	}
	public FishingBobberEntity() {}
}
