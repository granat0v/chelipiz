package net.minecraft.client.render.entity;

import com.google.common.collect.Maps;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.model.AxolotlEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.state.AxolotlEntityRenderState;
import net.minecraft.entity.passive.AxolotlEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import java.util.Locale;
import java.util.Map;

public class AxolotlEntityRenderer extends AgeableMobEntityRenderer<AxolotlEntity, AxolotlEntityRenderState, AxolotlEntityModel> {
	private static Map<AxolotlEntity.Variant, Identifier> TEXTURES;
	public AxolotlEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(AxolotlEntityRenderState axolotlEntityRenderState) { throw new UnsupportedOperationException(); }
	public AxolotlEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(AxolotlEntity axolotlEntity, AxolotlEntityRenderState axolotlEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public AxolotlEntityRenderer() {}
}
