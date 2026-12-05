package net.minecraft.client.item;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.render.item.model.ItemModel;
import net.minecraft.client.render.model.BakedModelManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.util.HeldItemContext;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.util.function.Function;

public class ItemModelManager {
	private Function<Identifier, ItemModel> modelGetter;
	private Function<Identifier, ItemAsset.Properties> propertiesGetter;
	public ItemModelManager(BakedModelManager bakedModelManager) { throw new UnsupportedOperationException(); }
	public void updateForLivingEntity(ItemRenderState renderState, ItemStack stack, ItemDisplayContext displayContext, LivingEntity entity) { throw new UnsupportedOperationException(); }
	public void updateForNonLivingEntity(ItemRenderState renderState, ItemStack stack, ItemDisplayContext displayContext, Entity entity) { throw new UnsupportedOperationException(); }
	public void clearAndUpdate(ItemRenderState renderState, ItemStack stack, ItemDisplayContext displayContext, World world, HeldItemContext heldItemContext, int seed) { throw new UnsupportedOperationException(); }
	public void update(ItemRenderState renderState, ItemStack stack, ItemDisplayContext displayContext, World world, HeldItemContext heldItemContext, int seed) { throw new UnsupportedOperationException(); }
	public boolean hasHandAnimationOnSwap(ItemStack stack) { throw new UnsupportedOperationException(); }
	public float getSwapAnimationScale(ItemStack stack) { throw new UnsupportedOperationException(); }
	public ItemModelManager() {}
}
