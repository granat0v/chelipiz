package net.minecraft.data.loottable.vanilla;

import net.minecraft.block.*;
import net.minecraft.block.enums.BedPart;
import net.minecraft.block.enums.DoubleBlockHalf;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.data.loottable.BlockLootTableGenerator;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.Item;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.Items;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.condition.*;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.context.LootContextParameters;
import net.minecraft.loot.entry.*;
import net.minecraft.loot.function.ApplyBonusLootFunction;
import net.minecraft.loot.function.CopyComponentsLootFunction;
import net.minecraft.loot.function.LimitCountLootFunction;
import net.minecraft.loot.function.SetCountLootFunction;
import net.minecraft.loot.operator.BoundedIntUnaryOperator;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
import net.minecraft.loot.provider.number.UniformLootNumberProvider;
import net.minecraft.predicate.StatePredicate;
import net.minecraft.predicate.item.ItemPredicate;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class VanillaBlockLootTableGenerator extends BlockLootTableGenerator {
	private static float[] JUNGLE_SAPLING_DROP_CHANCE;
	private static Set<Item> EXPLOSION_IMMUNE;
	public VanillaBlockLootTableGenerator(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public void generate() { throw new UnsupportedOperationException(); }
	private LootTable.Builder decoratedPotDrops(Block block) { throw new UnsupportedOperationException(); }
	private LootTable.Builder pitcherCropDrops() { throw new UnsupportedOperationException(); }
	private LootTable.Builder skullDrops(Block skull) { throw new UnsupportedOperationException(); }
	public VanillaBlockLootTableGenerator() {}
}
