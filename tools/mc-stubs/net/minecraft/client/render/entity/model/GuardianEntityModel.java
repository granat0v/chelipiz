package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.state.GuardianEntityRenderState;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class GuardianEntityModel extends EntityModel<GuardianEntityRenderState> {
	public static ModelTransformer ELDER_TRANSFORMER;
	private static float[] SPIKE_PITCHES;
	private static float[] SPIKE_YAWS;
	private static float[] SPIKE_ROLLS;
	private static float[] SPIKE_PIVOTS_X;
	private static float[] SPIKE_PIVOTS_Y;
	private static float[] SPIKE_PIVOTS_Z;
	private static String EYE;
	private static String TAIL0;
	private static String TAIL1;
	private static String TAIL2;
	private ModelPart head;
	private ModelPart eye;
	private ModelPart[] spikes;
	private ModelPart[] tail;
	public GuardianEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	private static String getSpikeName(int index) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData() { throw new UnsupportedOperationException(); }
	public static TexturedModelData getElderTexturedModelData() { throw new UnsupportedOperationException(); }
	public void setAngles(GuardianEntityRenderState guardianEntityRenderState) { throw new UnsupportedOperationException(); }
	private void updateSpikeExtensions(float animationProgress, float extension) { throw new UnsupportedOperationException(); }
	private static float getAngle(int index, float animationProgress, float magnitude) { throw new UnsupportedOperationException(); }
	private static float getSpikePivotX(int index, float animationProgress, float extension) { throw new UnsupportedOperationException(); }
	private static float getSpikePivotY(int index, float animationProgress, float extension) { throw new UnsupportedOperationException(); }
	private static float getSpikePivotZ(int index, float animationProgress, float extension) { throw new UnsupportedOperationException(); }
	public GuardianEntityModel() {}
}
