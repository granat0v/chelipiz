package net.minecraft.data.advancement.vanilla;

import com.google.common.collect.Sets;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.logging.LogUtils;
import net.minecraft.advancement.*;
import net.minecraft.advancement.criterion.*;
import net.minecraft.block.*;
import net.minecraft.block.entity.BannerPattern;
import net.minecraft.block.entity.DecoratedPotBlockEntity;
import net.minecraft.block.entity.Sherds;
import net.minecraft.block.enums.CreakingHeartState;
import net.minecraft.data.advancement.AdvancementTabGenerator;
import net.minecraft.data.recipe.VanillaRecipeGenerator;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.loot.LootTables;
import net.minecraft.loot.condition.*;
import net.minecraft.predicate.*;
import net.minecraft.predicate.component.ComponentPredicateTypes;
import net.minecraft.predicate.component.ComponentsPredicate;
import net.minecraft.predicate.entity.*;
import net.minecraft.predicate.item.ItemPredicate;
import net.minecraft.predicate.item.JukeboxPlayablePredicate;
import net.minecraft.recipe.Recipe;
import net.minecraft.registry.*;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.*;
import net.minecraft.state.property.Properties;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3i;
import net.minecraft.village.raid.Raid;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeKeys;
import net.minecraft.world.biome.source.MultiNoiseBiomeSourceParameterList;
import net.minecraft.world.gen.structure.StructureKeys;
import org.slf4j.Logger;
import java.util.*;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class VanillaAdventureTabAdvancementGenerator implements AdvancementTabGenerator {
	private static Logger LOGGER;
	private static int OVERWORLD_HEIGHT;
	private static int OVERWORLD_MAX_Y;
	private static int OVERWORLD_MIN_Y;
	private static int OVERWORLD_BEDROCK_LAYER_HEIGHT;
	private static Map<SpawnGroup, Set<EntityType<?>>> EXCEPTIONS;
	private static List<EntityType<?>> MONSTERS;
	private static AdvancementCriterion<LightningStrikeCriterion.Conditions> createLightningStrike(NumberRange.IntRange range, Optional<EntityPredicate> entity) { throw new UnsupportedOperationException(); }
	private static AdvancementCriterion<UsingItemCriterion.Conditions> createLookingAtEntityUsing(EntityPredicate.Builder lookingAt, ItemPredicate.Builder using) { throw new UnsupportedOperationException(); }
	public void accept(RegistryWrapper.WrapperLookup registries, Consumer<AdvancementEntry> exporter) { throw new UnsupportedOperationException(); }
	public static AdvancementEntry createKillMobAdvancements(AdvancementEntry parent, Consumer<AdvancementEntry> exporter, RegistryEntryLookup<EntityType<?>> entityTypeRegistry, List<EntityType<?>> entityTypes) { throw new UnsupportedOperationException(); }
	private static AdvancementCriterion<ItemCriterion.Conditions> requirePlacedBlockReadByComparator(RegistryEntryLookup<Block> blockRegistry, Block block) { throw new UnsupportedOperationException(); }
	private static AdvancementCriterion<ItemCriterion.Conditions> requirePlacedComparatorReadingBlock(RegistryEntryLookup<Block> blockRegistry, Block block) { throw new UnsupportedOperationException(); }
	private static AdvancementCriterion<ItemCriterion.Conditions> requirePlacedPaleOakLog(RegistryEntryLookup<Block> blockRegistry, TagKey<Block> paleOakLogBlocks) { throw new UnsupportedOperationException(); }
	private static Advancement.Builder requireAllExclusiveTrimmedArmor(Advancement.Builder builder) { throw new UnsupportedOperationException(); }
	private static Advancement.Builder requireTrimmedArmor(Advancement.Builder builder) { throw new UnsupportedOperationException(); }
	private static Advancement.Builder requireSalvagedSherd(RegistryEntryLookup<Item> itemRegistry, Advancement.Builder builder) { throw new UnsupportedOperationException(); }
	protected static void buildAdventuringTime(RegistryWrapper.WrapperLookup registries, Consumer<AdvancementEntry> exporter, AdvancementEntry parent, MultiNoiseBiomeSourceParameterList.Preset biomeSourceListPreset) { throw new UnsupportedOperationException(); }
	private static Advancement.Builder requireListedMobsKilled(Advancement.Builder builder, RegistryEntryLookup<EntityType<?>> entityTypeRegistry, List<EntityType<?>> entityTypes) { throw new UnsupportedOperationException(); }
	protected static Advancement.Builder requireListedBiomesVisited(Advancement.Builder builder, RegistryWrapper.WrapperLookup registries, List<RegistryKey<Biome>> biomes) { throw new UnsupportedOperationException(); }
	private static List<EntityType<?>> validateKillAllMobsTypeList(List<EntityType<?>> mobTypes, RegistryWrapper<EntityType<?>> entityTypeRegistry) { throw new UnsupportedOperationException(); }
}
