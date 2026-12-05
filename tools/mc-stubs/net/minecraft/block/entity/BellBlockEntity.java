package net.minecraft.block.entity;

import net.minecraft.block.BlockState;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.particle.TintedParticleEffect;
import net.minecraft.registry.tag.EntityTypeTags;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import org.apache.commons.lang3.mutable.MutableInt;
import java.util.List;

public class BellBlockEntity extends BlockEntity {
	private static int MAX_RINGING_TICKS;
	private static int HEARING_CACHE_COOLDOWN_TICKS;
	private static int AMBIENT_SOUND_COOLDOWN_TICKS;
	private static int MAX_RESONATING_TICKS;
	private static int RESONANCE_START_TICK;
	private static int HEARING_RANGE;
	private static int MAX_BELL_HEARING_DISTANCE;
	private static int PARTICLE_RANGE;
	private long lastRingTime;
	public int ringTicks;
	public boolean ringing;
	public Direction lastSideHit;
	private List<LivingEntity> hearingEntities;
	private boolean resonating;
	private int resonateTime;
	public BellBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	private static int RING_EVENT_ID;
	public boolean onSyncedBlockEvent(int type, int data) { throw new UnsupportedOperationException(); }
	private static void tick(World world, BlockPos pos, BlockState state, BellBlockEntity blockEntity, BellBlockEntity.Effect bellEffect) { throw new UnsupportedOperationException(); }
	public static void clientTick(World world, BlockPos pos, BlockState state, BellBlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	public static void serverTick(World world, BlockPos pos, BlockState state, BellBlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	public void activate(Direction direction) { throw new UnsupportedOperationException(); }
	private void notifyMemoriesOfBell() { throw new UnsupportedOperationException(); }
	private static boolean raidersHearBell(BlockPos pos, List<LivingEntity> hearingEntities) { throw new UnsupportedOperationException(); }
	private static void applyGlowToRaiders(World world, BlockPos pos, List<LivingEntity> hearingEntities) { throw new UnsupportedOperationException(); }
	private static void applyParticlesToRaiders(World world, BlockPos pos, List<LivingEntity> hearingEntities) { throw new UnsupportedOperationException(); }
	private static boolean isRaiderEntity(BlockPos pos, LivingEntity entity) { throw new UnsupportedOperationException(); }
	private static void applyGlowToEntity(LivingEntity entity) { throw new UnsupportedOperationException(); }
	interface Effect {
		void run(World world, BlockPos pos, List<LivingEntity> hearingEntities);
	}
	public BellBlockEntity() {}
}
