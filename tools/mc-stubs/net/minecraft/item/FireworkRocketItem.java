package net.minecraft.item;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.FireworkRocketEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.stat.Stats;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPointer;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class FireworkRocketItem extends Item implements ProjectileItem {
	public static byte[] FLIGHT_VALUES;
	public static double OFFSET_POS_MULTIPLIER;
	private static double DISPENSER_OFFSET;
	private static int DISPENSE_EVENT_ID;
	public FireworkRocketItem(Item.Settings settings) { throw new UnsupportedOperationException(); }
	public ActionResult useOnBlock(ItemUsageContext context) { throw new UnsupportedOperationException(); }
	public ActionResult use(World world, PlayerEntity user, Hand hand) { throw new UnsupportedOperationException(); }
	public ProjectileEntity createEntity(World world, Position pos, ItemStack stack, Direction direction) { throw new UnsupportedOperationException(); }
	public ProjectileItem.Settings getProjectileSettings() { throw new UnsupportedOperationException(); }
	private static Vec3d position(BlockPointer pointer, Direction facing) { throw new UnsupportedOperationException(); }
	public FireworkRocketItem() {}
}
