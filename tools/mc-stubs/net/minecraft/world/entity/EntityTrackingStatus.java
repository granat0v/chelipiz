package net.minecraft.world.entity;

import net.minecraft.server.world.ChunkLevelType;

public enum EntityTrackingStatus {
	HIDDEN, TRACKED, TICKING;
	EntityTrackingStatus() {}
	private boolean tracked;
	private boolean tick;
	EntityTrackingStatus(boolean tracked, boolean tick) { throw new UnsupportedOperationException(); }
	public boolean shouldTick() { throw new UnsupportedOperationException(); }
	public boolean shouldTrack() { throw new UnsupportedOperationException(); }
	public static EntityTrackingStatus fromLevelType(ChunkLevelType levelType) { throw new UnsupportedOperationException(); }
}
