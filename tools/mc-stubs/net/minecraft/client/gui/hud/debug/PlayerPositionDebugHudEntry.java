package net.minecraft.client.gui.hud.debug;

import it.unimi.dsi.fastutil.longs.LongSet;
import it.unimi.dsi.fastutil.longs.LongSets;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.*;
import net.minecraft.world.World;
import net.minecraft.world.chunk.WorldChunk;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Locale;

public class PlayerPositionDebugHudEntry implements DebugHudEntry {
	public static Identifier SECTION_ID;
	public void render(DebugHudLines lines, World world, WorldChunk clientChunk, WorldChunk chunk) { throw new UnsupportedOperationException(); }
}
