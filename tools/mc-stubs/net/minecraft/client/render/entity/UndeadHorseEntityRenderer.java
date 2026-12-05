package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.equipment.EquipmentModel;
import net.minecraft.client.render.entity.feature.SaddleFeatureRenderer;
import net.minecraft.client.render.entity.model.*;
import net.minecraft.client.render.entity.state.LivingHorseEntityRenderState;
import net.minecraft.entity.passive.AbstractHorseEntity;
import net.minecraft.util.Identifier;

public class UndeadHorseEntityRenderer extends AbstractHorseEntityRenderer<AbstractHorseEntity, LivingHorseEntityRenderState, AbstractHorseEntityModel<LivingHorseEntityRenderState>> {
	private Identifier texture;
	public UndeadHorseEntityRenderer(EntityRendererFactory.Context ctx, UndeadHorseEntityRenderer.Type type) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(LivingHorseEntityRenderState state) { throw new UnsupportedOperationException(); }
	public LivingHorseEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public enum Type {
		SKELETON, ZOMBIE;
		Type() {}
		public Identifier texture;
		public EntityModelLayer modelLayer;
		public EntityModelLayer babyModelLayer;
		public EquipmentModel.LayerType saddleLayerType;
		public EntityModelLayer saddleModelLayer;
		public EntityModelLayer babySaddleModelLayer;
		Type(Identifier texture, EntityModelLayer modelLayer, EntityModelLayer babyModelLayer, EquipmentModel.LayerType saddleLayerType, EntityModelLayer saddleModelLayer, EntityModelLayer babySaddleModelLayer) { throw new UnsupportedOperationException(); }
	}
	public UndeadHorseEntityRenderer() {}
}
