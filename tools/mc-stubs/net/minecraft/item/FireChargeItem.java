package net.minecraft.item;

import net.minecraft.block.*;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.projectile.SmallFireballEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.property.Properties;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;

public class FireChargeItem extends Item implements ProjectileItem {
	private static double FIREBALL_SPREAD;
	private static float DISPENSER_UNCERTAINTY;
	private static int DISPENSE_EVENT_ID;
	public FireChargeItem(Item.Settings settings) { throw new UnsupportedOperationException(); }
	public ActionResult useOnBlock(ItemUsageContext context) { throw new UnsupportedOperationException(); }
	private void playUseSound(World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public ProjectileEntity createEntity(World world, Position pos, ItemStack stack, Direction direction) { throw new UnsupportedOperationException(); }
	public void initializeProjectile(ProjectileEntity entity, double x, double y, double z, float power, float uncertainty) { throw new UnsupportedOperationException(); }
	public ProjectileItem.Settings getProjectileSettings() { throw new UnsupportedOperationException(); }
	public FireChargeItem() {}
}
