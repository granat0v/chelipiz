package net.minecraft.entity.ai.brain.task;

import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.collection.WeightedList;
import java.util.List;

public class Tasks {
	public static <E extends LivingEntity>SingleTickTask<E> pickRandomly(List<Pair<? extends TaskRunnable<? super E>, Integer>> weightedTasks) { throw new UnsupportedOperationException(); }
	public static <E extends LivingEntity>SingleTickTask<E> weighted(List<Pair<? extends TaskRunnable<? super E>, Integer>> weightedTasks, CompositeTask.Order order, CompositeTask.RunMode runMode) { throw new UnsupportedOperationException(); }
}
