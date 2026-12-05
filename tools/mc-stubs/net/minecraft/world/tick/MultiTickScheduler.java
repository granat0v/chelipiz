package net.minecraft.world.tick;

import net.minecraft.util.math.BlockPos;
import java.util.function.Function;

public class MultiTickScheduler<T> implements QueryableTickScheduler<T> {
	private Function<BlockPos, BasicTickScheduler<T>> schedulerByPos;
	public MultiTickScheduler(Function<BlockPos, BasicTickScheduler<T>> schedulerByPos) { throw new UnsupportedOperationException(); }
	public boolean isQueued(BlockPos pos, T type) { throw new UnsupportedOperationException(); }
	public void scheduleTick(OrderedTick<T> orderedTick) { throw new UnsupportedOperationException(); }
	public boolean isTicking(BlockPos pos, T type) { throw new UnsupportedOperationException(); }
	public int getTickCount() { throw new UnsupportedOperationException(); }
	public MultiTickScheduler() {}
}
