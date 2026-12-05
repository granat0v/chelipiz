package net.minecraft.entity.mob;

import net.minecraft.entity.*;
import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.ai.control.MoveControl;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.raid.RaiderEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.util.EnumSet;

public class VexEntity extends HostileEntity implements Ownable {
	public static float WING_FLAP_ANGULAR_VELOCITY;
	public static int WING_FLAP_TICKS;
	protected static TrackedData<Byte> VEX_FLAGS;
	private static int CHARGING_FLAG;
	private LazyEntityReference<MobEntity> owner;
	private BlockPos bounds;
	private boolean alive;
	private int lifeTicks;
	private static int LIFE_TICK_INTERVAL;
	public VexEntity(EntityType<? extends VexEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public boolean isFlappingWings() { throw new UnsupportedOperationException(); }
	protected boolean shouldTickBlockCollision() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	protected void initGoals() { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createVexAttributes() { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public void copyFrom(Entity original) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	public MobEntity getOwner() { throw new UnsupportedOperationException(); }
	public BlockPos getBounds() { throw new UnsupportedOperationException(); }
	public void setBounds(BlockPos bounds) { throw new UnsupportedOperationException(); }
	private boolean areFlagsSet(int mask) { throw new UnsupportedOperationException(); }
	private void setVexFlag(int mask, boolean value) { throw new UnsupportedOperationException(); }
	public boolean isCharging() { throw new UnsupportedOperationException(); }
	public void setCharging(boolean charging) { throw new UnsupportedOperationException(); }
	public void setOwner(MobEntity owner) { throw new UnsupportedOperationException(); }
	public void setLifeTicks(int lifeTicks) { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	public float getBrightnessAtEyes() { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	protected void initEquipment(Random random, LocalDifficulty localDifficulty) { throw new UnsupportedOperationException(); }
	class ChargeTargetGoal extends Goal {
		public ChargeTargetGoal() { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public void stop() { throw new UnsupportedOperationException(); }
		public boolean shouldRunEveryTick() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
	}
	class LookAtTargetGoal extends Goal {
		public LookAtTargetGoal() { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
	}
	class TrackOwnerTargetGoal extends TrackTargetGoal {
		private TargetPredicate targetPredicate;
		public TrackOwnerTargetGoal(PathAwareEntity mob) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public TrackOwnerTargetGoal() {}
	}
	class VexMoveControl extends MoveControl {
		public VexMoveControl(VexEntity owner) { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public VexMoveControl() {}
	}
	public VexEntity() {}
}
