package net.minecraft.entity.ai.goal;

import com.google.common.collect.Sets;
import net.minecraft.entity.ai.NoPenaltyTargeting;
import net.minecraft.entity.raid.RaiderEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;
import net.minecraft.village.raid.Raid;
import net.minecraft.village.raid.RaidManager;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;

public class MoveToRaidCenterGoal<T> extends Goal {
	private static int FREE_RAIDER_CHECK_INTERVAL;
	private static int SEARCH_HORIZONTAL_RANGE;
	private static int SEARCH_VERTICAL_RANGE;
	private static double FREE_RAIDER_SEARCH_RADIUS;
	private T actor;
	private int nextFreeRaiderCheckAge;
	public MoveToRaidCenterGoal(T actor) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	public boolean shouldContinue() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private void includeFreeRaiders(Raid raid) { throw new UnsupportedOperationException(); }
	public MoveToRaidCenterGoal() {}
}
