package net.minecraft.world;

public abstract class PersistentState {
	private boolean dirty;
	public void markDirty() { throw new UnsupportedOperationException(); }
	public void setDirty(boolean dirty) { throw new UnsupportedOperationException(); }
	public boolean isDirty() { throw new UnsupportedOperationException(); }
}
