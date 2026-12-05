package net.minecraft.client.gl;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

public class ScissorState {
	private boolean enabled;
	private int x;
	private int y;
	private int width;
	private int height;
	public void enable(int x, int y, int width, int height) { throw new UnsupportedOperationException(); }
	public void disable() { throw new UnsupportedOperationException(); }
	public boolean isEnabled() { throw new UnsupportedOperationException(); }
	public int getX() { throw new UnsupportedOperationException(); }
	public int getY() { throw new UnsupportedOperationException(); }
	public int getWidth() { throw new UnsupportedOperationException(); }
	public int getHeight() { throw new UnsupportedOperationException(); }
}
