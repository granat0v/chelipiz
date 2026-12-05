package net.minecraft.item;

import com.google.common.collect.Lists;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DataResult.Error;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.EncoderException;
import net.fabricmc.fabric.api.item.v1.FabricItemStack;
import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.block.entity.Spawner;
import net.minecraft.block.pattern.CachedBlockPosition;
import net.minecraft.component.*;
import net.minecraft.component.type.*;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.*;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.damage.DamageType;
import net.minecraft.entity.decoration.ItemFrameEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.StackReference;
import net.minecraft.item.consume.UseAction;
import net.minecraft.item.tooltip.TooltipAppender;
import net.minecraft.item.tooltip.TooltipData;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryOps;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.screen.slot.Slot;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.stat.Stats;
import net.minecraft.text.HoverEvent;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.text.Texts;
import net.minecraft.util.*;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.dynamic.NullOps;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import org.apache.commons.lang3.function.TriConsumer;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.*;
import java.util.stream.Stream;

public final class ItemStack implements ComponentHolder, FabricItemStack {
	private static List<Text> OPERATOR_WARNINGS;
	private static Text UNBREAKABLE_TEXT;
	private static Text INTANGIBLE_TEXT;
	private static Text DISABLED_TEXT;
	public static MapCodec<ItemStack> MAP_CODEC;
	public static Codec<ItemStack> CODEC;
	public static Codec<ItemStack> UNCOUNTED_CODEC;
	public static Codec<ItemStack> VALIDATED_CODEC;
	public static Codec<ItemStack> VALIDATED_UNCOUNTED_CODEC;
	public static Codec<ItemStack> OPTIONAL_CODEC;
	public static Codec<ItemStack> REGISTRY_ENTRY_CODEC;
	public static PacketCodec<RegistryByteBuf, ItemStack> OPTIONAL_PACKET_CODEC;
	public static PacketCodec<RegistryByteBuf, ItemStack> LENGTH_PREPENDED_OPTIONAL_PACKET_CODEC;
	public static PacketCodec<RegistryByteBuf, ItemStack> PACKET_CODEC;
	public static PacketCodec<RegistryByteBuf, List<ItemStack>> OPTIONAL_LIST_PACKET_CODEC;
	private static Logger LOGGER;
	public static ItemStack EMPTY;
	private int count;
	private int bobbingAnimationTime;
	private Item item;
	public MergedComponentMap components;
	private Entity holder;
	public static DataResult<ItemStack> validate(ItemStack stack) { throw new UnsupportedOperationException(); }
	private static PacketCodec<RegistryByteBuf, ItemStack> createOptionalPacketCodec(PacketCodec<RegistryByteBuf, ComponentChanges> componentsCodec) { throw new UnsupportedOperationException(); }
	public static PacketCodec<RegistryByteBuf, ItemStack> createExtraValidatingPacketCodec(PacketCodec<RegistryByteBuf, ItemStack> baseCodec) { throw new UnsupportedOperationException(); }
	public Optional<TooltipData> getTooltipData() { throw new UnsupportedOperationException(); }
	public ComponentMap getComponents() { throw new UnsupportedOperationException(); }
	public ComponentMap getDefaultComponents() { throw new UnsupportedOperationException(); }
	public ComponentChanges getComponentChanges() { throw new UnsupportedOperationException(); }
	public ComponentMap getImmutableComponents() { throw new UnsupportedOperationException(); }
	public boolean hasChangedComponent(ComponentType<?> type) { throw new UnsupportedOperationException(); }
	public ItemStack(ItemConvertible item) { throw new UnsupportedOperationException(); }
	public ItemStack(RegistryEntry<Item> entry) { throw new UnsupportedOperationException(); }
	public ItemStack(RegistryEntry<Item> item, int count, ComponentChanges changes) { throw new UnsupportedOperationException(); }
	public ItemStack(RegistryEntry<Item> itemEntry, int count) { throw new UnsupportedOperationException(); }
	public ItemStack(ItemConvertible item, int count) { throw new UnsupportedOperationException(); }
	public ItemStack(ItemConvertible item, int count, MergedComponentMap components) { throw new UnsupportedOperationException(); }
	public ItemStack(Void v) { throw new UnsupportedOperationException(); }
	public static DataResult<Unit> validateComponents(ComponentMap components) { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public boolean isItemEnabled(FeatureSet enabledFeatures) { throw new UnsupportedOperationException(); }
	public ItemStack split(int amount) { throw new UnsupportedOperationException(); }
	public ItemStack copyAndEmpty() { throw new UnsupportedOperationException(); }
	public Item getItem() { throw new UnsupportedOperationException(); }
	public RegistryEntry<Item> getRegistryEntry() { throw new UnsupportedOperationException(); }
	public boolean isIn(TagKey<Item> tag) { throw new UnsupportedOperationException(); }
	public boolean isOf(Item item) { throw new UnsupportedOperationException(); }
	public boolean itemMatches(Predicate<RegistryEntry<Item>> predicate) { throw new UnsupportedOperationException(); }
	public boolean itemMatches(RegistryEntry<Item> itemEntry) { throw new UnsupportedOperationException(); }
	public boolean isIn(RegistryEntryList<Item> registryEntryList) { throw new UnsupportedOperationException(); }
	public Stream<TagKey<Item>> streamTags() { throw new UnsupportedOperationException(); }
	public ActionResult useOnBlock(ItemUsageContext context) { throw new UnsupportedOperationException(); }
	public float getMiningSpeedMultiplier(BlockState state) { throw new UnsupportedOperationException(); }
	public ActionResult use(World world, PlayerEntity user, Hand hand) { throw new UnsupportedOperationException(); }
	public ItemStack finishUsing(World world, LivingEntity user) { throw new UnsupportedOperationException(); }
	private ItemStack applyRemainderAndCooldown(LivingEntity user, ItemStack stack) { throw new UnsupportedOperationException(); }
	public int getMaxCount() { throw new UnsupportedOperationException(); }
	public boolean isStackable() { throw new UnsupportedOperationException(); }
	public boolean isDamageable() { throw new UnsupportedOperationException(); }
	public boolean isDamaged() { throw new UnsupportedOperationException(); }
	public int getDamage() { throw new UnsupportedOperationException(); }
	public void setDamage(int damage) { throw new UnsupportedOperationException(); }
	public int getMaxDamage() { throw new UnsupportedOperationException(); }
	public boolean shouldBreak() { throw new UnsupportedOperationException(); }
	public boolean willBreakNextUse() { throw new UnsupportedOperationException(); }
	public void damage(int amount, ServerWorld world, ServerPlayerEntity player, Consumer<Item> breakCallback) { throw new UnsupportedOperationException(); }
	private int calculateDamage(int baseDamage, ServerWorld world, ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	private void onDurabilityChange(int damage, ServerPlayerEntity player, Consumer<Item> breakCallback) { throw new UnsupportedOperationException(); }
	public void damage(int amount, PlayerEntity player) { throw new UnsupportedOperationException(); }
	public void damage(int amount, LivingEntity entity, Hand hand) { throw new UnsupportedOperationException(); }
	public void damage(int amount, LivingEntity entity, EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	public ItemStack damage(int amount, ItemConvertible itemAfterBreaking, LivingEntity entity, EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	public boolean isItemBarVisible() { throw new UnsupportedOperationException(); }
	public int getItemBarStep() { throw new UnsupportedOperationException(); }
	public int getItemBarColor() { throw new UnsupportedOperationException(); }
	public boolean onStackClicked(Slot slot, ClickType clickType, PlayerEntity player) { throw new UnsupportedOperationException(); }
	public boolean onClicked(ItemStack stack, Slot slot, ClickType clickType, PlayerEntity player, StackReference cursorStackReference) { throw new UnsupportedOperationException(); }
	public boolean postHit(LivingEntity target, LivingEntity user) { throw new UnsupportedOperationException(); }
	public void postDamageEntity(LivingEntity target, LivingEntity user) { throw new UnsupportedOperationException(); }
	public void postMine(World world, BlockState state, BlockPos pos, PlayerEntity miner) { throw new UnsupportedOperationException(); }
	public boolean isSuitableFor(BlockState state) { throw new UnsupportedOperationException(); }
	public ActionResult useOnEntity(PlayerEntity user, LivingEntity entity, Hand hand) { throw new UnsupportedOperationException(); }
	public ItemStack copy() { throw new UnsupportedOperationException(); }
	public ItemStack copyWithCount(int count) { throw new UnsupportedOperationException(); }
	public ItemStack withItem(ItemConvertible item) { throw new UnsupportedOperationException(); }
	public ItemStack copyComponentsToNewStack(ItemConvertible item, int count) { throw new UnsupportedOperationException(); }
	private ItemStack copyComponentsToNewStackIgnoreEmpty(ItemConvertible item, int count) { throw new UnsupportedOperationException(); }
	public static boolean areEqual(ItemStack left, ItemStack right) { throw new UnsupportedOperationException(); }
	public static boolean stacksEqual(List<ItemStack> left, List<ItemStack> right) { throw new UnsupportedOperationException(); }
	public static boolean areItemsEqual(ItemStack left, ItemStack right) { throw new UnsupportedOperationException(); }
	public static boolean areItemsAndComponentsEqual(ItemStack stack, ItemStack otherStack) { throw new UnsupportedOperationException(); }
	public static boolean shouldSkipHandAnimationOnSwap(ItemStack from, ItemStack to, Predicate<ComponentType<?>> skippedComponent) { throw new UnsupportedOperationException(); }
	public static MapCodec<ItemStack> createOptionalCodec(String fieldName) { throw new UnsupportedOperationException(); }
	public static int hashCode(ItemStack stack) { throw new UnsupportedOperationException(); }
	public static int listHashCode(List<ItemStack> stacks) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public void inventoryTick(World world, Entity entity, EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	public void onCraftByPlayer(PlayerEntity player, int amount) { throw new UnsupportedOperationException(); }
	public void onCraftByCrafter(World world) { throw new UnsupportedOperationException(); }
	public int getMaxUseTime(LivingEntity user) { throw new UnsupportedOperationException(); }
	public UseAction getUseAction() { throw new UnsupportedOperationException(); }
	public void onStoppedUsing(World world, LivingEntity user, int remainingUseTicks) { throw new UnsupportedOperationException(); }
	public void emitUseGameEvent(Entity user, RegistryEntry.Reference<GameEvent> gameEvent) { throw new UnsupportedOperationException(); }
	public boolean isUsedOnRelease() { throw new UnsupportedOperationException(); }
	public <T>T set(ComponentType<T> type, T value) { throw new UnsupportedOperationException(); }
	public <T>T set(Component<T> component) { throw new UnsupportedOperationException(); }
	public <T>void copy(ComponentType<T> type, ComponentsAccess from) { throw new UnsupportedOperationException(); }
	public <T, U>T apply(ComponentType<T> type, T defaultValue, U change, BiFunction<T, U, T> applier) { throw new UnsupportedOperationException(); }
	public <T>T apply(ComponentType<T> type, T defaultValue, UnaryOperator<T> applier) { throw new UnsupportedOperationException(); }
	public <T>T remove(ComponentType<? extends T> type) { throw new UnsupportedOperationException(); }
	public void applyChanges(ComponentChanges changes) { throw new UnsupportedOperationException(); }
	public void applyUnvalidatedChanges(ComponentChanges changes) { throw new UnsupportedOperationException(); }
	public void applyComponentsFrom(ComponentMap components) { throw new UnsupportedOperationException(); }
	public Text getName() { throw new UnsupportedOperationException(); }
	public Text getCustomName() { throw new UnsupportedOperationException(); }
	public Text getItemName() { throw new UnsupportedOperationException(); }
	public Text getFormattedName() { throw new UnsupportedOperationException(); }
	public <T extends TooltipAppender>void appendComponentTooltip(ComponentType<T> componentType, Item.TooltipContext context, TooltipDisplayComponent displayComponent, Consumer<Text> textConsumer, TooltipType type) { throw new UnsupportedOperationException(); }
	public List<Text> getTooltip(Item.TooltipContext context, PlayerEntity player, TooltipType type) { throw new UnsupportedOperationException(); }
	public void appendTooltip(Item.TooltipContext context, TooltipDisplayComponent displayComponent, PlayerEntity player, TooltipType type, Consumer<Text> textConsumer) { throw new UnsupportedOperationException(); }
	private void appendTooltipIfComponentExists(ComponentType<?> type, Text tooltip, TooltipDisplayComponent displayComponent, Consumer<Text> textConsumer) { throw new UnsupportedOperationException(); }
	private void appendAttributeModifiersTooltip(Consumer<Text> textConsumer, TooltipDisplayComponent displayComponent, PlayerEntity player) { throw new UnsupportedOperationException(); }
	public boolean hasGlint() { throw new UnsupportedOperationException(); }
	public Rarity getRarity() { throw new UnsupportedOperationException(); }
	public boolean isEnchantable() { throw new UnsupportedOperationException(); }
	public void addEnchantment(RegistryEntry<Enchantment> enchantment, int level) { throw new UnsupportedOperationException(); }
	public boolean hasEnchantments() { throw new UnsupportedOperationException(); }
	public ItemEnchantmentsComponent getEnchantments() { throw new UnsupportedOperationException(); }
	public boolean isInFrame() { throw new UnsupportedOperationException(); }
	public void setHolder(Entity holder) { throw new UnsupportedOperationException(); }
	public ItemFrameEntity getFrame() { throw new UnsupportedOperationException(); }
	public Entity getHolder() { throw new UnsupportedOperationException(); }
	public void applyAttributeModifier(AttributeModifierSlot slot, TriConsumer<RegistryEntry<EntityAttribute>, EntityAttributeModifier, AttributeModifiersComponent.Display> consumer) { throw new UnsupportedOperationException(); }
	public void applyAttributeModifiers(EquipmentSlot slot, BiConsumer<RegistryEntry<EntityAttribute>, EntityAttributeModifier> consumer) { throw new UnsupportedOperationException(); }
	public Text toHoverableText() { throw new UnsupportedOperationException(); }
	public SwingAnimationComponent getSwingAnimation() { throw new UnsupportedOperationException(); }
	public boolean canPlaceOn(CachedBlockPosition pos) { throw new UnsupportedOperationException(); }
	public boolean canBreak(CachedBlockPosition pos) { throw new UnsupportedOperationException(); }
	public int getBobbingAnimationTime() { throw new UnsupportedOperationException(); }
	public void setBobbingAnimationTime(int bobbingAnimationTime) { throw new UnsupportedOperationException(); }
	public int getCount() { throw new UnsupportedOperationException(); }
	public void setCount(int count) { throw new UnsupportedOperationException(); }
	public void capCount(int maxCount) { throw new UnsupportedOperationException(); }
	public void increment(int amount) { throw new UnsupportedOperationException(); }
	public void decrement(int amount) { throw new UnsupportedOperationException(); }
	public void decrementUnlessCreative(int amount, LivingEntity entity) { throw new UnsupportedOperationException(); }
	public ItemStack splitUnlessCreative(int amount, LivingEntity entity) { throw new UnsupportedOperationException(); }
	public void usageTick(World world, LivingEntity user, int remainingUseTicks) { throw new UnsupportedOperationException(); }
	public void onItemEntityDestroyed(ItemEntity entity) { throw new UnsupportedOperationException(); }
	public boolean takesDamageFrom(DamageSource source) { throw new UnsupportedOperationException(); }
	public boolean canRepairWith(ItemStack ingredient) { throw new UnsupportedOperationException(); }
	public boolean canMine(BlockState state, World world, BlockPos pos, PlayerEntity player) { throw new UnsupportedOperationException(); }
	public DamageSource getDamageSource(LivingEntity attacker, Supplier<DamageSource> fallbackSupplier) { throw new UnsupportedOperationException(); }
	public ItemStack() {}
}
