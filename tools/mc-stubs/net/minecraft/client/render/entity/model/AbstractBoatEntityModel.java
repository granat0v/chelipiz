package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.state.BoatEntityRenderState;
import net.minecraft.util.math.MathHelper;

public abstract class AbstractBoatEntityModel extends EntityModel<BoatEntityRenderState> {
	private ModelPart leftPaddle;
	private ModelPart rightPaddle;
	public AbstractBoatEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public void setAngles(BoatEntityRenderState boatEntityRenderState) { throw new UnsupportedOperationException(); }
	private static void setPaddleAngles(float angle, int paddle, ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public AbstractBoatEntityModel() {}
}
