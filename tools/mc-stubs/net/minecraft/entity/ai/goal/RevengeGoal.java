package net.minecraft.entity.ai.goal;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.passive.TameableEntity;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.util.math.Box;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import java.util.EnumSet;
import java.util.List;

public class RevengeGoal extends TrackTargetGoal {
	private static TargetPredicate VALID_AVOIDABLES_PREDICATE;
	private static int BOX_VERTICAL_EXPANSION;
	private static int MAX_VISIBILITY_WITHOUT_SIGHT;
	private boolean groupRevenge;
	private int lastAttackedTime;
	private Class<?>[] noRevengeTypes;
	private Class<?> [] noHelpTypes;
	public RevengeGoal(PathAwareEntity mob, Class<?>... noRevengeTypes) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	public RevengeGoal setGroupRevenge(Class<?>... noHelpTypes) { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	protected void callSameTypeForRevenge() { throw new UnsupportedOperationException(); }
	private boolean isExcludedFromHelp(MobEntity ally) { throw new UnsupportedOperationException(); }
	protected void setMobEntityTarget(MobEntity ally, LivingEntity target) { throw new UnsupportedOperationException(); }
	public RevengeGoal() {}
}
