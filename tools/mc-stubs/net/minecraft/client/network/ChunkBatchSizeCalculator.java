package net.minecraft.client.network;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.Util;
import net.minecraft.util.math.MathHelper;

public class ChunkBatchSizeCalculator {
	private static int MAX_SAMPLE_SIZE;
	private static double CLAMP_FACTOR;
	private static double TARGET_NANOS_PER_TICK;
	private static double INITIAL_NANOS_PER_CHUNK;
	private double averageNanosPerChunk;
	private int sampleSize;
	private long startTime;
	public void onStartChunkSend() { throw new UnsupportedOperationException(); }
	public void onChunkSent(int batchSize) { throw new UnsupportedOperationException(); }
	public float getDesiredChunksPerTick() { throw new UnsupportedOperationException(); }
}
