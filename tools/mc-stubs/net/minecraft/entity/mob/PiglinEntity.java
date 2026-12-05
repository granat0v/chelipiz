package net.minecraft.entity.mob;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Dynamic;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.EnchantmentEffectComponentTypes;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.sensor.Sensor;
import net.minecraft.entity.ai.brain.sensor.SensorType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.annotation.Debug;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import java.util.List;

public class PiglinEntity extends AbstractPiglinEntity implements CrossbowUser, InventoryOwner {
	private static TrackedData<Boolean> BABY;
	private static TrackedData<Boolean> CHARGING;
	private static TrackedData<Boolean> DANCING;
	private static Identifier BABY_SPEED_BOOST_ID;
	private static EntityAttributeModifier BABY_SPEED_BOOST;
	private static int DETECTION_RANGE;
	private static float MOVEMENT_SPEED;
	private static float BARTER_CHANCE;
	private static int BARTER_COOLDOWN_TICKS;
	private static float ARMOR_EQUIP_CHANCE;
	private static int DANCE_TICKS;
	private static float HUNT_CHANCE;
	private static float INITIAL_WEAPON_CROSSBOW_CHANCE;
	private static int GOLDEN_SPEAR_RARITY;
	private static EntityDimensions BABY_BASE_DIMENSIONS;
	private static double BABY_SPEED;
	private SimpleInventory inventory;
	private boolean cannotHunt;
	protected static ImmutableList<SensorType<? extends Sensor<? super PiglinEntity>>> SENSOR_TYPES;
	protected static ImmutableList<MemoryModuleType<?>> MEMORY_MODULE_TYPES;
	public PiglinEntity(EntityType<? extends AbstractPiglinEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public SimpleInventory getInventory() { throw new UnsupportedOperationException(); }
	protected void dropEquipment(ServerWorld world, DamageSource source, boolean causedByPlayer) { throw new UnsupportedOperationException(); }
	protected ItemStack addItem(ItemStack stack) { throw new UnsupportedOperationException(); }
	protected boolean canInsertIntoInventory(ItemStack stack) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public void onTrackedDataSet(TrackedData<?> data) { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createPiglinAttributes() { throw new UnsupportedOperationException(); }
	public static boolean canSpawn(EntityType<PiglinEntity> type, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	public boolean canImmediatelyDespawn(double distanceSquared) { throw new UnsupportedOperationException(); }
	protected void initEquipment(Random random, LocalDifficulty localDifficulty) { throw new UnsupportedOperationException(); }
	private void equipAtChance(EquipmentSlot slot, ItemStack stack, Random random) { throw new UnsupportedOperationException(); }
	protected Brain.Profile<PiglinEntity> createBrainProfile() { throw new UnsupportedOperationException(); }
	protected Brain<?> deserializeBrain(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	public Brain<PiglinEntity> getBrain() { throw new UnsupportedOperationException(); }
	public ActionResult interactMob(PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	public EntityDimensions getBaseDimensions(EntityPose pose) { throw new UnsupportedOperationException(); }
	public void setBaby(boolean baby) { throw new UnsupportedOperationException(); }
	public boolean isBaby() { throw new UnsupportedOperationException(); }
	private void setCannotHunt(boolean cannotHunt) { throw new UnsupportedOperationException(); }
	protected boolean canHunt() { throw new UnsupportedOperationException(); }
	protected void mobTick(ServerWorld world) { throw new UnsupportedOperationException(); }
	protected int getExperienceToDrop(ServerWorld world) { throw new UnsupportedOperationException(); }
	protected void zombify(ServerWorld world) { throw new UnsupportedOperationException(); }
	private ItemStack makeInitialWeapon() { throw new UnsupportedOperationException(); }
	public TagKey<Item> getPreferredWeapons() { throw new UnsupportedOperationException(); }
	private boolean isCharging() { throw new UnsupportedOperationException(); }
	public void setCharging(boolean charging) { throw new UnsupportedOperationException(); }
	public void postShoot() { throw new UnsupportedOperationException(); }
	public PiglinActivity getActivity() { throw new UnsupportedOperationException(); }
	public boolean isDancing() { throw new UnsupportedOperationException(); }
	public void setDancing(boolean dancing) { throw new UnsupportedOperationException(); }
	public boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public void shootAt(LivingEntity target, float pullProgress) { throw new UnsupportedOperationException(); }
	public boolean canUseRangedWeapon(ItemStack stack) { throw new UnsupportedOperationException(); }
	protected void equipToMainHand(ItemStack stack) { throw new UnsupportedOperationException(); }
	protected void equipToOffHand(ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean canGather(ServerWorld world, ItemStack stack) { throw new UnsupportedOperationException(); }
	protected boolean canEquipStack(ItemStack stack) { throw new UnsupportedOperationException(); }
	protected boolean prefersNewEquipment(ItemStack newStack, ItemStack currentStack, EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	protected void loot(ServerWorld world, ItemEntity itemEntity) { throw new UnsupportedOperationException(); }
	public boolean startRiding(Entity entity, boolean force, boolean emitEvent) { throw new UnsupportedOperationException(); }
	private Entity getTopMostPassenger(Entity entity, int maxLevel) { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected void playStepSound(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected void playZombificationSound() { throw new UnsupportedOperationException(); }
	public PiglinEntity() {}
}
