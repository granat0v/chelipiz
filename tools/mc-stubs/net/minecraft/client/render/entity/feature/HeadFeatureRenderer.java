package net.minecraft.client.render.entity.feature;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.SkullBlock;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.block.entity.SkullBlockEntityModel;
import net.minecraft.client.render.block.entity.SkullBlockEntityRenderer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.LoadedEntityModels;
import net.minecraft.client.render.entity.model.ModelWithHead;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.texture.PlayerSkinCache;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.type.ProfileComponent;
import net.minecraft.util.Util;
import net.minecraft.util.math.RotationAxis;
import java.util.function.Function;

public class HeadFeatureRenderer<S, M> extends FeatureRenderer<S, M> {
	private static float HEAD_SCALE;
	private static float HEAD_Y_OFFSET;
	private HeadFeatureRenderer.HeadTransformation headTransformation;
	private Function<SkullBlock.SkullType, SkullBlockEntityModel> headModels;
	private PlayerSkinCache skinCache;
	public HeadFeatureRenderer(FeatureRendererContext<S, M> context, LoadedEntityModels models, PlayerSkinCache skinCache) { throw new UnsupportedOperationException(); }
	public HeadFeatureRenderer(FeatureRendererContext<S, M> context, LoadedEntityModels models, PlayerSkinCache skinCache, HeadFeatureRenderer.HeadTransformation headTransformation) { throw new UnsupportedOperationException(); }
	public void render(MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, int i, S livingEntityRenderState, float f, float g) { throw new UnsupportedOperationException(); }
	private RenderLayer getRenderLayer(LivingEntityRenderState state, SkullBlock.SkullType skullType) { throw new UnsupportedOperationException(); }
	public static void translate(MatrixStack matrices, HeadFeatureRenderer.HeadTransformation transformation) { throw new UnsupportedOperationException(); }
	public record HeadTransformation(float yOffset, float skullYOffset, float horizontalScale) {
		public static HeadFeatureRenderer.HeadTransformation DEFAULT;
	}
	public HeadFeatureRenderer() {}
}
