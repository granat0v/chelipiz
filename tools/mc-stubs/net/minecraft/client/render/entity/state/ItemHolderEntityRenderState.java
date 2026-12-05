package net.minecraft.client.render.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemDisplayContext;

public class ItemHolderEntityRenderState extends LivingEntityRenderState {
	public ItemRenderState itemRenderState;
	public static void update(LivingEntity entity, ItemHolderEntityRenderState state, ItemModelManager itemModelManager) { throw new UnsupportedOperationException(); }
}
