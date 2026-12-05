package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.equipment.EquipmentModel;
import net.minecraft.client.render.entity.feature.SaddleFeatureRenderer;
import net.minecraft.client.render.entity.model.DonkeyEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.HorseSaddleEntityModel;
import net.minecraft.client.render.entity.state.DonkeyEntityRenderState;
import net.minecraft.entity.passive.AbstractDonkeyEntity;
import net.minecraft.util.Identifier;

public class AbstractDonkeyEntityRenderer<T> extends AbstractHorseEntityRenderer<T, DonkeyEntityRenderState, DonkeyEntityModel> {
	private Identifier texture;
	public AbstractDonkeyEntityRenderer(EntityRendererFactory.Context context, AbstractDonkeyEntityRenderer.Type type) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(DonkeyEntityRenderState state) { throw new UnsupportedOperationException(); }
	public DonkeyEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(T entity, DonkeyEntityRenderState state, float tickProgress) { throw new UnsupportedOperationException(); }
	public enum Type {
		DONKEY, MULE;
		Type() {}
		public Identifier texture;
		public EntityModelLayer adultModelLayer;
		public EntityModelLayer babyModelLayer;
		public EquipmentModel.LayerType saddleLayerType;
		public EntityModelLayer adultSaddleModelLayer;
		public EntityModelLayer babySaddleModelLayer;
		Type(Identifier texture, EntityModelLayer adultModelLayer, EntityModelLayer babyModelLayer, EquipmentModel.LayerType saddleLayerType, EntityModelLayer adultSaddleModelLayer, EntityModelLayer babySaddleModelLayer) { throw new UnsupportedOperationException(); }
	}
	public AbstractDonkeyEntityRenderer() {}
}
