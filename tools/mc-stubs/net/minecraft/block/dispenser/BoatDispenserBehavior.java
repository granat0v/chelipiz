package net.minecraft.block.dispenser;

import net.minecraft.block.DispenserBlock;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.vehicle.AbstractBoatEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPointer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public class BoatDispenserBehavior extends ItemDispenserBehavior {
	private static double WATER_SURFACE_Y_OFFSET;
	private static double ABOVE_WATER_Y_OFFSET;
	private static float SPAWN_Y_OFFSET;
	private static int DISPENSE_SOUND_EVENT;
	private ItemDispenserBehavior fallbackBehavior;
	private EntityType<? extends AbstractBoatEntity> boatType;
	public BoatDispenserBehavior(EntityType<? extends AbstractBoatEntity> boatType) { throw new UnsupportedOperationException(); }
	public ItemStack dispenseSilently(BlockPointer pointer, ItemStack stack) { throw new UnsupportedOperationException(); }
	protected void playSound(BlockPointer pointer) { throw new UnsupportedOperationException(); }
	public BoatDispenserBehavior() {}
}
