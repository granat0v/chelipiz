package net.minecraft.entity.mob;

import com.mojang.serialization.Dynamic;
import net.minecraft.component.ComponentType;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.passive.AbstractNautilusEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.spawn.SpawnContext;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.LazyRegistryEntryReference;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public class ZombieNautilusEntity extends AbstractNautilusEntity {
	private static TrackedData<RegistryEntry<ZombieNautilusVariant>> VARIANT;
	public ZombieNautilusEntity(EntityType<? extends ZombieNautilusEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createZombieNautilusAttributes() { throw new UnsupportedOperationException(); }
	public ZombieNautilusEntity createChild(ServerWorld serverWorld, PassiveEntity passiveEntity) { throw new UnsupportedOperationException(); }
	protected EquipmentSlot getDaylightProtectionSlot() { throw new UnsupportedOperationException(); }
	protected Brain.Profile<ZombieNautilusEntity> createBrainProfile() { throw new UnsupportedOperationException(); }
	protected Brain<?> deserializeBrain(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	public Brain<ZombieNautilusEntity> getBrain() { throw new UnsupportedOperationException(); }
	protected void mobTick(ServerWorld world) { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getDashSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getDashReadySound() { throw new UnsupportedOperationException(); }
	protected void playEatSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getSwimSound() { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	public void setVariant(RegistryEntry<ZombieNautilusVariant> variant) { throw new UnsupportedOperationException(); }
	public RegistryEntry<ZombieNautilusVariant> getVariant() { throw new UnsupportedOperationException(); }
	public <T>T get(ComponentType<? extends T> type) { throw new UnsupportedOperationException(); }
	protected void copyComponentsFrom(ComponentsAccess from) { throw new UnsupportedOperationException(); }
	protected <T>boolean setApplicableComponent(ComponentType<T> type, T value) { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	public boolean canBeLeashed() { throw new UnsupportedOperationException(); }
	public boolean isBaby() { throw new UnsupportedOperationException(); }
	public ZombieNautilusEntity() {}
}
