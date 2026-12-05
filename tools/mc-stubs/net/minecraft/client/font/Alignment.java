package net.minecraft.client.font;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.text.OrderedText;

public enum Alignment {
	LEFT, CENTER, RIGHT;
	public int getAdjustedX(int x, int width) { throw new UnsupportedOperationException(); }
	public int getAdjustedX(int x, TextRenderer textRenderer, OrderedText text) { throw new UnsupportedOperationException(); }
}
