package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.state.LivingHorseEntityRenderState;
import net.minecraft.util.math.MathHelper;
import java.util.Set;

public abstract class AbstractHorseEntityModel<T> extends EntityModel<T> {
	private static float EATING_GRASS_ANIMATION_HEAD_BASE_PITCH;
	private static float ANGRY_ANIMATION_FRONT_LEG_PITCH_MULTIPLIER;
	private static float ANGRY_ANIMATION_BODY_PITCH_MULTIPLIER;
	private static float HEAD_TAIL_BASE_PITCH;
	private static float ANGRY_ANIMATION_HIND_LEG_PITCH_MULTIPLIER;
	protected static String HEAD_PARTS;
	protected static ModelTransformer BABY_TRANSFORMER;
	protected ModelPart body;
	protected ModelPart head;
	private ModelPart rightHindLeg;
	private ModelPart leftHindLeg;
	private ModelPart rightFrontLeg;
	private ModelPart leftFrontLeg;
	private ModelPart tail;
	public AbstractHorseEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public static ModelData getModelData(Dilation dilation) { throw new UnsupportedOperationException(); }
	public static ModelData getBabyHorseModelData(Dilation dilation) { throw new UnsupportedOperationException(); }
	protected static ModelData getBabyModelData(Dilation dilation) { throw new UnsupportedOperationException(); }
	public void setAngles(T livingHorseEntityRenderState) { throw new UnsupportedOperationException(); }
	public AbstractHorseEntityModel() {}
}
