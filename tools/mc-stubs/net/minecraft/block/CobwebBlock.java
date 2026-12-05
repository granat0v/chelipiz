package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCollisionHandler;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class CobwebBlock extends Block {
	public static MapCodec<CobwebBlock> CODEC;
	public MapCodec<CobwebBlock> getCodec() { throw new UnsupportedOperationException(); }
	public CobwebBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler, boolean firstCollision) { throw new UnsupportedOperationException(); }
	public CobwebBlock() {}
}
