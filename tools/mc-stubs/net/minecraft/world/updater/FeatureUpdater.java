package net.minecraft.world.updater;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Maps;
import com.mojang.datafixers.DataFixer;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongList;
import net.minecraft.datafixer.DataFixTypes;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtHelper;
import net.minecraft.nbt.NbtList;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Util;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.ChunkUpdateState;
import net.minecraft.world.PersistentStateManager;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.function.Supplier;

public class FeatureUpdater implements ChunkUpdater {
	public static int TARGET_DATA_VERSION;
	private static int STRUCTURE_SEARCH_RADIUS;
	private static Map<String, String> OLD_TO_NEW;
	private static Map<String, String> ANCIENT_TO_OLD;
	private static java.util.Set<String> NEW_STRUCTURE_NAMES;
	private boolean needsUpdate;
	private Map<String, Long2ObjectMap<NbtCompound>> featureIdToChunkNbt;
	private Map<String, ChunkUpdateState> updateStates;
	private PersistentStateManager persistentStateManager;
	private List<String> oldNames;
	private List<String> newNames;
	private DataFixer dataFixer;
	private boolean initialized;
	public FeatureUpdater(PersistentStateManager persistentStateManager, List<String> oldNames, List<String> newNames, DataFixer dataFixer) { throw new UnsupportedOperationException(); }
	public void markChunkDone(ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	public int targetDataVersion() { throw new UnsupportedOperationException(); }
	public NbtCompound applyFix(NbtCompound nbt) { throw new UnsupportedOperationException(); }
	private NbtCompound getUpdatedReferences(NbtCompound nbt) { throw new UnsupportedOperationException(); }
	private boolean needsUpdate(int chunkX, int chunkZ, String id) { throw new UnsupportedOperationException(); }
	private boolean needsUpdate(int chunkX, int chunkZ) { throw new UnsupportedOperationException(); }
	private NbtCompound getUpdatedStarts(NbtCompound nbt, ChunkPos pos) { throw new UnsupportedOperationException(); }
	private synchronized void init(PersistentStateManager stateManager) { throw new UnsupportedOperationException(); }
	public static Supplier<ChunkUpdater> create(RegistryKey<World> world, Supplier< PersistentStateManager> persistentStateManagerSupplier, DataFixer dataFixer) { throw new UnsupportedOperationException(); }
	public FeatureUpdater() {}
}
