package net.minecraft.item;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.ScaffoldingBlock;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

public class ScaffoldingItem extends BlockItem {
	private static int MAX_SCAFFOLD_SEARCH;
	private static int MAX_SCAFFOLD_DISTANCE;
	public ScaffoldingItem(Block block, Item.Settings settings) { throw new UnsupportedOperationException(); }
	public ItemPlacementContext getPlacementContext(ItemPlacementContext context) { throw new UnsupportedOperationException(); }
	private Direction resolveExtendDirection(ItemPlacementContext context) { throw new UnsupportedOperationException(); }
	private void notifyBuildLimitIfNeeded(ItemPlacementContext context, World world) { throw new UnsupportedOperationException(); }
	protected boolean checkStatePlacement() { throw new UnsupportedOperationException(); }
	public ScaffoldingItem() {}
}
