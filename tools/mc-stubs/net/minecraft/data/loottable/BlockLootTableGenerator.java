package net.minecraft.data.loottable;

import net.fabricmc.fabric.api.datagen.v1.loot.FabricBlockLootTableGenerator;
import net.minecraft.block.*;
import net.minecraft.block.enums.DoubleBlockHalf;
import net.minecraft.block.enums.SlabType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.Item;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.Items;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.condition.*;
import net.minecraft.loot.context.LootContextParameters;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.entry.LeafEntry;
import net.minecraft.loot.entry.LootPoolEntry;
import net.minecraft.loot.function.*;
import net.minecraft.loot.operator.BoundedIntUnaryOperator;
import net.minecraft.loot.provider.number.BinomialLootNumberProvider;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
import net.minecraft.loot.provider.number.LootNumberProvider;
import net.minecraft.loot.provider.number.UniformLootNumberProvider;
import net.minecraft.predicate.BlockPredicate;
import net.minecraft.predicate.NumberRange;
import net.minecraft.predicate.StatePredicate;
import net.minecraft.predicate.component.ComponentPredicateTypes;
import net.minecraft.predicate.component.ComponentsPredicate;
import net.minecraft.predicate.entity.LocationPredicate;
import net.minecraft.predicate.item.EnchantmentPredicate;
import net.minecraft.predicate.item.EnchantmentsPredicate;
import net.minecraft.predicate.item.ItemPredicate;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.state.property.Property;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import java.util.*;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.stream.IntStream;

public abstract class BlockLootTableGenerator implements LootTableGenerator, FabricBlockLootTableGenerator {
	protected RegistryWrapper.WrapperLookup registries;
	protected Set<Item> explosionImmuneItems;
	protected FeatureSet requiredFeatures;
	protected Map<RegistryKey<LootTable>, LootTable.Builder> lootTables;
	protected static float[] SAPLING_DROP_CHANCE;
	private static float[] LEAVES_STICK_DROP_CHANCE;
	public LootCondition.Builder createSilkTouchCondition() { throw new UnsupportedOperationException(); }
	public LootCondition.Builder createWithoutSilkTouchCondition() { throw new UnsupportedOperationException(); }
	public LootCondition.Builder createWithShearsCondition() { throw new UnsupportedOperationException(); }
	public final LootCondition.Builder createWithSilkTouchOrShearsCondition() { throw new UnsupportedOperationException(); }
	public final LootCondition.Builder createWithoutShearsOrSilkTouchCondition() { throw new UnsupportedOperationException(); }
	public BlockLootTableGenerator(Set<Item> explosionImmuneItems, FeatureSet requiredFeatures, RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public BlockLootTableGenerator(Set<Item> explosionImmuneItems, FeatureSet requiredFeatures, Map<RegistryKey<LootTable>, LootTable.Builder> lootTables, RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public <T extends LootFunctionConsumingBuilder<T>>T applyExplosionDecay(ItemConvertible drop, LootFunctionConsumingBuilder<T> builder) { throw new UnsupportedOperationException(); }
	public <T extends LootConditionConsumingBuilder<T>>T addSurvivesExplosionCondition(ItemConvertible drop, LootConditionConsumingBuilder<T> builder) { throw new UnsupportedOperationException(); }
	public LootTable.Builder drops(ItemConvertible drop) { throw new UnsupportedOperationException(); }
	public static LootTable.Builder drops(Block drop, LootCondition.Builder conditionBuilder, LootPoolEntry.Builder<?> child) { throw new UnsupportedOperationException(); }
	public LootTable.Builder dropsWithSilkTouch(Block block, LootPoolEntry.Builder<?> loot) { throw new UnsupportedOperationException(); }
	public LootTable.Builder dropsWithShears(Block block, LootPoolEntry.Builder<?> loot) { throw new UnsupportedOperationException(); }
	public LootTable.Builder dropsWithSilkTouchOrShears(Block block, LootPoolEntry.Builder<?> loot) { throw new UnsupportedOperationException(); }
	public LootTable.Builder drops(Block withSilkTouch, ItemConvertible withoutSilkTouch) { throw new UnsupportedOperationException(); }
	public LootTable.Builder drops(ItemConvertible drop, LootNumberProvider count) { throw new UnsupportedOperationException(); }
	public LootTable.Builder drops(Block block, ItemConvertible drop, LootNumberProvider count) { throw new UnsupportedOperationException(); }
	public final LootTable.Builder dropsWithSilkTouch(ItemConvertible drop) { throw new UnsupportedOperationException(); }
	public final LootTable.Builder pottedPlantDrops(ItemConvertible drop) { throw new UnsupportedOperationException(); }
	public LootTable.Builder slabDrops(Block drop) { throw new UnsupportedOperationException(); }
	public <T extends Comparable<T> & StringIdentifiable>LootTable.Builder dropsWithProperty(Block drop, Property<T> property, T value) { throw new UnsupportedOperationException(); }
	public LootTable.Builder nameableContainerDrops(Block drop) { throw new UnsupportedOperationException(); }
	public LootTable.Builder shulkerBoxDrops(Block drop) { throw new UnsupportedOperationException(); }
	public LootTable.Builder copperOreDrops(Block drop) { throw new UnsupportedOperationException(); }
	public LootTable.Builder lapisOreDrops(Block drop) { throw new UnsupportedOperationException(); }
	public LootTable.Builder redstoneOreDrops(Block drop) { throw new UnsupportedOperationException(); }
	public LootTable.Builder bannerDrops(Block drop) { throw new UnsupportedOperationException(); }
	public LootTable.Builder beeNestDrops(Block drop) { throw new UnsupportedOperationException(); }
	public LootTable.Builder beehiveDrops(Block drop) { throw new UnsupportedOperationException(); }
	public LootTable.Builder glowBerryDrops(Block drop) { throw new UnsupportedOperationException(); }
	public LootTable.Builder copperGolemStatueDrops(Block drop) { throw new UnsupportedOperationException(); }
	public LootTable.Builder oreDrops(Block withSilkTouch, Item withoutSilkTouch) { throw new UnsupportedOperationException(); }
	public LootTable.Builder mushroomBlockDrops(Block withSilkTouch, ItemConvertible withoutSilkTouch) { throw new UnsupportedOperationException(); }
	public LootTable.Builder shortPlantDrops(Block withShears) { throw new UnsupportedOperationException(); }
	public LootTable.Builder cropStemDrops(Block stem, Item drop) { throw new UnsupportedOperationException(); }
	public LootTable.Builder attachedCropStemDrops(Block stem, Item drop) { throw new UnsupportedOperationException(); }
	public LootTable.Builder dropsWithShears(ItemConvertible item) { throw new UnsupportedOperationException(); }
	public LootTable.Builder dropsWithSilkTouchOrShears(ItemConvertible item) { throw new UnsupportedOperationException(); }
	public LootTable.Builder multifaceGrowthDrops(Block drop, LootCondition.Builder condition) { throw new UnsupportedOperationException(); }
	public LootTable.Builder multifaceGrowthDrops(Block drop) { throw new UnsupportedOperationException(); }
	public LootTable.Builder paleMossCarpetDrops(Block block) { throw new UnsupportedOperationException(); }
	public LootTable.Builder leavesDrops(Block leaves, Block sapling, float... saplingChance) { throw new UnsupportedOperationException(); }
	public LootTable.Builder oakLeavesDrops(Block leaves, Block sapling, float... saplingChance) { throw new UnsupportedOperationException(); }
	public LootTable.Builder mangroveLeavesDrops(Block leaves) { throw new UnsupportedOperationException(); }
	public LootTable.Builder cropDrops(Block crop, Item product, Item seeds, LootCondition.Builder condition) { throw new UnsupportedOperationException(); }
	public LootTable.Builder seagrassDrops(Block seagrass) { throw new UnsupportedOperationException(); }
	public LootTable.Builder tallPlantDrops(Block tallPlant, Block shortPlant) { throw new UnsupportedOperationException(); }
	public LootTable.Builder candleDrops(Block candle) { throw new UnsupportedOperationException(); }
	public LootTable.Builder segmentedDrops(Block segmented) { throw new UnsupportedOperationException(); }
	public static LootTable.Builder candleCakeDrops(Block candleCake) { throw new UnsupportedOperationException(); }
	public static LootTable.Builder dropsNothing() { throw new UnsupportedOperationException(); }
	public abstract void generate();
	public void accept(BiConsumer<RegistryKey<LootTable>, LootTable.Builder> lootTableBiConsumer) { throw new UnsupportedOperationException(); }
	public void addVinePlantDrop(Block vine, Block vinePlant) { throw new UnsupportedOperationException(); }
	public LootTable.Builder doorDrops(Block block) { throw new UnsupportedOperationException(); }
	public void addPottedPlantDrops(Block block) { throw new UnsupportedOperationException(); }
	public void addDropWithSilkTouch(Block block, Block drop) { throw new UnsupportedOperationException(); }
	public void addDrop(Block block, ItemConvertible drop) { throw new UnsupportedOperationException(); }
	public void addDropWithSilkTouch(Block block) { throw new UnsupportedOperationException(); }
	public void addDrop(Block block) { throw new UnsupportedOperationException(); }
	public void addDrop(Block block, Function<Block, LootTable.Builder> lootTableFunction) { throw new UnsupportedOperationException(); }
	public void addDrop(Block block, LootTable.Builder lootTable) { throw new UnsupportedOperationException(); }
	public BlockLootTableGenerator() {}
}
