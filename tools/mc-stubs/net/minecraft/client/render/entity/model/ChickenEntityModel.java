package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.state.ChickenEntityRenderState;
import net.minecraft.util.math.MathHelper;
import java.util.Set;

public class ChickenEntityModel extends EntityModel<ChickenEntityRenderState> {
	public static String RED_THING;
	public static float TEXTURE_SIZE;
	public static ModelTransformer BABY_TRANSFORMER;
	private ModelPart head;
	private ModelPart rightLeg;
	private ModelPart leftLeg;
	private ModelPart rightWing;
	private ModelPart leftWing;
	public ChickenEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData() { throw new UnsupportedOperationException(); }
	protected static ModelData getModelData() { throw new UnsupportedOperationException(); }
	public void setAngles(ChickenEntityRenderState chickenEntityRenderState) { throw new UnsupportedOperationException(); }
	public ChickenEntityModel() {}
}
