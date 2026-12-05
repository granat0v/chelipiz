package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.state.StateManager;

public class GlazedTerracottaBlock extends HorizontalFacingBlock {
	public static MapCodec<GlazedTerracottaBlock> CODEC;
	public MapCodec<GlazedTerracottaBlock> getCodec() { throw new UnsupportedOperationException(); }
	public GlazedTerracottaBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	public BlockState getPlacementState(ItemPlacementContext ctx) { throw new UnsupportedOperationException(); }
	public GlazedTerracottaBlock() {}
}
