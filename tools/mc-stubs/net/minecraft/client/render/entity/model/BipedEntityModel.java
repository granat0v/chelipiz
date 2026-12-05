package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.entity.state.ArmedEntityRenderState;
import net.minecraft.client.render.entity.state.BipedEntityRenderState;
import net.minecraft.client.render.entity.state.Lancing;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Easing;
import net.minecraft.util.math.MathHelper;
import java.util.Set;
import java.util.function.Function;

public class BipedEntityModel<T> extends EntityModel<T> implements ModelWithArms<T>, ModelWithHead {
	public static ModelTransformer BABY_TRANSFORMER;
	public static float SNEAKING_LEG_PITCH_OFFSET;
	public static float SNEAKING_ARM_PITCH_OFFSET;
	public static float SWIM_LEAN_PITCH_OFFSET;
	private static float LEG_IDLE_ROLL;
	private static float SPYGLASS_ARM_YAW_OFFSET;
	private static float SPYGLASS_ARM_PITCH_OFFSET;
	private static float SPYGLASS_SNEAKING_ARM_PITCH_OFFSET;
	private static float BLOCKING_ARM_MIN_PITCH;
	private static float BLOCKING_ARM_MAX_PITCH;
	private static float BLOCKING_ARM_YAW_LIMIT;
	public static float TOOT_HORN_ARM_PITCH_OFFSET;
	public static float TOOT_HORN_ARM_YAW_OFFSET;
	public ModelPart head;
	public ModelPart hat;
	public ModelPart body;
	public ModelPart rightArm;
	public ModelPart leftArm;
	public ModelPart rightLeg;
	public ModelPart leftLeg;
	public BipedEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public BipedEntityModel(ModelPart modelPart, Function<Identifier, RenderLayer> function) { throw new UnsupportedOperationException(); }
	public static ModelData getModelData(Dilation dilation, float pivotOffsetY) { throw new UnsupportedOperationException(); }
	public static EquipmentModelData<ModelData> createEquipmentModelData(Dilation hatDilation, Dilation armorDilation) { throw new UnsupportedOperationException(); }
	protected static EquipmentModelData<ModelData> createEquipmentModelData(Function<Dilation, ModelData> toModelData, Dilation hatDilation, Dilation armorDilation) { throw new UnsupportedOperationException(); }
	private static ModelData createEquipmentModelData(Dilation dilation) { throw new UnsupportedOperationException(); }
	public void setAngles(T bipedEntityRenderState) { throw new UnsupportedOperationException(); }
	private void positionRightArm(T state) { throw new UnsupportedOperationException(); }
	private void positionLeftArm(T state) { throw new UnsupportedOperationException(); }
	private void positionBlockingArm(ModelPart arm, boolean rightArm) { throw new UnsupportedOperationException(); }
	protected void animateArms(T bipedEntityRenderState) { throw new UnsupportedOperationException(); }
	private float computeSwimArmRollCurve(float f) { throw new UnsupportedOperationException(); }
	public void setVisible(boolean visible) { throw new UnsupportedOperationException(); }
	public void setArmAngle(T state, Arm arm, MatrixStack matrices) { throw new UnsupportedOperationException(); }
	public ModelPart getArm(Arm arm) { throw new UnsupportedOperationException(); }
	public ModelPart getHead() { throw new UnsupportedOperationException(); }
	public static enum ArmPose {
		EMPTY, ITEM, BLOCK, BOW_AND_ARROW, THROW_TRIDENT, CROSSBOW_CHARGE, CROSSBOW_HOLD, SPYGLASS, TOOT_HORN, BRUSH, SPEAR;
		ArmPose() {}
		private boolean twoHanded;
		private boolean affectsOppositeArm;
		ArmPose(boolean twoHanded, boolean affectsOppositeArm) { throw new UnsupportedOperationException(); }
		public boolean isTwoHanded() { throw new UnsupportedOperationException(); }
		public boolean affectsOppositeArm() { throw new UnsupportedOperationException(); }
		public <S extends ArmedEntityRenderState>void applyFirstPersonTransform(S armedEntityRenderState, MatrixStack matrixStack, float tickProgress, Arm arm, ItemStack itemStack) { throw new UnsupportedOperationException(); }
	}
	public BipedEntityModel() {}
}
