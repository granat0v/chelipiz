package net.minecraft.entity.ai.goal;

import net.minecraft.block.Block;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.world.Difficulty;
import net.minecraft.world.rule.GameRules;
import java.util.function.Predicate;

public class BreakDoorGoal extends DoorInteractGoal {
	private static int MIN_MAX_PROGRESS;
	private static int SWING_CHANCE;
	private static int BREAK_STAGES;
	private static int DOOR_SWING_EVENT;
	private static int DOOR_BREAK_EVENT;
	private static int BLOCK_BREAK_EVENT;
	private static int BREAK_STAGE_RESET;
	private Predicate<Difficulty> difficultySufficientPredicate;
	protected int breakProgress;
	protected int lastBreakProgress;
	protected int maxProgress;
	public BreakDoorGoal(MobEntity mob, Predicate<Difficulty> difficultySufficientPredicate) { throw new UnsupportedOperationException(); }
	public BreakDoorGoal(MobEntity mob, int maxProgress, Predicate<Difficulty> difficultySufficientPredicate) { throw new UnsupportedOperationException(); }
	protected int getMaxProgress() { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	public boolean shouldContinue() { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private boolean isDifficultySufficient(Difficulty difficulty) { throw new UnsupportedOperationException(); }
	public BreakDoorGoal() {}
}
