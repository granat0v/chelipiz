package net.minecraft.entity.passive;

import com.mojang.serialization.Dynamic;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

public class NautilusEntity extends AbstractNautilusEntity {
	private static int MAX_AIR;
	public NautilusEntity(EntityType<? extends NautilusEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected Brain.Profile<NautilusEntity> createBrainProfile() { throw new UnsupportedOperationException(); }
	protected Brain<?> deserializeBrain(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	public Brain<NautilusEntity> getBrain() { throw new UnsupportedOperationException(); }
	public NautilusEntity createChild(ServerWorld serverWorld, PassiveEntity passiveEntity) { throw new UnsupportedOperationException(); }
	protected void mobTick(ServerWorld world) { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getDashSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getDashReadySound() { throw new UnsupportedOperationException(); }
	protected void playEatSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getSwimSound() { throw new UnsupportedOperationException(); }
	public int getMaxAir() { throw new UnsupportedOperationException(); }
	protected void tickAir(ServerWorld world, int lastAir) { throw new UnsupportedOperationException(); }
	public void baseTick() { throw new UnsupportedOperationException(); }
	public boolean canBeLeashed() { throw new UnsupportedOperationException(); }
	public NautilusEntity() {}
}
