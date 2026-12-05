package net.minecraft.entity.ai.goal;

import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.server.world.ServerWorld;
import org.jspecify.annotations.Nullable;
import java.util.EnumSet;
import java.util.List;

public class AnimalMateGoal extends Goal {
	private static TargetPredicate VALID_MATE_PREDICATE;
	private static double MATE_SEARCH_RADIUS;
	private static double BREED_DISTANCE_SQ;
	private static int BREED_TIMER_TICKS;
	protected AnimalEntity animal;
	private Class<? extends AnimalEntity> entityClass;
	protected ServerWorld world;
	protected AnimalEntity mate;
	private int timer;
	private double speed;
	public AnimalMateGoal(AnimalEntity animal, double speed) { throw new UnsupportedOperationException(); }
	public AnimalMateGoal(AnimalEntity animal, double speed, Class<? extends AnimalEntity> entityClass) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	public boolean shouldContinue() { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private AnimalEntity findMate() { throw new UnsupportedOperationException(); }
	protected void breed() { throw new UnsupportedOperationException(); }
	public AnimalMateGoal() {}
}
