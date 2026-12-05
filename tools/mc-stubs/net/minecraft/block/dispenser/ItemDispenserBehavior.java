package net.minecraft.block.dispenser;

import net.minecraft.block.DispenserBlock;
import net.minecraft.entity.ItemEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPointer;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Position;
import net.minecraft.world.World;

public class ItemDispenserBehavior implements DispenserBehavior {
	private static int ITEM_SPAWN_SPEED;
	private static int DISPENSE_SOUND_EVENT;
	private static int DISPENSE_PARTICLES_EVENT;
	private static double VERTICAL_Y_OFFSET;
	private static double HORIZONTAL_Y_OFFSET;
	private static double BASE_VELOCITY_SPREAD;
	private static double BASE_Y_VELOCITY;
	private static double VELOCITY_RANDOMNESS;
	public final ItemStack dispense(BlockPointer pointer, ItemStack stack) { throw new UnsupportedOperationException(); }
	protected ItemStack dispenseSilently(BlockPointer pointer, ItemStack stack) { throw new UnsupportedOperationException(); }
	public static void spawnItem(World world, ItemStack stack, int speed, Direction side, Position pos) { throw new UnsupportedOperationException(); }
	protected void playSound(BlockPointer pointer) { throw new UnsupportedOperationException(); }
	protected void spawnParticles(BlockPointer pointer, Direction side) { throw new UnsupportedOperationException(); }
	private static void syncDispensesEvent(BlockPointer pointer) { throw new UnsupportedOperationException(); }
	private static void syncActivatesEvent(BlockPointer pointer, Direction side) { throw new UnsupportedOperationException(); }
	protected ItemStack decrementStackWithRemainder(BlockPointer pointer, ItemStack stack, ItemStack remainder) { throw new UnsupportedOperationException(); }
	private void addStackOrSpawn(BlockPointer pointer, ItemStack stack) { throw new UnsupportedOperationException(); }
}
