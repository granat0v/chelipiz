package net.minecraft.world.poi;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Maps;
import net.minecraft.block.BedBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.enums.BedPart;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public class PointOfInterestTypes {
	public static RegistryKey<PointOfInterestType> ARMORER;
	public static RegistryKey<PointOfInterestType> BUTCHER;
	public static RegistryKey<PointOfInterestType> CARTOGRAPHER;
	public static RegistryKey<PointOfInterestType> CLERIC;
	public static RegistryKey<PointOfInterestType> FARMER;
	public static RegistryKey<PointOfInterestType> FISHERMAN;
	public static RegistryKey<PointOfInterestType> FLETCHER;
	public static RegistryKey<PointOfInterestType> LEATHERWORKER;
	public static RegistryKey<PointOfInterestType> LIBRARIAN;
	public static RegistryKey<PointOfInterestType> MASON;
	public static RegistryKey<PointOfInterestType> SHEPHERD;
	public static RegistryKey<PointOfInterestType> TOOLSMITH;
	public static RegistryKey<PointOfInterestType> WEAPONSMITH;
	public static RegistryKey<PointOfInterestType> HOME;
	public static RegistryKey<PointOfInterestType> MEETING;
	public static RegistryKey<PointOfInterestType> BEEHIVE;
	public static RegistryKey<PointOfInterestType> BEE_NEST;
	public static RegistryKey<PointOfInterestType> NETHER_PORTAL;
	public static RegistryKey<PointOfInterestType> LODESTONE;
	public static RegistryKey<PointOfInterestType> LIGHTNING_ROD;
	public static RegistryKey<PointOfInterestType> TEST_INSTANCE;
	private static Set<BlockState> BED_HEADS;
	private static Set<BlockState> CAULDRONS;
	private static Set<BlockState> LIGHTNING_ROD_STATES;
	private static Map<BlockState, RegistryEntry<PointOfInterestType>> POI_STATES_TO_TYPE;
	private static Set<BlockState> getStatesOfBlock(Block block) { throw new UnsupportedOperationException(); }
	private static RegistryKey<PointOfInterestType> of(String id) { throw new UnsupportedOperationException(); }
	private static PointOfInterestType register(Registry<PointOfInterestType> registry, RegistryKey<PointOfInterestType> key, Set<BlockState> states, int ticketCount, int searchDistance) { throw new UnsupportedOperationException(); }
	private static void registerStates(RegistryEntry<PointOfInterestType> poiTypeEntry, Set<BlockState> states) { throw new UnsupportedOperationException(); }
	public static Optional<RegistryEntry<PointOfInterestType>> getTypeForState(BlockState state) { throw new UnsupportedOperationException(); }
	public static boolean isPointOfInterest(BlockState state) { throw new UnsupportedOperationException(); }
	public static PointOfInterestType registerAndGetDefault(Registry<PointOfInterestType> registry) { throw new UnsupportedOperationException(); }
}
