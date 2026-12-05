package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

public class SlimeBlock extends TranslucentBlock {
	public static MapCodec<SlimeBlock> CODEC;
	public MapCodec<SlimeBlock> getCodec() { throw new UnsupportedOperationException(); }
	public SlimeBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	public void onLandedUpon(World world, BlockState state, BlockPos pos, Entity entity, double fallDistance) { throw new UnsupportedOperationException(); }
	public void onEntityLand(BlockView world, Entity entity) { throw new UnsupportedOperationException(); }
	private void bounce(Entity entity) { throw new UnsupportedOperationException(); }
	public void onSteppedOn(World world, BlockPos pos, BlockState state, Entity entity) { throw new UnsupportedOperationException(); }
	public SlimeBlock() {}
}
