package net.minecraft.world.waypoint;

public interface WaypointHandler<T> {
	void onTrack(T waypoint);
	void onUpdate(T waypoint);
	void onUntrack(T waypoint);
}
