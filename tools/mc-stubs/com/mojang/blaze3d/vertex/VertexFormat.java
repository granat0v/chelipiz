package com.mojang.blaze3d.vertex;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntList;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.GpuDeviceInfo;
import net.minecraft.util.annotation.DeobfuscateClass;
import org.jspecify.annotations.Nullable;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;

public class VertexFormat {
	private static int IMMEDIATE_VERTEX_BUFFER_USAGE;
	private static int IMMEDIATE_INDEX_BUFFER_USAGE;
	public static int UNKNOWN_ELEMENT;
	private List<VertexFormatElement> elements;
	private List<String> names;
	private int vertexSize;
	private int elementsMask;
	private int[] offsetsByElement;
	private GpuBuffer immediateDrawVertexBuffer;
	private GpuBuffer immediateDrawIndexBuffer;
	public VertexFormat(List<VertexFormatElement> elements, List<String> names, IntList offsets, int vertexSize) { throw new UnsupportedOperationException(); }
	public static VertexFormat.Builder builder() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public int getVertexSize() { throw new UnsupportedOperationException(); }
	public List<VertexFormatElement> getElements() { throw new UnsupportedOperationException(); }
	public List<String> getElementAttributeNames() { throw new UnsupportedOperationException(); }
	public int[] getOffsetsByElement() { throw new UnsupportedOperationException(); }
	public int getOffset(VertexFormatElement element) { throw new UnsupportedOperationException(); }
	public boolean contains(VertexFormatElement element) { throw new UnsupportedOperationException(); }
	public int getElementsMask() { throw new UnsupportedOperationException(); }
	public String getElementName(VertexFormatElement element) { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	private static GpuBuffer uploadToBuffer(GpuBuffer gpuBuffer, ByteBuffer data, int usage, Supplier<String> labelGetter) { throw new UnsupportedOperationException(); }
	public GpuBuffer uploadImmediateVertexBuffer(ByteBuffer data) { throw new UnsupportedOperationException(); }
	public GpuBuffer uploadImmediateIndexBuffer(ByteBuffer data) { throw new UnsupportedOperationException(); }
	public static class Builder {
		private ImmutableMap.Builder<String, VertexFormatElement> elements;
		private IntList offsets;
		private int offset;
		public Builder() { throw new UnsupportedOperationException(); }
		public VertexFormat.Builder add(String name, VertexFormatElement element) { throw new UnsupportedOperationException(); }
		public VertexFormat.Builder padding(int padding) { throw new UnsupportedOperationException(); }
		public VertexFormat build() { throw new UnsupportedOperationException(); }
	}
	public enum DrawMode {
		LINES, DEBUG_LINES, DEBUG_LINE_STRIP, POINTS, TRIANGLES, TRIANGLE_STRIP, TRIANGLE_FAN, QUADS;
		DrawMode() {}
		public int firstVertexCount;
		public int additionalVertexCount;
		public boolean shareVertices;
		DrawMode(int firstVertexCount, int additionalVertexCount, boolean shareVertices) { throw new UnsupportedOperationException(); }
		public int getIndexCount(int vertexCount) { throw new UnsupportedOperationException(); }
	}
	public enum IndexType {
		SHORT, INT;
		IndexType() {}
		public int size;
		IndexType(int size) { throw new UnsupportedOperationException(); }
		public static VertexFormat.IndexType smallestFor(int vertexCount) { throw new UnsupportedOperationException(); }
	}
	public VertexFormat() {}
}
