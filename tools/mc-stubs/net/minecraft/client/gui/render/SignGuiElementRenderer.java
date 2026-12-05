package net.minecraft.client.gui.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.render.state.special.SignGuiElementRenderState;
import net.minecraft.client.model.Model;
import net.minecraft.client.render.DiffuseLighting;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.TexturedRenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.texture.SpriteHolder;
import net.minecraft.client.util.SpriteIdentifier;
import net.minecraft.client.util.math.MatrixStack;

public class SignGuiElementRenderer extends SpecialGuiElementRenderer<SignGuiElementRenderState> {
	private static float SIGN_Y_OFFSET;
	private SpriteHolder sprite;
	public SignGuiElementRenderer(VertexConsumerProvider.Immediate immediate, SpriteHolder sprite) { throw new UnsupportedOperationException(); }
	public Class<SignGuiElementRenderState> getElementClass() { throw new UnsupportedOperationException(); }
	protected void render(SignGuiElementRenderState state, MatrixStack matrices) { throw new UnsupportedOperationException(); }
	protected String getName() { throw new UnsupportedOperationException(); }
	public SignGuiElementRenderer() {}
}
