package net.minecraft.client.gui;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;

public interface Narratable {
	void appendNarrations(NarrationMessageBuilder builder);
}
