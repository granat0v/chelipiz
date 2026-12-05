package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.util.math.MathHelper;

public class EndermiteEntityModel extends EntityModel<EntityRenderState> {
	private static int BODY_SEGMENTS_COUNT;
	private static int[][] SEGMENT_DIMENSIONS;
	private static int[][] SEGMENT_UVS;
	private ModelPart[] bodySegments;
	public EndermiteEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	private static String getSegmentName(int index) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData() { throw new UnsupportedOperationException(); }
	public void setAngles(EntityRenderState entityRenderState) { throw new UnsupportedOperationException(); }
	public EndermiteEntityModel() {}
}
