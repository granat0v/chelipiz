package net.minecraft.client.util;

import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.render.chunk.ChunkBuilder;
import net.minecraft.util.profiler.*;
import java.util.Set;
import java.util.function.LongSupplier;
import java.util.function.Supplier;

public class ClientSamplerSource implements SamplerSource {
	private WorldRenderer renderer;
	private Set<Sampler> samplers;
	private SamplerFactory factory;
	public ClientSamplerSource(LongSupplier nanoTimeSupplier, WorldRenderer renderer) { throw new UnsupportedOperationException(); }
	private void addInfoSamplers() { throw new UnsupportedOperationException(); }
	public Set<Sampler> getSamplers(Supplier<ReadableProfiler> profilerSupplier) { throw new UnsupportedOperationException(); }
	public ClientSamplerSource() {}
}
