package net.minecraft.client.gl;

import com.google.common.annotations.VisibleForTesting;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import java.util.OptionalDouble;

public class SamplerCache {
	private GpuSampler[] samplers;
	public void init() { throw new UnsupportedOperationException(); }
	public GpuSampler get(AddressMode addressModeU, AddressMode addressModeV, FilterMode minFilterMode, FilterMode magFilterMode, boolean defaultLineOfDetail) { throw new UnsupportedOperationException(); }
	public GpuSampler get(FilterMode filterMode) { throw new UnsupportedOperationException(); }
	public GpuSampler get(FilterMode filterMode, boolean defaultLineOfDetail) { throw new UnsupportedOperationException(); }
	public GpuSampler getRepeated(FilterMode filterMode) { throw new UnsupportedOperationException(); }
	public GpuSampler getRepeated(FilterMode filterMode, boolean defaultLineOfDetail) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	static int toIndex(AddressMode addressModeU, AddressMode addressModeV, FilterMode minFilterMode, FilterMode magFilterMode, boolean defaultLineOfDetail) { throw new UnsupportedOperationException(); }
}
