package net.minecraft.entity.ai.goal;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;
import java.util.EnumSet;
import java.util.function.Predicate;

public class TemptGoal extends Goal {
	private static TargetPredicate TEMPTING_ENTITY_PREDICATE;
	private static double DEFAULT_RANGE;
	private TargetPredicate predicate;
	protected MobEntity mob;
	protected double speed;
	private double lastPlayerX;
	private double lastPlayerY;
	private double lastPlayerZ;
	private double lastPlayerPitch;
	private double lastPlayerYaw;
	protected PlayerEntity closestPlayer;
	private int cooldown;
	private boolean active;
	private Predicate<ItemStack> temptItemPredicate;
	private boolean canBeScared;
	private double range;
	public TemptGoal(PathAwareEntity entity, double speed, Predicate<ItemStack> temptItemPredicate, boolean canBeScared) { throw new UnsupportedOperationException(); }
	public TemptGoal(PathAwareEntity entity, double speed, Predicate<ItemStack> temptItemPredicate, boolean canBeScared, double range) { throw new UnsupportedOperationException(); }
	public TemptGoal(MobEntity mob, double speed, Predicate<ItemStack> temptItemPredicate, boolean canBeScared, double range) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	private boolean isTemptedBy(LivingEntity entity) { throw new UnsupportedOperationException(); }
	public boolean shouldContinue() { throw new UnsupportedOperationException(); }
	protected boolean canBeScared() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	protected void stopMoving() { throw new UnsupportedOperationException(); }
	protected void startMovingTo(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public boolean isActive() { throw new UnsupportedOperationException(); }
	public static class HappyGhastTemptGoal extends TemptGoal {
		public HappyGhastTemptGoal(MobEntity mobEntity, double speed, Predicate<ItemStack> temptItemPredicate, boolean canBeScared, double range) { throw new UnsupportedOperationException(); }
		protected void stopMoving() { throw new UnsupportedOperationException(); }
		protected void startMovingTo(PlayerEntity player) { throw new UnsupportedOperationException(); }
		public HappyGhastTemptGoal() {}
	}
	public TemptGoal() {}
}
