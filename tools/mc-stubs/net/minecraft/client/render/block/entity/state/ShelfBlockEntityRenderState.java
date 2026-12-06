package net.minecraft.client.render.block.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.item.ItemRenderState;
public class ShelfBlockEntityRenderState extends BlockEntityRenderState {
	public ItemRenderState[] itemRenderStates;
	public boolean alignItemsToBottom;
}
