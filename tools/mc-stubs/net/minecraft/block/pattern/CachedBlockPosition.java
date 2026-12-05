package net.minecraft.block.pattern;

import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.WorldView;
import org.jspecify.annotations.Nullable;
import java.util.function.Predicate;

public class CachedBlockPosition {
	private WorldView world;
	private BlockPos pos;
	private boolean forceLoad;
	private BlockState state;
	private BlockEntity blockEntity;
	private boolean cachedEntity;
	public CachedBlockPosition(WorldView world, BlockPos pos, boolean forceLoad) { throw new UnsupportedOperationException(); }
	public BlockState getBlockState() { throw new UnsupportedOperationException(); }
	public BlockEntity getBlockEntity() { throw new UnsupportedOperationException(); }
	public WorldView getWorld() { throw new UnsupportedOperationException(); }
	public BlockPos getBlockPos() { throw new UnsupportedOperationException(); }
	public static Predicate< CachedBlockPosition> matchesBlockState(Predicate<BlockState> statePredicate) { throw new UnsupportedOperationException(); }
	public CachedBlockPosition() {}
}
