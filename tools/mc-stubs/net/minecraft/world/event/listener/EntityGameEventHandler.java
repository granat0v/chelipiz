package net.minecraft.world.event.listener;

import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.world.WorldView;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkStatus;
import org.jspecify.annotations.Nullable;
import java.util.function.Consumer;

public class EntityGameEventHandler<T> {
	private T listener;
	private ChunkSectionPos sectionPos;
	public EntityGameEventHandler(T listener) { throw new UnsupportedOperationException(); }
	public T getListener() { throw new UnsupportedOperationException(); }
	public void onEntitySetPosCallback(ServerWorld world) { throw new UnsupportedOperationException(); }
	public void onEntityRemoval(ServerWorld world) { throw new UnsupportedOperationException(); }
	public void onEntitySetPos(ServerWorld world) { throw new UnsupportedOperationException(); }
	private static void updateDispatcher(WorldView world, ChunkSectionPos sectionPos, Consumer<GameEventDispatcher> dispatcherConsumer) { throw new UnsupportedOperationException(); }
	public EntityGameEventHandler() {}
}
