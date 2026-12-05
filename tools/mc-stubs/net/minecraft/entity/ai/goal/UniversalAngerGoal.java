package net.minecraft.entity.ai.goal;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.Angerable;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.util.math.Box;
import net.minecraft.world.rule.GameRules;
import java.util.List;

public class UniversalAngerGoal<T> extends Goal {
	private static int BOX_VERTICAL_EXPANSION;
	private T mob;
	private boolean triggerOthers;
	private int lastAttackedTime;
	public UniversalAngerGoal(T mob, boolean triggerOthers) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	private boolean canStartUniversalAnger() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	private List<? extends MobEntity> getOthersInRange() { throw new UnsupportedOperationException(); }
	public UniversalAngerGoal() {}
}
