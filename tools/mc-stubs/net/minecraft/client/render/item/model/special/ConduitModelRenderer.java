package net.minecraft.client.render.item.model.special;

import com.mojang.serialization.MapCodec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.block.entity.ConduitBlockEntityRenderer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.texture.SpriteHolder;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemDisplayContext;
import org.joml.Vector3fc;
import java.util.function.Consumer;

public class ConduitModelRenderer implements SimpleSpecialModelRenderer {
	private static float CENTER_OFFSET;
	private SpriteHolder spriteHolder;
	private ModelPart shell;
	public ConduitModelRenderer(SpriteHolder spriteHolder, ModelPart shell) { throw new UnsupportedOperationException(); }
	public void render(ItemDisplayContext displayContext, MatrixStack matrices, OrderedRenderCommandQueue queue, int light, int overlay, boolean glint, int seed) { throw new UnsupportedOperationException(); }
	public void collectVertices(Consumer<Vector3fc> consumer) { throw new UnsupportedOperationException(); }
	public record Unbaked() implements SpecialModelRenderer.Unbaked {
		public static MapCodec<ConduitModelRenderer.Unbaked> CODEC;
		public MapCodec<ConduitModelRenderer.Unbaked> getCodec() { throw new UnsupportedOperationException(); }
		public SpecialModelRenderer<?> bake(SpecialModelRenderer.BakeContext context) { throw new UnsupportedOperationException(); }
	}
	public ConduitModelRenderer() {}
}
