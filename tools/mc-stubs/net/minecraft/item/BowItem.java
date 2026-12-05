package net.minecraft.item;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.item.consume.UseAction;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.stat.Stats;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.function.Predicate;

public class BowItem extends RangedWeaponItem {
	public static int TICKS_PER_SECOND;
	public static int RANGE;
	private static int MAX_USE_TICKS;
	private static float MIN_PULL_PROGRESS;
	private static float MAX_PULL_PROGRESS;
	private static float FULL_PULL_SPEED_MULTIPLIER;
	private static float ARROW_DIVERGENCE;
	public BowItem(Item.Settings settings) { throw new UnsupportedOperationException(); }
	public boolean onStoppedUsing(ItemStack stack, World world, LivingEntity user, int remainingUseTicks) { throw new UnsupportedOperationException(); }
	protected void shoot(LivingEntity shooter, ProjectileEntity projectile, int index, float speed, float divergence, float yaw, LivingEntity target) { throw new UnsupportedOperationException(); }
	public static float getPullProgress(int useTicks) { throw new UnsupportedOperationException(); }
	public int getMaxUseTime(ItemStack stack, LivingEntity user) { throw new UnsupportedOperationException(); }
	public UseAction getUseAction(ItemStack stack) { throw new UnsupportedOperationException(); }
	public ActionResult use(World world, PlayerEntity user, Hand hand) { throw new UnsupportedOperationException(); }
	public Predicate<ItemStack> getProjectiles() { throw new UnsupportedOperationException(); }
	public int getRange() { throw new UnsupportedOperationException(); }
	public BowItem() {}
}
