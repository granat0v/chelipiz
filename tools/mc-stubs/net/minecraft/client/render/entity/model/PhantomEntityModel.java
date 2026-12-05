package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.state.PhantomEntityRenderState;
import net.minecraft.util.math.MathHelper;

public class PhantomEntityModel extends EntityModel<PhantomEntityRenderState> {
	private static String TAIL_BASE;
	private static String TAIL_TIP;
	private ModelPart leftWingBase;
	private ModelPart leftWingTip;
	private ModelPart rightWingBase;
	private ModelPart rightWingTip;
	private ModelPart tailBase;
	private ModelPart tailTip;
	public PhantomEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData() { throw new UnsupportedOperationException(); }
	public void setAngles(PhantomEntityRenderState phantomEntityRenderState) { throw new UnsupportedOperationException(); }
	public PhantomEntityModel() {}
}
