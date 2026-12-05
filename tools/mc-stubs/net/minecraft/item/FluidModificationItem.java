package net.minecraft.item;

import net.minecraft.entity.LivingEntity;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

public interface FluidModificationItem {
	default void onEmptied(LivingEntity user, World world, ItemStack stack, BlockPos pos) { throw new UnsupportedOperationException(); }
	boolean placeFluid(LivingEntity user, World world, BlockPos pos, BlockHitResult hitResult);
}
