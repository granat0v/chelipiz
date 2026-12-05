package net.minecraft.entity.ai.goal;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.raid.RaiderEntity;
import org.jspecify.annotations.Nullable;

public class RaidGoal<T> extends ActiveTargetGoal<T> {
	private static int MAX_COOLDOWN;
	private int cooldown;
	public RaidGoal(RaiderEntity raider, Class<T> targetEntityClass, boolean checkVisibility, TargetPredicate.EntityPredicate targetPredicate) { throw new UnsupportedOperationException(); }
	public int getCooldown() { throw new UnsupportedOperationException(); }
	public void decreaseCooldown() { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	public RaidGoal() {}
}
