package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class AmethystBlock extends Block {
	public static MapCodec<AmethystBlock> CODEC;
	public MapCodec<? extends AmethystBlock> getCodec() { throw new UnsupportedOperationException(); }
	public AmethystBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected void onProjectileHit(World world, BlockState state, BlockHitResult hit, ProjectileEntity projectile) { throw new UnsupportedOperationException(); }
	public AmethystBlock() {}
}
