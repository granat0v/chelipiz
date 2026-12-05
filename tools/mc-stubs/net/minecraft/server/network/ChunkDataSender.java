package net.minecraft.server.network;

import com.google.common.collect.Comparators;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import net.minecraft.SharedConstants;
import net.minecraft.network.packet.s2c.play.ChunkDataS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkSentS2CPacket;
import net.minecraft.network.packet.s2c.play.StartChunkSendS2CPacket;
import net.minecraft.network.packet.s2c.play.UnloadChunkS2CPacket;
import net.minecraft.server.world.ServerChunkLoadingManager;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.chunk.WorldChunk;
import org.slf4j.Logger;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class ChunkDataSender {
	private static Logger LOGGER;
	public static float MIN_BATCH_SIZE;
	public static float MAX_BATCH_SIZE;
	private static float DEFAULT_BATCH_SIZE;
	private static int MAX_UNACKNOWLEDGED_BATCHES;
	private LongSet chunks;
	private boolean local;
	private float desiredBatchSize;
	private float pending;
	private int unacknowledgedBatches;
	private int maxUnacknowledgedBatches;
	public ChunkDataSender(boolean local) { throw new UnsupportedOperationException(); }
	public void add(WorldChunk chunk) { throw new UnsupportedOperationException(); }
	public void unload(ServerPlayerEntity player, ChunkPos pos) { throw new UnsupportedOperationException(); }
	public void sendChunkBatches(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	private static void sendChunkData(ServerPlayNetworkHandler handler, ServerWorld world, WorldChunk chunk) { throw new UnsupportedOperationException(); }
	private List<WorldChunk> makeBatch(ServerChunkLoadingManager chunkLoadingManager, ChunkPos playerPos) { throw new UnsupportedOperationException(); }
	public void onAcknowledgeChunks(float desiredBatchSize) { throw new UnsupportedOperationException(); }
	public boolean isInNextBatch(long chunkPos) { throw new UnsupportedOperationException(); }
	public ChunkDataSender() {}
}
