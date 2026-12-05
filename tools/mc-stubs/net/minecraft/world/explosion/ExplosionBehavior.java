package net.minecraft.world.explosion;

import net.minecraft.block.BlockState;
import net.minecraft.entity.Entity;
import net.minecraft.fluid.FluidState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.BlockView;
import java.util.Optional;

public class ExplosionBehavior {
	public Optional<Float> getBlastResistance(Explosion explosion, BlockView world, BlockPos pos, BlockState blockState, FluidState fluidState) { throw new UnsupportedOperationException(); }
	public boolean canDestroyBlock(Explosion explosion, BlockView world, BlockPos pos, BlockState state, float power) { throw new UnsupportedOperationException(); }
	public boolean shouldDamage(Explosion explosion, Entity entity) { throw new UnsupportedOperationException(); }
	public float getKnockbackModifier(Entity entity) { throw new UnsupportedOperationException(); }
	public float calculateDamage(Explosion explosion, Entity entity, float exposure) { throw new UnsupportedOperationException(); }
}
