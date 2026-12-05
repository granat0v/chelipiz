package net.minecraft.village.raid;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraft.datafixer.DataFixTypes;
import net.minecraft.entity.raid.RaiderEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtOps;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.PointOfInterestTypeTags;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.annotation.Debug;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.PersistentState;
import net.minecraft.world.PersistentStateType;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.dimension.DimensionType;
import net.minecraft.world.dimension.DimensionTypes;
import net.minecraft.world.poi.PointOfInterest;
import net.minecraft.world.poi.PointOfInterestStorage;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import java.util.Iterator;
import java.util.List;
import java.util.OptionalInt;

public class RaidManager extends PersistentState {
	private static int DIRTY_INTERVAL_TICKS;
	private static int VILLAGE_SEARCH_RADIUS;
	public static Codec<RaidManager> CODEC;
	public static PersistentStateType<RaidManager> STATE_TYPE;
	public static PersistentStateType<RaidManager> END_STATE_TYPE;
	private Int2ObjectMap<Raid> raids;
	private int nextAvailableId;
	private int currentTime;
	public static PersistentStateType<RaidManager> getPersistentStateType(RegistryEntry<DimensionType> dimensionType) { throw new UnsupportedOperationException(); }
	public RaidManager() { throw new UnsupportedOperationException(); }
	public RaidManager(List<RaidManager.RaidWithId> raidList, int nextAvailableId, int currentTime) { throw new UnsupportedOperationException(); }
	public Raid getRaid(int id) { throw new UnsupportedOperationException(); }
	public OptionalInt getRaidId(Raid raid) { throw new UnsupportedOperationException(); }
	public void tick(ServerWorld world) { throw new UnsupportedOperationException(); }
	public static boolean isValidRaiderFor(RaiderEntity raider) { throw new UnsupportedOperationException(); }
	public Raid startRaid(ServerPlayerEntity player, BlockPos pos) { throw new UnsupportedOperationException(); }
	private BlockPos calculateVillageCenter(List<PointOfInterest> pois, BlockPos fallback) { throw new UnsupportedOperationException(); }
	private Raid getOrCreateRaid(ServerWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static RaidManager fromNbt(NbtCompound nbt) { throw new UnsupportedOperationException(); }
	private int nextId() { throw new UnsupportedOperationException(); }
	public Raid getRaidAt(BlockPos pos, int searchDistance) { throw new UnsupportedOperationException(); }
	public List<BlockPos> getRaidCenters(ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	record RaidWithId(int id, Raid raid) {
		public static Codec<RaidManager.RaidWithId> CODEC;
		public static RaidManager.RaidWithId fromMapEntry(Int2ObjectMap.Entry<Raid> entry) { throw new UnsupportedOperationException(); }
	}
}
