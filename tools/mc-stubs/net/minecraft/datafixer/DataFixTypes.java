package net.minecraft.datafixer;

import com.mojang.datafixers.DSL.TypeReference;
import com.mojang.datafixers.DataFixer;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import net.minecraft.SharedConstants;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtOps;
import java.util.Set;

public enum DataFixTypes {
	LEVEL, LEVEL_SUMMARY, PLAYER, CHUNK, HOTBAR, OPTIONS, STRUCTURE, STATS, SAVED_DATA_COMMAND_STORAGE, SAVED_DATA_FORCED_CHUNKS, SAVED_DATA_MAP_DATA, SAVED_DATA_MAP_INDEX, SAVED_DATA_RAIDS, SAVED_DATA_RANDOM_SEQUENCES, SAVED_DATA_SCOREBOARD, SAVED_DATA_STOPWATCHES, SAVED_DATA_STRUCTURE_FEATURE_INDICES, SAVED_DATA_WORLD_BORDER, ADVANCEMENTS, POI_CHUNK, WORLD_GEN_SETTINGS, ENTITY_CHUNK, DEBUG_PROFILE;
	DataFixTypes() {}
	public static Set<TypeReference> REQUIRED_TYPES;
	private TypeReference typeReference;
	DataFixTypes(TypeReference typeReference) { throw new UnsupportedOperationException(); }
	static int getSaveVersionId() { throw new UnsupportedOperationException(); }
	public <A>Codec<A> createDataFixingCodec(Codec<A> baseCodec, DataFixer dataFixer, int currentDataVersion) { throw new UnsupportedOperationException(); }
	public <T>Dynamic<T> update(DataFixer dataFixer, Dynamic<T> dynamic, int oldVersion, int newVersion) { throw new UnsupportedOperationException(); }
	public <T>Dynamic<T> update(DataFixer dataFixer, Dynamic<T> dynamic, int oldVersion) { throw new UnsupportedOperationException(); }
	public NbtCompound update(DataFixer dataFixer, NbtCompound nbt, int oldVersion, int newVersion) { throw new UnsupportedOperationException(); }
	public NbtCompound update(DataFixer dataFixer, NbtCompound nbt, int oldVersion) { throw new UnsupportedOperationException(); }
}
