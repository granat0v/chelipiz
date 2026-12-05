package net.minecraft.client.render.chunk;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.ListIterator;

public class ChunkRenderTaskScheduler {
	private static int MAX_UPLOAD_PER_FRAME;
	private int remainingPrioritizableTasks;
	private List<ChunkBuilder.BuiltChunk.Task> queue;
	public synchronized void enqueue(ChunkBuilder.BuiltChunk.Task task) { throw new UnsupportedOperationException(); }
	public synchronized ChunkBuilder.BuiltChunk.Task dequeueNearest(Vec3d pos) { throw new UnsupportedOperationException(); }
	public int size() { throw new UnsupportedOperationException(); }
	private ChunkBuilder.BuiltChunk.Task remove(int index) { throw new UnsupportedOperationException(); }
	public synchronized void cancelAll() { throw new UnsupportedOperationException(); }
}
