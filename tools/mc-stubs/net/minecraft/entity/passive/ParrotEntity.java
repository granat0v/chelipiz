package net.minecraft.entity.passive;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.LeavesBlock;
import net.minecraft.component.ComponentType;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.FuzzyTargeting;
import net.minecraft.entity.ai.control.FlightMoveControl;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.ai.pathing.BirdNavigation;
import net.minecraft.entity.ai.pathing.EntityNavigation;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.Util;
import net.minecraft.util.function.ValueLists;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.*;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Map;
import java.util.function.IntFunction;
import java.util.function.Predicate;

public class ParrotEntity extends TameableShoulderEntity implements Flutterer {
	private static TrackedData<Integer> VARIANT;
	private static Predicate<MobEntity> CAN_IMITATE;
	static Map<EntityType<?>, SoundEvent> MOB_SOUNDS;
	public float flapProgress;
	public float maxWingDeviation;
	public float lastMaxWingDeviation;
	public float lastFlapProgress;
	private float flapSpeed;
	private float wingFlapSpeedThreshold;
	private boolean songPlaying;
	private BlockPos songSource;
	public ParrotEntity(EntityType<? extends ParrotEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	public boolean isBaby() { throw new UnsupportedOperationException(); }
	protected void initGoals() { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createParrotAttributes() { throw new UnsupportedOperationException(); }
	protected EntityNavigation createNavigation(World world) { throw new UnsupportedOperationException(); }
	public void tickMovement() { throw new UnsupportedOperationException(); }
	public void setNearbySongPlaying(BlockPos songPosition, boolean playing) { throw new UnsupportedOperationException(); }
	public boolean isSongPlaying() { throw new UnsupportedOperationException(); }
	private void flapWings() { throw new UnsupportedOperationException(); }
	public static boolean imitateNearbyMob(World world, Entity parrot) { throw new UnsupportedOperationException(); }
	public ActionResult interactMob(PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	public boolean isBreedingItem(ItemStack stack) { throw new UnsupportedOperationException(); }
	public static boolean canSpawn(EntityType<ParrotEntity> type, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected void fall(double heightDifference, boolean onGround, BlockState state, BlockPos landedPosition) { throw new UnsupportedOperationException(); }
	public boolean canBreedWith(AnimalEntity other) { throw new UnsupportedOperationException(); }
	public PassiveEntity createChild(ServerWorld world, PassiveEntity entity) { throw new UnsupportedOperationException(); }
	public SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	public static SoundEvent getRandomSound(World world, Random random) { throw new UnsupportedOperationException(); }
	private static SoundEvent getSound(EntityType<?> imitate) { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected void playStepSound(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected boolean isFlappingWings() { throw new UnsupportedOperationException(); }
	protected void addFlapEffects() { throw new UnsupportedOperationException(); }
	public float getSoundPitch() { throw new UnsupportedOperationException(); }
	public static float getSoundPitch(Random random) { throw new UnsupportedOperationException(); }
	public SoundCategory getSoundCategory() { throw new UnsupportedOperationException(); }
	public boolean isPushable() { throw new UnsupportedOperationException(); }
	protected void pushAway(Entity entity) { throw new UnsupportedOperationException(); }
	public boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public ParrotEntity.Variant getVariant() { throw new UnsupportedOperationException(); }
	private void setVariant(ParrotEntity.Variant variant) { throw new UnsupportedOperationException(); }
	public <T>T get(ComponentType<? extends T> type) { throw new UnsupportedOperationException(); }
	protected void copyComponentsFrom(ComponentsAccess from) { throw new UnsupportedOperationException(); }
	protected <T>boolean setApplicableComponent(ComponentType<T> type, T value) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public boolean isInAir() { throw new UnsupportedOperationException(); }
	protected boolean canTeleportOntoLeaves() { throw new UnsupportedOperationException(); }
	public Vec3d getLeashOffset() { throw new UnsupportedOperationException(); }
	static class FlyOntoTreeGoal extends FlyGoal {
		public FlyOntoTreeGoal(PathAwareEntity pathAwareEntity, double d) { throw new UnsupportedOperationException(); }
		protected Vec3d getWanderTarget() { throw new UnsupportedOperationException(); }
		private Vec3d locateTree() { throw new UnsupportedOperationException(); }
		public FlyOntoTreeGoal() {}
	}
	public static enum Variant implements StringIdentifiable {
		RED_BLUE, BLUE, GREEN, YELLOW_BLUE, GRAY;
		Variant() {}
		public static ParrotEntity.Variant DEFAULT;
		private static IntFunction<ParrotEntity.Variant> INDEX_MAPPER;
		public static Codec<ParrotEntity.Variant> CODEC;
		public static Codec<ParrotEntity.Variant> INDEX_CODEC;
		public static PacketCodec<ByteBuf, ParrotEntity.Variant> PACKET_CODEC;
		public int index;
		private String id;
		Variant(int index, String id) { throw new UnsupportedOperationException(); }
		public int getIndex() { throw new UnsupportedOperationException(); }
		public static ParrotEntity.Variant byIndex(int index) { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
	}
	public ParrotEntity() {}
}
