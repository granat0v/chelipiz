package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.entity.animation.Animation;
import net.minecraft.client.render.entity.animation.BreezeAnimations;
import net.minecraft.client.render.entity.state.BreezeEntityRenderState;
import java.util.Set;

public class BreezeEntityModel extends EntityModel<BreezeEntityRenderState> {
	private static float WIND_SCALE_MIN;
	private static float WIND_SCALE_MID;
	private static float WIND_SCALE_MAX;
	private ModelPart head;
	private ModelPart eyes;
	private ModelPart windBody;
	private ModelPart windTop;
	private ModelPart windMid;
	private ModelPart windBottom;
	private ModelPart rods;
	private Animation idlingAnimation;
	private Animation shootingAnimation;
	private Animation slidingAnimation;
	private Animation slidingBackAnimation;
	private Animation inhalingAnimation;
	private Animation longJumpingAnimation;
	public BreezeEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	private static ModelData createModelData() { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData() { throw new UnsupportedOperationException(); }
	public static TexturedModelData getWindTexturedModelData() { throw new UnsupportedOperationException(); }
	public static TexturedModelData getEyesTexturedModelData() { throw new UnsupportedOperationException(); }
	public void setAngles(BreezeEntityRenderState breezeEntityRenderState) { throw new UnsupportedOperationException(); }
	public ModelPart getHead() { throw new UnsupportedOperationException(); }
	public ModelPart getEyes() { throw new UnsupportedOperationException(); }
	public ModelPart getRods() { throw new UnsupportedOperationException(); }
	public ModelPart getWindBody() { throw new UnsupportedOperationException(); }
	public BreezeEntityModel() {}
}
