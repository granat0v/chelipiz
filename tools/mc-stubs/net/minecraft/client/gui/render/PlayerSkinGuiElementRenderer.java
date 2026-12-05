package net.minecraft.client.gui.render;

import com.mojang.blaze3d.systems.RenderSystem;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.render.state.special.PlayerSkinGuiElementRenderState;
import net.minecraft.client.render.DiffuseLighting;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;
import org.joml.Matrix4fStack;

public class PlayerSkinGuiElementRenderer extends SpecialGuiElementRenderer<PlayerSkinGuiElementRenderState> {
	private static float PLAYER_Y_TRANSLATE;
	public PlayerSkinGuiElementRenderer(VertexConsumerProvider.Immediate immediate) { throw new UnsupportedOperationException(); }
	public Class<PlayerSkinGuiElementRenderState> getElementClass() { throw new UnsupportedOperationException(); }
	protected void render(PlayerSkinGuiElementRenderState state, MatrixStack matrices) { throw new UnsupportedOperationException(); }
	protected String getName() { throw new UnsupportedOperationException(); }
	public PlayerSkinGuiElementRenderer() {}
}
