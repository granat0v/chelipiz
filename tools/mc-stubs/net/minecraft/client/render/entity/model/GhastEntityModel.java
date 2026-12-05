package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.GhastEntityRenderState;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;

public class GhastEntityModel extends EntityModel<GhastEntityRenderState> {
	private ModelPart[] tentacles;
	public GhastEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData() { throw new UnsupportedOperationException(); }
	public void setAngles(GhastEntityRenderState ghastEntityRenderState) { throw new UnsupportedOperationException(); }
	public static void setTentacleAngles(EntityRenderState state, ModelPart[] tentacles) { throw new UnsupportedOperationException(); }
	public GhastEntityModel() {}
}
