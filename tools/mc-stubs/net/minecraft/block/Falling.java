package net.minecraft.block;

import net.minecraft.entity.Entity;
import net.minecraft.entity.FallingBlockEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface Falling {
	default void onLanding(World world, BlockPos pos, BlockState fallingBlockState, BlockState currentStateInPos, FallingBlockEntity fallingBlockEntity) { throw new UnsupportedOperationException(); }
	default void onDestroyedOnLanding(World world, BlockPos pos, FallingBlockEntity fallingBlockEntity) { throw new UnsupportedOperationException(); }
	default DamageSource getDamageSource(Entity attacker) { throw new UnsupportedOperationException(); }
}
