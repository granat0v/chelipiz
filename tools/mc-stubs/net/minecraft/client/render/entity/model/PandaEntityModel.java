package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.state.PandaEntityRenderState;
import net.minecraft.util.math.MathHelper;
import java.util.Set;

public class PandaEntityModel extends QuadrupedEntityModel<PandaEntityRenderState> {
	public static ModelTransformer BABY_TRANSFORMER;
	public PandaEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData() { throw new UnsupportedOperationException(); }
	public void setAngles(PandaEntityRenderState pandaEntityRenderState) { throw new UnsupportedOperationException(); }
	public PandaEntityModel() {}
}
