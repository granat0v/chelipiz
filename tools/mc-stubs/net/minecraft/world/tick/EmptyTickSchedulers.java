package net.minecraft.world.tick;

import net.minecraft.util.math.BlockPos;

public final class EmptyTickSchedulers {
	private static BasicTickScheduler<Object> EMPTY_BASIC;
	private static QueryableTickScheduler<Object> EMPTY_QUERYABLE;
	public EmptyTickSchedulers() { throw new UnsupportedOperationException(); }
	public static <T>BasicTickScheduler<T> getReadOnlyTickScheduler() { throw new UnsupportedOperationException(); }
	public static <T>QueryableTickScheduler<T> getClientTickScheduler() { throw new UnsupportedOperationException(); }
}
