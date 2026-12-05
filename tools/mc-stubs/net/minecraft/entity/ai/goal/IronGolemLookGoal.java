package net.minecraft.entity.ai.goal;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.CopperGolemEntity;
import net.minecraft.entity.passive.IronGolemEntity;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.EntityTypeTags;
import net.minecraft.util.math.Box;
import org.jspecify.annotations.Nullable;
import java.util.EnumSet;

public class IronGolemLookGoal extends Goal {
	private static TargetPredicate CLOSE_VILLAGER_PREDICATE;
	private static Item GIFT;
	private static int LOOK_CHANCE;
	private static float LOOK_ANGLE;
	private static double GIFT_RANGE_XZ;
	private static double GIFT_RANGE_Y;
	public static int MAX_LOOK_COOLDOWN;
	private IronGolemEntity golem;
	private LivingEntity recipient;
	private int lookCountdown;
	public IronGolemLookGoal(IronGolemEntity golem) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	public boolean shouldContinue() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private Box getRange() { throw new UnsupportedOperationException(); }
	public IronGolemLookGoal() {}
}
