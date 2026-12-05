package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.state.StriderEntityRenderState;
import net.minecraft.util.math.MathHelper;

public class StriderEntityModel extends EntityModel<StriderEntityRenderState> {
	public static ModelTransformer BABY_TRANSFORMER;
	private static String RIGHT_BOTTOM_BRISTLE;
	private static String RIGHT_MIDDLE_BRISTLE;
	private static String RIGHT_TOP_BRISTLE;
	private static String LEFT_TOP_BRISTLE;
	private static String LEFT_MIDDLE_BRISTLE;
	private static String LEFT_BOTTOM_BRISTLE;
	private ModelPart rightLeg;
	private ModelPart leftLeg;
	private ModelPart body;
	private ModelPart rightBottomBristle;
	private ModelPart rightMiddleBristle;
	private ModelPart rightTopBristle;
	private ModelPart leftTopBristle;
	private ModelPart leftMiddleBristle;
	private ModelPart leftBottomBristle;
	public StriderEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData() { throw new UnsupportedOperationException(); }
	public void setAngles(StriderEntityRenderState striderEntityRenderState) { throw new UnsupportedOperationException(); }
	public StriderEntityModel() {}
}
