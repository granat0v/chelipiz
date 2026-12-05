package net.minecraft.client.network;

import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public class PendingUpdateManager implements AutoCloseable {
	private Long2ObjectOpenHashMap<PendingUpdate> blockPosToPendingUpdate;
	private int sequence;
	private boolean pendingSequence;
	public void addPendingUpdate(BlockPos pos, BlockState state, ClientPlayerEntity player) { throw new UnsupportedOperationException(); }
	public boolean hasPendingUpdate(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public void processPendingUpdates(int maxProcessableSequence, ClientWorld world) { throw new UnsupportedOperationException(); }
	public PendingUpdateManager incrementSequence() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public int getSequence() { throw new UnsupportedOperationException(); }
	public boolean hasPendingSequence() { throw new UnsupportedOperationException(); }
	static class PendingUpdate {
		public Vec3d playerPos;
		public int sequence;
		public BlockState blockState;
		public PendingUpdate(int sequence, BlockState blockState, Vec3d playerPos) { throw new UnsupportedOperationException(); }
		PendingUpdate withSequence(int sequence) { throw new UnsupportedOperationException(); }
		void setBlockState(BlockState state) { throw new UnsupportedOperationException(); }
		public PendingUpdate() {}
	}
}
