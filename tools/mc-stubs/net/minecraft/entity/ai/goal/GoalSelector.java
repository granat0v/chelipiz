package net.minecraft.entity.ai.goal;

import it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;

public class GoalSelector {
	private static PrioritizedGoal REPLACEABLE_GOAL;
	private Map<Goal.Control, PrioritizedGoal> goalsByControl;
	private Set<PrioritizedGoal> goals;
	private EnumSet<Goal.Control> disabledControls;
	public void add(int priority, Goal goal) { throw new UnsupportedOperationException(); }
	public void clear(Predicate<Goal> predicate) { throw new UnsupportedOperationException(); }
	public void remove(Goal goal) { throw new UnsupportedOperationException(); }
	private static boolean usesAny(PrioritizedGoal goal, EnumSet<Goal.Control> controls) { throw new UnsupportedOperationException(); }
	private static boolean canReplaceAll(PrioritizedGoal goal, Map<Goal.Control, PrioritizedGoal> goalsByControl) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public void tickGoals(boolean tickAll) { throw new UnsupportedOperationException(); }
	public Set<PrioritizedGoal> getGoals() { throw new UnsupportedOperationException(); }
	public void disableControl(Goal.Control control) { throw new UnsupportedOperationException(); }
	public void enableControl(Goal.Control control) { throw new UnsupportedOperationException(); }
	public void setControlEnabled(Goal.Control control, boolean enabled) { throw new UnsupportedOperationException(); }
}
