package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.state.WitherEntityRenderState;
import net.minecraft.util.math.MathHelper;

public class WitherEntityModel extends EntityModel<WitherEntityRenderState> {
	private static String RIBCAGE;
	private static String CENTER_HEAD;
	private static String RIGHT_HEAD;
	private static String LEFT_HEAD;
	private static float RIBCAGE_PITCH_OFFSET;
	private static float TAIL_PITCH_OFFSET;
	private ModelPart centerHead;
	private ModelPart rightHead;
	private ModelPart leftHead;
	private ModelPart ribcage;
	private ModelPart tail;
	public WitherEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData(Dilation dilation) { throw new UnsupportedOperationException(); }
	public void setAngles(WitherEntityRenderState witherEntityRenderState) { throw new UnsupportedOperationException(); }
	private static void rotateHead(WitherEntityRenderState witherEntityRenderState, ModelPart head, int sigma) { throw new UnsupportedOperationException(); }
	public WitherEntityModel() {}
}
