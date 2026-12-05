package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.state.ParrotEntityRenderState;
import net.minecraft.entity.passive.ParrotEntity;
import net.minecraft.util.math.MathHelper;

public class ParrotEntityModel extends EntityModel<ParrotEntityRenderState> {
	private static String FEATHER;
	private ModelPart body;
	private ModelPart tail;
	private ModelPart leftWing;
	private ModelPart rightWing;
	private ModelPart head;
	private ModelPart leftLeg;
	private ModelPart rightLeg;
	public ParrotEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData() { throw new UnsupportedOperationException(); }
	public void setAngles(ParrotEntityRenderState state) { throw new UnsupportedOperationException(); }
	private void animateModel(ParrotEntityModel.Pose pose) { throw new UnsupportedOperationException(); }
	public static ParrotEntityModel.Pose getPose(ParrotEntity parrot) { throw new UnsupportedOperationException(); }
	public enum Pose {
		FLYING, STANDING, SITTING, PARTY, ON_SHOULDER;
	}
	public ParrotEntityModel() {}
}
