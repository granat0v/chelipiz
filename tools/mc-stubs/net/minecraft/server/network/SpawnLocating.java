package net.minecraft.server.network;

import net.minecraft.SharedConstants;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.server.world.ChunkTicketType;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import net.minecraft.util.math.*;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.CollisionView;
import net.minecraft.world.GameMode;
import net.minecraft.world.Heightmap;
import net.minecraft.world.chunk.WorldChunk;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

public class SpawnLocating {
	private static EntityDimensions PLAYER_DIMENSIONS;
	private static int MAX_SPAWN_AREA;
	private ServerWorld world;
	private BlockPos spawnPos;
	private int spawnRadius;
	private int spawnArea;
	private int shiftAmount;
	private int offset;
	private int attempt;
	private CompletableFuture<Vec3d> future;
	public SpawnLocating(ServerWorld world, BlockPos spawnPos, int spawnRadius) { throw new UnsupportedOperationException(); }
	public static CompletableFuture<Vec3d> locateSpawnPos(ServerWorld world, BlockPos spawnPos) { throw new UnsupportedOperationException(); }
	private void scheduleNextSearch() { throw new UnsupportedOperationException(); }
	private static Vec3d findPosInColumn(CollisionView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private static boolean isSpaceEmpty(CollisionView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private static int calculateShiftAmount(int spawnArea) { throw new UnsupportedOperationException(); }
	private void scheduleSearch(int x, int z, int index, Supplier<Optional<Vec3d>> spawnFinder) { throw new UnsupportedOperationException(); }
	protected static BlockPos findOverworldSpawn(ServerWorld world, int x, int z) { throw new UnsupportedOperationException(); }
	public static BlockPos findServerSpawnPoint(ServerWorld world, ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	public SpawnLocating() {}
}
