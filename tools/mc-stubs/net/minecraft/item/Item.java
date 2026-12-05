package net.minecraft.item;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.Maps;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import net.fabricmc.fabric.api.item.v1.FabricItem;
import net.minecraft.SharedConstants;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.jukebox.JukeboxSong;
import net.minecraft.component.ComponentMap;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.*;
import net.minecraft.entity.*;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.damage.DamageTypes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.StackReference;
import net.minecraft.item.consume.UseAction;
import net.minecraft.item.equipment.ArmorMaterial;
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.item.equipment.trim.ArmorTrimMaterial;
import net.minecraft.item.map.MapState;
import net.minecraft.item.tooltip.TooltipData;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.*;
import net.minecraft.registry.entry.LazyRegistryEntryReference;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.registry.tag.EntityTypeTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.resource.featuretoggle.FeatureFlag;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.resource.featuretoggle.ToggleableFeature;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.screen.slot.Slot;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.*;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Difficulty;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;

public class Item implements ToggleableFeature, ItemConvertible, FabricItem {
	public static Codec<RegistryEntry<Item>> ENTRY_CODEC;
	public static PacketCodec<RegistryByteBuf, RegistryEntry<Item>> ENTRY_PACKET_CODEC;
	private static Logger LOGGER;
	public static Map<Block, Item> BLOCK_ITEMS;
	public static Identifier BASE_ATTACK_DAMAGE_MODIFIER_ID;
	public static Identifier BASE_ATTACK_SPEED_MODIFIER_ID;
	public static int DEFAULT_MAX_COUNT;
	public static int MAX_MAX_COUNT;
	public static int ITEM_BAR_STEPS;
	protected static int DEFAULT_BLOCKS_ATTACKS_MAX_USE_TIME;
	private RegistryEntry.Reference<Item> registryEntry;
	private ComponentMap components;
	private Item recipeRemainder;
	protected String translationKey;
	private FeatureSet requiredFeatures;
	public static int getRawId(Item item) { throw new UnsupportedOperationException(); }
	public static Item byRawId(int id) { throw new UnsupportedOperationException(); }
	public static Item fromBlock(Block block) { throw new UnsupportedOperationException(); }
	public Item(Item.Settings settings) { throw new UnsupportedOperationException(); }
	public RegistryEntry.Reference<Item> getRegistryEntry() { throw new UnsupportedOperationException(); }
	public ComponentMap getComponents() { throw new UnsupportedOperationException(); }
	public int getMaxCount() { throw new UnsupportedOperationException(); }
	public void usageTick(World world, LivingEntity user, ItemStack stack, int remainingUseTicks) { throw new UnsupportedOperationException(); }
	public void onItemEntityDestroyed(ItemEntity entity) { throw new UnsupportedOperationException(); }
	public boolean canMine(ItemStack stack, BlockState state, World world, BlockPos pos, LivingEntity user) { throw new UnsupportedOperationException(); }
	public Item asItem() { throw new UnsupportedOperationException(); }
	public ActionResult useOnBlock(ItemUsageContext context) { throw new UnsupportedOperationException(); }
	public float getMiningSpeed(ItemStack stack, BlockState state) { throw new UnsupportedOperationException(); }
	public ActionResult use(World world, PlayerEntity user, Hand hand) { throw new UnsupportedOperationException(); }
	public ItemStack finishUsing(ItemStack stack, World world, LivingEntity user) { throw new UnsupportedOperationException(); }
	public boolean isItemBarVisible(ItemStack stack) { throw new UnsupportedOperationException(); }
	public int getItemBarStep(ItemStack stack) { throw new UnsupportedOperationException(); }
	public int getItemBarColor(ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean onStackClicked(ItemStack stack, Slot slot, ClickType clickType, PlayerEntity player) { throw new UnsupportedOperationException(); }
	public boolean onClicked(ItemStack stack, ItemStack otherStack, Slot slot, ClickType clickType, PlayerEntity player, StackReference cursorStackReference) { throw new UnsupportedOperationException(); }
	public float getBonusAttackDamage(Entity target, float baseAttackDamage, DamageSource damageSource) { throw new UnsupportedOperationException(); }
	public DamageSource getDamageSource(LivingEntity user) { throw new UnsupportedOperationException(); }
	public void postHit(ItemStack stack, LivingEntity target, LivingEntity attacker) { throw new UnsupportedOperationException(); }
	public void postDamageEntity(ItemStack stack, LivingEntity target, LivingEntity attacker) { throw new UnsupportedOperationException(); }
	public boolean postMine(ItemStack stack, World world, BlockState state, BlockPos pos, LivingEntity miner) { throw new UnsupportedOperationException(); }
	public boolean isCorrectForDrops(ItemStack stack, BlockState state) { throw new UnsupportedOperationException(); }
	public ActionResult useOnEntity(ItemStack stack, PlayerEntity user, LivingEntity entity, Hand hand) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public final ItemStack getRecipeRemainder() { throw new UnsupportedOperationException(); }
	public void inventoryTick(ItemStack stack, ServerWorld world, Entity entity, EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	public void onCraftByPlayer(ItemStack stack, PlayerEntity player) { throw new UnsupportedOperationException(); }
	public void onCraft(ItemStack stack, World world) { throw new UnsupportedOperationException(); }
	public UseAction getUseAction(ItemStack stack) { throw new UnsupportedOperationException(); }
	public int getMaxUseTime(ItemStack stack, LivingEntity user) { throw new UnsupportedOperationException(); }
	public boolean onStoppedUsing(ItemStack stack, World world, LivingEntity user, int remainingUseTicks) { throw new UnsupportedOperationException(); }
	public void appendTooltip(ItemStack stack, Item.TooltipContext context, TooltipDisplayComponent displayComponent, Consumer<Text> textConsumer, TooltipType type) { throw new UnsupportedOperationException(); }
	public Optional<TooltipData> getTooltipData(ItemStack stack) { throw new UnsupportedOperationException(); }
	public final String getTranslationKey() { throw new UnsupportedOperationException(); }
	public final Text getName() { throw new UnsupportedOperationException(); }
	public Text getName(ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean hasGlint(ItemStack stack) { throw new UnsupportedOperationException(); }
	protected static BlockHitResult raycast(World world, PlayerEntity player, RaycastContext.FluidHandling fluidHandling) { throw new UnsupportedOperationException(); }
	public boolean isUsedOnRelease(ItemStack stack) { throw new UnsupportedOperationException(); }
	public ItemStack getDefaultStack() { throw new UnsupportedOperationException(); }
	public boolean canBeNested() { throw new UnsupportedOperationException(); }
	public FeatureSet getRequiredFeatures() { throw new UnsupportedOperationException(); }
	public boolean shouldShowOperatorBlockWarnings(ItemStack stack, PlayerEntity player) { throw new UnsupportedOperationException(); }
	public static class Settings implements net.fabricmc.fabric.api.item.v1.FabricItem.Settings {
		private static RegistryKeyedValue<Item, String> BLOCK_PREFIXED_TRANSLATION_KEY;
		private static RegistryKeyedValue<Item, String> ITEM_PREFIXED_TRANSLATION_KEY;
		private ComponentMap.Builder components;
		public Item recipeRemainder;
		public FeatureSet requiredFeatures;
		private RegistryKey<Item> registryKey;
		private RegistryKeyedValue<Item, String> translationKey;
		private RegistryKeyedValue<Item, Identifier> modelId;
		public Item.Settings food(FoodComponent foodComponent) { throw new UnsupportedOperationException(); }
		public Item.Settings food(FoodComponent foodComponent, ConsumableComponent consumableComponent) { throw new UnsupportedOperationException(); }
		public Item.Settings useRemainder(Item convertInto) { throw new UnsupportedOperationException(); }
		public Item.Settings useCooldown(float seconds) { throw new UnsupportedOperationException(); }
		public Item.Settings maxCount(int maxCount) { throw new UnsupportedOperationException(); }
		public Item.Settings maxDamage(int maxDamage) { throw new UnsupportedOperationException(); }
		public Item.Settings recipeRemainder(Item recipeRemainder) { throw new UnsupportedOperationException(); }
		public Item.Settings rarity(Rarity rarity) { throw new UnsupportedOperationException(); }
		public Item.Settings fireproof() { throw new UnsupportedOperationException(); }
		public Item.Settings jukeboxPlayable(RegistryKey<JukeboxSong> songKey) { throw new UnsupportedOperationException(); }
		public Item.Settings enchantable(int enchantability) { throw new UnsupportedOperationException(); }
		public Item.Settings repairable(Item repairIngredient) { throw new UnsupportedOperationException(); }
		public Item.Settings repairable(TagKey<Item> repairIngredientsTag) { throw new UnsupportedOperationException(); }
		public Item.Settings equippable(EquipmentSlot slot) { throw new UnsupportedOperationException(); }
		public Item.Settings equippableUnswappable(EquipmentSlot slot) { throw new UnsupportedOperationException(); }
		public Item.Settings tool(ToolMaterial material, TagKey<Block> effectiveBlocks, float attackDamage, float attackSpeed, float disableBlockingForSeconds) { throw new UnsupportedOperationException(); }
		public Item.Settings pickaxe(ToolMaterial material, float attackDamage, float attackSpeed) { throw new UnsupportedOperationException(); }
		public Item.Settings axe(ToolMaterial material, float attackDamage, float attackSpeed) { throw new UnsupportedOperationException(); }
		public Item.Settings hoe(ToolMaterial material, float attackDamage, float attackSpeed) { throw new UnsupportedOperationException(); }
		public Item.Settings shovel(ToolMaterial material, float attackDamage, float attackSpeed) { throw new UnsupportedOperationException(); }
		public Item.Settings sword(ToolMaterial material, float attackDamage, float attackSpeed) { throw new UnsupportedOperationException(); }
		public Item.Settings spear(ToolMaterial material, float swingAnimationSeconds, float chargeDamageMultiplier, float chargeDelaySeconds, float maxDurationForDismountSeconds, float minSpeedForDismount, float maxDurationForChargeKnockbackInSeconds, float minSpeedForChargeKnockback, float maxDurationForChargeDamageInSeconds, float minRelativeSpeedForChargeDamage) { throw new UnsupportedOperationException(); }
		public Item.Settings spawnEgg(EntityType<?> entityType) { throw new UnsupportedOperationException(); }
		public Item.Settings armor(ArmorMaterial material, EquipmentType type) { throw new UnsupportedOperationException(); }
		public Item.Settings wolfArmor(ArmorMaterial material) { throw new UnsupportedOperationException(); }
		public Item.Settings horseArmor(ArmorMaterial material) { throw new UnsupportedOperationException(); }
		public Item.Settings nautilusArmor(ArmorMaterial material) { throw new UnsupportedOperationException(); }
		public Item.Settings trimMaterial(RegistryKey<ArmorTrimMaterial> trimMaterial) { throw new UnsupportedOperationException(); }
		public Item.Settings requires(FeatureFlag... features) { throw new UnsupportedOperationException(); }
		public Item.Settings registryKey(RegistryKey<Item> registryKey) { throw new UnsupportedOperationException(); }
		public Item.Settings translationKey(String translationKey) { throw new UnsupportedOperationException(); }
		public Item.Settings useBlockPrefixedTranslationKey() { throw new UnsupportedOperationException(); }
		public Item.Settings useItemPrefixedTranslationKey() { throw new UnsupportedOperationException(); }
		protected String getTranslationKey() { throw new UnsupportedOperationException(); }
		public Identifier getModelId() { throw new UnsupportedOperationException(); }
		public <T>Item.Settings component(ComponentType<T> type, T value) { throw new UnsupportedOperationException(); }
		public Item.Settings attributeModifiers(AttributeModifiersComponent attributeModifiersComponent) { throw new UnsupportedOperationException(); }
		ComponentMap getValidatedComponents(Text name, Identifier modelId) { throw new UnsupportedOperationException(); }
	}
	public interface TooltipContext {
		public static final TooltipContext DEFAULT = null;
		RegistryWrapper.WrapperLookup getRegistryLookup();
		float getUpdateTickRate();
		MapState getMapState(MapIdComponent mapIdComponent);
		boolean isDifficultyPeaceful();
		static TooltipContext create(World world) { throw new UnsupportedOperationException(); }
		static TooltipContext create(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	}
	public Item() {}
}
