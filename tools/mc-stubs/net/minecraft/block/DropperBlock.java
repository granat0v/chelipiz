package net.minecraft.block;

import com.mojang.logging.LogUtils;
import com.mojang.serialization.MapCodec;
import net.minecraft.block.dispenser.DispenserBehavior;
import net.minecraft.block.dispenser.ItemDispenserBehavior;
import net.minecraft.block.entity.*;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPointer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import org.slf4j.Logger;

public class DropperBlock extends DispenserBlock {
	private static Logger LOGGER;
	public static MapCodec<DropperBlock> CODEC;
	private static DispenserBehavior BEHAVIOR;
	public MapCodec<DropperBlock> getCodec() { throw new UnsupportedOperationException(); }
	public DropperBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected DispenserBehavior getBehaviorForItem(World world, ItemStack stack) { throw new UnsupportedOperationException(); }
	public BlockEntity createBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected void dispense(ServerWorld world, BlockState state, BlockPos pos) { throw new UnsupportedOperationException(); }
	public DropperBlock() {}
}
