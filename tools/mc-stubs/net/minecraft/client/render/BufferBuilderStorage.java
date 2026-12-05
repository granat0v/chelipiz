package net.minecraft.client.render;

import it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.chunk.BlockBufferAllocatorStorage;
import net.minecraft.client.render.chunk.BlockBufferBuilderPool;
import net.minecraft.client.render.model.ModelBaker;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.util.Util;
import java.util.SequencedMap;

public class BufferBuilderStorage {
	private BlockBufferAllocatorStorage blockBufferBuilders;
	private BlockBufferBuilderPool blockBufferBuildersPool;
	private VertexConsumerProvider.Immediate entityVertexConsumers;
	private VertexConsumerProvider.Immediate effectVertexConsumers;
	private OutlineVertexConsumerProvider outlineVertexConsumers;
	public BufferBuilderStorage(int maxBlockBuildersPoolSize) { throw new UnsupportedOperationException(); }
	private static void assignBufferBuilder(Object2ObjectLinkedOpenHashMap<RenderLayer, BufferAllocator> builderStorage, RenderLayer layer) { throw new UnsupportedOperationException(); }
	public BlockBufferAllocatorStorage getBlockBufferBuilders() { throw new UnsupportedOperationException(); }
	public BlockBufferBuilderPool getBlockBufferBuildersPool() { throw new UnsupportedOperationException(); }
	public VertexConsumerProvider.Immediate getEntityVertexConsumers() { throw new UnsupportedOperationException(); }
	public VertexConsumerProvider.Immediate getEffectVertexConsumers() { throw new UnsupportedOperationException(); }
	public OutlineVertexConsumerProvider getOutlineVertexConsumers() { throw new UnsupportedOperationException(); }
	public BufferBuilderStorage() {}
}
