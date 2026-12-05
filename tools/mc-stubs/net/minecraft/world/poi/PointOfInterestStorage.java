package net.minecraft.world.poi;

import com.mojang.datafixers.DataFixer;
import com.mojang.datafixers.util.Pair;
import it.unimi.dsi.fastutil.longs.Long2ByteMap;
import it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import net.minecraft.block.BlockState;
import net.minecraft.datafixer.DataFixTypes;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.PointOfInterestTypeTags;
import net.minecraft.server.world.ChunkErrorHandler;
import net.minecraft.util.Util;
import net.minecraft.util.annotation.Debug;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.HeightLimitView;
import net.minecraft.world.SectionDistanceLevelPropagator;
import net.minecraft.world.WorldView;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.ChunkStatus;
import net.minecraft.world.debug.data.PoiDebugData;
import net.minecraft.world.storage.SerializingRegionBasedStorage;
import net.minecraft.world.storage.StorageKey;
import net.minecraft.world.storage.VersionedChunkStorage;
import org.jspecify.annotations.Nullable;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.BiPredicate;
import java.util.function.BooleanSupplier;
import java.util.function.Predicate;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class PointOfInterestStorage extends SerializingRegionBasedStorage<PointOfInterestSet, PointOfInterestSet.Serialized> {
	public static int SEARCH_RADIUS;
	public static int OCCUPATION_LIMIT;
	private PointOfInterestDistanceTracker pointOfInterestDistanceTracker;
	private LongSet preloadedChunks;
	public PointOfInterestStorage(StorageKey storageKey, Path directory, DataFixer dataFixer, boolean dsync, DynamicRegistryManager registryManager, ChunkErrorHandler errorHandler, HeightLimitView world) { throw new UnsupportedOperationException(); }
	public PointOfInterest add(BlockPos pos, RegistryEntry<PointOfInterestType> type) { throw new UnsupportedOperationException(); }
	public void remove(BlockPos pos) { throw new UnsupportedOperationException(); }
	public long count(Predicate<RegistryEntry<PointOfInterestType>> typePredicate, BlockPos pos, int radius, OccupationStatus occupationStatus) { throw new UnsupportedOperationException(); }
	public boolean hasTypeAt(RegistryKey<PointOfInterestType> type, BlockPos pos) { throw new UnsupportedOperationException(); }
	public Stream<PointOfInterest> getInSquare(Predicate<RegistryEntry<PointOfInterestType>> typePredicate, BlockPos pos, int radius, OccupationStatus occupationStatus) { throw new UnsupportedOperationException(); }
	public Stream<PointOfInterest> getInCircle(Predicate<RegistryEntry<PointOfInterestType>> typePredicate, BlockPos pos, int radius, OccupationStatus occupationStatus) { throw new UnsupportedOperationException(); }
	public Stream<PointOfInterest> getInChunk(Predicate<RegistryEntry<PointOfInterestType>> typePredicate, ChunkPos chunkPos, OccupationStatus occupationStatus) { throw new UnsupportedOperationException(); }
	public Stream<BlockPos> getPositions(Predicate<RegistryEntry<PointOfInterestType>> typePredicate, Predicate<BlockPos> posPredicate, BlockPos pos, int radius, OccupationStatus occupationStatus) { throw new UnsupportedOperationException(); }
	public Stream<Pair<RegistryEntry<PointOfInterestType>, BlockPos>> getTypesAndPositions(Predicate<RegistryEntry<PointOfInterestType>> typePredicate, Predicate<BlockPos> posPredicate, BlockPos pos, int radius, OccupationStatus occupationStatus) { throw new UnsupportedOperationException(); }
	public Stream<Pair<RegistryEntry<PointOfInterestType>, BlockPos>> getSortedTypesAndPositions(Predicate<RegistryEntry<PointOfInterestType>> typePredicate, Predicate<BlockPos> posPredicate, BlockPos pos, int radius, OccupationStatus occupationStatus) { throw new UnsupportedOperationException(); }
	public Optional<BlockPos> getPosition(Predicate<RegistryEntry<PointOfInterestType>> typePredicate, Predicate<BlockPos> posPredicate, BlockPos pos, int radius, OccupationStatus occupationStatus) { throw new UnsupportedOperationException(); }
	public Optional<BlockPos> getNearestPosition(Predicate<RegistryEntry<PointOfInterestType>> typePredicate, BlockPos pos, int radius, OccupationStatus occupationStatus) { throw new UnsupportedOperationException(); }
	public Optional<Pair<RegistryEntry<PointOfInterestType>, BlockPos>> getNearestTypeAndPosition(Predicate<RegistryEntry<PointOfInterestType>> typePredicate, BlockPos pos, int radius, OccupationStatus occupationStatus) { throw new UnsupportedOperationException(); }
	public Optional<BlockPos> getNearestPosition(Predicate<RegistryEntry<PointOfInterestType>> typePredicate, Predicate<BlockPos> posPredicate, BlockPos pos, int radius, OccupationStatus occupationStatus) { throw new UnsupportedOperationException(); }
	public Optional<BlockPos> getPosition(Predicate<RegistryEntry<PointOfInterestType>> typePredicate, BiPredicate<RegistryEntry<PointOfInterestType>, BlockPos> posPredicate, BlockPos pos, int radius) { throw new UnsupportedOperationException(); }
	public Optional<BlockPos> getPosition(Predicate<RegistryEntry<PointOfInterestType>> typePredicate, Predicate<BlockPos> posPredicate, OccupationStatus occupationStatus, BlockPos pos, int radius, Random random) { throw new UnsupportedOperationException(); }
	public boolean releaseTicket(BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean test(BlockPos pos, Predicate<RegistryEntry<PointOfInterestType>> predicate) { throw new UnsupportedOperationException(); }
	public Optional<RegistryEntry<PointOfInterestType>> getType(BlockPos pos) { throw new UnsupportedOperationException(); }
	public PoiDebugData getDebugData(BlockPos pos) { throw new UnsupportedOperationException(); }
	public int getDistanceFromNearestOccupied(ChunkSectionPos pos) { throw new UnsupportedOperationException(); }
	boolean isOccupied(long pos) { throw new UnsupportedOperationException(); }
	public void tick(BooleanSupplier shouldKeepTicking) { throw new UnsupportedOperationException(); }
	protected void onUpdate(long pos) { throw new UnsupportedOperationException(); }
	protected void onLoad(long pos) { throw new UnsupportedOperationException(); }
	public void initForPalette(ChunkSectionPos sectionPos, ChunkSection chunkSection) { throw new UnsupportedOperationException(); }
	private static boolean shouldScan(ChunkSection chunkSection) { throw new UnsupportedOperationException(); }
	private void scanAndPopulate(ChunkSection chunkSection, ChunkSectionPos sectionPos, BiConsumer<BlockPos, RegistryEntry<PointOfInterestType>> populator) { throw new UnsupportedOperationException(); }
	public void preloadChunks(WorldView world, BlockPos pos, int radius) { throw new UnsupportedOperationException(); }
	public enum OccupationStatus {
		HAS_SPACE, IS_OCCUPIED, ANY;
		OccupationStatus() {}
		private Predicate<? super PointOfInterest> predicate;
		OccupationStatus(Predicate<? super PointOfInterest> predicate) { throw new UnsupportedOperationException(); }
		public Predicate<? super PointOfInterest> getPredicate() { throw new UnsupportedOperationException(); }
	}
	final class PointOfInterestDistanceTracker extends SectionDistanceLevelPropagator {
		private static int MAX_DISTANCE;
		private static int OCCUPIED_LEVEL;
		private static byte DEFAULT_DISTANCE;
		private Long2ByteMap distances;
		public PointOfInterestDistanceTracker() { throw new UnsupportedOperationException(); }
		protected int getInitialLevel(long id) { throw new UnsupportedOperationException(); }
		protected int getLevel(long id) { throw new UnsupportedOperationException(); }
		protected void setLevel(long id, int level) { throw new UnsupportedOperationException(); }
		public void update() { throw new UnsupportedOperationException(); }
	}
	public PointOfInterestStorage() {}
}
