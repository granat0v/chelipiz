package net.minecraft.client.gui.hud.debug;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.world.World;
import net.minecraft.world.chunk.WorldChunk;
import org.jspecify.annotations.Nullable;

public class RendererDebugHudEntry implements DebugHudEntry {
	private boolean ignoreReducedDebugInfo;
	public RendererDebugHudEntry() { throw new UnsupportedOperationException(); }
	public RendererDebugHudEntry(boolean ignoreReducedDebugInfo) { throw new UnsupportedOperationException(); }
	public void render(DebugHudLines lines, World world, WorldChunk clientChunk, WorldChunk chunk) { throw new UnsupportedOperationException(); }
	public boolean canShow(boolean reducedDebugInfo) { throw new UnsupportedOperationException(); }
	public DebugHudEntryCategory getCategory() { throw new UnsupportedOperationException(); }
}
