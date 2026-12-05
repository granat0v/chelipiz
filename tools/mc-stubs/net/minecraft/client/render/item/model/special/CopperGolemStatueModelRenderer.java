package net.minecraft.client.render.item.model.special;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.CopperGolemStatueBlock;
import net.minecraft.block.Oxidizable;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.block.entity.model.CopperGolemStatueModel;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.passive.CopperGolemOxidationLevels;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Direction;
import org.joml.Vector3fc;
import java.util.function.Consumer;

public class CopperGolemStatueModelRenderer implements SimpleSpecialModelRenderer {
	private static Direction DEFAULT_FACING;
	private static float TRANSLATE_X;
	private static float TRANSLATE_Y;
	private static float TRANSLATE_Z;
	private static float SCALE_FLIP;
	private CopperGolemStatueModel model;
	private Identifier texture;
	public CopperGolemStatueModelRenderer(CopperGolemStatueModel model, Identifier texture) { throw new UnsupportedOperationException(); }
	public void render(ItemDisplayContext displayContext, MatrixStack matrices, OrderedRenderCommandQueue queue, int light, int overlay, boolean glint, int seed) { throw new UnsupportedOperationException(); }
	public void collectVertices(Consumer<Vector3fc> consumer) { throw new UnsupportedOperationException(); }
	private static void applyItemTransform(MatrixStack matrices) { throw new UnsupportedOperationException(); }
	public record Unbaked(Identifier texture, CopperGolemStatueBlock.Pose pose) implements SpecialModelRenderer.Unbaked {
		public static MapCodec<CopperGolemStatueModelRenderer.Unbaked> CODEC;
		public MapCodec<CopperGolemStatueModelRenderer.Unbaked> getCodec() { throw new UnsupportedOperationException(); }
		public SpecialModelRenderer<?> bake(SpecialModelRenderer.BakeContext context) { throw new UnsupportedOperationException(); }
		private static EntityModelLayer getLayer(CopperGolemStatueBlock.Pose pose) { throw new UnsupportedOperationException(); }
	}
	public CopperGolemStatueModelRenderer() {}
}
