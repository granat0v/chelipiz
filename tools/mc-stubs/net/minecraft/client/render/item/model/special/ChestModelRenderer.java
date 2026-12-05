package net.minecraft.client.render.item.model.special;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.TexturedRenderLayers;
import net.minecraft.client.render.block.entity.model.ChestBlockModel;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.texture.SpriteHolder;
import net.minecraft.client.util.SpriteIdentifier;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.util.Identifier;
import org.joml.Vector3fc;
import java.util.function.Consumer;

public class ChestModelRenderer implements SimpleSpecialModelRenderer {
	public static Identifier CHRISTMAS_ID;
	public static Identifier NORMAL_ID;
	public static Identifier TRAPPED_ID;
	public static Identifier ENDER_ID;
	public static Identifier COPPER_ID;
	public static Identifier EXPOSED_COPPER_ID;
	public static Identifier WEATHERED_COPPER_ID;
	public static Identifier OXIDIZED_COPPER_ID;
	private static int FULL_WHITE_TINT;
	private SpriteHolder spriteHolder;
	private ChestBlockModel model;
	private SpriteIdentifier textureId;
	private float openness;
	public ChestModelRenderer(SpriteHolder spriteHolder, ChestBlockModel model, SpriteIdentifier textureId, float openness) { throw new UnsupportedOperationException(); }
	public void render(ItemDisplayContext displayContext, MatrixStack matrices, OrderedRenderCommandQueue queue, int light, int overlay, boolean glint, int seed) { throw new UnsupportedOperationException(); }
	public void collectVertices(Consumer<Vector3fc> consumer) { throw new UnsupportedOperationException(); }
	public record Unbaked(Identifier texture, float openness) implements SpecialModelRenderer.Unbaked {
		public static MapCodec<ChestModelRenderer.Unbaked> CODEC;
		public MapCodec<ChestModelRenderer.Unbaked> getCodec() { throw new UnsupportedOperationException(); }
		public SpecialModelRenderer<?> bake(SpecialModelRenderer.BakeContext context) { throw new UnsupportedOperationException(); }
	}
	public ChestModelRenderer() {}
}
