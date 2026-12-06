package net.minecraft.entity.ai.brain.task;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import java.util.List;
import java.util.Map;

public class RandomTask<E> extends CompositeTask<E> {
	public RandomTask(List<Pair<? extends Task<? super E>, Integer>> tasks) { throw new UnsupportedOperationException(); }
	public RandomTask(Map<MemoryModuleType<?>, MemoryModuleState> requiredMemoryState, List<Pair<? extends Task<? super E>, Integer>> tasks) { throw new UnsupportedOperationException(); }
	public RandomTask() {}
}
