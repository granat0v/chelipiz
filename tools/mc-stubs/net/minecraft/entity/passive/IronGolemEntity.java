package net.minecraft.entity.passive;

import net.minecraft.block.BlockState;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LazyEntityReference;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.mob.Angerable;
import net.minecraft.entity.mob.CreeperEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.Monster;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.TimeHelper;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.minecraft.world.SpawnHelper;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import org.jspecify.annotations.Nullable;

public class IronGolemEntity extends GolemEntity implements Angerable {
	protected static TrackedData<Byte> IRON_GOLEM_FLAGS;
	private static int HEALTH_PER_INGOT;
	private static boolean DEFAULT_PLAYER_CREATED;
	private int attackTicksLeft;
	private int lookingAtVillagerTicksLeft;
	private static UniformIntProvider ANGER_TIME_RANGE;
	private long angerEndTime;
	private LazyEntityReference<LivingEntity> angryAt;
	public IronGolemEntity(EntityType<? extends IronGolemEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected void initGoals() { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createIronGolemAttributes() { throw new UnsupportedOperationException(); }
	protected int getNextAirUnderwater(int air) { throw new UnsupportedOperationException(); }
	protected void pushAway(Entity entity) { throw new UnsupportedOperationException(); }
	public void tickMovement() { throw new UnsupportedOperationException(); }
	public boolean shouldSpawnSprintingParticles() { throw new UnsupportedOperationException(); }
	public boolean canTarget(EntityType<?> type) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public void chooseRandomAngerTime() { throw new UnsupportedOperationException(); }
	public void setAngerEndTime(long angerEndTime) { throw new UnsupportedOperationException(); }
	public long getAngerEndTime() { throw new UnsupportedOperationException(); }
	public void setAngryAt(LazyEntityReference<LivingEntity> angryAt) { throw new UnsupportedOperationException(); }
	public LazyEntityReference<LivingEntity> getAngryAt() { throw new UnsupportedOperationException(); }
	private float getAttackDamage() { throw new UnsupportedOperationException(); }
	public boolean tryAttack(ServerWorld world, Entity target) { throw new UnsupportedOperationException(); }
	public boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public Cracks.CrackLevel getCrackLevel() { throw new UnsupportedOperationException(); }
	public void handleStatus(byte status) { throw new UnsupportedOperationException(); }
	public int getAttackTicksLeft() { throw new UnsupportedOperationException(); }
	public void setLookingAtVillager(boolean lookingAtVillager) { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected ActionResult interactMob(PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	protected void playStepSound(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public int getLookingAtVillagerTicks() { throw new UnsupportedOperationException(); }
	public boolean isPlayerCreated() { throw new UnsupportedOperationException(); }
	public void setPlayerCreated(boolean playerCreated) { throw new UnsupportedOperationException(); }
	public void onDeath(DamageSource damageSource) { throw new UnsupportedOperationException(); }
	public boolean canSpawn(WorldView world) { throw new UnsupportedOperationException(); }
	public Vec3d getLeashOffset() { throw new UnsupportedOperationException(); }
	public IronGolemEntity() {}
}
