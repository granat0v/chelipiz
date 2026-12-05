package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.state.TurtleEntityRenderState;
import net.minecraft.util.math.MathHelper;
import java.util.Set;

public class TurtleEntityModel extends QuadrupedEntityModel<TurtleEntityRenderState> {
	private static String EGG_BELLY;
	public static ModelTransformer BABY_TRANSFORMER;
	private ModelPart plastron;
	public TurtleEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData() { throw new UnsupportedOperationException(); }
	public void setAngles(TurtleEntityRenderState turtleEntityRenderState) { throw new UnsupportedOperationException(); }
	public TurtleEntityModel() {}
}
