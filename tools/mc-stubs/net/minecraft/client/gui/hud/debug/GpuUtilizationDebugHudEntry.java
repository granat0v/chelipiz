package net.minecraft.client.gui.hud.debug;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.Formatting;
import net.minecraft.world.World;
import net.minecraft.world.chunk.WorldChunk;
import org.jspecify.annotations.Nullable;

public class GpuUtilizationDebugHudEntry implements DebugHudEntry {
	private static double GPU_OVERLOAD_THRESHOLD;
	public void render(DebugHudLines lines, World world, WorldChunk clientChunk, WorldChunk chunk) { throw new UnsupportedOperationException(); }
	public boolean canShow(boolean reducedDebugInfo) { throw new UnsupportedOperationException(); }
}
