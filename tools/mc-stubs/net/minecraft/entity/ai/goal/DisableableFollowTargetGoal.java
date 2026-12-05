package net.minecraft.entity.ai.goal;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.raid.RaiderEntity;
import org.jspecify.annotations.Nullable;

public class DisableableFollowTargetGoal<T> extends ActiveTargetGoal<T> {
	private boolean enabled;
	public DisableableFollowTargetGoal(RaiderEntity actor, Class<T> targetEntityClass, int reciprocalChance, boolean checkVisibility, boolean checkCanNavigate, TargetPredicate.EntityPredicate targetPredicate) { throw new UnsupportedOperationException(); }
	public void setEnabled(boolean enabled) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	public DisableableFollowTargetGoal() {}
}
