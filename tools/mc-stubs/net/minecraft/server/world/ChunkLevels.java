package net.minecraft.server.world;

import net.minecraft.world.chunk.ChunkGenerationStep;
import net.minecraft.world.chunk.ChunkGenerationSteps;
import net.minecraft.world.chunk.ChunkStatus;
import org.jetbrains.annotations.Contract;
import org.jspecify.annotations.Nullable;

public class ChunkLevels {
	private static int FULL;
	private static int BLOCK_TICKING;
	private static int ENTITY_TICKING;
	private static ChunkGenerationStep FULL_GENERATION_STEP;
	public static int FULL_GENERATION_REQUIRED_LEVEL;
	public static int INACCESSIBLE;
	public static ChunkStatus getStatus(int level) { throw new UnsupportedOperationException(); }
	public static ChunkStatus getStatusForAdditionalLevel(int additionalLevel, ChunkStatus emptyStatus) { throw new UnsupportedOperationException(); }
	public static ChunkStatus getStatusForAdditionalLevel(int level) { throw new UnsupportedOperationException(); }
	public static int getLevelFromStatus(ChunkStatus status) { throw new UnsupportedOperationException(); }
	public static ChunkLevelType getType(int level) { throw new UnsupportedOperationException(); }
	public static int getLevelFromType(ChunkLevelType type) { throw new UnsupportedOperationException(); }
	public static boolean shouldTickEntities(int level) { throw new UnsupportedOperationException(); }
	public static boolean shouldTickBlocks(int level) { throw new UnsupportedOperationException(); }
	public static boolean isAccessible(int level) { throw new UnsupportedOperationException(); }
}
