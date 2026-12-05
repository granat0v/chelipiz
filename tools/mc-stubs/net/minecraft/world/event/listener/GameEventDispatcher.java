package net.minecraft.world.event.listener;

import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.event.GameEvent;

public interface GameEventDispatcher {
	public static final GameEventDispatcher EMPTY = null;
	boolean isEmpty();
	void addListener(GameEventListener listener);
	void removeListener(GameEventListener listener);
	boolean dispatch(RegistryEntry<GameEvent> event, Vec3d pos, GameEvent.Emitter emitter, DispatchCallback callback);
	interface DispatchCallback {
		void visit(GameEventListener listener, Vec3d listenerPos);
	}
}
