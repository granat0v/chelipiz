package com.mojang.blaze3d.vertex;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.annotation.DeobfuscateClass;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public record VertexFormatElement(int id, int index, VertexFormatElement.Type type, VertexFormatElement.Usage usage, int count) {
	public static int MAX_COUNT;
	private static VertexFormatElement[] BY_ID;
	private static List<VertexFormatElement> ELEMENTS;
	public static VertexFormatElement POSITION;
	public static VertexFormatElement COLOR;
	public static VertexFormatElement UV0;
	public static VertexFormatElement UV;
	public static VertexFormatElement UV1;
	public static VertexFormatElement UV2;
	public static VertexFormatElement NORMAL;
	public static VertexFormatElement LINE_WIDTH;
	public static VertexFormatElement register(int id, int index, VertexFormatElement.Type type, VertexFormatElement.Usage usage, int count) { throw new UnsupportedOperationException(); }
	private boolean supportsUsage(int uvIndex, VertexFormatElement.Usage elementUsage) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public int mask() { throw new UnsupportedOperationException(); }
	public int byteSize() { throw new UnsupportedOperationException(); }
	public static VertexFormatElement byId(int id) { throw new UnsupportedOperationException(); }
	public static Stream<VertexFormatElement> elementsFromMask(int mask) { throw new UnsupportedOperationException(); }
	public enum Type {
		FLOAT, UBYTE, BYTE, USHORT, SHORT, UINT, INT;
		Type() {}
		private int size;
		private String name;
		Type(int size, String name) { throw new UnsupportedOperationException(); }
		public int size() { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
	}
	public enum Usage {
		POSITION, NORMAL, COLOR, UV, GENERIC;
		Usage() {}
		private String name;
		Usage(String name) { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
	}
}
