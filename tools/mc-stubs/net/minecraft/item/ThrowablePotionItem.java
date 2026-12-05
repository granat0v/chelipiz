package net.minecraft.item;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.projectile.thrown.PotionEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.stat.Stats;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Position;
import net.minecraft.world.World;

public abstract class ThrowablePotionItem extends PotionItem implements ProjectileItem {
	public static float POWER;
	public ThrowablePotionItem(Item.Settings settings) { throw new UnsupportedOperationException(); }
	public ActionResult use(World world, PlayerEntity user, Hand hand) { throw new UnsupportedOperationException(); }
	protected abstract PotionEntity createEntity(ServerWorld world, LivingEntity user, ItemStack stack);
	protected abstract PotionEntity createEntity(World world, Position pos, ItemStack stack);
	public ProjectileEntity createEntity(World world, Position pos, ItemStack stack, Direction direction) { throw new UnsupportedOperationException(); }
	public ProjectileItem.Settings getProjectileSettings() { throw new UnsupportedOperationException(); }
	public ThrowablePotionItem() {}
}
