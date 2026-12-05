package net.minecraft.entity.passive;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.CarrotsBlock;
import net.minecraft.component.ComponentType;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.EntityData;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.ai.control.JumpControl;
import net.minecraft.entity.ai.control.MoveControl;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BiomeTags;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.Util;
import net.minecraft.util.function.ValueLists;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.*;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import java.util.function.IntFunction;

public class RabbitEntity extends AnimalEntity {
	public static double WALK_SPEED;
	public static double RUN_SPEED;
	public static double SPRINT_SPEED;
	public static double ESCAPE_DANGER_SPEED;
	public static double MELEE_ATTACK_SPEED;
	private static TrackedData<Integer> VARIANT;
	private static Identifier KILLER_BUNNY;
	private static Identifier KILLER_BUNNY_ATTACK_DAMAGE_MODIFIER_ID;
	private static int MIN_JUMP_TICKS;
	private static int MAX_JUMP_TICKS;
	private static int FLEE_RADIUS;
	private static int JUMP_COOLDOWN_TICKS;
	private static int JUMP_DURATION;
	private static double ATTACK_RANGE_SQUARED;
	private static int CARROT_TICKS_RESET;
	private static double WATER_SPEED_MULTIPLIER;
	private static int SLOW_JUMP_COOLDOWN;
	private static int FAST_JUMP_COOLDOWN;
	private int jumpTicks;
	private int jumpDuration;
	private boolean lastOnGround;
	private int ticksUntilJump;
	public int moreCarrotTicks;
	public RabbitEntity(EntityType<? extends RabbitEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected void initGoals() { throw new UnsupportedOperationException(); }
	protected float getJumpVelocity() { throw new UnsupportedOperationException(); }
	public void jump() { throw new UnsupportedOperationException(); }
	public float getJumpProgress(float tickProgress) { throw new UnsupportedOperationException(); }
	public void setSpeed(double speed) { throw new UnsupportedOperationException(); }
	public void setJumping(boolean jumping) { throw new UnsupportedOperationException(); }
	public void startJump() { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public void mobTick(ServerWorld world) { throw new UnsupportedOperationException(); }
	public boolean shouldSpawnSprintingParticles() { throw new UnsupportedOperationException(); }
	private void lookTowards(double x, double z) { throw new UnsupportedOperationException(); }
	private void enableJump() { throw new UnsupportedOperationException(); }
	private void disableJump() { throw new UnsupportedOperationException(); }
	private void doScheduleJump() { throw new UnsupportedOperationException(); }
	private void scheduleJump() { throw new UnsupportedOperationException(); }
	public void tickMovement() { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createRabbitAttributes() { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	protected SoundEvent getJumpSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	public void playAttackSound() { throw new UnsupportedOperationException(); }
	public SoundCategory getSoundCategory() { throw new UnsupportedOperationException(); }
	public RabbitEntity createChild(ServerWorld serverWorld, PassiveEntity passiveEntity) { throw new UnsupportedOperationException(); }
	public boolean isBreedingItem(ItemStack stack) { throw new UnsupportedOperationException(); }
	public Variant getVariant() { throw new UnsupportedOperationException(); }
	private void setVariant(Variant variant) { throw new UnsupportedOperationException(); }
	public <T>T get(ComponentType<? extends T> type) { throw new UnsupportedOperationException(); }
	protected void copyComponentsFrom(ComponentsAccess from) { throw new UnsupportedOperationException(); }
	protected <T>boolean setApplicableComponent(ComponentType<T> type, T value) { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	private static Variant getVariantFromPos(WorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static boolean canSpawn(EntityType<RabbitEntity> entity, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	boolean wantsCarrots() { throw new UnsupportedOperationException(); }
	public void handleStatus(byte status) { throw new UnsupportedOperationException(); }
	public Vec3d getLeashOffset() { throw new UnsupportedOperationException(); }
	static class EatCarrotCropGoal extends MoveToTargetPosGoal {
		private RabbitEntity rabbit;
		private boolean wantsCarrots;
		private boolean hasTarget;
		public EatCarrotCropGoal(RabbitEntity rabbit) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		protected boolean isTargetPos(WorldView world, BlockPos pos) { throw new UnsupportedOperationException(); }
		public EatCarrotCropGoal() {}
	}
	static class EscapeDangerGoal extends net.minecraft.entity.ai.goal.EscapeDangerGoal {
		private RabbitEntity rabbit;
		public EscapeDangerGoal(RabbitEntity rabbit, double speed) { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public EscapeDangerGoal() {}
	}
	static class FleeGoal<T> extends FleeEntityGoal<T> {
		private RabbitEntity rabbit;
		public FleeGoal(RabbitEntity rabbit, Class<T> fleeFromType, float distance, double slowSpeed, double fastSpeed) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public FleeGoal() {}
	}
	public static class RabbitData extends PassiveEntity.PassiveData {
		public Variant variant;
		public RabbitData(Variant variant) { throw new UnsupportedOperationException(); }
		public RabbitData() {}
	}
	public static class RabbitJumpControl extends JumpControl {
		private RabbitEntity rabbit;
		private boolean canJump;
		public RabbitJumpControl(RabbitEntity rabbit) { throw new UnsupportedOperationException(); }
		public boolean isActive() { throw new UnsupportedOperationException(); }
		public boolean canJump() { throw new UnsupportedOperationException(); }
		public void setCanJump(boolean canJump) { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public RabbitJumpControl() {}
	}
	static class RabbitMoveControl extends MoveControl {
		private RabbitEntity rabbit;
		private double rabbitSpeed;
		public RabbitMoveControl(RabbitEntity owner) { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public void moveTo(double x, double y, double z, double speed) { throw new UnsupportedOperationException(); }
		public RabbitMoveControl() {}
	}
	public enum Variant implements StringIdentifiable {
		BROWN, WHITE, BLACK, WHITE_SPLOTCHED, GOLD, SALT, EVIL, DEFAULT;
		Variant() {}
		private static IntFunction<Variant> INDEX_MAPPER;
		public static Codec<Variant> CODEC;
		public static Codec<Variant> INDEX_CODEC;
		public static PacketCodec<ByteBuf, Variant> PACKET_CODEC;
		public int index;
		private String id;
		Variant(int index, String id) { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
		public int getIndex() { throw new UnsupportedOperationException(); }
		public static Variant byIndex(int index) { throw new UnsupportedOperationException(); }
	}
	public RabbitEntity() {}
}
