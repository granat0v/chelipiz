package net.minecraft.block.entity;

import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.FuelRegistry;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.RecipeType;
import net.minecraft.screen.BlastFurnaceScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;

public class BlastFurnaceBlockEntity extends AbstractFurnaceBlockEntity {
	private static Text CONTAINER_NAME_TEXT;
	public BlastFurnaceBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected Text getContainerName() { throw new UnsupportedOperationException(); }
	protected int getFuelTime(FuelRegistry fuelRegistry, ItemStack stack) { throw new UnsupportedOperationException(); }
	protected ScreenHandler createScreenHandler(int syncId, PlayerInventory playerInventory) { throw new UnsupportedOperationException(); }
	public BlastFurnaceBlockEntity() {}
}
