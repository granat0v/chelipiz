package net.minecraft.world.spawner;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.SpawnRestriction;
import net.minecraft.entity.passive.CatEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.tag.StructureTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.poi.PointOfInterestStorage;
import net.minecraft.world.poi.PointOfInterestTypes;
import java.util.List;

public class CatSpawner implements SpecialSpawner {
	private static int SPAWN_INTERVAL;
	private static int SPAWN_OFFSET_MIN;
	private static int SPAWN_OFFSET_MAX;
	private static int REGION_CHECK_RADIUS;
	private static int VILLAGE_POI_SEARCH_RADIUS;
	private static int MAX_CATS_IN_VILLAGE;
	private static int MIN_VILLAGE_POI_COUNT;
	private static int STRUCTURE_SEARCH_RADIUS;
	private int cooldown;
	public void spawn(ServerWorld world, boolean spawnMonsters) { throw new UnsupportedOperationException(); }
	private void spawnInHouse(ServerWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private void spawnInStructure(ServerWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private void spawnCat(BlockPos pos, ServerWorld world, boolean persistent) { throw new UnsupportedOperationException(); }
}
