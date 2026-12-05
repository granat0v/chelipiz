package net.minecraft.client.world;

import com.mojang.datafixers.util.Either;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.Entity;
import net.minecraft.world.waypoint.TrackedWaypoint;
import net.minecraft.world.waypoint.TrackedWaypointHandler;
import java.util.Comparator;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;

public class ClientWaypointHandler implements TrackedWaypointHandler {
	private Map<Either<UUID, String>, TrackedWaypoint> waypoints;
	public void onTrack(TrackedWaypoint trackedWaypoint) { throw new UnsupportedOperationException(); }
	public void onUpdate(TrackedWaypoint trackedWaypoint) { throw new UnsupportedOperationException(); }
	public void onUntrack(TrackedWaypoint trackedWaypoint) { throw new UnsupportedOperationException(); }
	public boolean hasWaypoint() { throw new UnsupportedOperationException(); }
	public void forEachWaypoint(Entity receiver, Consumer<TrackedWaypoint> action) { throw new UnsupportedOperationException(); }
}
