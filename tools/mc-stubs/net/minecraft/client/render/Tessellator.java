package net.minecraft.client.render;

import com.mojang.blaze3d.vertex.VertexFormat;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.BufferAllocator;
import org.jspecify.annotations.Nullable;

public class Tessellator {
	private static int MAX_BUFFER_SIZE;
	private BufferAllocator allocator;
	private static Tessellator INSTANCE;
	public static void initialize() { throw new UnsupportedOperationException(); }
	public static Tessellator getInstance() { throw new UnsupportedOperationException(); }
	public Tessellator(int bufferCapacity) { throw new UnsupportedOperationException(); }
	public Tessellator() { throw new UnsupportedOperationException(); }
	public BufferBuilder begin(VertexFormat.DrawMode drawMode, VertexFormat format) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
}
