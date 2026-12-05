package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.state.SlimeEntityRenderState;
import java.util.Arrays;

public class MagmaCubeEntityModel extends EntityModel<SlimeEntityRenderState> {
	private static int SLICES_COUNT;
	private ModelPart[] slices;
	public MagmaCubeEntityModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	private static String getSliceName(int index) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData() { throw new UnsupportedOperationException(); }
	public void setAngles(SlimeEntityRenderState slimeEntityRenderState) { throw new UnsupportedOperationException(); }
	public MagmaCubeEntityModel() {}
}
