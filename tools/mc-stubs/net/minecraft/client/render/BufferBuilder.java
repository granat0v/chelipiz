package net.minecraft.client.render;

import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import org.jspecify.annotations.Nullable;
import org.lwjgl.system.MemoryUtil;
import java.nio.ByteOrder;
import java.util.stream.Collectors;

public class BufferBuilder implements VertexConsumer {
	private static int MAX_COLOR_VALUE;
	private static long UNSET_SORT_KEY;
	private static long UNSET_OFFSET;
	private static boolean LITTLE_ENDIAN;
	private BufferAllocator allocator;
	private long vertexPointer;
	private int vertexCount;
	private VertexFormat vertexFormat;
	private VertexFormat.DrawMode drawMode;
	private boolean canSkipElementChecks;
	private boolean hasOverlay;
	private int vertexSizeByte;
	private int requiredMask;
	private int[] offsetsByElementId;
	private int currentMask;
	private boolean building;
	public BufferBuilder(BufferAllocator allocator, VertexFormat.DrawMode drawMode, VertexFormat vertexFormat) { throw new UnsupportedOperationException(); }
	public BuiltBuffer endNullable() { throw new UnsupportedOperationException(); }
	public BuiltBuffer end() { throw new UnsupportedOperationException(); }
	private void ensureBuilding() { throw new UnsupportedOperationException(); }
	private BuiltBuffer build() { throw new UnsupportedOperationException(); }
	private long beginVertex() { throw new UnsupportedOperationException(); }
	private long beginElement(VertexFormatElement element) { throw new UnsupportedOperationException(); }
	private void endVertex() { throw new UnsupportedOperationException(); }
	private static void putColor(long pointer, int argb) { throw new UnsupportedOperationException(); }
	private static void putInt(long pointer, int i) { throw new UnsupportedOperationException(); }
	public VertexConsumer vertex(float x, float y, float z) { throw new UnsupportedOperationException(); }
	public VertexConsumer color(int red, int green, int blue, int alpha) { throw new UnsupportedOperationException(); }
	public VertexConsumer color(int argb) { throw new UnsupportedOperationException(); }
	public VertexConsumer texture(float u, float v) { throw new UnsupportedOperationException(); }
	public VertexConsumer overlay(int u, int v) { throw new UnsupportedOperationException(); }
	public VertexConsumer overlay(int uv) { throw new UnsupportedOperationException(); }
	public VertexConsumer light(int u, int v) { throw new UnsupportedOperationException(); }
	public VertexConsumer light(int uv) { throw new UnsupportedOperationException(); }
	private VertexConsumer uv(short u, short v, VertexFormatElement element) { throw new UnsupportedOperationException(); }
	public VertexConsumer normal(float x, float y, float z) { throw new UnsupportedOperationException(); }
	public VertexConsumer lineWidth(float width) { throw new UnsupportedOperationException(); }
	private static byte floatToByte(float f) { throw new UnsupportedOperationException(); }
	public void vertex(float x, float y, float z, int color, float u, float v, int overlay, int light, float normalX, float normalY, float normalZ) { throw new UnsupportedOperationException(); }
	public BufferBuilder() {}
}
