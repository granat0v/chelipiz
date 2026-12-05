package net.minecraft.entity.passive;

import net.minecraft.block.BlockState;
import net.minecraft.component.ComponentType;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.goal.*;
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
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.ActionResult;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.event.GameEvent;
import org.jspecify.annotations.Nullable;

public class SheepEntity extends AnimalEntity implements Shearable {
	private static int MAX_GRASS_TIMER;
	private static int EAT_GRASS_STATUS_ID;
	private static int GRASS_EATING_START_TICK;
	private static int GRASS_EATING_END_TICK;
	private static int GRASS_EATING_GROW_TICKS;
	private static int COLOR_INDEX_MASK;
	private static int SHEARED_FLAG_MASK;
	private static int SHEARED_FLAG_CLEAR_MASK;
	private static int COLOR_UPPER_BITS_MASK;
	private static TrackedData<Byte> COLOR;
	private static DyeColor DEFAULT_COLOR;
	private int eatGrassTimer;
	private EatGrassGoal eatGrassGoal;
	public SheepEntity(EntityType<? extends SheepEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected void initGoals() { throw new UnsupportedOperationException(); }
	public boolean isBreedingItem(ItemStack stack) { throw new UnsupportedOperationException(); }
	protected void mobTick(ServerWorld world) { throw new UnsupportedOperationException(); }
	public void tickMovement() { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createSheepAttributes() { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public void handleStatus(byte status) { throw new UnsupportedOperationException(); }
	public float getNeckAngle(float tickProgress) { throw new UnsupportedOperationException(); }
	public float getHeadAngle(float tickProgress) { throw new UnsupportedOperationException(); }
	public ActionResult interactMob(PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	public void sheared(ServerWorld world, SoundCategory shearedSoundCategory, ItemStack shears) { throw new UnsupportedOperationException(); }
	public boolean isShearable() { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected void playStepSound(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public DyeColor getColor() { throw new UnsupportedOperationException(); }
	public void setColor(DyeColor color) { throw new UnsupportedOperationException(); }
	public <T>T get(ComponentType<? extends T> type) { throw new UnsupportedOperationException(); }
	protected void copyComponentsFrom(ComponentsAccess from) { throw new UnsupportedOperationException(); }
	protected <T>boolean setApplicableComponent(ComponentType<T> type, T value) { throw new UnsupportedOperationException(); }
	public boolean isSheared() { throw new UnsupportedOperationException(); }
	public void setSheared(boolean sheared) { throw new UnsupportedOperationException(); }
	public static DyeColor selectSpawnColor(ServerWorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public SheepEntity createChild(ServerWorld serverWorld, PassiveEntity passiveEntity) { throw new UnsupportedOperationException(); }
	public void onEatingGrass() { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	public SheepEntity() {}
}
