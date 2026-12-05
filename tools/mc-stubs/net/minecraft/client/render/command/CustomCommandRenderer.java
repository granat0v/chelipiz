package net.minecraft.client.render.command;

import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import java.util.*;
import java.util.Map.Entry;

public class CustomCommandRenderer {
	public void render(BatchingRenderCommandQueue queue, VertexConsumerProvider.Immediate vertexConsumers) { throw new UnsupportedOperationException(); }
	public static class Commands {
		public Map<RenderLayer, List<OrderedRenderCommandQueueImpl.CustomCommand>> customCommands;
		private Set<RenderLayer> customRenderLayers;
		public void add(MatrixStack matrices, RenderLayer renderLayer, OrderedRenderCommandQueue.Custom custom) { throw new UnsupportedOperationException(); }
		public void clear() { throw new UnsupportedOperationException(); }
		public void nextFrame() { throw new UnsupportedOperationException(); }
	}
}
