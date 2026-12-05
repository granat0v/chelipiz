package net.minecraft.entity.player;

import com.google.common.base.MoreObjects;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.google.common.math.IntMath;
import com.mojang.authlib.GameProfile;
import com.mojang.datafixers.util.Either;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.*;
import net.minecraft.block.pattern.CachedBlockPosition;
import net.minecraft.command.DefaultPermissions;
import net.minecraft.command.permission.PermissionPredicate;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.EnchantmentEffectComponentTypes;
import net.minecraft.component.type.BlocksAttacksComponent;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.dialog.type.Dialog;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.boss.dragon.EnderDragonPart;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffectUtil;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.passive.AbstractHorseEntity;
import net.minecraft.entity.passive.AbstractNautilusEntity;
import net.minecraft.entity.passive.ParrotEntity;
import net.minecraft.entity.projectile.FishingBobberEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.vehicle.CommandBlockMinecartEntity;
import net.minecraft.inventory.EnderChestInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.StackReference;
import net.minecraft.inventory.StackWithSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.RangedWeaponItem;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtHelper;
import net.minecraft.network.packet.s2c.play.EntityVelocityUpdateS2CPacket;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.recipe.Recipe;
import net.minecraft.recipe.RecipeEntry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.*;
import net.minecraft.scoreboard.AbstractTeam;
import net.minecraft.scoreboard.Team;
import net.minecraft.screen.NamedScreenHandlerFactory;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.server.PlayerConfigEntry;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.stat.Stat;
import net.minecraft.stat.Stats;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.text.ClickEvent;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.*;
import net.minecraft.util.math.*;
import net.minecraft.village.TradeOfferList;
import net.minecraft.world.Difficulty;
import net.minecraft.world.GameMode;
import net.minecraft.world.World;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.function.Predicate;

public abstract class PlayerEntity extends PlayerLikeEntity implements ContainerUser {
	public static int MAX_HEALTH;
	public static int SLEEP_DURATION;
	public static int WAKE_UP_DURATION;
	public static int ENDER_SLOT_OFFSET;
	public static int HELD_ITEM_SLOT_OFFSET;
	public static int CRAFTING_SLOT_OFFSET;
	public static float BLOCK_INTERACTION_RANGE;
	public static float ENTITY_INTERACTION_RANGE;
	private static int EXPLOSION_RESET_GRACE_TIME;
	private static TrackedData<Float> ABSORPTION_AMOUNT;
	private static TrackedData<Integer> SCORE;
	private static TrackedData<OptionalInt> LEFT_SHOULDER_PARROT_VARIANT_ID;
	private static TrackedData<OptionalInt> RIGHT_SHOULDER_PARROT_VARIANT_ID;
	private static short DEFAULT_ENCHANTING_SEED;
	private static float DEFAULT_EXPERIENCE_PROGRESS;
	private static int DEFAULT_EXPERIENCE_LEVEL;
	private static int DEFAULT_TOTAL_EXPERIENCE;
	private static int DEFAULT_SLEEP_TIMER;
	private static int DEFAULT_LAST_LEVEL_UP_SOUND_TIME;
	private static int DEFAULT_ABILITY_RESYNC_COUNTDOWN;
	private static boolean DEFAULT_REDUCED_DEBUG_INFO;
	private static int DEFAULT_EXPERIENCE_PICKUP_DELAY;
	public static float BLOCK_INTERACTION_RANGE_CREATIVE_BONUS;
	public PlayerInventory inventory;
	protected EnderChestInventory enderChestInventory;
	public PlayerScreenHandler playerScreenHandler;
	public ScreenHandler currentScreenHandler;
	protected HungerManager hungerManager;
	protected int abilityResyncCountdown;
	public int experiencePickUpDelay;
	private int sleepTimer;
	protected boolean isSubmergedInWater;
	private PlayerAbilities abilities;
	public int experienceLevel;
	public int totalExperience;
	public float experienceProgress;
	protected int enchantingTableSeed;
	protected float baseFlySpeed;
	private int lastPlayedLevelUpSoundTime;
	private GameProfile gameProfile;
	private boolean reducedDebugInfo;
	private ItemStack selectedItem;
	private ItemCooldownManager itemCooldownManager;
	private Optional<GlobalPos> lastDeathPos;
	public FishingBobberEntity fishHook;
	protected float damageTiltYaw;
	public Vec3d currentExplosionImpactPos;
	public Entity explodedBy;
	private boolean ignoreFallDamageFromCurrentExplosion;
	private int currentExplosionResetGraceTime;
	public PlayerEntity(World world, GameProfile profile) { throw new UnsupportedOperationException(); }
	protected EntityEquipment createEquipment() { throw new UnsupportedOperationException(); }
	public boolean isBlockBreakingRestricted(World world, BlockPos pos, GameMode gameMode) { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createPlayerAttributes() { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	protected float getMaxRelativeHeadRotation() { throw new UnsupportedOperationException(); }
	public boolean shouldCancelInteraction() { throw new UnsupportedOperationException(); }
	protected boolean shouldDismount() { throw new UnsupportedOperationException(); }
	protected boolean clipAtLedge() { throw new UnsupportedOperationException(); }
	protected boolean updateWaterSubmersionState() { throw new UnsupportedOperationException(); }
	public void onBubbleColumnSurfaceCollision(boolean drag, BlockPos pos) { throw new UnsupportedOperationException(); }
	public void onBubbleColumnCollision(boolean drag) { throw new UnsupportedOperationException(); }
	private void updateTurtleHelmet() { throw new UnsupportedOperationException(); }
	private boolean isEquipped(Item item) { throw new UnsupportedOperationException(); }
	protected ItemCooldownManager createCooldownManager() { throw new UnsupportedOperationException(); }
	protected void updatePose() { throw new UnsupportedOperationException(); }
	private EntityPose getExpectedPose() { throw new UnsupportedOperationException(); }
	protected boolean canChangeIntoPose(EntityPose pose) { throw new UnsupportedOperationException(); }
	protected SoundEvent getSwimSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getSplashSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHighSpeedSplashSound() { throw new UnsupportedOperationException(); }
	public int getDefaultPortalCooldown() { throw new UnsupportedOperationException(); }
	public void playSound(SoundEvent sound, float volume, float pitch) { throw new UnsupportedOperationException(); }
	public SoundCategory getSoundCategory() { throw new UnsupportedOperationException(); }
	protected int getBurningDuration() { throw new UnsupportedOperationException(); }
	public void handleStatus(byte status) { throw new UnsupportedOperationException(); }
	protected void closeHandledScreen() { throw new UnsupportedOperationException(); }
	protected void onHandledScreenClosed() { throw new UnsupportedOperationException(); }
	public void tickRiding() { throw new UnsupportedOperationException(); }
	public void tickMovement() { throw new UnsupportedOperationException(); }
	protected void tickHunger() { throw new UnsupportedOperationException(); }
	public void handleShoulderEntities() { throw new UnsupportedOperationException(); }
	protected void dropShoulderEntities() { throw new UnsupportedOperationException(); }
	private void collideWithEntity(Entity entity) { throw new UnsupportedOperationException(); }
	public int getScore() { throw new UnsupportedOperationException(); }
	public void setScore(int score) { throw new UnsupportedOperationException(); }
	public void addScore(int score) { throw new UnsupportedOperationException(); }
	public void useRiptide(int riptideTicks, float riptideAttackDamage, ItemStack stack) { throw new UnsupportedOperationException(); }
	public ItemStack getWeaponStack() { throw new UnsupportedOperationException(); }
	public void onDeath(DamageSource damageSource) { throw new UnsupportedOperationException(); }
	protected void dropInventory(ServerWorld world) { throw new UnsupportedOperationException(); }
	protected void vanishCursedItems() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	public void dropCreativeStack(ItemStack stack) { throw new UnsupportedOperationException(); }
	public ItemEntity dropItem(ItemStack stack, boolean retainOwnership) { throw new UnsupportedOperationException(); }
	public float getBlockBreakingSpeed(BlockState block) { throw new UnsupportedOperationException(); }
	public boolean canHarvest(BlockState state) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	public boolean isInvulnerableTo(ServerWorld world, DamageSource source) { throw new UnsupportedOperationException(); }
	public boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	protected void takeShieldHit(ServerWorld world, LivingEntity attacker) { throw new UnsupportedOperationException(); }
	public boolean canTakeDamage() { throw new UnsupportedOperationException(); }
	public boolean shouldDamagePlayer(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public void damageArmor(DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public void damageHelmet(DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	protected void applyDamage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public boolean shouldFilterText() { throw new UnsupportedOperationException(); }
	public void openEditSignScreen(SignBlockEntity sign, boolean front) { throw new UnsupportedOperationException(); }
	public void openCommandBlockMinecartScreen(CommandBlockMinecartEntity minecart) { throw new UnsupportedOperationException(); }
	public void openCommandBlockScreen(CommandBlockBlockEntity commandBlock) { throw new UnsupportedOperationException(); }
	public void openStructureBlockScreen(StructureBlockBlockEntity structureBlock) { throw new UnsupportedOperationException(); }
	public void openTestBlockScreen(TestBlockEntity testBlock) { throw new UnsupportedOperationException(); }
	public void openTestInstanceBlockScreen(TestInstanceBlockEntity testInstanceBlock) { throw new UnsupportedOperationException(); }
	public void openJigsawScreen(JigsawBlockEntity jigsaw) { throw new UnsupportedOperationException(); }
	public void openHorseInventory(AbstractHorseEntity horse, Inventory inventory) { throw new UnsupportedOperationException(); }
	public void openNautilusInventory(AbstractNautilusEntity nautilus, Inventory inventory) { throw new UnsupportedOperationException(); }
	public OptionalInt openHandledScreen(NamedScreenHandlerFactory factory) { throw new UnsupportedOperationException(); }
	public void openDialog(RegistryEntry<Dialog> dialog) { throw new UnsupportedOperationException(); }
	public void sendTradeOffers(int syncId, TradeOfferList offers, int levelProgress, int experience, boolean leveled, boolean refreshable) { throw new UnsupportedOperationException(); }
	public void useBook(ItemStack book, Hand hand) { throw new UnsupportedOperationException(); }
	public ActionResult interact(Entity entity, Hand hand) { throw new UnsupportedOperationException(); }
	public void dismountVehicle() { throw new UnsupportedOperationException(); }
	protected boolean isImmobile() { throw new UnsupportedOperationException(); }
	public boolean shouldSwimInFluids() { throw new UnsupportedOperationException(); }
	protected Vec3d adjustMovementForSneaking(Vec3d movement, MovementType type) { throw new UnsupportedOperationException(); }
	private boolean isStandingOnSurface(float stepHeight) { throw new UnsupportedOperationException(); }
	private boolean isSpaceAroundPlayerEmpty(double offsetX, double offsetZ, double stepHeight) { throw new UnsupportedOperationException(); }
	public void attack(Entity target) { throw new UnsupportedOperationException(); }
	private void playAttackSound(SoundEvent sound) { throw new UnsupportedOperationException(); }
	private DamageSource getDamageSource(ItemStack stack) { throw new UnsupportedOperationException(); }
	private boolean cannotAttack(Entity target) { throw new UnsupportedOperationException(); }
	private boolean tryDeflect(Entity entity) { throw new UnsupportedOperationException(); }
	private boolean isCriticalHit(Entity target) { throw new UnsupportedOperationException(); }
	private boolean canUseSweepAttack(boolean cooldownPassed, boolean criticalHit, boolean knockback) { throw new UnsupportedOperationException(); }
	private void addAttackParticlesAndSounds(Entity target, boolean criticalHit, boolean sweeping, boolean cooldownPassed, boolean pierce, float enchantDamage) { throw new UnsupportedOperationException(); }
	private void handleAttackDamage(Entity target, float healthBeforeAttack) { throw new UnsupportedOperationException(); }
	private void onTargetDamaged(Entity target, ItemStack stack, DamageSource damageSource, boolean runEnchantmentEffects) { throw new UnsupportedOperationException(); }
	public void knockbackTarget(Entity target, float strength, Vec3d playerTargetVelocity) { throw new UnsupportedOperationException(); }
	public float getSoundPitch() { throw new UnsupportedOperationException(); }
	private void doSweepingAttack(Entity target, float damage, DamageSource damageSource, float cooldownProgress) { throw new UnsupportedOperationException(); }
	protected float getDamageAgainst(Entity target, float baseDamage, DamageSource damageSource) { throw new UnsupportedOperationException(); }
	protected void attackLivingEntity(LivingEntity target) { throw new UnsupportedOperationException(); }
	public void addCritParticles(Entity target) { throw new UnsupportedOperationException(); }
	private float getAttackCooldownDamageModifier() { throw new UnsupportedOperationException(); }
	public boolean pierce(EquipmentSlot slot, Entity target, float damage, boolean dealDamage, boolean knockback, boolean dismount) { throw new UnsupportedOperationException(); }
	public void addEnchantedHitParticles(Entity target) { throw new UnsupportedOperationException(); }
	public void remove(Entity.RemovalReason reason) { throw new UnsupportedOperationException(); }
	public boolean isControlledByPlayer() { throw new UnsupportedOperationException(); }
	protected boolean isControlledByMainPlayer() { throw new UnsupportedOperationException(); }
	public boolean isMainPlayer() { throw new UnsupportedOperationException(); }
	public boolean canMoveVoluntarily() { throw new UnsupportedOperationException(); }
	public boolean canActVoluntarily() { throw new UnsupportedOperationException(); }
	public GameProfile getGameProfile() { throw new UnsupportedOperationException(); }
	public PlayerConfigEntry getPlayerConfigEntry() { throw new UnsupportedOperationException(); }
	public PlayerInventory getInventory() { throw new UnsupportedOperationException(); }
	public PlayerAbilities getAbilities() { throw new UnsupportedOperationException(); }
	public boolean isInCreativeMode() { throw new UnsupportedOperationException(); }
	public boolean shouldSkipBlockDrops() { throw new UnsupportedOperationException(); }
	public void onPickupSlotClick(ItemStack cursorStack, ItemStack slotStack, ClickType clickType) { throw new UnsupportedOperationException(); }
	public boolean shouldCloseHandledScreenOnRespawn() { throw new UnsupportedOperationException(); }
	public boolean canDropItems() { throw new UnsupportedOperationException(); }
	public Either<PlayerEntity.SleepFailureReason, Unit> trySleep(BlockPos pos) { throw new UnsupportedOperationException(); }
	public void wakeUp(boolean skipSleepTimer, boolean updateSleepingPlayers) { throw new UnsupportedOperationException(); }
	public void wakeUp() { throw new UnsupportedOperationException(); }
	public boolean canResetTimeBySleeping() { throw new UnsupportedOperationException(); }
	public int getSleepTimer() { throw new UnsupportedOperationException(); }
	public void sendMessage(Text message, boolean overlay) { throw new UnsupportedOperationException(); }
	public void incrementStat(Identifier stat) { throw new UnsupportedOperationException(); }
	public void increaseStat(Identifier stat, int amount) { throw new UnsupportedOperationException(); }
	public void incrementStat(Stat<?> stat) { throw new UnsupportedOperationException(); }
	public void increaseStat(Stat<?> stat, int amount) { throw new UnsupportedOperationException(); }
	public void resetStat(Stat<?> stat) { throw new UnsupportedOperationException(); }
	public int unlockRecipes(Collection<RecipeEntry<?>> recipes) { throw new UnsupportedOperationException(); }
	public void onRecipeCrafted(RecipeEntry<?> recipe, List<ItemStack> ingredients) { throw new UnsupportedOperationException(); }
	public void unlockRecipes(List<RegistryKey<Recipe<?>>> recipes) { throw new UnsupportedOperationException(); }
	public int lockRecipes(Collection<RecipeEntry<?>> recipes) { throw new UnsupportedOperationException(); }
	public void travel(Vec3d movementInput) { throw new UnsupportedOperationException(); }
	protected boolean canGlide() { throw new UnsupportedOperationException(); }
	public void updateSwimming() { throw new UnsupportedOperationException(); }
	protected boolean doesNotSuffocate(BlockPos pos) { throw new UnsupportedOperationException(); }
	public float getMovementSpeed() { throw new UnsupportedOperationException(); }
	public boolean handleFallDamage(double fallDistance, float damagePerDistance, DamageSource damageSource) { throw new UnsupportedOperationException(); }
	public boolean checkGliding() { throw new UnsupportedOperationException(); }
	public void startGliding() { throw new UnsupportedOperationException(); }
	protected void onSwimmingStart() { throw new UnsupportedOperationException(); }
	protected void playStepSound(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public LivingEntity.FallSounds getFallSounds() { throw new UnsupportedOperationException(); }
	public boolean onKilledOther(ServerWorld world, LivingEntity other, DamageSource damageSource) { throw new UnsupportedOperationException(); }
	public void slowMovement(BlockState state, Vec3d multiplier) { throw new UnsupportedOperationException(); }
	public void addExperience(int experience) { throw new UnsupportedOperationException(); }
	public int getEnchantingTableSeed() { throw new UnsupportedOperationException(); }
	public void applyEnchantmentCosts(ItemStack enchantedItem, int experienceLevels) { throw new UnsupportedOperationException(); }
	public void addExperienceLevels(int levels) { throw new UnsupportedOperationException(); }
	public int getNextLevelExperience() { throw new UnsupportedOperationException(); }
	public void addExhaustion(float exhaustion) { throw new UnsupportedOperationException(); }
	public void useAttackEnchantmentEffects() { throw new UnsupportedOperationException(); }
	protected boolean canSprintOrFly() { throw new UnsupportedOperationException(); }
	public Optional<SculkShriekerWarningManager> getSculkShriekerWarningManager() { throw new UnsupportedOperationException(); }
	public HungerManager getHungerManager() { throw new UnsupportedOperationException(); }
	public boolean canConsume(boolean ignoreHunger) { throw new UnsupportedOperationException(); }
	public boolean canFoodHeal() { throw new UnsupportedOperationException(); }
	public boolean canModifyBlocks() { throw new UnsupportedOperationException(); }
	public boolean canPlaceOn(BlockPos pos, Direction facing, ItemStack stack) { throw new UnsupportedOperationException(); }
	protected int getExperienceToDrop(ServerWorld world) { throw new UnsupportedOperationException(); }
	protected boolean shouldAlwaysDropExperience() { throw new UnsupportedOperationException(); }
	public boolean shouldRenderName() { throw new UnsupportedOperationException(); }
	protected Entity.MoveEffect getMoveEffect() { throw new UnsupportedOperationException(); }
	public void sendAbilitiesUpdate() { throw new UnsupportedOperationException(); }
	public Text getName() { throw new UnsupportedOperationException(); }
	public String getStringifiedName() { throw new UnsupportedOperationException(); }
	public EnderChestInventory getEnderChestInventory() { throw new UnsupportedOperationException(); }
	protected boolean isArmorSlot(EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	public boolean giveItemStack(ItemStack stack) { throw new UnsupportedOperationException(); }
	public abstract GameMode getGameMode();
	public boolean isSpectator() { throw new UnsupportedOperationException(); }
	public boolean canBeHitByProjectile() { throw new UnsupportedOperationException(); }
	public boolean isSwimming() { throw new UnsupportedOperationException(); }
	public boolean isCreative() { throw new UnsupportedOperationException(); }
	public boolean isPushedByFluids() { throw new UnsupportedOperationException(); }
	public Text getDisplayName() { throw new UnsupportedOperationException(); }
	private MutableText addTellClickEvent(MutableText component) { throw new UnsupportedOperationException(); }
	public String getNameForScoreboard() { throw new UnsupportedOperationException(); }
	protected void setAbsorptionAmountUnclamped(float absorptionAmount) { throw new UnsupportedOperationException(); }
	public float getAbsorptionAmount() { throw new UnsupportedOperationException(); }
	public StackReference getStackReference(int slot) { throw new UnsupportedOperationException(); }
	public boolean hasReducedDebugInfo() { throw new UnsupportedOperationException(); }
	public void setReducedDebugInfo(boolean reducedDebugInfo) { throw new UnsupportedOperationException(); }
	public void setFireTicks(int fireTicks) { throw new UnsupportedOperationException(); }
	protected static Optional<ParrotEntity.Variant> readParrotVariant(NbtCompound nbt) { throw new UnsupportedOperationException(); }
	protected static OptionalInt mapParrotVariant(Optional<ParrotEntity.Variant> variant) { throw new UnsupportedOperationException(); }
	private static Optional<ParrotEntity.Variant> mapParrotVariantIfPresent(OptionalInt variantIndex) { throw new UnsupportedOperationException(); }
	public void setLeftShoulderParrotVariant(Optional<ParrotEntity.Variant> variant) { throw new UnsupportedOperationException(); }
	public Optional<ParrotEntity.Variant> getLeftShoulderParrotVariant() { throw new UnsupportedOperationException(); }
	public void setRightShoulderParrotVariant(Optional<ParrotEntity.Variant> variant) { throw new UnsupportedOperationException(); }
	public Optional<ParrotEntity.Variant> getRightShoulderParrotVariant() { throw new UnsupportedOperationException(); }
	public float getAttackCooldownProgressPerTick() { throw new UnsupportedOperationException(); }
	public boolean isBelowMinimumAttackCharge(ItemStack stack, int baseTime) { throw new UnsupportedOperationException(); }
	public float getAttackCooldownProgress(float baseTime) { throw new UnsupportedOperationException(); }
	public float getHandEquippingProgress(float baseTime) { throw new UnsupportedOperationException(); }
	public void resetTicksSince() { throw new UnsupportedOperationException(); }
	public void beforePlayerAttack() { throw new UnsupportedOperationException(); }
	public void resetTicksSinceLastAttack() { throw new UnsupportedOperationException(); }
	public ItemCooldownManager getItemCooldownManager() { throw new UnsupportedOperationException(); }
	protected float getVelocityMultiplier() { throw new UnsupportedOperationException(); }
	public float getLuck() { throw new UnsupportedOperationException(); }
	public boolean isCreativeLevelTwoOp() { throw new UnsupportedOperationException(); }
	public PermissionPredicate getPermissions() { throw new UnsupportedOperationException(); }
	public ImmutableList<EntityPose> getPoses() { throw new UnsupportedOperationException(); }
	public ItemStack getProjectileType(ItemStack stack) { throw new UnsupportedOperationException(); }
	public Vec3d getLeashPos(float tickProgress) { throw new UnsupportedOperationException(); }
	public boolean isPlayer() { throw new UnsupportedOperationException(); }
	public boolean isUsingSpyglass() { throw new UnsupportedOperationException(); }
	public boolean shouldSave() { throw new UnsupportedOperationException(); }
	public Optional<GlobalPos> getLastDeathPos() { throw new UnsupportedOperationException(); }
	public void setLastDeathPos(Optional<GlobalPos> lastDeathPos) { throw new UnsupportedOperationException(); }
	public float getDamageTiltYaw() { throw new UnsupportedOperationException(); }
	public void animateDamage(float yaw) { throw new UnsupportedOperationException(); }
	public boolean hasBlindnessEffect() { throw new UnsupportedOperationException(); }
	public boolean canSprintAsVehicle() { throw new UnsupportedOperationException(); }
	protected float getOffGroundSpeed() { throw new UnsupportedOperationException(); }
	public boolean isViewingContainerAt(ViewerCountManager viewerCountManager, BlockPos pos) { throw new UnsupportedOperationException(); }
	public double getContainerInteractionRange() { throw new UnsupportedOperationException(); }
	public double getBlockInteractionRange() { throw new UnsupportedOperationException(); }
	public double getEntityInteractionRange() { throw new UnsupportedOperationException(); }
	public boolean canInteractWithEntity(Entity entity, double additionalRange) { throw new UnsupportedOperationException(); }
	public boolean canInteractWithEntityIn(Box box, double additionalRange) { throw new UnsupportedOperationException(); }
	public boolean canAttackEntityIn(Box box, double additionalRange) { throw new UnsupportedOperationException(); }
	public boolean canInteractWithBlockAt(BlockPos pos, double additionalRange) { throw new UnsupportedOperationException(); }
	public void setIgnoreFallDamageFromCurrentExplosion(boolean ignoreFallDamageFromCurrentExplosion) { throw new UnsupportedOperationException(); }
	public void setCurrentExplosionResetGraceTime(int currentExplosionResetGraceTime) { throw new UnsupportedOperationException(); }
	public boolean shouldIgnoreFallDamageFromCurrentExplosion() { throw new UnsupportedOperationException(); }
	public void tryClearCurrentExplosion() { throw new UnsupportedOperationException(); }
	public boolean isInCurrentExplosionResetGraceTime() { throw new UnsupportedOperationException(); }
	public void clearCurrentExplosion() { throw new UnsupportedOperationException(); }
	public boolean shouldRotateWithMinecart() { throw new UnsupportedOperationException(); }
	public boolean isClimbing() { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
	public record SleepFailureReason(Text message) {
		public static PlayerEntity.SleepFailureReason TOO_FAR_AWAY;
		public static PlayerEntity.SleepFailureReason OBSTRUCTED;
		public static PlayerEntity.SleepFailureReason OTHER;
		public static PlayerEntity.SleepFailureReason NOT_SAFE;
	}
	public PlayerEntity() {}
}
