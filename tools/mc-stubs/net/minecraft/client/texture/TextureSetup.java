package net.minecraft.client.texture;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.SharedConstants;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.GpuSampler;
import org.jspecify.annotations.Nullable;

public record TextureSetup(GpuTextureView texure0, GpuTextureView texure1, GpuTextureView texure2, GpuSampler sampler0, GpuSampler sampler1, GpuSampler sampler2) {
	private static TextureSetup EMPTY;
	private static int shuffleSeed;
	public static TextureSetup of(GpuTextureView texture, GpuSampler sampler) { throw new UnsupportedOperationException(); }
	public static TextureSetup withLightmap(GpuTextureView texture, GpuSampler sampler) { throw new UnsupportedOperationException(); }
	public static TextureSetup of(GpuTextureView texture0, GpuSampler sampler0, GpuTextureView texture1, GpuSampler sampler1) { throw new UnsupportedOperationException(); }
	public static TextureSetup empty() { throw new UnsupportedOperationException(); }
	public int getSortKey() { throw new UnsupportedOperationException(); }
	public static void shuffleRenderingOrder() { throw new UnsupportedOperationException(); }
}
