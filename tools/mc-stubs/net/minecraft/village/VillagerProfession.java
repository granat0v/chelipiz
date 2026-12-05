package net.minecraft.village;

import com.google.common.collect.ImmutableSet;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.PointOfInterestTypeTags;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.world.poi.PointOfInterestType;
import net.minecraft.world.poi.PointOfInterestTypes;
import org.jspecify.annotations.Nullable;
import java.util.function.Predicate;

public record VillagerProfession(Text id, Predicate<RegistryEntry<PointOfInterestType>> heldWorkstation, Predicate<RegistryEntry<PointOfInterestType>> acquirableWorkstation, ImmutableSet<Item> gatherableItems, ImmutableSet<Block> secondaryJobSites, SoundEvent workSound) {
	public static Predicate<RegistryEntry<PointOfInterestType>> IS_ACQUIRABLE_JOB_SITE;
	public static RegistryKey<VillagerProfession> NONE;
	public static RegistryKey<VillagerProfession> ARMORER;
	public static RegistryKey<VillagerProfession> BUTCHER;
	public static RegistryKey<VillagerProfession> CARTOGRAPHER;
	public static RegistryKey<VillagerProfession> CLERIC;
	public static RegistryKey<VillagerProfession> FARMER;
	public static RegistryKey<VillagerProfession> FISHERMAN;
	public static RegistryKey<VillagerProfession> FLETCHER;
	public static RegistryKey<VillagerProfession> LEATHERWORKER;
	public static RegistryKey<VillagerProfession> LIBRARIAN;
	public static RegistryKey<VillagerProfession> MASON;
	public static RegistryKey<VillagerProfession> NITWIT;
	public static RegistryKey<VillagerProfession> SHEPHERD;
	public static RegistryKey<VillagerProfession> TOOLSMITH;
	public static RegistryKey<VillagerProfession> WEAPONSMITH;
	private static RegistryKey<VillagerProfession> of(String id) { throw new UnsupportedOperationException(); }
	private static VillagerProfession register(Registry<VillagerProfession> registry, RegistryKey<VillagerProfession> key, RegistryKey<PointOfInterestType> heldWorkstation, SoundEvent workSound) { throw new UnsupportedOperationException(); }
	private static VillagerProfession register(Registry<VillagerProfession> registry, RegistryKey<VillagerProfession> key, Predicate<RegistryEntry<PointOfInterestType>> heldWorkstation, Predicate<RegistryEntry<PointOfInterestType>> acquirableWorkstation, SoundEvent workSound) { throw new UnsupportedOperationException(); }
	private static VillagerProfession register(Registry<VillagerProfession> registry, RegistryKey<VillagerProfession> key, RegistryKey<PointOfInterestType> heldWorkstation, ImmutableSet<Item> gatherableItems, ImmutableSet<Block> secondaryJobSites, SoundEvent workSound) { throw new UnsupportedOperationException(); }
	private static VillagerProfession register(Registry<VillagerProfession> registry, RegistryKey<VillagerProfession> key, Predicate<RegistryEntry<PointOfInterestType>> heldWorkstation, Predicate<RegistryEntry<PointOfInterestType>> acquirableWorkstation, ImmutableSet<Item> gatherableItems, ImmutableSet<Block> secondaryJobSites, SoundEvent workSound) { throw new UnsupportedOperationException(); }
	public static VillagerProfession registerAndGetDefault(Registry<VillagerProfession> registry) { throw new UnsupportedOperationException(); }
}
