package net.minecraft.client.render.entity;

import com.google.common.collect.Maps;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.feature.MooshroomMushroomFeatureRenderer;
import net.minecraft.client.render.entity.model.CowEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.state.MooshroomEntityRenderState;
import net.minecraft.entity.passive.MooshroomEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import java.util.Map;

public class MooshroomEntityRenderer extends AgeableMobEntityRenderer<MooshroomEntity, MooshroomEntityRenderState, CowEntityModel> {
	private static Map<MooshroomEntity.Variant, Identifier> TEXTURES;
	public MooshroomEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(MooshroomEntityRenderState mooshroomEntityRenderState) { throw new UnsupportedOperationException(); }
	public MooshroomEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(MooshroomEntity mooshroomEntity, MooshroomEntityRenderState mooshroomEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public MooshroomEntityRenderer() {}
}
