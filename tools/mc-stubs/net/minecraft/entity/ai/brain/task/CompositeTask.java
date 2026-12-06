package net.minecraft.entity.ai.brain.task;

import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.collection.WeightedList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CompositeTask<E> implements Task<E> {
	private Map<MemoryModuleType<?>, MemoryModuleState> requiredMemoryState;
	private Set<MemoryModuleType<?>> memoriesToForgetWhenStopped;
	private CompositeTask.Order order;
	private CompositeTask.RunMode runMode;
	private WeightedList<Task<? super E>> tasks;
	private MultiTickTask.Status status;
	public CompositeTask(Map<MemoryModuleType<?>, MemoryModuleState> requiredMemoryState, Set<MemoryModuleType<?>> memoriesToForgetWhenStopped, CompositeTask.Order order, CompositeTask.RunMode runMode, List<Pair<? extends Task<? super E>, Integer>> tasks) { throw new UnsupportedOperationException(); }
	public MultiTickTask.Status getStatus() { throw new UnsupportedOperationException(); }
	private boolean shouldStart(E entity) { throw new UnsupportedOperationException(); }
	public final boolean tryStarting(ServerWorld world, E entity, long time) { throw new UnsupportedOperationException(); }
	public final void tick(ServerWorld world, E entity, long time) { throw new UnsupportedOperationException(); }
	public final void stop(ServerWorld world, E entity, long time) { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public enum Order {
		ORDERED, SHUFFLED;
		Order() {}
		private Consumer<WeightedList<?>> listModifier;
		Order(Consumer<WeightedList<?>> listModifier) { throw new UnsupportedOperationException(); }
		public void apply(WeightedList<?> list) { throw new UnsupportedOperationException(); }
	}
	public enum RunMode {
		RUN_ONE, TRY_ALL;
		public <E extends LivingEntity>void run(Stream<Task<? super E>> tasks, ServerWorld world, E entity, long time) { throw new UnsupportedOperationException(); }
	}
	public CompositeTask() {}
}
