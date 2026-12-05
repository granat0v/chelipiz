package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.state.FelineEntityRenderState;
import net.minecraft.util.math.MathHelper;
import java.util.Set;

public class FelineEntityModel<T> extends EntityModel<T> {
	public static ModelTransformer BABY_TRANSFORMER;
	private static float SIT_TAIL_ANGLE;
	private static float BODY_SIZE_Y;
	private static float SIT_BACK_LEG_Y;
	protected static float HIND_LEG_PIVOT_Y;
	protected static float HIND_LEG_PIVOT_Z;
	protected static float FRONT_LEG_PIVOT_Y;
	private static float FRONT_LEG_PIVOT_Z;
	private static String TAIL1;
	private static String TAIL2;
	protected ModelPart leftHindLeg;
	protected ModelPart rightHindLeg;
	protected ModelPart leftFrontLeg;
	protected ModelPart rightFrontLeg;
	protected ModelPart upperTail;
	protected ModelPart lowerTail;
	protected ModelPart head;
	protected ModelPart body;
	public FelineEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public static ModelData getModelData(Dilation dilation) { throw new UnsupportedOperationException(); }
	public void setAngles(T felineEntityRenderState) { throw new UnsupportedOperationException(); }
	public FelineEntityModel() {}
}
