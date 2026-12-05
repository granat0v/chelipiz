package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.block.enums.ChestType;
import net.minecraft.item.HoneycombItem;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.registry.Registries;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.tick.ScheduledTickView;
import java.util.Map;
import java.util.Optional;
import java.util.function.Supplier;

public class CopperChestBlock extends ChestBlock {
	public static MapCodec<CopperChestBlock> CODEC;
	private static Map<Block, Supplier<Block>> FROM_COPPER_BLOCK;
	private Oxidizable.OxidationLevel oxidationLevel;
	public MapCodec<? extends CopperChestBlock> getCodec() { throw new UnsupportedOperationException(); }
	public CopperChestBlock(Oxidizable.OxidationLevel oxidationLevel, SoundEvent openSound, SoundEvent closeSound, AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	public boolean canMergeWith(BlockState state) { throw new UnsupportedOperationException(); }
	public BlockState getPlacementState(ItemPlacementContext ctx) { throw new UnsupportedOperationException(); }
	private static BlockState getNewState(BlockState state, World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) { throw new UnsupportedOperationException(); }
	private static Optional<BlockState> getUnwaxed(CopperChestBlock block, BlockState state) { throw new UnsupportedOperationException(); }
	public Oxidizable.OxidationLevel getOxidationLevel() { throw new UnsupportedOperationException(); }
	public static BlockState fromCopperBlock(Block block, Direction facing, World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean isWaxed() { throw new UnsupportedOperationException(); }
	public boolean keepBlockEntityWhenReplacedWith(BlockState state) { throw new UnsupportedOperationException(); }
	public CopperChestBlock() {}
}
