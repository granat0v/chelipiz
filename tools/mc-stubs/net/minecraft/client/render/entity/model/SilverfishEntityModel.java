package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.util.math.MathHelper;
import java.util.Arrays;

public class SilverfishEntityModel extends EntityModel<EntityRenderState> {
	private static int BODY_PARTS_COUNT;
	private ModelPart[] body;
	private ModelPart[] scales;
	private static int[][] SEGMENT_LOCATIONS;
	private static int[][] SEGMENT_SIZES;
	public SilverfishEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	private static String getLayerName(int index) { throw new UnsupportedOperationException(); }
	private static String getSegmentName(int index) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData() { throw new UnsupportedOperationException(); }
	public void setAngles(EntityRenderState entityRenderState) { throw new UnsupportedOperationException(); }
	public SilverfishEntityModel() {}
}
