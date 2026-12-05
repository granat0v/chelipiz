package net.minecraft.client;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import java.util.OptionalInt;

public record WindowSettings(int width, int height, OptionalInt fullscreenWidth, OptionalInt fullscreenHeight, boolean fullscreen) {
	public WindowSettings withDimensions(int width, int height) { throw new UnsupportedOperationException(); }
	public WindowSettings withFullscreen(boolean fullscreen) { throw new UnsupportedOperationException(); }
}
