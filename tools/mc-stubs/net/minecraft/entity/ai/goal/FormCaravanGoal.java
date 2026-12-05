package net.minecraft.entity.ai.goal;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.decoration.LeashKnotEntity;
import net.minecraft.entity.passive.LlamaEntity;
import net.minecraft.util.math.Vec3d;
import java.util.EnumSet;
import java.util.List;

public class FormCaravanGoal extends Goal {
	private static double SEARCH_RADIUS_XZ;
	private static double SEARCH_RADIUS_Y;
	private static double MIN_JOIN_DISTANCE_SQ;
	private static double MAX_DISTANCE_SQ_BEFORE_SPEED_UP;
	private static double MAX_SPEED;
	private static double SPEED_MULTIPLIER;
	private static double DEFAULT_SPEED;
	private static int SPEED_UP_DURATION_TICKS;
	private static int MAX_CARAVAN_LENGTH;
	private static float FOLLOW_GAP;
	public LlamaEntity llama;
	private double speed;
	private int counter;
	public FormCaravanGoal(LlamaEntity llama, double speed) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	private LlamaEntity findLeader(List<Entity> candidates, boolean preferFollowing) { throw new UnsupportedOperationException(); }
	public boolean shouldContinue() { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private boolean canFollow(LlamaEntity target, int length) { throw new UnsupportedOperationException(); }
	public FormCaravanGoal() {}
}
