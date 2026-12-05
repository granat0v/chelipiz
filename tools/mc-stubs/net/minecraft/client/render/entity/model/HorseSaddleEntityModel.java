package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.state.LivingHorseEntityRenderState;

public class HorseSaddleEntityModel extends AbstractHorseEntityModel<LivingHorseEntityRenderState> {
	private static String SADDLE;
	private static String LEFT_SADDLE_MOUTH;
	private static String LEFT_SADDLE_LINE;
	private static String RIGHT_SADDLE_MOUTH;
	private static String RIGHT_SADDLE_LINE;
	private static String HEAD_SADDLE;
	private static String MOUTH_SADDLE_WRAP;
	private ModelPart[] saddleLines;
	public HorseSaddleEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData(boolean baby) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getUntransformedTexturedModelData(boolean baby) { throw new UnsupportedOperationException(); }
	public void setAngles(LivingHorseEntityRenderState livingHorseEntityRenderState) { throw new UnsupportedOperationException(); }
	public HorseSaddleEntityModel() {}
}
