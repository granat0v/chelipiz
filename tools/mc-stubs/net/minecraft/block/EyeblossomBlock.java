package net.minecraft.block;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCollisionHandler;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.passive.BeeEntity;
import net.minecraft.particle.TrailParticleEffect;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Difficulty;
import net.minecraft.world.World;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.event.GameEvent;

public class EyeblossomBlock extends FlowerBlock {
	public static MapCodec<EyeblossomBlock> CODEC;
	private static int NOTIFY_RANGE_XZ;
	private static int NOTIFY_RANGE_Y;
	private EyeblossomBlock.EyeblossomState state;
	public MapCodec<? extends EyeblossomBlock> getCodec() { throw new UnsupportedOperationException(); }
	public EyeblossomBlock(EyeblossomBlock.EyeblossomState state, AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	public EyeblossomBlock(boolean open, AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	private boolean updateStateAndNotifyOthers(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler, boolean bl) { throw new UnsupportedOperationException(); }
	public StatusEffectInstance getContactEffect() { throw new UnsupportedOperationException(); }
	public static enum EyeblossomState {
		OPEN, CLOSED;
		EyeblossomState() {}
		public boolean open;
		public RegistryEntry<StatusEffect> stewEffect;
		public float effectLengthInSeconds;
		public SoundEvent longSound;
		public SoundEvent sound;
		private int particleColor;
		EyeblossomState(boolean open, RegistryEntry<StatusEffect> stewEffect, float effectLengthInSeconds, SoundEvent longSound, SoundEvent sound, int particleColor) { throw new UnsupportedOperationException(); }
		public Block getBlock() { throw new UnsupportedOperationException(); }
		public BlockState getBlockState() { throw new UnsupportedOperationException(); }
		public EyeblossomBlock.EyeblossomState getOpposite() { throw new UnsupportedOperationException(); }
		public boolean isOpen() { throw new UnsupportedOperationException(); }
		public static EyeblossomBlock.EyeblossomState of(boolean open) { throw new UnsupportedOperationException(); }
		public void spawnTrailParticle(ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
		public SoundEvent getLongSound() { throw new UnsupportedOperationException(); }
	}
	public EyeblossomBlock() {}
}
