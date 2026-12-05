package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.EndCrystalEntityRenderer;
import net.minecraft.client.render.entity.state.EndCrystalEntityRenderState;
import net.minecraft.util.math.RotationAxis;
import org.joml.Quaternionf;

public class EndCrystalEntityModel extends EntityModel<EndCrystalEntityRenderState> {
	private static String OUTER_GLASS;
	private static String INNER_GLASS;
	private static String BASE;
	private static float SIN_45;
	public ModelPart base;
	public ModelPart outerGlass;
	public ModelPart innerGlass;
	public ModelPart cube;
	public EndCrystalEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData() { throw new UnsupportedOperationException(); }
	public void setAngles(EndCrystalEntityRenderState endCrystalEntityRenderState) { throw new UnsupportedOperationException(); }
	public EndCrystalEntityModel() {}
}
