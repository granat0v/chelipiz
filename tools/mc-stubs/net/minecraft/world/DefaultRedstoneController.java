package net.minecraft.world;

import com.google.common.collect.Sets;
import net.minecraft.block.BlockState;
import net.minecraft.block.RedstoneWireBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.block.WireOrientation;
import org.jspecify.annotations.Nullable;
import java.util.Set;

public class DefaultRedstoneController extends RedstoneController {
	public DefaultRedstoneController(RedstoneWireBlock redstoneWireBlock) { throw new UnsupportedOperationException(); }
	public void update(World world, BlockPos pos, BlockState state, WireOrientation orientation, boolean blockAdded) { throw new UnsupportedOperationException(); }
	private int calculateTotalPowerAt(World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public DefaultRedstoneController() {}
}
