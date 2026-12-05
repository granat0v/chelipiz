package net.minecraft.client.gui.hud.debug;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.registry.Registries;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;
import net.minecraft.world.chunk.WorldChunk;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;

public class LookingAtEntityDebugHudEntry implements DebugHudEntry {
	private static Identifier SECTION_ID;
	public void render(DebugHudLines lines, World world, WorldChunk clientChunk, WorldChunk chunk) { throw new UnsupportedOperationException(); }
}
