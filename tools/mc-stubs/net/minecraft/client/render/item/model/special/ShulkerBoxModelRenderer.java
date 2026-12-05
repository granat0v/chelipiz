package net.minecraft.client.render.item.model.special;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.TexturedRenderLayers;
import net.minecraft.client.render.block.entity.ShulkerBoxBlockEntityRenderer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.util.SpriteIdentifier;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Direction;
import org.joml.Vector3fc;
import java.util.function.Consumer;

public class ShulkerBoxModelRenderer implements SimpleSpecialModelRenderer {
	private ShulkerBoxBlockEntityRenderer blockEntityRenderer;
	private float openness;
	private Direction facing;
	private SpriteIdentifier textureId;
	public ShulkerBoxModelRenderer(ShulkerBoxBlockEntityRenderer blockEntityRenderer, float openness, Direction facing, SpriteIdentifier textureId) { throw new UnsupportedOperationException(); }
	public void render(ItemDisplayContext displayContext, MatrixStack matrices, OrderedRenderCommandQueue queue, int light, int overlay, boolean glint, int seed) { throw new UnsupportedOperationException(); }
	public void collectVertices(Consumer<Vector3fc> consumer) { throw new UnsupportedOperationException(); }
	public record Unbaked(Identifier texture, float openness, Direction facing) implements SpecialModelRenderer.Unbaked {
		public static MapCodec<ShulkerBoxModelRenderer.Unbaked> CODEC;
		public MapCodec<ShulkerBoxModelRenderer.Unbaked> getCodec() { throw new UnsupportedOperationException(); }
		public SpecialModelRenderer<?> bake(SpecialModelRenderer.BakeContext context) { throw new UnsupportedOperationException(); }
	}
	public ShulkerBoxModelRenderer() {}
}
