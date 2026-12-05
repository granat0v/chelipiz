package net.minecraft.client.gui.hud.debug;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.text.Text;

public record DebugHudEntryCategory(Text label, float sortKey) {
	public static DebugHudEntryCategory TEXT;
	public static DebugHudEntryCategory RENDERER;
}
