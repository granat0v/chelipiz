package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.feature.DrownedOverlayFeatureRenderer;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.model.DrownedEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.EquipmentModelData;
import net.minecraft.client.render.entity.state.ZombieEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.mob.DrownedEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Arm;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;

public class DrownedEntityRenderer extends ZombieBaseEntityRenderer<DrownedEntity, ZombieEntityRenderState, DrownedEntityModel> {
	private static Identifier TEXTURE;
	public DrownedEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public ZombieEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public Identifier getTexture(ZombieEntityRenderState zombieEntityRenderState) { throw new UnsupportedOperationException(); }
	protected void setupTransforms(ZombieEntityRenderState zombieEntityRenderState, MatrixStack matrixStack, float f, float g) { throw new UnsupportedOperationException(); }
	protected BipedEntityModel.ArmPose getArmPose(DrownedEntity drownedEntity, Arm arm) { throw new UnsupportedOperationException(); }
	public DrownedEntityRenderer() {}
}
