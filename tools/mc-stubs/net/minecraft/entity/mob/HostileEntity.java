package net.minecraft.entity.mob;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.RangedWeaponItem;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.*;
import net.minecraft.world.dimension.DimensionType;
import net.minecraft.world.rule.GameRules;
import java.util.function.Predicate;

public abstract class HostileEntity extends PathAwareEntity implements Monster {
	private static float BRIGHT_DESPAWN_THRESHOLD;
	private static int BRIGHT_DESPAWN_INCREMENT;
	public HostileEntity(EntityType<? extends HostileEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public SoundCategory getSoundCategory() { throw new UnsupportedOperationException(); }
	public void tickMovement() { throw new UnsupportedOperationException(); }
	protected void updateDespawnCounter() { throw new UnsupportedOperationException(); }
	protected SoundEvent getSwimSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getSplashSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	public LivingEntity.FallSounds getFallSounds() { throw new UnsupportedOperationException(); }
	public float getPathfindingFavor(BlockPos pos, WorldView world) { throw new UnsupportedOperationException(); }
	public static boolean isSpawnDark(ServerWorldAccess world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public static boolean canSpawnInDark(EntityType<? extends MobEntity> type, ServerWorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public static boolean canSpawnIgnoreLightLevel(EntityType<? extends HostileEntity> type, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public static boolean canSpawnInDarkUnderSky(EntityType<? extends MobEntity> type, ServerWorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createHostileAttributes() { throw new UnsupportedOperationException(); }
	public boolean shouldDropExperience() { throw new UnsupportedOperationException(); }
	protected boolean shouldDropLoot(ServerWorld world) { throw new UnsupportedOperationException(); }
	public boolean isAngryAt(ServerWorld world, PlayerEntity player) { throw new UnsupportedOperationException(); }
	public ItemStack getProjectileType(ItemStack stack) { throw new UnsupportedOperationException(); }
	public HostileEntity() {}
}
