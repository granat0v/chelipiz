package net.minecraft.client.gl;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

public enum UniformType {
	UNIFORM_BUFFER, TEXEL_BUFFER;
	UniformType() {}
	public String name;
	UniformType(String name) { throw new UnsupportedOperationException(); }
}
