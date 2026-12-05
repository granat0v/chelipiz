package net.minecraft.util.packrat;

public interface Cut {
	public static final Cut NOOP = null;
	void cut();
	boolean isCut();
}
