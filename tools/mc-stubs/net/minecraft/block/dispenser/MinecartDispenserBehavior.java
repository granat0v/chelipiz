package net.minecraft.block.dispenser;

import net.minecraft.block.AbstractRailBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.DispenserBlock;
import net.minecraft.block.enums.RailShape;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.vehicle.AbstractMinecartEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPointer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public class MinecartDispenserBehavior extends ItemDispenserBehavior {
	private static double SPAWN_HORIZONTAL_OFFSET;
	private static double ASCENDING_RAIL_Y_OFFSET;
	private static double FLAT_RAIL_Y_OFFSET;
	private static double ASCENDING_BELOW_Y_OFFSET;
	private static double FLAT_BELOW_Y_OFFSET;
	private static int DISPENSE_SOUND_EVENT;
	private ItemDispenserBehavior fallbackBehavior;
	private EntityType<? extends AbstractMinecartEntity> minecartEntityType;
	public MinecartDispenserBehavior(EntityType<? extends AbstractMinecartEntity> minecartEntityType) { throw new UnsupportedOperationException(); }
	public ItemStack dispenseSilently(BlockPointer pointer, ItemStack stack) { throw new UnsupportedOperationException(); }
	private static RailShape getRailShape(BlockState state) { throw new UnsupportedOperationException(); }
	protected void playSound(BlockPointer pointer) { throw new UnsupportedOperationException(); }
	public MinecartDispenserBehavior() {}
}
