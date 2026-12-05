package net.minecraft.client.render.block;

import it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2IntLinkedOpenHashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.renderer.v1.render.FabricBlockModelRenderer;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.color.block.BlockColors;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.render.model.BakedQuad;
import net.minecraft.client.render.model.BlockModelPart;
import net.minecraft.client.render.model.BlockStateModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Util;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockRenderView;
import org.joml.Vector3fc;
import java.util.List;

public class BlockModelRenderer implements FabricBlockModelRenderer {
	private static Direction[] DIRECTIONS;
	private BlockColors colors;
	private static int BRIGHTNESS_CACHE_MAX_SIZE;
	static ThreadLocal<BlockModelRenderer.BrightnessCache> BRIGHTNESS_CACHE;
	public BlockModelRenderer(BlockColors colors) { throw new UnsupportedOperationException(); }
	public void render(BlockRenderView world, List<BlockModelPart> parts, BlockState state, BlockPos pos, MatrixStack matrices, VertexConsumer vertexConsumer, boolean cull, int overlay) { throw new UnsupportedOperationException(); }
	private static boolean shouldDrawFace(BlockRenderView world, BlockState state, boolean cull, Direction side, BlockPos pos) { throw new UnsupportedOperationException(); }
	public void renderSmooth(BlockRenderView world, List<BlockModelPart> parts, BlockState state, BlockPos pos, MatrixStack matrices, VertexConsumer vertexConsumer, boolean cull, int overlay) { throw new UnsupportedOperationException(); }
	public void renderFlat(BlockRenderView world, List<BlockModelPart> parts, BlockState state, BlockPos pos, MatrixStack matrices, VertexConsumer vertexConsumer, boolean cull, int overlay) { throw new UnsupportedOperationException(); }
	private void renderQuadsSmooth(BlockRenderView world, BlockState state, BlockPos pos, MatrixStack matrices, VertexConsumer vertexConsumer, List<BakedQuad> quads, BlockModelRenderer.AmbientOcclusionCalculator ambientOcclusionCalculator, int overlay) { throw new UnsupportedOperationException(); }
	private void renderQuad(BlockRenderView world, BlockState state, BlockPos pos, VertexConsumer vertexConsumer, MatrixStack.Entry matrixEntry, BakedQuad quad, BlockModelRenderer.LightmapCache lightmap, int light) { throw new UnsupportedOperationException(); }
	private static void getQuadDimensions(BlockRenderView world, BlockState state, BlockPos pos, BakedQuad bakedQuad, BlockModelRenderer.LightmapCache lightmapCache) { throw new UnsupportedOperationException(); }
	private void renderQuadsFlat(BlockRenderView world, BlockState state, BlockPos pos, int light, int overlay, boolean useWorldLight, MatrixStack matrices, VertexConsumer vertexConsumer, List<BakedQuad> quads, BlockModelRenderer.LightmapCache lightmap) { throw new UnsupportedOperationException(); }
	public static void render(MatrixStack.Entry entry, VertexConsumer vertexConsumer, BlockStateModel model, float red, float green, float blue, int light, int overlay) { throw new UnsupportedOperationException(); }
	private static void renderQuads(MatrixStack.Entry entry, VertexConsumer vertexConsumer, float red, float green, float blue, List<BakedQuad> quads, int light, int overlay) { throw new UnsupportedOperationException(); }
	public static void enableBrightnessCache() { throw new UnsupportedOperationException(); }
	public static void disableBrightnessCache() { throw new UnsupportedOperationException(); }
	static class AmbientOcclusionCalculator extends BlockModelRenderer.LightmapCache {
		public float[] aoWeights;
		public AmbientOcclusionCalculator() { throw new UnsupportedOperationException(); }
		public void apply(BlockRenderView world, BlockState state, BlockPos pos, Direction direction, boolean bl) { throw new UnsupportedOperationException(); }
		private static int getAmbientOcclusionBrightness(int i, int j, int k, int l) { throw new UnsupportedOperationException(); }
		private static int getBrightness(int i, int j, int k, int l, float f, float g, float h, float m) { throw new UnsupportedOperationException(); }
	}
	static class BrightnessCache {
		private boolean enabled;
		private Long2IntLinkedOpenHashMap intCache;
		private Long2FloatLinkedOpenHashMap floatCache;
		private WorldRenderer.BrightnessGetter brightnessCache;
		public BrightnessCache() { throw new UnsupportedOperationException(); }
		public void enable() { throw new UnsupportedOperationException(); }
		public void disable() { throw new UnsupportedOperationException(); }
		public int getInt(BlockState state, BlockRenderView world, BlockPos pos) { throw new UnsupportedOperationException(); }
		public float getFloat(BlockState state, BlockRenderView blockView, BlockPos pos) { throw new UnsupportedOperationException(); }
	}
	static class LightmapCache {
		public BlockPos.Mutable pos;
		public boolean isFaceOffset;
		public boolean useNonCubicWeights;
		public float[] fs;
		public int[] is;
		public int lastTintIndex;
		public int colorOfLastTintIndex;
		public BlockModelRenderer.BrightnessCache brightnessCache;
	}
	protected static enum NeighborData {
		DOWN, UP, NORTH, SOUTH, WEST, EAST;
		NeighborData() {}
		public Direction[] faces;
		public boolean nonCubicWeight;
		public BlockModelRenderer.NeighborOrientation[] firstCornerOrientations;
		public BlockModelRenderer.NeighborOrientation[] secondCornerOrientations;
		public BlockModelRenderer.NeighborOrientation[] thirdCornerOrientations;
		public BlockModelRenderer.NeighborOrientation[] fourthCornerOrientations;
		private static BlockModelRenderer.NeighborData[] VALUES;
		NeighborData(Direction[] faces, float f, boolean nonCubicWeight, BlockModelRenderer.NeighborOrientation[] neighborOrientations, BlockModelRenderer.NeighborOrientation[] neighborOrientations2, BlockModelRenderer.NeighborOrientation[] neighborOrientations3, BlockModelRenderer.NeighborOrientation[] neighborOrientations4) { throw new UnsupportedOperationException(); }
		public static BlockModelRenderer.NeighborData getData(Direction direction) { throw new UnsupportedOperationException(); }
	}
	protected static enum NeighborOrientation {
		DOWN, UP, NORTH, SOUTH, WEST, EAST, FLIP_DOWN, FLIP_UP, FLIP_NORTH, FLIP_SOUTH, FLIP_WEST, FLIP_EAST;
		NeighborOrientation() {}
		public static int SIZE;
		public int index;
		NeighborOrientation(int index) { throw new UnsupportedOperationException(); }
	}
	static enum Translation {
		DOWN, UP, NORTH, SOUTH, WEST, EAST;
		Translation() {}
		public int firstCorner;
		public int secondCorner;
		public int thirdCorner;
		public int fourthCorner;
		private static BlockModelRenderer.Translation[] VALUES;
		Translation(int firstCorner, int secondCorner, int thirdCorner, int fourthCorner) { throw new UnsupportedOperationException(); }
		public static BlockModelRenderer.Translation getTranslations(Direction direction) { throw new UnsupportedOperationException(); }
	}
	public BlockModelRenderer() {}
}
