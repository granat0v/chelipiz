package net.minecraft.client.render.item.model.special;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.block.entity.BannerBlockEntityRenderer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.BannerPatternsComponent;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DyeColor;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;
import java.util.Objects;
import java.util.function.Consumer;

public class BannerModelRenderer implements SpecialModelRenderer<BannerPatternsComponent> {
	private BannerBlockEntityRenderer blockEntityRenderer;
	private DyeColor baseColor;
	public BannerModelRenderer(DyeColor baseColor, BannerBlockEntityRenderer blockEntityRenderer) { throw new UnsupportedOperationException(); }
	public BannerPatternsComponent getData(ItemStack stack) { throw new UnsupportedOperationException(); }
	public void render(BannerPatternsComponent patterns, ItemDisplayContext displayContext, MatrixStack matrices, OrderedRenderCommandQueue queue, int light, int overlay, boolean glint, int seed) { throw new UnsupportedOperationException(); }
	public void collectVertices(Consumer<Vector3fc> consumer) { throw new UnsupportedOperationException(); }
	public record Unbaked(DyeColor baseColor) implements SpecialModelRenderer.Unbaked {
		public static MapCodec<BannerModelRenderer.Unbaked> CODEC;
		public MapCodec<BannerModelRenderer.Unbaked> getCodec() { throw new UnsupportedOperationException(); }
		public SpecialModelRenderer<?> bake(SpecialModelRenderer.BakeContext context) { throw new UnsupportedOperationException(); }
	}
	public BannerModelRenderer() {}
}
