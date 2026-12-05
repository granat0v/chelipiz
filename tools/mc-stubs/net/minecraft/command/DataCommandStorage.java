package net.minecraft.command;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.datafixer.DataFixTypes;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.Identifier;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.world.PersistentStateManager;
import net.minecraft.world.PersistentStateType;
import org.jspecify.annotations.Nullable;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;

public class DataCommandStorage {
	private static String COMMAND_STORAGE_PREFIX;
	private Map<String, PersistentState> storages;
	private PersistentStateManager stateManager;
	public DataCommandStorage(PersistentStateManager stateManager) { throw new UnsupportedOperationException(); }
	public NbtCompound get(Identifier id) { throw new UnsupportedOperationException(); }
	private PersistentState getStorage(String namespace) { throw new UnsupportedOperationException(); }
	private PersistentState getOrCreateStorage(String namespace) { throw new UnsupportedOperationException(); }
	public void set(Identifier id, NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public Stream<Identifier> getIds() { throw new UnsupportedOperationException(); }
	static String getSaveKey(String namespace) { throw new UnsupportedOperationException(); }
	static class PersistentState extends net.minecraft.world.PersistentState {
		public static Codec<PersistentState> CODEC;
		private Map<String, NbtCompound> map;
		public PersistentState(Map<String, NbtCompound> map) { throw new UnsupportedOperationException(); }
		public PersistentState() { throw new UnsupportedOperationException(); }
		public static PersistentStateType<PersistentState> createStateType(String id) { throw new UnsupportedOperationException(); }
		public NbtCompound get(String name) { throw new UnsupportedOperationException(); }
		public void set(String name, NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public Stream<Identifier> getIds(String namespace) { throw new UnsupportedOperationException(); }
	}
	public DataCommandStorage() {}
}
