package net.minecraft.entity.mob;

import net.minecraft.block.Blocks;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.Identifier;
import net.minecraft.util.TimeHelper;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.*;
import org.jspecify.annotations.Nullable;

public class ZombifiedPiglinEntity extends ZombieEntity implements Angerable {
	private static EntityDimensions BABY_BASE_DIMENSIONS;
	private static Identifier ATTACKING_SPEED_MODIFIER_ID;
	private static EntityAttributeModifier ATTACKING_SPEED_BOOST;
	private static UniformIntProvider ANGRY_SOUND_DELAY_RANGE;
	private static UniformIntProvider ANGER_TIME_RANGE;
	private static int ANGER_TARGET_CHANCE;
	private static UniformIntProvider ANGER_PASSING_COOLDOWN_RANGE;
	private int angrySoundDelay;
	private long angerEndTime;
	private LazyEntityReference<LivingEntity> angryAt;
	private int angerPassingCooldown;
	public ZombifiedPiglinEntity(EntityType<? extends ZombifiedPiglinEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected void initCustomGoals() { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createZombifiedPiglinAttributes() { throw new UnsupportedOperationException(); }
	public EntityDimensions getBaseDimensions(EntityPose pose) { throw new UnsupportedOperationException(); }
	protected boolean canConvertInWater() { throw new UnsupportedOperationException(); }
	protected void mobTick(ServerWorld world) { throw new UnsupportedOperationException(); }
	private void tickAngrySound() { throw new UnsupportedOperationException(); }
	private void tickAngerPassing() { throw new UnsupportedOperationException(); }
	private void angerNearbyZombifiedPiglins() { throw new UnsupportedOperationException(); }
	private void playAngrySound() { throw new UnsupportedOperationException(); }
	public void setTarget(LivingEntity target) { throw new UnsupportedOperationException(); }
	public void chooseRandomAngerTime() { throw new UnsupportedOperationException(); }
	public static boolean canSpawn(EntityType<ZombifiedPiglinEntity> type, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public boolean canSpawn(WorldView world) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public void setAngerEndTime(long angerEndTime) { throw new UnsupportedOperationException(); }
	public long getAngerEndTime() { throw new UnsupportedOperationException(); }
	public void setAngryAt(LazyEntityReference<LivingEntity> angryAt) { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	public void initEquipment(Random random, LocalDifficulty localDifficulty) { throw new UnsupportedOperationException(); }
	protected void initAttributes() { throw new UnsupportedOperationException(); }
	public LazyEntityReference<LivingEntity> getAngryAt() { throw new UnsupportedOperationException(); }
	public boolean isAngryAt(ServerWorld world, PlayerEntity player) { throw new UnsupportedOperationException(); }
	public boolean canGather(ServerWorld world, ItemStack stack) { throw new UnsupportedOperationException(); }
	public ZombifiedPiglinEntity() {}
}
