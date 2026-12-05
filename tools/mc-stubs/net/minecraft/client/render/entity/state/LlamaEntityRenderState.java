package net.minecraft.client.render.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.passive.LlamaEntity;
import net.minecraft.item.ItemStack;

public class LlamaEntityRenderState extends LivingEntityRenderState {
	public LlamaEntity.Variant variant;
	public boolean hasChest;
	public ItemStack bodyArmor;
	public boolean trader;
}
