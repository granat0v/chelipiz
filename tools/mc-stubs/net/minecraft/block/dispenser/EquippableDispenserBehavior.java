package net.minecraft.block.dispenser;

import net.minecraft.block.DispenserBlock;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPointer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import java.util.List;

public class EquippableDispenserBehavior extends ItemDispenserBehavior {
	public static EquippableDispenserBehavior INSTANCE;
	protected ItemStack dispenseSilently(BlockPointer pointer, ItemStack stack) { throw new UnsupportedOperationException(); }
	public static boolean tryEquip(BlockPointer pointer, ItemStack stack) { throw new UnsupportedOperationException(); }
}
