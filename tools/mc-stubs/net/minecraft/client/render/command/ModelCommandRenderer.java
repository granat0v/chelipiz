package net.minecraft.client.render.command;

import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.SharedConstants;
import net.minecraft.client.model.Model;
import net.minecraft.client.render.*;
import net.minecraft.client.render.model.ModelBaker;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Vector3f;
import java.util.*;
import java.util.Map.Entry;

public class ModelCommandRenderer {
	private MatrixStack matrices;
	public void render(BatchingRenderCommandQueue queue, VertexConsumerProvider.Immediate vertexConsumers, OutlineVertexConsumerProvider outlineVertexConsumers, VertexConsumerProvider.Immediate crumblingOverlayVertexConsumers) { throw new UnsupportedOperationException(); }
	private void renderAllBlended(VertexConsumerProvider.Immediate vertexConsumers, OutlineVertexConsumerProvider outlineVertexConsumers, List<OrderedRenderCommandQueueImpl.BlendedModelCommand<?>> blendedModelCommands, VertexConsumerProvider.Immediate crumblingOverlayVertexConsumers) { throw new UnsupportedOperationException(); }
	private void renderAll(VertexConsumerProvider.Immediate vertexConsumers, OutlineVertexConsumerProvider outlineVertexConsumers, Map<RenderLayer, List<OrderedRenderCommandQueueImpl.ModelCommand<?>>> modelCommands, VertexConsumerProvider.Immediate crumblingOverlayVertexConsumers) { throw new UnsupportedOperationException(); }
	private <S>void render(OrderedRenderCommandQueueImpl.ModelCommand<S> cmd, RenderLayer renderLayer, VertexConsumer vertexConsumer, OutlineVertexConsumerProvider outlineVertexConsumers, VertexConsumerProvider.Immediate crumblingOverlayVertexConsumers) { throw new UnsupportedOperationException(); }
	public static class Commands {
		public Map<RenderLayer, List<OrderedRenderCommandQueueImpl.ModelCommand<?>>> opaqueModelCommands;
		public List<OrderedRenderCommandQueueImpl.BlendedModelCommand<?>> blendedModelCommands;
		private Set<RenderLayer> usedModelRenderLayers;
		public void add(RenderLayer renderLayer, OrderedRenderCommandQueueImpl.ModelCommand<?> modelCommand) { throw new UnsupportedOperationException(); }
		public void clear() { throw new UnsupportedOperationException(); }
		public void nextFrame() { throw new UnsupportedOperationException(); }
	}
	public record CrumblingOverlayCommand(int progress, MatrixStack.Entry cameraMatricesEntry) {
	}
}
