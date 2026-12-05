package net.minecraft.entity;

import com.google.common.collect.Maps;
import net.minecraft.entity.mob.*;
import net.minecraft.entity.passive.*;
import net.minecraft.registry.Registries;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Heightmap;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.WorldView;
import org.jspecify.annotations.Nullable;
import java.util.Map;

public class SpawnRestriction {
	private static Map<EntityType<?>, SpawnRestriction.Entry> RESTRICTIONS;
	public static <T extends MobEntity>void register(EntityType<T> type, SpawnLocation location, Heightmap.Type heightmapType, SpawnRestriction.SpawnPredicate<T> predicate) { throw new UnsupportedOperationException(); }
	public static SpawnLocation getLocation(EntityType<?> type) { throw new UnsupportedOperationException(); }
	public static boolean isSpawnPosAllowed(EntityType<?> type, WorldView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static Heightmap.Type getHeightmapType(EntityType<?> type) { throw new UnsupportedOperationException(); }
	public static <T extends Entity>boolean canSpawn(EntityType<T> type, ServerWorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	private static boolean canGlowSquidSpawn(EntityType<GlowSquidEntity> type, ServerWorldAccess world, SpawnReason reason, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	record Entry(Heightmap.Type heightmapType, SpawnLocation location, SpawnRestriction.SpawnPredicate<?> predicate) {
	}
	public interface SpawnPredicate<T> {
		boolean test(EntityType<T> type, ServerWorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random);
	}
}
