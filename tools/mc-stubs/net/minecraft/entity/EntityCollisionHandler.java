package net.minecraft.entity;

import net.minecraft.util.Util;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;

public interface EntityCollisionHandler {
	public static final EntityCollisionHandler DUMMY = null;
	void addEvent(CollisionEvent event);
	void addPreCallback(CollisionEvent event, Consumer<Entity> callback);
	void addPostCallback(CollisionEvent event, Consumer<Entity> callback);
	class Impl implements EntityCollisionHandler {
		private static CollisionEvent[] ALL_EVENTS;
		private static int INVALID_VERSION;
		private Set<CollisionEvent> activeEvents;
		private Map<CollisionEvent, List<Consumer<Entity>>> preCallbacks;
		private Map<CollisionEvent, List<Consumer<Entity>>> postCallbacks;
		private List<Consumer<Entity>> callbacks;
		private int version;
		public void updateIfNecessary(int currentVersion) { throw new UnsupportedOperationException(); }
		public void runCallbacks(Entity entity) { throw new UnsupportedOperationException(); }
		private void update() { throw new UnsupportedOperationException(); }
		public void addEvent(CollisionEvent event) { throw new UnsupportedOperationException(); }
		public void addPreCallback(CollisionEvent event, Consumer<Entity> callback) { throw new UnsupportedOperationException(); }
		public void addPostCallback(CollisionEvent event, Consumer<Entity> callback) { throw new UnsupportedOperationException(); }
	}
}
