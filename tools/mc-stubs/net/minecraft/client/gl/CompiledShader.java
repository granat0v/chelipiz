package net.minecraft.client.gl;

import com.mojang.blaze3d.opengl.GlStateManager;
import com.mojang.blaze3d.shaders.ShaderType;
import com.mojang.blaze3d.systems.RenderSystem;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.Identifier;

public class CompiledShader implements AutoCloseable {
	private static int CLOSED;
	public static CompiledShader INVALID_SHADER;
	private Identifier id;
	private ShaderType shaderType;
	private int handle;
	public CompiledShader(int handle, Identifier id, ShaderType shaderType) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public Identifier getId() { throw new UnsupportedOperationException(); }
	public int getHandle() { throw new UnsupportedOperationException(); }
	public String getDebugLabel() { throw new UnsupportedOperationException(); }
	public CompiledShader() {}
}
