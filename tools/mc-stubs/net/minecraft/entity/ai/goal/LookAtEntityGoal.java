package net.minecraft.entity.ai.goal;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.server.world.ServerWorld;
import org.jspecify.annotations.Nullable;
import java.util.EnumSet;
import java.util.function.Predicate;

public class LookAtEntityGoal extends Goal {
	public static float DEFAULT_CHANCE;
	private static int LOOK_TIME_BASE;
	private static int LOOK_TIME_JITTER;
	private static double LOOK_SEARCH_HEIGHT;
	protected MobEntity mob;
	protected Entity target;
	protected float range;
	private int lookTime;
	protected float chance;
	private boolean lookForward;
	protected Class<? extends LivingEntity> targetType;
	protected TargetPredicate targetPredicate;
	public LookAtEntityGoal(MobEntity mob, Class<? extends LivingEntity> targetType, float range) { throw new UnsupportedOperationException(); }
	public LookAtEntityGoal(MobEntity mob, Class<? extends LivingEntity> targetType, float range, float chance) { throw new UnsupportedOperationException(); }
	public LookAtEntityGoal(MobEntity mob, Class<? extends LivingEntity> targetType, float range, float chance, boolean lookForward) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	public boolean shouldContinue() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public LookAtEntityGoal() {}
}
