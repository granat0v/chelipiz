package net.minecraft.client.render.command;

import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.*;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.render.model.ModelBaker;
import net.minecraft.client.util.math.MatrixStack;
import java.util.*;
import java.util.Map.Entry;

public class ModelPartCommandRenderer {
	private MatrixStack matrices;
	public void render(BatchingRenderCommandQueue queue, VertexConsumerProvider.Immediate vertexConsumers, OutlineVertexConsumerProvider outlineVertexConsumerProvider, VertexConsumerProvider.Immediate crumblingVertexConsumers) { throw new UnsupportedOperationException(); }
	private static VertexConsumer resolveMainConsumer(OrderedRenderCommandQueueImpl.ModelPartCommand cmd, VertexConsumerProvider.Immediate vertexConsumers, RenderLayer renderLayer, VertexConsumer layerConsumer) { throw new UnsupportedOperationException(); }
	public static class Commands {
		public Map<RenderLayer, List<OrderedRenderCommandQueueImpl.ModelPartCommand>> modelPartCommands;
		private Set<RenderLayer> modelPartLayers;
		public void add(RenderLayer renderLayer, OrderedRenderCommandQueueImpl.ModelPartCommand command) { throw new UnsupportedOperationException(); }
		public void clear() { throw new UnsupportedOperationException(); }
		public void nextFrame() { throw new UnsupportedOperationException(); }
	}
}
