package net.minecraft.entity.mob;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.LeavesBlock;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.passive.IronGolemEntity;
import net.minecraft.entity.passive.MerchantEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.raid.RaiderEntity;
import net.minecraft.entity.vehicle.AbstractBoatEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.particle.TintedParticleEffect;
import net.minecraft.registry.tag.EntityTypeTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import java.util.function.Predicate;

public class RavagerEntity extends RaiderEntity {
	private static Predicate<Entity> CAN_KNOCK_BACK_WITH_ROAR;
	private static Predicate<Entity> CAN_KNOCK_BACK_WITH_ROAR_NO_MOB_GRIEFING;
	private static Predicate<LivingEntity> CAN_KNOCK_BACK_WITH_ROAR_ON_CLIENT;
	private static double BASE_MOVEMENT_SPEED;
	private static double CHASING_MOVEMENT_SPEED;
	private static int STUNNED_PARTICLE_COLOR;
	private static float STUNNED_PARTICLE_BLUE;
	private static float STUNNED_PARTICLE_GREEN;
	private static float STUNNED_PARTICLE_RED;
	public static int ROAR_TRIGGER_TICK;
	public static int STUN_TICKS;
	private static int ROAR_DELAY_AFTER_STUN;
	private static byte ATTACK_STATUS;
	private static byte STUN_STATUS;
	private static byte ROAR_STATUS;
	private int attackTick;
	private int stunTick;
	private int roarTick;
	public RavagerEntity(EntityType<? extends RavagerEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected void initGoals() { throw new UnsupportedOperationException(); }
	protected void updateGoalControls() { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createRavagerAttributes() { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public SoundEvent getCelebratingSound() { throw new UnsupportedOperationException(); }
	public int getMaxHeadRotation() { throw new UnsupportedOperationException(); }
	public void tickMovement() { throw new UnsupportedOperationException(); }
	private void spawnStunnedParticles() { throw new UnsupportedOperationException(); }
	protected boolean isImmobile() { throw new UnsupportedOperationException(); }
	public boolean canSee(Entity entity) { throw new UnsupportedOperationException(); }
	protected void knockback(LivingEntity target) { throw new UnsupportedOperationException(); }
	private void roar() { throw new UnsupportedOperationException(); }
	private void roarKnockBackOnClient() { throw new UnsupportedOperationException(); }
	private void knockBack(Entity entity) { throw new UnsupportedOperationException(); }
	public void handleStatus(byte status) { throw new UnsupportedOperationException(); }
	private void addRoarParticlesOnClient() { throw new UnsupportedOperationException(); }
	public int getAttackTick() { throw new UnsupportedOperationException(); }
	public int getStunTick() { throw new UnsupportedOperationException(); }
	public int getRoarTick() { throw new UnsupportedOperationException(); }
	public boolean tryAttack(ServerWorld world, Entity target) { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected void playStepSound(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public boolean canSpawn(WorldView world) { throw new UnsupportedOperationException(); }
	public void addBonusForWave(ServerWorld world, int wave, boolean unused) { throw new UnsupportedOperationException(); }
	public boolean canLead() { throw new UnsupportedOperationException(); }
	protected Box getAttackBox(double attackRange) { throw new UnsupportedOperationException(); }
	public RavagerEntity() {}
}
