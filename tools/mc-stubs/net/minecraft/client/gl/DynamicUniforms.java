package net.minecraft.client.gl;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.buffers.Std140SizeCalculator;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.joml.*;
import java.nio.ByteBuffer;

public class DynamicUniforms implements AutoCloseable {
	public static int TRANSFORMS_SIZE;
	public static int CHUNK_SECTIONS_SIZE;
	private static int DEFAULT_CAPACITY;
	private DynamicUniformStorage<TransformsValue> transformsStorage;
	private DynamicUniformStorage<ChunkSectionsValue> chunkSectionsStorage;
	public void clear() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public GpuBufferSlice write(Matrix4fc modelView, Vector4fc colorModulator, Vector3fc modelOffset, Matrix4fc textureMatrix) { throw new UnsupportedOperationException(); }
	public GpuBufferSlice[] writeTransforms(TransformsValue... values) { throw new UnsupportedOperationException(); }
	public GpuBufferSlice[] writeChunkSections(ChunkSectionsValue... values) { throw new UnsupportedOperationException(); }
	public record ChunkSectionsValue(Matrix4fc modelView, int x, int y, int z, float visibility, int textureAtlasWidth, int textureAtlasHeight) implements DynamicUniformStorage.Uploadable {
		public void write(ByteBuffer buffer) { throw new UnsupportedOperationException(); }
	}
	public record TransformsValue(Matrix4fc modelView, Vector4fc colorModulator, Vector3fc modelOffset, Matrix4fc textureMatrix) implements DynamicUniformStorage.Uploadable {
		public void write(ByteBuffer buffer) { throw new UnsupportedOperationException(); }
	}
}
