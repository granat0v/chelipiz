package net.minecraft.client.gui.hud.debug;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.world.World;
import net.minecraft.world.chunk.WorldChunk;
import org.jspecify.annotations.Nullable;

public interface DebugHudEntry {
	void render(DebugHudLines lines, World world, WorldChunk clientChunk, WorldChunk chunk);
	default boolean canShow(boolean reducedDebugInfo) { throw new UnsupportedOperationException(); }
	default DebugHudEntryCategory getCategory() { throw new UnsupportedOperationException(); }
}
