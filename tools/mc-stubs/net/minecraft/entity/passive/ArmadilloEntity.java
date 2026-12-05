package net.minecraft.entity.passive;

import com.mojang.serialization.Codec;
import com.mojang.serialization.Dynamic;
import io.netty.buffer.ByteBuf;
import net.minecraft.block.BlockState;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.control.BodyControl;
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
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.registry.tag.EntityTypeTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.TimeHelper;
import net.minecraft.util.function.ValueLists;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.event.GameEvent;
import org.jspecify.annotations.Nullable;
import java.util.function.IntFunction;

public class ArmadilloEntity extends AnimalEntity {
	public static float BABY_SCALE_FACTOR;
	public static float SCARED_DETECTION_ANGLE;
	public static int SCUTE_SHED_COOLDOWN_TICKS;
	private static double THREAT_DETECTION_RANGE;
	private static double THREAT_DETECTION_HEIGHT;
	private static TrackedData<ArmadilloEntity.State> STATE;
	private long currentStateTicks;
	public AnimationState unrollingAnimationState;
	public AnimationState rollingAnimationState;
	public AnimationState scaredAnimationState;
	private int nextScuteShedCooldown;
	private boolean peeking;
	public ArmadilloEntity(EntityType<? extends AnimalEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public PassiveEntity createChild(ServerWorld world, PassiveEntity entity) { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createArmadilloAttributes() { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public boolean isNotIdle() { throw new UnsupportedOperationException(); }
	public boolean isRolledUp() { throw new UnsupportedOperationException(); }
	public boolean shouldSwitchToScaredState() { throw new UnsupportedOperationException(); }
	public ArmadilloEntity.State getState() { throw new UnsupportedOperationException(); }
	public void setState(ArmadilloEntity.State state) { throw new UnsupportedOperationException(); }
	public void onTrackedDataSet(TrackedData<?> data) { throw new UnsupportedOperationException(); }
	protected Brain.Profile<ArmadilloEntity> createBrainProfile() { throw new UnsupportedOperationException(); }
	protected Brain<?> deserializeBrain(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	protected void mobTick(ServerWorld world) { throw new UnsupportedOperationException(); }
	private int getNextScuteShedCooldown() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public float getScaleFactor() { throw new UnsupportedOperationException(); }
	private void updateAnimationStates() { throw new UnsupportedOperationException(); }
	public void handleStatus(byte status) { throw new UnsupportedOperationException(); }
	public boolean isBreedingItem(ItemStack stack) { throw new UnsupportedOperationException(); }
	public static boolean canSpawn(EntityType<ArmadilloEntity> entityType, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public boolean isEntityThreatening(LivingEntity entity) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public void startRolling() { throw new UnsupportedOperationException(); }
	public void unroll() { throw new UnsupportedOperationException(); }
	public boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	protected void applyDamage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public ActionResult interactMob(PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	public boolean brushScute(Entity interactingEntity, ItemStack tool) { throw new UnsupportedOperationException(); }
	public boolean canRollUp() { throw new UnsupportedOperationException(); }
	public boolean canEat() { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected void playEatSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected void playStepSound(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public int getMaxHeadRotation() { throw new UnsupportedOperationException(); }
	protected BodyControl createBodyControl() { throw new UnsupportedOperationException(); }
	public static enum State implements StringIdentifiable {
		IDLE, ROLLING, SCARED, UNROLLING;
		State() {}
		static Codec<ArmadilloEntity.State> CODEC;
		private static IntFunction<ArmadilloEntity.State> INDEX_TO_VALUE;
		public static PacketCodec<ByteBuf, ArmadilloEntity.State> PACKET_CODEC;
		private String name;
		private boolean runRollUpTask;
		private int lengthInTicks;
		private int index;
		State(String name, boolean runRollUpTask, int lengthInTicks, int index) { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
		private int getIndex() { throw new UnsupportedOperationException(); }
		public boolean isRolledUp(long currentStateTicks) { throw new UnsupportedOperationException(); }
		public boolean shouldRunRollUpTask() { throw new UnsupportedOperationException(); }
		public int getLengthInTicks() { throw new UnsupportedOperationException(); }
	}
	public ArmadilloEntity() {}
}
