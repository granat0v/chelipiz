package net.minecraft.entity.passive;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.component.ComponentType;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.RangedAttackMob;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.LlamaSpitEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.Util;
import net.minecraft.util.function.ValueLists;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.util.function.IntFunction;

public class LlamaEntity extends AbstractDonkeyEntity implements RangedAttackMob {
	private static int MAX_STRENGTH;
	private static int RARE_MAX_STRENGTH;
	private static float RARE_STRENGTH_CHANCE;
	private static int COMMON_MAX_STRENGTH_ROLL;
	private static float RARE_CHILD_STRENGTH_BONUS_CHANCE;
	private static int MAX_TEMPER;
	private static double SPIT_ARC_FACTOR;
	private static float SPIT_SPEED;
	private static float SPIT_INACCURACY;
	private static double SPIT_TARGET_BODY_FRACTION;
	private static TrackedData<Integer> STRENGTH;
	private static TrackedData<Integer> VARIANT;
	private static EntityDimensions BABY_BASE_DIMENSIONS;
	public boolean spit;
	private LlamaEntity following;
	private LlamaEntity follower;
	public LlamaEntity(EntityType<? extends LlamaEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public boolean isTrader() { throw new UnsupportedOperationException(); }
	private void setStrength(int strength) { throw new UnsupportedOperationException(); }
	private void initializeStrength(Random random) { throw new UnsupportedOperationException(); }
	public int getStrength() { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void initGoals() { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createLlamaAttributes() { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public Variant getVariant() { throw new UnsupportedOperationException(); }
	private void setVariant(Variant variant) { throw new UnsupportedOperationException(); }
	public <T>T get(ComponentType<? extends T> type) { throw new UnsupportedOperationException(); }
	protected void copyComponentsFrom(ComponentsAccess from) { throw new UnsupportedOperationException(); }
	protected <T>boolean setApplicableComponent(ComponentType<T> type, T value) { throw new UnsupportedOperationException(); }
	public boolean isBreedingItem(ItemStack stack) { throw new UnsupportedOperationException(); }
	protected boolean receiveFood(PlayerEntity player, ItemStack item) { throw new UnsupportedOperationException(); }
	public boolean isImmobile() { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	protected boolean shouldAmbientStand() { throw new UnsupportedOperationException(); }
	protected SoundEvent getAngrySound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getEatSound() { throw new UnsupportedOperationException(); }
	protected void playStepSound(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected void playAddChestSound() { throw new UnsupportedOperationException(); }
	public int getInventoryColumns() { throw new UnsupportedOperationException(); }
	public boolean canUseSlot(EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	public int getMaxTemper() { throw new UnsupportedOperationException(); }
	public boolean canBreedWith(AnimalEntity other) { throw new UnsupportedOperationException(); }
	public LlamaEntity createChild(ServerWorld serverWorld, PassiveEntity passiveEntity) { throw new UnsupportedOperationException(); }
	protected LlamaEntity createChild() { throw new UnsupportedOperationException(); }
	private void spitAt(LivingEntity target) { throw new UnsupportedOperationException(); }
	void setSpit(boolean spit) { throw new UnsupportedOperationException(); }
	public boolean handleFallDamage(double fallDistance, float damagePerDistance, DamageSource damageSource) { throw new UnsupportedOperationException(); }
	public void stopFollowing() { throw new UnsupportedOperationException(); }
	public void follow(LlamaEntity llama) { throw new UnsupportedOperationException(); }
	public boolean hasFollower() { throw new UnsupportedOperationException(); }
	public boolean isFollowing() { throw new UnsupportedOperationException(); }
	public LlamaEntity getFollowing() { throw new UnsupportedOperationException(); }
	protected double getFollowLeashSpeed() { throw new UnsupportedOperationException(); }
	public boolean canUseQuadLeashAttachmentPoint() { throw new UnsupportedOperationException(); }
	protected void walkToParent(ServerWorld world) { throw new UnsupportedOperationException(); }
	public boolean eatsGrass() { throw new UnsupportedOperationException(); }
	public void shootAt(LivingEntity target, float pullProgress) { throw new UnsupportedOperationException(); }
	public Vec3d getLeashOffset() { throw new UnsupportedOperationException(); }
	public EntityDimensions getBaseDimensions(EntityPose pose) { throw new UnsupportedOperationException(); }
	protected Vec3d getPassengerAttachmentPos(Entity passenger, EntityDimensions dimensions, float scaleFactor) { throw new UnsupportedOperationException(); }
	static class ChaseWolvesGoal extends ActiveTargetGoal<WolfEntity> {
		public ChaseWolvesGoal(LlamaEntity llama) { throw new UnsupportedOperationException(); }
		protected double getFollowRange() { throw new UnsupportedOperationException(); }
		public ChaseWolvesGoal() {}
	}
	static class LlamaData extends PassiveEntity.PassiveData {
		public Variant variant;
		public LlamaData(Variant variant) { throw new UnsupportedOperationException(); }
		public LlamaData() {}
	}
	static class SpitRevengeGoal extends RevengeGoal {
		public SpitRevengeGoal(LlamaEntity llama) { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		public SpitRevengeGoal() {}
	}
	public enum Variant implements StringIdentifiable {
		CREAMY, WHITE, BROWN, GRAY, DEFAULT;
		Variant() {}
		public static Codec<Variant> CODEC;
		private static IntFunction<Variant> INDEX_MAPPER;
		public static PacketCodec<ByteBuf, Variant> PACKET_CODEC;
		public static Codec<Variant> INDEX_CODEC;
		public int index;
		private String id;
		Variant(int index, String id) { throw new UnsupportedOperationException(); }
		public int getIndex() { throw new UnsupportedOperationException(); }
		public static Variant byIndex(int index) { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
	}
	public LlamaEntity() {}
}
