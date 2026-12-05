package net.minecraft.entity.passive;

import com.mojang.serialization.Dynamic;
import io.netty.buffer.ByteBuf;
import net.minecraft.block.BlockRenderType;
import net.minecraft.block.BlockState;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.FuzzyTargeting;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.loot.LootTables;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.particle.BlockStateParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.function.ValueLists;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.GlobalPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import java.util.*;
import java.util.function.IntFunction;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class SnifferEntity extends AnimalEntity {
	private static int ANIMATION_TICKS;
	private static int SEARCH_TICKS;
	private static int DIG_TICKS;
	private static int RISE_TICKS;
	private static int COOLDOWN_TICKS;
	private static float HEIGHT_OFFSET;
	private static EntityDimensions DIMENSIONS;
	private static TrackedData<SnifferEntity.State> STATE;
	private static TrackedData<Integer> FINISH_DIG_TIME;
	public AnimationState feelingHappyAnimationState;
	public AnimationState scentingAnimationState;
	public AnimationState sniffingAnimationState;
	public AnimationState diggingAnimationState;
	public AnimationState risingAnimationState;
	public static DefaultAttributeContainer.Builder createSnifferAttributes() { throw new UnsupportedOperationException(); }
	public SnifferEntity(EntityType<? extends AnimalEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public void onStartPathfinding() { throw new UnsupportedOperationException(); }
	public void onFinishPathfinding() { throw new UnsupportedOperationException(); }
	public EntityDimensions getBaseDimensions(EntityPose pose) { throw new UnsupportedOperationException(); }
	public boolean isSearching() { throw new UnsupportedOperationException(); }
	public boolean isTempted() { throw new UnsupportedOperationException(); }
	public boolean canTryToDig() { throw new UnsupportedOperationException(); }
	public boolean isDiggingOrSearching() { throw new UnsupportedOperationException(); }
	private BlockPos getDigPos() { throw new UnsupportedOperationException(); }
	private Vec3d getDigLocation() { throw new UnsupportedOperationException(); }
	public boolean canUseQuadLeashAttachmentPoint() { throw new UnsupportedOperationException(); }
	public Vec3d[] getQuadLeashOffsets() { throw new UnsupportedOperationException(); }
	private SnifferEntity.State getState() { throw new UnsupportedOperationException(); }
	private SnifferEntity setState(SnifferEntity.State state) { throw new UnsupportedOperationException(); }
	public void onTrackedDataSet(TrackedData<?> data) { throw new UnsupportedOperationException(); }
	private void stopAnimations() { throw new UnsupportedOperationException(); }
	public SnifferEntity startState(SnifferEntity.State state) { throw new UnsupportedOperationException(); }
	private SnifferEntity playScentingSound() { throw new UnsupportedOperationException(); }
	private SnifferEntity setDigging() { throw new UnsupportedOperationException(); }
	public SnifferEntity finishDigging(boolean explored) { throw new UnsupportedOperationException(); }
	Optional<BlockPos> findSniffingTargetPos() { throw new UnsupportedOperationException(); }
	boolean canDig() { throw new UnsupportedOperationException(); }
	private boolean isDiggable(BlockPos pos) { throw new UnsupportedOperationException(); }
	private void dropSeeds() { throw new UnsupportedOperationException(); }
	private SnifferEntity spawnDiggingParticles(AnimationState diggingAnimationState) { throw new UnsupportedOperationException(); }
	private SnifferEntity addExploredPosition(BlockPos pos) { throw new UnsupportedOperationException(); }
	private Stream<GlobalPos> getExploredPositions() { throw new UnsupportedOperationException(); }
	public void jump() { throw new UnsupportedOperationException(); }
	public void breed(ServerWorld world, AnimalEntity other) { throw new UnsupportedOperationException(); }
	public void onDeath(DamageSource damageSource) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public ActionResult interactMob(PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	protected void playEatSound() { throw new UnsupportedOperationException(); }
	private void playSearchingSound() { throw new UnsupportedOperationException(); }
	protected void playStepSound(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	public int getMaxHeadRotation() { throw new UnsupportedOperationException(); }
	public void setBaby(boolean baby) { throw new UnsupportedOperationException(); }
	public PassiveEntity createChild(ServerWorld world, PassiveEntity entity) { throw new UnsupportedOperationException(); }
	public boolean canBreedWith(AnimalEntity other) { throw new UnsupportedOperationException(); }
	public boolean isBreedingItem(ItemStack stack) { throw new UnsupportedOperationException(); }
	protected Brain<?> deserializeBrain(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	public Brain<SnifferEntity> getBrain() { throw new UnsupportedOperationException(); }
	protected Brain.Profile<SnifferEntity> createBrainProfile() { throw new UnsupportedOperationException(); }
	protected void mobTick(ServerWorld world) { throw new UnsupportedOperationException(); }
	public static enum State {
		IDLING, FEELING_HAPPY, SCENTING, SNIFFING, SEARCHING, DIGGING, RISING;
		State() {}
		public static IntFunction<SnifferEntity.State> INDEX_TO_VALUE;
		public static PacketCodec<ByteBuf, SnifferEntity.State> PACKET_CODEC;
		private int index;
		State(int index) { throw new UnsupportedOperationException(); }
		public int getIndex() { throw new UnsupportedOperationException(); }
	}
	public SnifferEntity() {}
}
