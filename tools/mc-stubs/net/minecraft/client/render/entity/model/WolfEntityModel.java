package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.state.WolfEntityRenderState;
import net.minecraft.util.math.MathHelper;
import java.util.Set;

public class WolfEntityModel extends EntityModel<WolfEntityRenderState> {
	public static ModelTransformer BABY_TRANSFORMER;
	private static String REAL_HEAD;
	private static String UPPER_BODY;
	private static String REAL_TAIL;
	private ModelPart head;
	private ModelPart realHead;
	private ModelPart torso;
	private ModelPart rightHindLeg;
	private ModelPart leftHindLeg;
	private ModelPart rightFrontLeg;
	private ModelPart leftFrontLeg;
	private ModelPart tail;
	private ModelPart realTail;
	private ModelPart neck;
	private static int TAIL_ANGLE_SCALE;
	public WolfEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public static ModelData getTexturedModelData(Dilation dilation) { throw new UnsupportedOperationException(); }
	public void setAngles(WolfEntityRenderState wolfEntityRenderState) { throw new UnsupportedOperationException(); }
	public WolfEntityModel() {}
}
