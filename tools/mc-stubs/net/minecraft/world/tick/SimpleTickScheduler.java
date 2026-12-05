package net.minecraft.world.tick;

import it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet;
import net.minecraft.util.math.BlockPos;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class SimpleTickScheduler<T> implements SerializableTickScheduler<T>, BasicTickScheduler<T> {
	private List<Tick<T>> scheduledTicks;
	private Set<Tick<?>> scheduledTicksSet;
	public void scheduleTick(OrderedTick<T> orderedTick) { throw new UnsupportedOperationException(); }
	private void scheduleTick(Tick<T> tick) { throw new UnsupportedOperationException(); }
	public boolean isQueued(BlockPos pos, T type) { throw new UnsupportedOperationException(); }
	public int getTickCount() { throw new UnsupportedOperationException(); }
	public List<Tick<T>> collectTicks(long currentTime) { throw new UnsupportedOperationException(); }
	public List<Tick<T>> getTicks() { throw new UnsupportedOperationException(); }
	public static <T>SimpleTickScheduler<T> tick(List<Tick<T>> ticks) { throw new UnsupportedOperationException(); }
}
