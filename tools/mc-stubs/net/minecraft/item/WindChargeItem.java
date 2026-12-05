package net.minecraft.item;

import net.minecraft.block.DispenserBlock;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.projectile.WindChargeEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.stat.Stats;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;

public class WindChargeItem extends Item implements ProjectileItem {
	public static float POWER;
	private static float DISPENSER_UNCERTAINTY;
	private static int DISPENSE_EVENT_ID;
	private static double DISPENSER_SPREAD;
	public WindChargeItem(Item.Settings settings) { throw new UnsupportedOperationException(); }
	public ActionResult use(World world, PlayerEntity user, Hand hand) { throw new UnsupportedOperationException(); }
	public ProjectileEntity createEntity(World world, Position pos, ItemStack stack, Direction direction) { throw new UnsupportedOperationException(); }
	public void initializeProjectile(ProjectileEntity entity, double x, double y, double z, float power, float uncertainty) { throw new UnsupportedOperationException(); }
	public ProjectileItem.Settings getProjectileSettings() { throw new UnsupportedOperationException(); }
	public WindChargeItem() {}
}
