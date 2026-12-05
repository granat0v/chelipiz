package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.component.type.SuspiciousStewEffectsComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCollisionHandler;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.Difficulty;
import net.minecraft.world.World;

public class WitherRoseBlock extends FlowerBlock {
	public static MapCodec<WitherRoseBlock> CODEC;
	public MapCodec<WitherRoseBlock> getCodec() { throw new UnsupportedOperationException(); }
	public WitherRoseBlock(RegistryEntry<StatusEffect> registryEntry, float f, AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	public WitherRoseBlock(SuspiciousStewEffectsComponent suspiciousStewEffectsComponent, AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected boolean canPlantOnTop(BlockState floor, BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler, boolean bl) { throw new UnsupportedOperationException(); }
	public StatusEffectInstance getContactEffect() { throw new UnsupportedOperationException(); }
	public WitherRoseBlock() {}
}
