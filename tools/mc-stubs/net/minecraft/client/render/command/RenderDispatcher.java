package net.minecraft.client.render.command;

import it.unimi.dsi.fastutil.objects.ObjectIterator;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.render.OutlineVertexConsumerProvider;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.BlockRenderManager;
import net.minecraft.client.texture.AtlasManager;

public class RenderDispatcher implements AutoCloseable {
	private OrderedRenderCommandQueueImpl queue;
	private BlockRenderManager blockRenderManager;
	private VertexConsumerProvider.Immediate vertexConsumers;
	private AtlasManager atlasManager;
	private OutlineVertexConsumerProvider outlineVertexConsumers;
	private VertexConsumerProvider.Immediate crumblingOverlayVertexConsumers;
	private TextRenderer textRenderer;
	private ShadowPiecesCommandRenderer shadowPiecesCommandRenderer;
	private FireCommandRenderer fireCommandRenderer;
	private ModelCommandRenderer modelCommandRenderer;
	private ModelPartCommandRenderer modelPartCommandRenderer;
	private LabelCommandRenderer labelCommandRenderer;
	private TextCommandRenderer textCommandRenderer;
	private LeashCommandRenderer leashCommandRenderer;
	private ItemCommandRenderer itemCommandRenderer;
	private CustomCommandRenderer customCommandRenderer;
	private FallingBlockCommandRenderer fallingBlockCommandRenderer;
	private LayeredCustomCommandRenderer layeredCustomCommandRenderer;
	public RenderDispatcher(OrderedRenderCommandQueueImpl queue, BlockRenderManager blockRenderManager, VertexConsumerProvider.Immediate vertexConsumers, AtlasManager atlasManager, OutlineVertexConsumerProvider outlineVertexConsumers, VertexConsumerProvider.Immediate crumblingOverlayVertexConsumers, TextRenderer textRenderer) { throw new UnsupportedOperationException(); }
	public void render() { throw new UnsupportedOperationException(); }
	public void endLayeredCustoms() { throw new UnsupportedOperationException(); }
	public OrderedRenderCommandQueueImpl getQueue() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public RenderDispatcher() {}
}
