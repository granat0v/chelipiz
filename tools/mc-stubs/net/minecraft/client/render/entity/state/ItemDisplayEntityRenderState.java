package net.minecraft.client.render.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.item.ItemRenderState;

public class ItemDisplayEntityRenderState extends DisplayEntityRenderState {
	public ItemRenderState itemRenderState;
	public boolean canRender() { throw new UnsupportedOperationException(); }
}
