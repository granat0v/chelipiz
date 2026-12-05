package net.minecraft.client.gui;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

public interface Drawable {
	void render(DrawContext context, int mouseX, int mouseY, float deltaTicks);
}
