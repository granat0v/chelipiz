package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.animation.Animation;
import net.minecraft.client.render.entity.animation.CreakingAnimations;
import net.minecraft.client.render.entity.state.CreakingEntityRenderState;
import java.util.Set;

public class CreakingEntityModel extends EntityModel<CreakingEntityRenderState> {
	private ModelPart head;
	private Animation walkingAnimation;
	private Animation attackingAnimation;
	private Animation invulnerableAnimation;
	private Animation crumblingAnimation;
	public CreakingEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	private static ModelData getModelData() { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData() { throw new UnsupportedOperationException(); }
	public static TexturedModelData getEyesTexturedModelData() { throw new UnsupportedOperationException(); }
	public void setAngles(CreakingEntityRenderState creakingEntityRenderState) { throw new UnsupportedOperationException(); }
	public CreakingEntityModel() {}
}
