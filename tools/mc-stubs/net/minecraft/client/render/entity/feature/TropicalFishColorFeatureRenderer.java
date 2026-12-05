package net.minecraft.client.render.entity.feature;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.model.*;
import net.minecraft.client.render.entity.state.TropicalFishEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.passive.TropicalFishEntity;
import net.minecraft.util.Identifier;

public class TropicalFishColorFeatureRenderer extends FeatureRenderer<TropicalFishEntityRenderState, EntityModel<TropicalFishEntityRenderState>> {
	private static Identifier KOB_TEXTURE;
	private static Identifier SUNSTREAK_TEXTURE;
	private static Identifier SNOOPER_TEXTURE;
	private static Identifier DASHER_TEXTURE;
	private static Identifier BRINELY_TEXTURE;
	private static Identifier SPOTTY_TEXTURE;
	private static Identifier FLOPPER_TEXTURE;
	private static Identifier STRIPEY_TEXTURE;
	private static Identifier GLITTER_TEXTURE;
	private static Identifier BLOCKFISH_TEXTURE;
	private static Identifier BETTY_TEXTURE;
	private static Identifier CLAYFISH_TEXTURE;
	private SmallTropicalFishEntityModel smallModel;
	private LargeTropicalFishEntityModel largeModel;
	public TropicalFishColorFeatureRenderer(FeatureRendererContext<TropicalFishEntityRenderState, EntityModel<TropicalFishEntityRenderState>> context, LoadedEntityModels loader) { throw new UnsupportedOperationException(); }
	public void render(MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, int i, TropicalFishEntityRenderState tropicalFishEntityRenderState, float f, float g) { throw new UnsupportedOperationException(); }
	public TropicalFishColorFeatureRenderer() {}
}
