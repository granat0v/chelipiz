package net.minecraft.item;

import net.minecraft.block.entity.SignBlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.world.World;

public class GlowInkSacItem extends Item implements SignChangingItem {
	public GlowInkSacItem(Item.Settings settings) { throw new UnsupportedOperationException(); }
	public boolean useOnSign(World world, SignBlockEntity signBlockEntity, boolean front, PlayerEntity player) { throw new UnsupportedOperationException(); }
	public GlowInkSacItem() {}
}
