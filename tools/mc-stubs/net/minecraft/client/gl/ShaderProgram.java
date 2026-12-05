package net.minecraft.client.gl;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.Sets;
import com.mojang.blaze3d.opengl.GlStateManager;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.jspecify.annotations.Nullable;
import org.lwjgl.opengl.GL31;
import org.slf4j.Logger;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

public class ShaderProgram implements AutoCloseable {
	private static Logger LOGGER;
	private static int GL_LINK_STATUS;
	private static int GL_ACTIVE_UNIFORM_BLOCKS;
	public static Set<String> predefinedUniforms;
	public static ShaderProgram INVALID;
	private Map<String, GlUniform> uniformsByName;
	private int glRef;
	private String debugLabel;
	public ShaderProgram(int glRef, String debugLabel) { throw new UnsupportedOperationException(); }
	public static ShaderProgram create(CompiledShader vertexShader, CompiledShader fragmentShader, VertexFormat format, String name) throws ShaderLoader.LoadException { throw new UnsupportedOperationException(); }
	public void set(List<RenderPipeline.UniformDescription> uniforms, List<String> samplers) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public GlUniform getUniform(String name) { throw new UnsupportedOperationException(); }
	public int getGlRef() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public String getDebugLabel() { throw new UnsupportedOperationException(); }
	public Map<String, GlUniform> getUniforms() { throw new UnsupportedOperationException(); }
	public ShaderProgram() {}
}
