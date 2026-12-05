package net.minecraft.world.spawner;

import net.minecraft.block.BlockState;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.mob.PatrolEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Heightmap;
import net.minecraft.world.SpawnHelper;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.rule.GameRules;

public class PatrolSpawner implements SpecialSpawner {
	private static int BASE_COOLDOWN;
	private static int COOLDOWN_JITTER;
	private static int SPAWN_CHANCE;
	private static int OFFSET_MIN;
	private static int OFFSET_MAX;
	private static int REGION_CHECK_RADIUS;
	private static int SCATTER_RANGE;
	private int cooldown;
	public void spawn(ServerWorld world, boolean spawnMonsters) { throw new UnsupportedOperationException(); }
	private boolean spawnPillager(ServerWorld world, BlockPos pos, Random random, boolean captain) { throw new UnsupportedOperationException(); }
}
