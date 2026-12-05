package com.mojang.blaze3d.shaders;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.resource.ResourceFinder;
import net.minecraft.util.Identifier;
import net.minecraft.util.annotation.DeobfuscateClass;
import org.jspecify.annotations.Nullable;

public enum ShaderType {
	VERTEX, FRAGMENT;
	ShaderType() {}
	private static ShaderType[] TYPES;
	private String name;
	private String extension;
	ShaderType(String name, String extension) { throw new UnsupportedOperationException(); }
	public static ShaderType byLocation(Identifier id) { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
	public ResourceFinder idConverter() { throw new UnsupportedOperationException(); }
}
