package net.minecraft.client.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.ScissorState;
import org.joml.Matrix4fStack;
import org.joml.Vector3f;
import org.joml.Vector4f;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.function.Consumer;

public class RenderLayer {
	private static int DEFAULT_BUFFER_SIZE;
	public static int LARGE_BUFFER_SIZE;
	public static int MEDIUM_BUFFER_SIZE;
	public static int SMALL_BUFFER_SIZE;
	private RenderSetup renderSetup;
	private Optional<RenderLayer> affectedOutline;
	protected String name;
	public RenderLayer(String name, RenderSetup renderSetup) { throw new UnsupportedOperationException(); }
	public static RenderLayer of(String name, RenderSetup renderSetup) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public void draw(BuiltBuffer buffer) { throw new UnsupportedOperationException(); }
	public int getExpectedBufferSize() { throw new UnsupportedOperationException(); }
	public VertexFormat getVertexFormat() { throw new UnsupportedOperationException(); }
	public VertexFormat.DrawMode getDrawMode() { throw new UnsupportedOperationException(); }
	public Optional<RenderLayer> getAffectedOutline() { throw new UnsupportedOperationException(); }
	public boolean isOutline() { throw new UnsupportedOperationException(); }
	public RenderPipeline getRenderPipeline() { throw new UnsupportedOperationException(); }
	public boolean hasCrumbling() { throw new UnsupportedOperationException(); }
	public boolean areVerticesNotShared() { throw new UnsupportedOperationException(); }
	public boolean isTranslucent() { throw new UnsupportedOperationException(); }
	public RenderLayer() {}
}
