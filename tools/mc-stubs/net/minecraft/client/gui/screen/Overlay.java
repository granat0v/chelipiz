package net.minecraft.client.gui.screen;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.Drawable;

public abstract class Overlay implements Drawable {
	public boolean pausesGame() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
}
