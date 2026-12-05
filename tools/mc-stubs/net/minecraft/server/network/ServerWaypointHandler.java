package net.minecraft.server.network;

import com.google.common.collect.*;
import com.google.common.collect.Sets.SetView;
import net.minecraft.world.rule.GameRules;
import net.minecraft.world.waypoint.ServerWaypoint;
import net.minecraft.world.waypoint.WaypointHandler;
import java.util.HashSet;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class ServerWaypointHandler implements WaypointHandler<ServerWaypoint> {
	private Set<ServerWaypoint> waypoints;
	private Set<ServerPlayerEntity> players;
	private Table<ServerPlayerEntity, ServerWaypoint, ServerWaypoint.WaypointTracker> trackers;
	public void onTrack(ServerWaypoint serverWaypoint) { throw new UnsupportedOperationException(); }
	public void onUpdate(ServerWaypoint serverWaypoint) { throw new UnsupportedOperationException(); }
	public void onUntrack(ServerWaypoint serverWaypoint) { throw new UnsupportedOperationException(); }
	public void addPlayer(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public void updatePlayerPos(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public void removePlayer(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public void refreshTracking(ServerWaypoint waypoint) { throw new UnsupportedOperationException(); }
	public Set<ServerWaypoint> getWaypoints() { throw new UnsupportedOperationException(); }
	private static boolean isLocatorBarEnabled(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	private void refreshTracking(ServerPlayerEntity player, ServerWaypoint waypoint) { throw new UnsupportedOperationException(); }
	private void refreshTracking(ServerPlayerEntity player, ServerWaypoint waypoint, ServerWaypoint.WaypointTracker tracker) { throw new UnsupportedOperationException(); }
}
