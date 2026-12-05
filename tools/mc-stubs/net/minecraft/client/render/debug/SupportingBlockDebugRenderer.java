package net.minecraft.client.render.debug;

import com.google.common.collect.ImmutableList;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.ShapeContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.DrawStyle;
import net.minecraft.client.render.Frustum;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.debug.DebugDataStore;
import net.minecraft.world.debug.gizmo.GizmoDrawing;
import java.util.Collections;
import java.util.List;
import java.util.function.DoubleSupplier;

public class SupportingBlockDebugRenderer implements DebugRenderer.Renderer {
	private MinecraftClient client;
	private double lastEntityCheckTime;
	private List<Entity> entities;
	public SupportingBlockDebugRenderer(MinecraftClient client) { throw new UnsupportedOperationException(); }
	public void render(double cameraX, double cameraY, double cameraZ, DebugDataStore store, Frustum frustum, float tickProgress) { throw new UnsupportedOperationException(); }
	private void renderBlockHighlights(Entity entity, DoubleSupplier doubleSupplier, int i) { throw new UnsupportedOperationException(); }
	private double getAdditionalDilation(Entity entity) { throw new UnsupportedOperationException(); }
	private void renderBlockHighlight(BlockPos pos, double d, int i) { throw new UnsupportedOperationException(); }
	public SupportingBlockDebugRenderer() {}
}
