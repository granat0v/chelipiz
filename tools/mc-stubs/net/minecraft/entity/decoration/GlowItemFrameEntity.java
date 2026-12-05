package net.minecraft.entity.decoration;

import net.minecraft.entity.EntityType;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;

public class GlowItemFrameEntity extends ItemFrameEntity {
	public GlowItemFrameEntity(EntityType<? extends ItemFrameEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public GlowItemFrameEntity(World world, BlockPos blockPos, Direction direction) { throw new UnsupportedOperationException(); }
	public SoundEvent getRemoveItemSound() { throw new UnsupportedOperationException(); }
	public SoundEvent getBreakSound() { throw new UnsupportedOperationException(); }
	public SoundEvent getPlaceSound() { throw new UnsupportedOperationException(); }
	public SoundEvent getAddItemSound() { throw new UnsupportedOperationException(); }
	public SoundEvent getRotateItemSound() { throw new UnsupportedOperationException(); }
	protected ItemStack getAsItemStack() { throw new UnsupportedOperationException(); }
	public GlowItemFrameEntity() {}
}
