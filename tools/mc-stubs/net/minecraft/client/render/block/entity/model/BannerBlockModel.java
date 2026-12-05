package net.minecraft.client.render.block.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.util.Unit;

public class BannerBlockModel extends Model<Unit> {
	public static int WAVE_AMPLITUDE;
	public static int WAVE_PERIOD;
	public static String FLAG;
	private static String POLE;
	private static String BAR;
	public BannerBlockModel(ModelPart root) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData(boolean standing) { throw new UnsupportedOperationException(); }
	public BannerBlockModel() {}
}
