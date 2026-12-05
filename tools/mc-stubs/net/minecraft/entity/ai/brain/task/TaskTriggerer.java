package net.minecraft.entity.ai.brain.task;

import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.datafixers.kinds.IdF;
import com.mojang.datafixers.kinds.OptionalBox;
import com.mojang.datafixers.util.Function3;
import com.mojang.datafixers.util.Function4;
import com.mojang.datafixers.util.Unit;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.MemoryQuery;
import net.minecraft.entity.ai.brain.MemoryQueryResult;
import net.minecraft.server.world.ServerWorld;
import org.jspecify.annotations.Nullable;
import java.util.Optional;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class TaskTriggerer<E, M> implements App<TaskTriggerer.K1<E>, M> {
	private TaskTriggerer.TaskFunction<E, M> function;
	public static <E extends LivingEntity, M>TaskTriggerer<E, M> cast(App<TaskTriggerer.K1<E>, M> app) { throw new UnsupportedOperationException(); }
	public static <E extends LivingEntity>TaskTriggerer.TaskContext<E> newContext() { throw new UnsupportedOperationException(); }
	public static <E extends LivingEntity>SingleTickTask<E> task(Function<TaskTriggerer.TaskContext<E>, ? extends App<TaskTriggerer.K1<E>, TaskRunnable<E>>> creator) { throw new UnsupportedOperationException(); }
	public static <E extends LivingEntity>SingleTickTask<E> runIf(TaskRunnable<? super E> predicate, TaskRunnable<? super E> task) { throw new UnsupportedOperationException(); }
	public static <E extends LivingEntity>SingleTickTask<E> runIf(Predicate<E> predicate, SingleTickTask<? super E> task) { throw new UnsupportedOperationException(); }
	public static <E extends LivingEntity>SingleTickTask<E> predicate(Predicate<E> predicate) { throw new UnsupportedOperationException(); }
	public static <E extends LivingEntity>SingleTickTask<E> predicate(BiPredicate<ServerWorld, E> predicate) { throw new UnsupportedOperationException(); }
	static <E extends LivingEntity, M>TaskTriggerer.TaskFunction<E, M> getFunction(App<TaskTriggerer.K1<E>, M> app) { throw new UnsupportedOperationException(); }
	public TaskTriggerer(TaskTriggerer.TaskFunction<E, M> function) { throw new UnsupportedOperationException(); }
	static <E extends LivingEntity, M>TaskTriggerer<E, M> of(TaskTriggerer.TaskFunction<E, M> function) { throw new UnsupportedOperationException(); }
	public static final class K1<E> implements com.mojang.datafixers.kinds.K1 {
	}
	static final class QueryMemory<E, F, Value> extends TaskTriggerer<E, MemoryQueryResult<F, Value>> {
		public QueryMemory(MemoryQuery<F, Value> query) { throw new UnsupportedOperationException(); }
		public QueryMemory() {}
	}
	static final class Supply<E, A> extends TaskTriggerer<E, A> {
		public Supply(A value) { throw new UnsupportedOperationException(); }
		public Supply(A value, Supplier<String> nameSupplier) { throw new UnsupportedOperationException(); }
		public Supply() {}
	}
	public static final class TaskContext<E> implements Applicative<TaskTriggerer.K1<E>, TaskTriggerer.TaskContext.Mu<E>> {
		public <Value>Optional<Value> getOptionalValue(MemoryQueryResult<com.mojang.datafixers.kinds.OptionalBox.Mu, Value> result) { throw new UnsupportedOperationException(); }
		public <Value>Value getValue(MemoryQueryResult<com.mojang.datafixers.kinds.IdF.Mu, Value> result) { throw new UnsupportedOperationException(); }
		public <Value>TaskTriggerer<E, MemoryQueryResult<com.mojang.datafixers.kinds.OptionalBox.Mu, Value>> queryMemoryOptional(MemoryModuleType<Value> type) { throw new UnsupportedOperationException(); }
		public <Value>TaskTriggerer<E, MemoryQueryResult<com.mojang.datafixers.kinds.IdF.Mu, Value>> queryMemoryValue(MemoryModuleType<Value> type) { throw new UnsupportedOperationException(); }
		public <Value>TaskTriggerer<E, MemoryQueryResult<com.mojang.datafixers.kinds.Const.Mu<Unit>, Value>> queryMemoryAbsent(MemoryModuleType<Value> type) { throw new UnsupportedOperationException(); }
		public TaskTriggerer<E, Unit> trigger(TaskRunnable<? super E> runnable) { throw new UnsupportedOperationException(); }
		public <A>TaskTriggerer<E, A> point(A object) { throw new UnsupportedOperationException(); }
		public <A>TaskTriggerer<E, A> supply(Supplier<String> nameSupplier, A value) { throw new UnsupportedOperationException(); }
		public <A, R>Function<App<TaskTriggerer.K1<E>, A>, App<TaskTriggerer.K1<E>, R>> lift1(App<TaskTriggerer.K1<E>, Function<A, R>> app) { throw new UnsupportedOperationException(); }
		public <T, R>TaskTriggerer<E, R> map(Function<? super T, ? extends R> function, App<TaskTriggerer.K1<E>, T> app) { throw new UnsupportedOperationException(); }
		public <A, B, R>TaskTriggerer<E, R> ap2(App<TaskTriggerer.K1<E>, BiFunction<A, B, R>> app, App<TaskTriggerer.K1<E>, A> app2, App<TaskTriggerer.K1<E>, B> app3) { throw new UnsupportedOperationException(); }
		public <T1, T2, T3, R>TaskTriggerer<E, R> ap3(App<TaskTriggerer.K1<E>, Function3<T1, T2, T3, R>> app, App<TaskTriggerer.K1<E>, T1> app2, App<TaskTriggerer.K1<E>, T2> app3, App<TaskTriggerer.K1<E>, T3> app4) { throw new UnsupportedOperationException(); }
		public <T1, T2, T3, T4, R>TaskTriggerer<E, R> ap4(App<TaskTriggerer.K1<E>, Function4<T1, T2, T3, T4, R>> app, App<TaskTriggerer.K1<E>, T1> app2, App<TaskTriggerer.K1<E>, T2> app3, App<TaskTriggerer.K1<E>, T3> app4, App<TaskTriggerer.K1<E>, T4> app5) { throw new UnsupportedOperationException(); }
		static final class Mu<E> implements com.mojang.datafixers.kinds.Applicative.Mu {
			public Mu() { throw new UnsupportedOperationException(); }
		}
	}
	interface TaskFunction<E, R> {
		R run(ServerWorld world, E entity, long time);
		String asString();
	}
	static final class Trigger<E> extends TaskTriggerer<E, Unit> {
		public Trigger(TaskRunnable<? super E> taskRunnable) { throw new UnsupportedOperationException(); }
		public Trigger() {}
	}
	public TaskTriggerer() {}
}
