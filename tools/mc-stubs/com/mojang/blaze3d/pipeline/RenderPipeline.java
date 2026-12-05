package com.mojang.blaze3d.pipeline;

import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.platform.LogicOp;
import com.mojang.blaze3d.platform.PolygonMode;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.FabricRenderPipeline;
import net.minecraft.SharedConstants;
import net.minecraft.client.gl.Defines;
import net.minecraft.client.gl.UniformType;
import net.minecraft.util.Identifier;
import net.minecraft.util.annotation.DeobfuscateClass;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map.Entry;
import java.util.Optional;

public class RenderPipeline implements FabricRenderPipeline {
	private Identifier location;
	private Identifier vertexShader;
	private Identifier fragmentShader;
	private Defines shaderDefines;
	private List<String> samplers;
	private List<RenderPipeline.UniformDescription> uniforms;
	private DepthTestFunction depthTestFunction;
	private PolygonMode polygonMode;
	private boolean cull;
	private LogicOp colorLogic;
	private Optional<BlendFunction> blendFunction;
	private boolean writeColor;
	private boolean writeAlpha;
	private boolean writeDepth;
	private VertexFormat vertexFormat;
	private VertexFormat.DrawMode vertexFormatMode;
	private float depthBiasScaleFactor;
	private float depthBiasConstant;
	private int sortKey;
	private static int sortKeySeed;
	public RenderPipeline(Identifier location, Identifier vertexShader, Identifier fragmentShader, Defines shaderDefines, List<String> samplers, List<RenderPipeline.UniformDescription> uniforms, Optional<BlendFunction> blendFunction, DepthTestFunction depthTestFunction, PolygonMode polygonMode, boolean cull, boolean writeColor, boolean writeAlpha, boolean writeDepth, LogicOp colorLogic, VertexFormat vertexFormat, VertexFormat.DrawMode vertexFormatMode, float depthBiasScaleFactor, float depthBiasConstant, int sortKey) { throw new UnsupportedOperationException(); }
	public int getSortKey() { throw new UnsupportedOperationException(); }
	public static void updateSortKeySeed() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public DepthTestFunction getDepthTestFunction() { throw new UnsupportedOperationException(); }
	public PolygonMode getPolygonMode() { throw new UnsupportedOperationException(); }
	public boolean isCull() { throw new UnsupportedOperationException(); }
	public LogicOp getColorLogic() { throw new UnsupportedOperationException(); }
	public Optional<BlendFunction> getBlendFunction() { throw new UnsupportedOperationException(); }
	public boolean isWriteColor() { throw new UnsupportedOperationException(); }
	public boolean isWriteAlpha() { throw new UnsupportedOperationException(); }
	public boolean isWriteDepth() { throw new UnsupportedOperationException(); }
	public float getDepthBiasScaleFactor() { throw new UnsupportedOperationException(); }
	public float getDepthBiasConstant() { throw new UnsupportedOperationException(); }
	public Identifier getLocation() { throw new UnsupportedOperationException(); }
	public VertexFormat getVertexFormat() { throw new UnsupportedOperationException(); }
	public VertexFormat.DrawMode getVertexFormatMode() { throw new UnsupportedOperationException(); }
	public Identifier getVertexShader() { throw new UnsupportedOperationException(); }
	public Identifier getFragmentShader() { throw new UnsupportedOperationException(); }
	public Defines getShaderDefines() { throw new UnsupportedOperationException(); }
	public List<String> getSamplers() { throw new UnsupportedOperationException(); }
	public List<RenderPipeline.UniformDescription> getUniforms() { throw new UnsupportedOperationException(); }
	public boolean wantsDepthTexture() { throw new UnsupportedOperationException(); }
	public static RenderPipeline.Builder builder(RenderPipeline.Snippet... snippets) { throw new UnsupportedOperationException(); }
	public static class Builder implements net.fabricmc.fabric.api.client.rendering.v1.FabricRenderPipeline.Builder {
		private static int nextPipelineSortKey;
		private Optional<Identifier> location;
		private Optional<Identifier> fragmentShader;
		private Optional<Identifier> vertexShader;
		private Optional<Defines.Builder> definesBuilder;
		private Optional<List<String>> samplers;
		private Optional<List<RenderPipeline.UniformDescription>> uniforms;
		private Optional<DepthTestFunction> depthTestFunction;
		private Optional<PolygonMode> polygonMode;
		private Optional<Boolean> cull;
		private Optional<Boolean> writeColor;
		private Optional<Boolean> writeAlpha;
		private Optional<Boolean> writeDepth;
		private Optional<LogicOp> colorLogic;
		private Optional<BlendFunction> blendFunction;
		private Optional<VertexFormat> vertexFormat;
		private Optional<VertexFormat.DrawMode> vertexFormatMode;
		private float depthBiasScaleFactor;
		private float depthBiasConstant;
		public Builder() { throw new UnsupportedOperationException(); }
		public RenderPipeline.Builder withLocation(String location) { throw new UnsupportedOperationException(); }
		public RenderPipeline.Builder withLocation(Identifier location) { throw new UnsupportedOperationException(); }
		public RenderPipeline.Builder withFragmentShader(String fragmentShader) { throw new UnsupportedOperationException(); }
		public RenderPipeline.Builder withFragmentShader(Identifier fragmentShader) { throw new UnsupportedOperationException(); }
		public RenderPipeline.Builder withVertexShader(String vertexShader) { throw new UnsupportedOperationException(); }
		public RenderPipeline.Builder withVertexShader(Identifier vertexShader) { throw new UnsupportedOperationException(); }
		public RenderPipeline.Builder withShaderDefine(String flag) { throw new UnsupportedOperationException(); }
		public RenderPipeline.Builder withShaderDefine(String name, int value) { throw new UnsupportedOperationException(); }
		public RenderPipeline.Builder withShaderDefine(String name, float value) { throw new UnsupportedOperationException(); }
		public RenderPipeline.Builder withSampler(String sampler) { throw new UnsupportedOperationException(); }
		public RenderPipeline.Builder withUniform(String name, UniformType type) { throw new UnsupportedOperationException(); }
		public RenderPipeline.Builder withUniform(String name, UniformType type, TextureFormat format) { throw new UnsupportedOperationException(); }
		public RenderPipeline.Builder withDepthTestFunction(DepthTestFunction depthTestFunction) { throw new UnsupportedOperationException(); }
		public RenderPipeline.Builder withPolygonMode(PolygonMode polygonMode) { throw new UnsupportedOperationException(); }
		public RenderPipeline.Builder withCull(boolean cull) { throw new UnsupportedOperationException(); }
		public RenderPipeline.Builder withBlend(BlendFunction blendFunction) { throw new UnsupportedOperationException(); }
		public RenderPipeline.Builder withoutBlend() { throw new UnsupportedOperationException(); }
		public RenderPipeline.Builder withColorWrite(boolean writeColor) { throw new UnsupportedOperationException(); }
		public RenderPipeline.Builder withColorWrite(boolean writeColor, boolean writeAlpha) { throw new UnsupportedOperationException(); }
		public RenderPipeline.Builder withDepthWrite(boolean writeDepth) { throw new UnsupportedOperationException(); }
		public RenderPipeline.Builder withColorLogic(LogicOp colorLogic) { throw new UnsupportedOperationException(); }
		public RenderPipeline.Builder withVertexFormat(VertexFormat vertexFormat, VertexFormat.DrawMode vertexFormatMode) { throw new UnsupportedOperationException(); }
		public RenderPipeline.Builder withDepthBias(float depthBiasScaleFactor, float depthBiasConstant) { throw new UnsupportedOperationException(); }
		void withSnippet(RenderPipeline.Snippet snippet) { throw new UnsupportedOperationException(); }
		public RenderPipeline.Snippet buildSnippet() { throw new UnsupportedOperationException(); }
		public RenderPipeline build() { throw new UnsupportedOperationException(); }
	}
	public record Snippet(Optional<Identifier> vertexShader, Optional<Identifier> fragmentShader, Optional<Defines> shaderDefines, Optional<List<String>> samplers, Optional<List<RenderPipeline.UniformDescription>> uniforms, Optional<BlendFunction> blendFunction, Optional<DepthTestFunction> depthTestFunction, Optional<PolygonMode> polygonMode, Optional<Boolean> cull, Optional<Boolean> writeColor, Optional<Boolean> writeAlpha, Optional<Boolean> writeDepth, Optional<LogicOp> colorLogic, Optional<VertexFormat> vertexFormat, Optional<VertexFormat.DrawMode> vertexFormatMode) implements net.fabricmc.fabric.api.client.rendering.v1.FabricRenderPipeline.Snippet {
	}
	public record UniformDescription(String name, UniformType type, TextureFormat textureFormat) {
	}
	public RenderPipeline() {}
}
