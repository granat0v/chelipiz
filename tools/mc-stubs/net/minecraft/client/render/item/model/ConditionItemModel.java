package net.minecraft.client.render.item.model;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.render.item.property.PropertyTester;
import net.minecraft.client.render.item.property.bool.BooleanProperties;
import net.minecraft.client.render.item.property.bool.BooleanProperty;
import net.minecraft.client.render.model.ResolvableModel;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.client.world.DataCache;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.ContextSwapper;
import net.minecraft.util.HeldItemContext;
import org.jspecify.annotations.Nullable;

public class ConditionItemModel implements ItemModel {
	private PropertyTester property;
	private ItemModel onTrue;
	private ItemModel onFalse;
	public ConditionItemModel(PropertyTester property, ItemModel onTrue, ItemModel onFalse) { throw new UnsupportedOperationException(); }
	public void update(ItemRenderState state, ItemStack stack, ItemModelManager resolver, ItemDisplayContext displayContext, ClientWorld world, HeldItemContext heldItemContext, int seed) { throw new UnsupportedOperationException(); }
	public record Unbaked(BooleanProperty property, ItemModel.Unbaked onTrue, ItemModel.Unbaked onFalse) implements ItemModel.Unbaked {
		public static MapCodec<ConditionItemModel.Unbaked> CODEC;
		public MapCodec<ConditionItemModel.Unbaked> getCodec() { throw new UnsupportedOperationException(); }
		public ItemModel bake(ItemModel.BakeContext context) { throw new UnsupportedOperationException(); }
		private PropertyTester makeWorldIndependentProperty(BooleanProperty property, ContextSwapper contextSwapper) { throw new UnsupportedOperationException(); }
		private static <T extends BooleanProperty>T swapContext(T value, ContextSwapper contextSwapper, ClientWorld world) { throw new UnsupportedOperationException(); }
		public void resolve(ResolvableModel.Resolver resolver) { throw new UnsupportedOperationException(); }
	}
	public ConditionItemModel() {}
}
