package net.minecraft.client.gui.hud.debug;

import com.google.common.collect.Maps;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.Heightmap;
import net.minecraft.world.World;
import net.minecraft.world.chunk.WorldChunk;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class HeightmapDebugHudEntry implements DebugHudEntry {
	private static Map<Heightmap.Type, String> HEIGHTMAP_ABBREVIATIONS;
	private static Identifier SECTION_ID;
	public void render(DebugHudLines lines, World world, WorldChunk clientChunk, WorldChunk chunk) { throw new UnsupportedOperationException(); }
}
