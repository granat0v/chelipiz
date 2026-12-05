package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.util.Unit;

public class ShieldEntityModel extends Model<Unit> {
	private static String PLATE;
	private static String HANDLE;
	private static int HANDLE_WIDTH;
	private static int HANDLE_HEIGHT;
	private ModelPart plate;
	private ModelPart handle;
	public ShieldEntityModel(ModelPart root) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData() { throw new UnsupportedOperationException(); }
	public ModelPart getPlate() { throw new UnsupportedOperationException(); }
	public ModelPart getHandle() { throw new UnsupportedOperationException(); }
	public ShieldEntityModel() {}
}
