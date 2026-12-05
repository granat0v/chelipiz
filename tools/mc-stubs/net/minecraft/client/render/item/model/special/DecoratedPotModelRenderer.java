package net.minecraft.client.render.item.model.special;

import com.mojang.serialization.MapCodec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.entity.Sherds;
import net.minecraft.client.render.block.entity.DecoratedPotBlockEntityRenderer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;
import java.util.Objects;
import java.util.function.Consumer;

public class DecoratedPotModelRenderer implements SpecialModelRenderer<Sherds> {
	private DecoratedPotBlockEntityRenderer blockEntityRenderer;
	public DecoratedPotModelRenderer(DecoratedPotBlockEntityRenderer blockEntityRenderer) { throw new UnsupportedOperationException(); }
	public Sherds getData(ItemStack stack) { throw new UnsupportedOperationException(); }
	public void render(Sherds sherds, ItemDisplayContext displayContext, MatrixStack matrices, OrderedRenderCommandQueue queue, int light, int overlay, boolean glint, int seed) { throw new UnsupportedOperationException(); }
	public void collectVertices(Consumer<Vector3fc> consumer) { throw new UnsupportedOperationException(); }
	public record Unbaked() implements SpecialModelRenderer.Unbaked {
		public static MapCodec<DecoratedPotModelRenderer.Unbaked> CODEC;
		public MapCodec<DecoratedPotModelRenderer.Unbaked> getCodec() { throw new UnsupportedOperationException(); }
		public SpecialModelRenderer<?> bake(SpecialModelRenderer.BakeContext context) { throw new UnsupportedOperationException(); }
	}
	public DecoratedPotModelRenderer() {}
}
