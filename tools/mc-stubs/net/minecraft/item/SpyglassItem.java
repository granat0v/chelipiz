package net.minecraft.item;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.consume.UseAction;
import net.minecraft.sound.SoundEvents;
import net.minecraft.stat.Stats;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;

public class SpyglassItem extends Item {
	public static int MAX_USE_TIME;
	public static float FOV_MULTIPLIER;
	public SpyglassItem(Item.Settings settings) { throw new UnsupportedOperationException(); }
	public int getMaxUseTime(ItemStack stack, LivingEntity user) { throw new UnsupportedOperationException(); }
	public UseAction getUseAction(ItemStack stack) { throw new UnsupportedOperationException(); }
	public ActionResult use(World world, PlayerEntity user, Hand hand) { throw new UnsupportedOperationException(); }
	public ItemStack finishUsing(ItemStack stack, World world, LivingEntity user) { throw new UnsupportedOperationException(); }
	public boolean onStoppedUsing(ItemStack stack, World world, LivingEntity user, int remainingUseTicks) { throw new UnsupportedOperationException(); }
	private void playStopUsingSound(LivingEntity user) { throw new UnsupportedOperationException(); }
	public SpyglassItem() {}
}
