package net.minecraft.server.command;

import com.google.common.base.Stopwatch;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.logging.LogUtils;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.command.argument.RegistryEntryPredicateArgumentType;
import net.minecraft.command.argument.RegistryPredicateArgumentType;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.ClickEvent;
import net.minecraft.text.HoverEvent;
import net.minecraft.text.Text;
import net.minecraft.text.Texts;
import net.minecraft.util.Formatting;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.gen.structure.Structure;
import net.minecraft.world.poi.PointOfInterestStorage;
import net.minecraft.world.poi.PointOfInterestType;
import org.slf4j.Logger;
import java.time.Duration;
import java.util.Optional;

public class LocateCommand {
	private static Logger LOGGER;
	private static DynamicCommandExceptionType STRUCTURE_NOT_FOUND_EXCEPTION;
	private static DynamicCommandExceptionType STRUCTURE_INVALID_EXCEPTION;
	private static DynamicCommandExceptionType BIOME_NOT_FOUND_EXCEPTION;
	private static DynamicCommandExceptionType POI_NOT_FOUND_EXCEPTION;
	private static int LOCATE_STRUCTURE_RADIUS;
	private static int LOCATE_BIOME_RADIUS;
	private static int LOCATE_BIOME_HORIZONTAL_BLOCK_CHECK_INTERVAL;
	private static int LOCATE_BIOME_VERTICAL_BLOCK_CHECK_INTERVAL;
	private static int LOCATE_POI_RADIUS;
	public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess registryAccess) { throw new UnsupportedOperationException(); }
	private static Optional<? extends RegistryEntryList.ListBacked<Structure>> getStructureListForPredicate(RegistryPredicateArgumentType.RegistryPredicate<Structure> predicate, Registry<Structure> structureRegistry) { throw new UnsupportedOperationException(); }
	private static int executeLocateStructure(ServerCommandSource source, RegistryPredicateArgumentType.RegistryPredicate<Structure> predicate) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeLocateBiome(ServerCommandSource source, RegistryEntryPredicateArgumentType.EntryPredicate<Biome> predicate) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeLocatePoi(ServerCommandSource source, RegistryEntryPredicateArgumentType.EntryPredicate<PointOfInterestType> predicate) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static int sendCoordinates(ServerCommandSource source, RegistryEntryPredicateArgumentType.EntryPredicate<?> predicate, BlockPos currentPos, Pair<BlockPos, ? extends RegistryEntry<?>> result, String successMessage, boolean includeY, Duration timeTaken) { throw new UnsupportedOperationException(); }
	public static int sendCoordinates(ServerCommandSource source, RegistryPredicateArgumentType.RegistryPredicate<?> structure, BlockPos currentPos, Pair<BlockPos, ? extends RegistryEntry<?>> result, String successMessage, boolean includeY, Duration timeTaken) { throw new UnsupportedOperationException(); }
	private static int sendCoordinates(ServerCommandSource source, BlockPos currentPos, Pair<BlockPos, ? extends RegistryEntry<?>> result, String successMessage, boolean includeY, String entryString, Duration timeTaken) { throw new UnsupportedOperationException(); }
	private static float getDistance(int x1, int y1, int x2, int y2) { throw new UnsupportedOperationException(); }
}
