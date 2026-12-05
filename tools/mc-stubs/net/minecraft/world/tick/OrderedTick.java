package net.minecraft.world.tick;

import it.unimi.dsi.fastutil.Hash.Strategy;
import net.minecraft.util.math.BlockPos;
import org.jspecify.annotations.Nullable;
import java.util.Comparator;

public record OrderedTick<T>(T type, BlockPos pos, long triggerTick, TickPriority priority, long subTickOrder) {
	public static Comparator<OrderedTick<?>> TRIGGER_TICK_COMPARATOR;
	public static Comparator<OrderedTick<?>> BASIC_COMPARATOR;
	public static Strategy<OrderedTick<?>> HASH_STRATEGY;
	public static <T>OrderedTick<T> create(T type, BlockPos pos) { throw new UnsupportedOperationException(); }
	public Tick<T> toTick(long currentTime) { throw new UnsupportedOperationException(); }
}
