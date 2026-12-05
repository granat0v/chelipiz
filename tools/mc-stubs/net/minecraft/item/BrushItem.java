package net.minecraft.item;

import net.minecraft.block.BlockRenderType;
import net.minecraft.block.BlockState;
import net.minecraft.block.BrushableBlock;
import net.minecraft.block.entity.BrushableBlockEntity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.item.consume.UseAction;
import net.minecraft.particle.BlockStateParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class BrushItem extends Item {
	public static int ANIMATION_DURATION;
	private static int MAX_BRUSH_TIME;
	private static int BRUSH_TICK_OFFSET;
	private static double DUST_PARTICLE_SPEED;
	private static int DUST_PARTICLE_MIN;
	private static int DUST_PARTICLE_MAX;
	public BrushItem(Item.Settings settings) { throw new UnsupportedOperationException(); }
	public ActionResult useOnBlock(ItemUsageContext context) { throw new UnsupportedOperationException(); }
	public UseAction getUseAction(ItemStack stack) { throw new UnsupportedOperationException(); }
	public int getMaxUseTime(ItemStack stack, LivingEntity user) { throw new UnsupportedOperationException(); }
	public void usageTick(World world, LivingEntity user, ItemStack stack, int remainingUseTicks) { throw new UnsupportedOperationException(); }
	private HitResult getHitResult(PlayerEntity user) { throw new UnsupportedOperationException(); }
	private void addDustParticles(World world, BlockHitResult hitResult, BlockState state, Vec3d userRotation, Arm arm) { throw new UnsupportedOperationException(); }
	record DustParticlesOffset(double xd, double yd, double zd) {
		private static double BRUSH_REACH;
		private static double BRUSH_OFFSET;
		public static DustParticlesOffset fromSide(Vec3d userRotation, Direction side) { throw new UnsupportedOperationException(); }
	}
	public BrushItem() {}
}
