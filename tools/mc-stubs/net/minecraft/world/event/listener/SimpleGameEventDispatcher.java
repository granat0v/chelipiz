package net.minecraft.world.event.listener;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import net.minecraft.entity.Entity;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.debug.DebugSubscriptionTypes;
import net.minecraft.world.debug.data.GameEventListenerDebugData;
import net.minecraft.world.event.BlockPositionSource;
import net.minecraft.world.event.EntityPositionSource;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.event.PositionSource;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public class SimpleGameEventDispatcher implements GameEventDispatcher {
	private List<GameEventListener> listeners;
	private Set<GameEventListener> toRemove;
	private List<GameEventListener> toAdd;
	private boolean dispatching;
	private ServerWorld world;
	private int ySectionCoord;
	private DisposalCallback disposalCallback;
	public SimpleGameEventDispatcher(ServerWorld world, int ySectionCoord, DisposalCallback disposalCallback) { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public void addListener(GameEventListener listener) { throw new UnsupportedOperationException(); }
	public void removeListener(GameEventListener listener) { throw new UnsupportedOperationException(); }
	public boolean dispatch(RegistryEntry<GameEvent> event, Vec3d pos, GameEvent.Emitter emitter, GameEventDispatcher.DispatchCallback callback) { throw new UnsupportedOperationException(); }
	private static Optional<Vec3d> dispatchTo(ServerWorld world, Vec3d emitterPos, GameEventListener listener) { throw new UnsupportedOperationException(); }
	private static void sendDebugData(ServerWorld world, GameEventListener listener) { throw new UnsupportedOperationException(); }
	public interface DisposalCallback {
		void apply(int ySectionCoord);
	}
	public SimpleGameEventDispatcher() {}
}
