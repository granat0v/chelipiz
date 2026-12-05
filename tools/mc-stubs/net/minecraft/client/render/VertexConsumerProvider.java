package net.minecraft.client.render;

import com.mojang.blaze3d.systems.RenderSystem;
import it.unimi.dsi.fastutil.objects.Object2ObjectSortedMaps;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.BufferAllocator;
import org.jspecify.annotations.Nullable;
import java.util.HashMap;
import java.util.Map;
import java.util.SequencedMap;

public interface VertexConsumerProvider {
	static VertexConsumerProvider.Immediate immediate(BufferAllocator buffer) { throw new UnsupportedOperationException(); }
	static VertexConsumerProvider.Immediate immediate(SequencedMap<RenderLayer, BufferAllocator> layerBuffers, BufferAllocator fallbackBuffer) { throw new UnsupportedOperationException(); }
	VertexConsumer getBuffer(RenderLayer layer);
	public static class Immediate implements VertexConsumerProvider {
		protected BufferAllocator allocator;
		protected SequencedMap<RenderLayer, BufferAllocator> layerBuffers;
		protected Map<RenderLayer, BufferBuilder> pending;
		protected RenderLayer currentLayer;
		public Immediate(BufferAllocator allocator, SequencedMap<RenderLayer, BufferAllocator> layerBuffers) { throw new UnsupportedOperationException(); }
		public VertexConsumer getBuffer(RenderLayer layer) { throw new UnsupportedOperationException(); }
		public void drawCurrentLayer() { throw new UnsupportedOperationException(); }
		public void draw() { throw new UnsupportedOperationException(); }
		public void draw(RenderLayer layer) { throw new UnsupportedOperationException(); }
		private void draw(RenderLayer layer, BufferBuilder builder) { throw new UnsupportedOperationException(); }
		public Immediate() {}
	}
}
