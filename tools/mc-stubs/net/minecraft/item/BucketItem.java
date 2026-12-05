package net.minecraft.item;

import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.FluidDrainable;
import net.minecraft.block.FluidFillable;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.FlowableFluid;
import net.minecraft.fluid.Fluid;
import net.minecraft.fluid.Fluids;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.stat.Stats;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.event.GameEvent;
import org.jspecify.annotations.Nullable;

public class BucketItem extends Item implements FluidModificationItem {
	private static int EVAPORATION_SMOKE_PARTICLES;
	private static int FLUID_PLACE_FLAGS;
	private Fluid fluid;
	public BucketItem(Fluid fluid, Item.Settings settings) { throw new UnsupportedOperationException(); }
	public ActionResult use(World world, PlayerEntity user, Hand hand) { throw new UnsupportedOperationException(); }
	private ActionResult tryPickupFluid(World world, PlayerEntity user, ItemStack stack, BlockPos hitPos) { throw new UnsupportedOperationException(); }
	private ActionResult tryPlaceFluid(World world, PlayerEntity user, ItemStack stack, BlockPos hitPos, BlockPos adjacentPos, BlockHitResult hitResult) { throw new UnsupportedOperationException(); }
	public static ItemStack getEmptiedStack(ItemStack stack, PlayerEntity player) { throw new UnsupportedOperationException(); }
	public void onEmptied(LivingEntity user, World world, ItemStack stack, BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean placeFluid(LivingEntity user, World world, BlockPos pos, BlockHitResult hitResult) { throw new UnsupportedOperationException(); }
	protected void playEmptyingSound(LivingEntity user, WorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public Fluid getFluid() { throw new UnsupportedOperationException(); }
	public BucketItem() {}
}
