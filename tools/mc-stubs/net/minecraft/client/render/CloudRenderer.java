package net.minecraft.client.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.buffers.Std140SizeCalculator;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.MappableRingBuffer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.option.CloudRenderMode;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.resource.ResourceManager;
import net.minecraft.resource.SinglePreparationResourceReloader;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.profiler.Profiler;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalInt;

public class CloudRenderer extends SinglePreparationResourceReloader<Optional<CloudRenderer.CloudCells>> implements AutoCloseable {
	private static int CLOUD_CELL_SIZE;
	private static int CLOUD_THICKNESS;
	private static float CLOUD_BLOCK_SIZE;
	private static int CLOUD_SCROLL_PERIOD;
	private static float CLOUD_ALPHA_THRESHOLD;
	private static float CLOUD_Z_OFFSET;
	private static float CLOUD_SCROLL_SPEED;
	private static int UBO_SIZE;
	private static Logger LOGGER;
	private static Identifier CLOUD_TEXTURE;
	private boolean rebuild;
	private int centerX;
	private int centerZ;
	private CloudRenderer.ViewMode viewMode;
	private CloudRenderMode renderMode;
	private CloudRenderer.CloudCells cells;
	private int instanceCount;
	private MappableRingBuffer cloudInfoBuffer;
	private MappableRingBuffer cloudFacesBuffer;
	protected Optional<CloudRenderer.CloudCells> prepare(ResourceManager resourceManager, Profiler profiler) { throw new UnsupportedOperationException(); }
	private static int calcCloudBufferSize(int cloudRange) { throw new UnsupportedOperationException(); }
	protected void apply(Optional<CloudRenderer.CloudCells> optional, ResourceManager resourceManager, Profiler profiler) { throw new UnsupportedOperationException(); }
	private static boolean isEmpty(int color) { throw new UnsupportedOperationException(); }
	private static long packCloudCell(int color, boolean borderNorth, boolean borderEast, boolean borderSouth, boolean borderWest) { throw new UnsupportedOperationException(); }
	private static boolean hasBorderNorth(long packed) { throw new UnsupportedOperationException(); }
	private static boolean hasBorderEast(long packed) { throw new UnsupportedOperationException(); }
	private static boolean hasBorderSouth(long packed) { throw new UnsupportedOperationException(); }
	private static boolean hasBorderWest(long packed) { throw new UnsupportedOperationException(); }
	public void renderClouds(int color, CloudRenderMode mode, float cloudHeight, Vec3d cameraPos, long worldTick, float tickDelta) { throw new UnsupportedOperationException(); }
	private void buildCloudCells(CloudRenderer.ViewMode viewMode, ByteBuffer byteBuffer, int centerX, int centerZ, boolean fancy, int cloudRange) { throw new UnsupportedOperationException(); }
	private void buildCloudCellAt(CloudRenderer.ViewMode viewMode, ByteBuffer byteBuffer, int centerX, int centerZ, boolean fancy, int dx, int gridWidth, int dz, int gridHeight, long[] cellData) { throw new UnsupportedOperationException(); }
	private void buildCloudCellFast(ByteBuffer byteBuffer, int x, int z) { throw new UnsupportedOperationException(); }
	private void writeCloudFaceData(ByteBuffer byteBuffer, int x, int z, Direction direction, int flags) { throw new UnsupportedOperationException(); }
	private void buildCloudCellFancy(CloudRenderer.ViewMode viewMode, ByteBuffer byteBuffer, int x, int z, long packed) { throw new UnsupportedOperationException(); }
	public void scheduleTerrainUpdate() { throw new UnsupportedOperationException(); }
	public void rotate() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public record CloudCells(long cells, int width, int height) {
	}
	enum ViewMode {
		ABOVE_CLOUDS, INSIDE_CLOUDS, BELOW_CLOUDS;
	}
}
