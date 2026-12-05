package net.minecraft.client.gui.hud.debug;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.SharedConstants;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.fluid.FluidState;
import net.minecraft.registry.Registries;
import net.minecraft.state.property.Property;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.WorldChunk;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;

public class LookingAtFluidDebugHudEntry implements DebugHudEntry {
	private static Identifier SECTION_ID;
	private static double RAYCAST_DISTANCE;
	public void render(DebugHudLines lines, World world, WorldChunk clientChunk, WorldChunk chunk) { throw new UnsupportedOperationException(); }
	private String getFluidPropertyLine(Entry<Property<?>, Comparable<?>> propertyAndValue) { throw new UnsupportedOperationException(); }
}
