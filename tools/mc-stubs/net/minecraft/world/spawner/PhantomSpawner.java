package net.minecraft.world.spawner;

import net.minecraft.block.BlockState;
import net.minecraft.entity.EntityData;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.mob.PhantomEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.stat.ServerStatHandler;
import net.minecraft.stat.Stats;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.SpawnHelper;
import net.minecraft.world.rule.GameRules;

public class PhantomSpawner implements SpecialSpawner {
	private static int MIN_TICKS_WITHOUT_SLEEP;
	private static int MIN_AMBIENT_DARKNESS;
	private static int SPAWN_HEIGHT_OFFSET_MIN;
	private static int SPAWN_HEIGHT_OFFSET_MAX;
	private static int SPAWN_HORIZONTAL_SPREAD;
	private static int SPAWN_HORIZONTAL_RANGE;
	private static int BASE_COOLDOWN_SECONDS_MIN;
	private static int BASE_COOLDOWN_SECONDS_MAX;
	private static int TICKS_PER_SECOND;
	private int cooldown;
	public void spawn(ServerWorld world, boolean spawnMonsters) { throw new UnsupportedOperationException(); }
}
