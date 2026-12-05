package net.minecraft.world.explosion;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;
import java.util.Optional;

public class AdvancedExplosionBehavior extends ExplosionBehavior {
	private static float INDESTRUCTIBLE_BLAST_RESISTANCE;
	private boolean destroyBlocks;
	private boolean damageEntities;
	private Optional<Float> knockbackModifier;
	private Optional<RegistryEntryList<Block>> immuneBlocks;
	public AdvancedExplosionBehavior(boolean destroyBlocks, boolean damageEntities, Optional<Float> knockbackModifier, Optional<RegistryEntryList<Block>> immuneBlocks) { throw new UnsupportedOperationException(); }
	public Optional<Float> getBlastResistance(Explosion explosion, BlockView world, BlockPos pos, BlockState blockState, FluidState fluidState) { throw new UnsupportedOperationException(); }
	public boolean canDestroyBlock(Explosion explosion, BlockView world, BlockPos pos, BlockState state, float power) { throw new UnsupportedOperationException(); }
	public boolean shouldDamage(Explosion explosion, Entity entity) { throw new UnsupportedOperationException(); }
	public float getKnockbackModifier(Entity entity) { throw new UnsupportedOperationException(); }
	public AdvancedExplosionBehavior() {}
}
