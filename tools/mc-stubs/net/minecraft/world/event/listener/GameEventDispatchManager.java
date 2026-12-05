package net.minecraft.world.event.listener;

import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.debug.DebugSubscriptionTypes;
import net.minecraft.world.debug.data.GameEventDebugData;
import net.minecraft.world.event.GameEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GameEventDispatchManager {
	private ServerWorld world;
	public GameEventDispatchManager(ServerWorld world) { throw new UnsupportedOperationException(); }
	public void dispatch(RegistryEntry<GameEvent> event, Vec3d emitterPos, GameEvent.Emitter emitter) { throw new UnsupportedOperationException(); }
	private void dispatchListenersByDistance(List<GameEvent.Message> messages) { throw new UnsupportedOperationException(); }
	public GameEventDispatchManager() {}
}
