package net.minecraft.item;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.projectile.thrown.ExperienceBottleEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.stat.Stats;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Position;
import net.minecraft.world.World;

public class ExperienceBottleItem extends Item implements ProjectileItem {
	private static float THROW_PITCH;
	private static float THROW_POWER;
	public ExperienceBottleItem(Item.Settings settings) { throw new UnsupportedOperationException(); }
	public ActionResult use(World world, PlayerEntity user, Hand hand) { throw new UnsupportedOperationException(); }
	public ProjectileEntity createEntity(World world, Position pos, ItemStack stack, Direction direction) { throw new UnsupportedOperationException(); }
	public ProjectileItem.Settings getProjectileSettings() { throw new UnsupportedOperationException(); }
	public ExperienceBottleItem() {}
}
