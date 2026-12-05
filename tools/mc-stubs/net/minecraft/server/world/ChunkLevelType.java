package net.minecraft.server.world;

public enum ChunkLevelType {
	INACCESSIBLE, FULL, BLOCK_TICKING, ENTITY_TICKING;
	public boolean isAfter(ChunkLevelType levelType) { throw new UnsupportedOperationException(); }
}
