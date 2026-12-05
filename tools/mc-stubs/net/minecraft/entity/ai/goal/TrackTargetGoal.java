package net.minecraft.entity.ai.goal;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.entity.ai.pathing.PathNode;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.scoreboard.AbstractTeam;
import org.jspecify.annotations.Nullable;

public abstract class TrackTargetGoal extends Goal {
	private static int NAVIGATE_UNSET;
	private static int NAVIGATE_CAN;
	private static int NAVIGATE_CANNOT;
	private static double MAX_PATH_END_DISTANCE_SQ;
	private static int NAVIGATE_COOLDOWN_BASE;
	private static int NAVIGATE_COOLDOWN_JITTER;
	protected MobEntity mob;
	protected boolean checkVisibility;
	private boolean checkCanNavigate;
	private int canNavigateFlag;
	private int checkCanNavigateCooldown;
	private int timeWithoutVisibility;
	protected LivingEntity target;
	protected int maxTimeWithoutVisibility;
	public TrackTargetGoal(MobEntity mob, boolean checkVisibility) { throw new UnsupportedOperationException(); }
	public TrackTargetGoal(MobEntity mob, boolean checkVisibility, boolean checkNavigable) { throw new UnsupportedOperationException(); }
	public boolean shouldContinue() { throw new UnsupportedOperationException(); }
	protected double getFollowRange() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	protected boolean canTrack(LivingEntity target, TargetPredicate targetPredicate) { throw new UnsupportedOperationException(); }
	private boolean canNavigateToEntity(LivingEntity entity) { throw new UnsupportedOperationException(); }
	public TrackTargetGoal setMaxTimeWithoutVisibility(int time) { throw new UnsupportedOperationException(); }
	public TrackTargetGoal() {}
}
