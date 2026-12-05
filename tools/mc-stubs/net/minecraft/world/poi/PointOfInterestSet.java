package net.minecraft.world.poi;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.shorts.Short2ObjectMap;
import it.unimi.dsi.fastutil.shorts.Short2ObjectOpenHashMap;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Util;
import net.minecraft.util.annotation.Debug;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.world.debug.data.PoiDebugData;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class PointOfInterestSet {
	private static Logger LOGGER;
	private Short2ObjectMap<PointOfInterest> pointsOfInterestByPos;
	private Map<RegistryEntry<PointOfInterestType>, Set<PointOfInterest>> pointsOfInterestByType;
	private Runnable updateListener;
	private boolean valid;
	public PointOfInterestSet(Runnable updateListener) { throw new UnsupportedOperationException(); }
	public PointOfInterestSet(Runnable updateListener, boolean valid, List<PointOfInterest> pois) { throw new UnsupportedOperationException(); }
	public Serialized toSerialized() { throw new UnsupportedOperationException(); }
	public Stream<PointOfInterest> get(Predicate<RegistryEntry<PointOfInterestType>> typePredicate, PointOfInterestStorage.OccupationStatus occupationStatus) { throw new UnsupportedOperationException(); }
	public PointOfInterest add(BlockPos pos, RegistryEntry<PointOfInterestType> type) { throw new UnsupportedOperationException(); }
	private boolean add(PointOfInterest poi) { throw new UnsupportedOperationException(); }
	public void remove(BlockPos pos) { throw new UnsupportedOperationException(); }
	public int getFreeTickets(BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean releaseTicket(BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean test(BlockPos pos, Predicate<RegistryEntry<PointOfInterestType>> predicate) { throw new UnsupportedOperationException(); }
	public Optional<RegistryEntry<PointOfInterestType>> getType(BlockPos pos) { throw new UnsupportedOperationException(); }
	private Optional<PointOfInterest> get(BlockPos pos) { throw new UnsupportedOperationException(); }
	public Optional<PoiDebugData> getDebugData(BlockPos pos) { throw new UnsupportedOperationException(); }
	public void updatePointsOfInterest(Consumer<BiConsumer<BlockPos, RegistryEntry<PointOfInterestType>>> updater) { throw new UnsupportedOperationException(); }
	private void clear() { throw new UnsupportedOperationException(); }
	boolean isValid() { throw new UnsupportedOperationException(); }
	public record Serialized(boolean isValid, List<PointOfInterest.Serialized> records) {
		public static Codec<Serialized> CODEC;
		public PointOfInterestSet toPointOfInterestSet(Runnable updateListener) { throw new UnsupportedOperationException(); }
	}
	public PointOfInterestSet() {}
}
