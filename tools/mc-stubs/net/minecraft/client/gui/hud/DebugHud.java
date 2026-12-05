package net.minecraft.client.gui.hud;

import com.google.common.base.Strings;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.datafixers.DataFixUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.debug.DebugHudEntries;
import net.minecraft.client.gui.hud.debug.DebugHudEntry;
import net.minecraft.client.gui.hud.debug.DebugHudLines;
import net.minecraft.client.gui.hud.debug.DebugHudProfile;
import net.minecraft.client.gui.hud.debug.chart.*;
import net.minecraft.client.gui.screen.world.LevelLoadingScreen;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.server.integrated.IntegratedServer;
import net.minecraft.server.world.ChunkLevels;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.profiler.*;
import net.minecraft.util.profiler.log.DebugSampleType;
import net.minecraft.world.World;
import net.minecraft.world.chunk.ChunkLoadMap;
import net.minecraft.world.chunk.ChunkStatus;
import net.minecraft.world.chunk.WorldChunk;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.jspecify.annotations.Nullable;
import java.util.*;
import java.util.concurrent.CompletableFuture;

public class DebugHud {
	private static float DEBUG_CROSSHAIR_SCALE;
	private static int DEBUG_CROSSHAIR_INDEX_COUNT;
	private static int TEXT_LEFT_MARGIN;
	private static int TEXT_RIGHT_MARGIN;
	private static int TEXT_TOP_MARGIN;
	private MinecraftClient client;
	private TextRenderer textRenderer;
	private GpuBuffer debugCrosshairBuffer;
	private RenderSystem.ShapeIndexBuffer debugCrosshairIndexBuffer;
	private ChunkPos pos;
	private WorldChunk chunk;
	private CompletableFuture<WorldChunk> chunkFuture;
	private boolean renderingChartVisible;
	private boolean renderingAndTickChartsVisible;
	private boolean packetSizeAndPingChartsVisible;
	private MultiValueDebugSampleLogImpl frameNanosLog;
	private MultiValueDebugSampleLogImpl tickNanosLog;
	private MultiValueDebugSampleLogImpl pingLog;
	private MultiValueDebugSampleLogImpl packetSizeLog;
	private Map<DebugSampleType, MultiValueDebugSampleLogImpl> receivedDebugSamples;
	private RenderingChart renderingChart;
	private TickChart tickChart;
	private PingChart pingChart;
	private PacketSizeChart packetSizeChart;
	private PieChart pieChart;
	public DebugHud(MinecraftClient client) { throw new UnsupportedOperationException(); }
	public void resetChunk() { throw new UnsupportedOperationException(); }
	public void render(DrawContext context) { throw new UnsupportedOperationException(); }
	private void drawText(DrawContext context, List<String> text, boolean left) { throw new UnsupportedOperationException(); }
	private ServerWorld getServerWorld() { throw new UnsupportedOperationException(); }
	private World getWorld() { throw new UnsupportedOperationException(); }
	private WorldChunk getChunk() { throw new UnsupportedOperationException(); }
	private WorldChunk getClientChunk() { throw new UnsupportedOperationException(); }
	public boolean shouldShowDebugHud() { throw new UnsupportedOperationException(); }
	public boolean shouldShowRenderingChart() { throw new UnsupportedOperationException(); }
	public boolean shouldShowPacketSizeAndPingCharts() { throw new UnsupportedOperationException(); }
	public boolean shouldRenderTickCharts() { throw new UnsupportedOperationException(); }
	public void togglePacketSizeAndPingCharts() { throw new UnsupportedOperationException(); }
	public void toggleRenderingAndTickCharts() { throw new UnsupportedOperationException(); }
	public void toggleRenderingChart() { throw new UnsupportedOperationException(); }
	public void pushToFrameLog(long value) { throw new UnsupportedOperationException(); }
	public MultiValueDebugSampleLogImpl getTickNanosLog() { throw new UnsupportedOperationException(); }
	public MultiValueDebugSampleLogImpl getPingLog() { throw new UnsupportedOperationException(); }
	public MultiValueDebugSampleLogImpl getPacketSizeLog() { throw new UnsupportedOperationException(); }
	public PieChart getPieChart() { throw new UnsupportedOperationException(); }
	public void set(long[] values, DebugSampleType type) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public void renderDebugCrosshair(Camera camera) { throw new UnsupportedOperationException(); }
	public DebugHud() {}
}
