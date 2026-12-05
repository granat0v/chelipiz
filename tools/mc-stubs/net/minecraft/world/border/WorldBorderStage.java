package net.minecraft.world.border;

public enum WorldBorderStage {
	GROWING, SHRINKING, STATIONARY;
	WorldBorderStage() {}
	private int color;
	WorldBorderStage(int color) { throw new UnsupportedOperationException(); }
	public int getColor() { throw new UnsupportedOperationException(); }
}
