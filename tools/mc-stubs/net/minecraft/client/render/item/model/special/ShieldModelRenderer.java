package net.minecraft.client.render.item.model.special;

import com.mojang.serialization.MapCodec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.block.entity.BannerBlockEntityRenderer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.ShieldEntityModel;
import net.minecraft.client.render.model.ModelBaker;
import net.minecraft.client.texture.SpriteHolder;
import net.minecraft.client.util.SpriteIdentifier;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.ComponentMap;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.BannerPatternsComponent;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Unit;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;
import java.util.Objects;
import java.util.function.Consumer;

public class ShieldModelRenderer implements SpecialModelRenderer<ComponentMap> {
	private static int NO_TINT;
	private SpriteHolder spriteHolder;
	private ShieldEntityModel model;
	public ShieldModelRenderer(SpriteHolder spriteHolder, ShieldEntityModel model) { throw new UnsupportedOperationException(); }
	public ComponentMap getData(ItemStack itemStack) { throw new UnsupportedOperationException(); }
	public void render(ComponentMap components, ItemDisplayContext displayContext, MatrixStack matrices, OrderedRenderCommandQueue queue, int light, int overlay, boolean glint, int seed) { throw new UnsupportedOperationException(); }
	public void collectVertices(Consumer<Vector3fc> consumer) { throw new UnsupportedOperationException(); }
	public record Unbaked() implements SpecialModelRenderer.Unbaked {
		public static ShieldModelRenderer.Unbaked INSTANCE;
		public static MapCodec<ShieldModelRenderer.Unbaked> CODEC;
		public MapCodec<ShieldModelRenderer.Unbaked> getCodec() { throw new UnsupportedOperationException(); }
		public SpecialModelRenderer<?> bake(SpecialModelRenderer.BakeContext context) { throw new UnsupportedOperationException(); }
	}
	public ShieldModelRenderer() {}
}
