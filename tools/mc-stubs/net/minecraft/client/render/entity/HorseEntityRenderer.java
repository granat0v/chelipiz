package net.minecraft.client.render.entity;

import com.google.common.collect.Maps;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.equipment.EquipmentModel;
import net.minecraft.client.render.entity.feature.HorseMarkingFeatureRenderer;
import net.minecraft.client.render.entity.feature.SaddleFeatureRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.HorseEntityModel;
import net.minecraft.client.render.entity.model.HorseSaddleEntityModel;
import net.minecraft.client.render.entity.state.HorseEntityRenderState;
import net.minecraft.entity.passive.HorseColor;
import net.minecraft.entity.passive.HorseEntity;
import net.minecraft.util.Identifier;
import java.util.Map;

public final class HorseEntityRenderer extends AbstractHorseEntityRenderer<HorseEntity, HorseEntityRenderState, HorseEntityModel> {
	private static Map<HorseColor, Identifier> TEXTURES;
	public HorseEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(HorseEntityRenderState horseEntityRenderState) { throw new UnsupportedOperationException(); }
	public HorseEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(HorseEntity horseEntity, HorseEntityRenderState horseEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public HorseEntityRenderer() {}
}
