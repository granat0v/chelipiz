package net.minecraft.block.dispenser;

import net.minecraft.block.DispenserBlock;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ProjectileItem;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPointer;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Position;

public class ProjectileDispenserBehavior extends ItemDispenserBehavior {
	private ProjectileItem projectile;
	private ProjectileItem.Settings projectileSettings;
	public ProjectileDispenserBehavior(Item item) { throw new UnsupportedOperationException(); }
	public ItemStack dispenseSilently(BlockPointer pointer, ItemStack stack) { throw new UnsupportedOperationException(); }
	protected void playSound(BlockPointer pointer) { throw new UnsupportedOperationException(); }
	public ProjectileDispenserBehavior() {}
}
