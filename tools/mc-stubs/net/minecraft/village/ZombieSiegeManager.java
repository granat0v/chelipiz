package net.minecraft.village;

import com.mojang.logging.LogUtils;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.tag.BiomeTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Heightmap;
import net.minecraft.world.spawner.SpecialSpawner;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;

public class ZombieSiegeManager implements SpecialSpawner {
	private static Logger LOGGER;
	private static long MIDNIGHT_TICK;
	private static long DAY_CYCLE_TICKS;
	private static int SIEGE_CHANCE;
	private static int SIEGE_ZOMBIE_COUNT;
	private static int SPAWN_INTERVAL_TICKS;
	private static int SPAWN_ATTEMPTS;
	private static float SIEGE_SPAWN_RADIUS;
	private static int SPAWN_SCATTER_RADIUS;
	private boolean spawned;
	private State state;
	private int remaining;
	private int countdown;
	private int startX;
	private int startY;
	private int startZ;
	public void spawn(ServerWorld world, boolean spawnMonsters) { throw new UnsupportedOperationException(); }
	private boolean tryInitiateSiege(ServerWorld world) { throw new UnsupportedOperationException(); }
	private void trySpawnZombie(ServerWorld world) { throw new UnsupportedOperationException(); }
	private Vec3d getSpawnVector(ServerWorld world, BlockPos origin) { throw new UnsupportedOperationException(); }
	enum State {
		SIEGE_CAN_ACTIVATE, SIEGE_TONIGHT, SIEGE_DONE;
	}
}
