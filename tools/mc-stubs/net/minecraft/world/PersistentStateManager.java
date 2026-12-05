package net.minecraft.world;

import com.google.common.collect.Iterables;
import com.mojang.datafixers.DataFixer;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import net.minecraft.SharedConstants;
import net.minecraft.datafixer.DataFixTypes;
import net.minecraft.nbt.*;
import net.minecraft.registry.RegistryOps;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.FixedBufferInputStream;
import net.minecraft.util.Util;
import net.minecraft.util.math.MathHelper;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;

public class PersistentStateManager implements AutoCloseable {
	private static Logger LOGGER;
	private static int GZIP_MAGIC;
	private static int COMPRESSION_HEADER_SIZE;
	private static int DEFAULT_DATA_VERSION;
	private Map<PersistentStateType<?>, Optional<PersistentState>> loadedStates;
	private DataFixer dataFixer;
	private RegistryWrapper.WrapperLookup registries;
	private Path directory;
	private CompletableFuture<?> savingFuture;
	public PersistentStateManager(Path directory, DataFixer dataFixer, RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	private Path getFile(String id) { throw new UnsupportedOperationException(); }
	public <T extends PersistentState>T getOrCreate(PersistentStateType<T> type) { throw new UnsupportedOperationException(); }
	public <T extends PersistentState>T get(PersistentStateType<T> type) { throw new UnsupportedOperationException(); }
	private <T extends PersistentState>T readFromFile(PersistentStateType<T> type) { throw new UnsupportedOperationException(); }
	public <T extends PersistentState>void set(PersistentStateType<T> type, T state) { throw new UnsupportedOperationException(); }
	public NbtCompound readNbt(String id, DataFixTypes dataFixTypes, int currentSaveVersion) throws IOException { throw new UnsupportedOperationException(); }
	private static NbtCompound readUncompressed(PushbackInputStream stream) throws IOException { throw new UnsupportedOperationException(); }
	private boolean isCompressed(PushbackInputStream stream) throws IOException { throw new UnsupportedOperationException(); }
	public CompletableFuture<?> startSaving() { throw new UnsupportedOperationException(); }
	private Map<PersistentStateType<?>, NbtCompound> collectStatesToSave() { throw new UnsupportedOperationException(); }
	private <T extends PersistentState>NbtCompound encode(PersistentStateType<T> type, PersistentState state, RegistryOps<NbtElement> ops) { throw new UnsupportedOperationException(); }
	private void save(PersistentStateType<?> type, NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public void save() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public PersistentStateManager() {}
}
