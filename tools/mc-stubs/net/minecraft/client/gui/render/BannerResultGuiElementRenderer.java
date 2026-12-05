package net.minecraft.client.gui.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.render.state.special.BannerResultGuiElementRenderState;
import net.minecraft.client.render.DiffuseLighting;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.entity.BannerBlockEntityRenderer;
import net.minecraft.client.render.command.OrderedRenderCommandQueueImpl;
import net.minecraft.client.render.command.RenderDispatcher;
import net.minecraft.client.render.model.ModelBaker;
import net.minecraft.client.texture.SpriteHolder;
import net.minecraft.client.util.math.MatrixStack;

public class BannerResultGuiElementRenderer extends SpecialGuiElementRenderer<BannerResultGuiElementRenderState> {
	private static float BANNER_Y_OFFSET;
	private SpriteHolder sprite;
	public BannerResultGuiElementRenderer(VertexConsumerProvider.Immediate immediate, SpriteHolder sprite) { throw new UnsupportedOperationException(); }
	public Class<BannerResultGuiElementRenderState> getElementClass() { throw new UnsupportedOperationException(); }
	protected void render(BannerResultGuiElementRenderState state, MatrixStack matrices) { throw new UnsupportedOperationException(); }
	protected String getName() { throw new UnsupportedOperationException(); }
	public BannerResultGuiElementRenderer() {}
}
