package net.minecraft.entity.passive;

import net.minecraft.block.Blocks;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

public class GlowSquidEntity extends SquidEntity {
	private static TrackedData<Integer> DARK_TICKS_REMAINING;
	private static int DEFAULT_DARK_TICKS_REMAINING;
	public GlowSquidEntity(EntityType<? extends GlowSquidEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected ParticleEffect getInkParticle() { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public PassiveEntity createChild(ServerWorld world, PassiveEntity entity) { throw new UnsupportedOperationException(); }
	protected SoundEvent getSquirtSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public void tickMovement() { throw new UnsupportedOperationException(); }
	public boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	private void setDarkTicksRemaining(int ticks) { throw new UnsupportedOperationException(); }
	public int getDarkTicksRemaining() { throw new UnsupportedOperationException(); }
	public static boolean canSpawn(EntityType<? extends LivingEntity> type, ServerWorldAccess world, SpawnReason reason, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public GlowSquidEntity() {}
}
