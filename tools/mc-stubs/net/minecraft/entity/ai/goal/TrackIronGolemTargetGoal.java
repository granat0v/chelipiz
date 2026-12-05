package net.minecraft.entity.ai.goal;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.passive.IronGolemEntity;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Box;
import org.jspecify.annotations.Nullable;
import java.util.EnumSet;
import java.util.List;

public class TrackIronGolemTargetGoal extends TrackTargetGoal {
	private static double SEARCH_RANGE_XZ;
	private static double SEARCH_RANGE_Y;
	private static int MIN_REPUTATION;
	private static double TARGET_RANGE;
	private IronGolemEntity golem;
	private LivingEntity target;
	private TargetPredicate targetPredicate;
	public TrackIronGolemTargetGoal(IronGolemEntity golem) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	public TrackIronGolemTargetGoal() {}
}
