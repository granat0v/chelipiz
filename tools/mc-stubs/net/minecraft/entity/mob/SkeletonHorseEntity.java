package net.minecraft.entity.mob;

import net.minecraft.entity.*;
import net.minecraft.entity.ai.goal.SkeletonHorseTrapTriggerGoal;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.passive.AbstractHorseEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import org.jspecify.annotations.Nullable;

public class SkeletonHorseEntity extends AbstractHorseEntity {
	private SkeletonHorseTrapTriggerGoal trapTriggerGoal;
	private static int DESPAWN_AGE;
	private static EntityDimensions BABY_BASE_DIMENSIONS;
	private boolean trapped;
	private int trapTime;
	public SkeletonHorseEntity(EntityType<? extends SkeletonHorseEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createSkeletonHorseAttributes() { throw new UnsupportedOperationException(); }
	public static boolean canSpawn(EntityType<? extends AnimalEntity> type, WorldAccess world, SpawnReason reason, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected void initAttributes(Random random) { throw new UnsupportedOperationException(); }
	protected void initCustomGoals() { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getSwimSound() { throw new UnsupportedOperationException(); }
	protected void playSwimSound(float volume) { throw new UnsupportedOperationException(); }
	protected void playJumpSound() { throw new UnsupportedOperationException(); }
	public EntityDimensions getBaseDimensions(EntityPose pose) { throw new UnsupportedOperationException(); }
	public void tickMovement() { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	protected float getBaseWaterMovementSpeedMultiplier() { throw new UnsupportedOperationException(); }
	public boolean isTrapped() { throw new UnsupportedOperationException(); }
	public void setTrapped(boolean trapped) { throw new UnsupportedOperationException(); }
	public PassiveEntity createChild(ServerWorld world, PassiveEntity entity) { throw new UnsupportedOperationException(); }
	public ActionResult interactMob(PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	public boolean canUseSlot(EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	public SkeletonHorseEntity() {}
}
