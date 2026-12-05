package net.minecraft.client.render.block.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import org.jspecify.annotations.Nullable;

public class BellBlockModel extends Model<BellBlockModel.BellModelState> {
	private static String BELL_BODY;
	private ModelPart bellBody;
	public BellBlockModel(ModelPart root) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData() { throw new UnsupportedOperationException(); }
	public void setAngles(BellBlockModel.BellModelState bellModelState) { throw new UnsupportedOperationException(); }
	public record BellModelState(float ticks, Direction shakeDirection) {
	}
	public BellBlockModel() {}
}
