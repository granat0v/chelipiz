package net.minecraft.client.render.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.entity.Entity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;

public class ItemStackEntityRenderState extends EntityRenderState {
	public ItemRenderState itemRenderState;
	public int renderedAmount;
	public int seed;
	public void update(Entity entity, ItemStack stack, ItemModelManager itemModelManager) { throw new UnsupportedOperationException(); }
	public static int getSeed(ItemStack stack) { throw new UnsupportedOperationException(); }
	public static int getRenderedAmount(int count) { throw new UnsupportedOperationException(); }
}
