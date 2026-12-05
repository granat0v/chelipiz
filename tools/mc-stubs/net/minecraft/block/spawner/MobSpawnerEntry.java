package net.minecraft.block.spawner;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.EquipmentTable;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;
import net.minecraft.util.collection.Pool;
import net.minecraft.util.dynamic.Range;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.LightType;
import java.util.Optional;

public record MobSpawnerEntry(NbtCompound entity, Optional<MobSpawnerEntry.CustomSpawnRules> customSpawnRules, Optional<EquipmentTable> equipment) {
	public static String ENTITY_KEY;
	public static Codec<MobSpawnerEntry> CODEC;
	public static Codec<Pool<MobSpawnerEntry>> DATA_POOL_CODEC;
	public NbtCompound getNbt() { throw new UnsupportedOperationException(); }
	public Optional<MobSpawnerEntry.CustomSpawnRules> getCustomSpawnRules() { throw new UnsupportedOperationException(); }
	public Optional<EquipmentTable> getEquipment() { throw new UnsupportedOperationException(); }
	public record CustomSpawnRules(Range<Integer> blockLightLimit, Range<Integer> skyLightLimit) {
		private static Range<Integer> DEFAULT;
		public static Codec<MobSpawnerEntry.CustomSpawnRules> CODEC;
		private static DataResult<Range<Integer>> validate(Range<Integer> provider) { throw new UnsupportedOperationException(); }
		private static MapCodec<Range<Integer>> createLightLimitCodec(String name) { throw new UnsupportedOperationException(); }
		public boolean canSpawn(BlockPos pos, ServerWorld world) { throw new UnsupportedOperationException(); }
	}
}
