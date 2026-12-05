package net.minecraft.entity.passive;

import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.block.BlockState;
import net.minecraft.block.LeavesBlock;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.goal.EscapeDangerGoal;
import net.minecraft.entity.ai.pathing.LandPathNodeMaker;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.damage.DamageType;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.scoreboard.Team;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public abstract class TameableEntity extends AnimalEntity implements Tameable {
	public static int MAX_HEAD_ROTATION_ANGLE;
	private static double TELEPORT_DISTANCE_SQUARED;
	private static int TELEPORT_ATTEMPTS;
	private static int TELEPORT_RADIUS;
	private static int TELEPORT_HEIGHT_RANGE;
	private static int SITTING_FLAG_MASK;
	private static int TAMED_FLAG_MASK;
	private static int TAME_SUCCESS_STATUS;
	private static int TAME_FAIL_STATUS;
	private static int EMOTE_PARTICLE_COUNT;
	protected static TrackedData<Byte> TAMEABLE_FLAGS;
	protected static TrackedData<Optional<LazyEntityReference<LivingEntity>>> OWNER_UUID;
	private boolean sitting;
	public TameableEntity(EntityType<? extends TameableEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public boolean canBeLeashed() { throw new UnsupportedOperationException(); }
	protected void showEmoteParticle(boolean positive) { throw new UnsupportedOperationException(); }
	public void handleStatus(byte status) { throw new UnsupportedOperationException(); }
	public boolean isTamed() { throw new UnsupportedOperationException(); }
	public void setTamed(boolean tamed, boolean updateAttributes) { throw new UnsupportedOperationException(); }
	protected void updateAttributesForTamed() { throw new UnsupportedOperationException(); }
	public boolean isInSittingPose() { throw new UnsupportedOperationException(); }
	public void setInSittingPose(boolean inSittingPose) { throw new UnsupportedOperationException(); }
	public LazyEntityReference<LivingEntity> getOwnerReference() { throw new UnsupportedOperationException(); }
	public void setOwner(LivingEntity owner) { throw new UnsupportedOperationException(); }
	public void setOwner(LazyEntityReference<LivingEntity> owner) { throw new UnsupportedOperationException(); }
	public void setTamedBy(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public boolean canTarget(LivingEntity target) { throw new UnsupportedOperationException(); }
	public boolean isOwner(LivingEntity entity) { throw new UnsupportedOperationException(); }
	public boolean canAttackWithOwner(LivingEntity target, LivingEntity owner) { throw new UnsupportedOperationException(); }
	public Team getScoreboardTeam() { throw new UnsupportedOperationException(); }
	public boolean isInSameTeam(Entity other) { throw new UnsupportedOperationException(); }
	public void onDeath(DamageSource damageSource) { throw new UnsupportedOperationException(); }
	public boolean isSitting() { throw new UnsupportedOperationException(); }
	public void setSitting(boolean sitting) { throw new UnsupportedOperationException(); }
	public void tryTeleportToOwner() { throw new UnsupportedOperationException(); }
	public boolean shouldTryTeleportToOwner() { throw new UnsupportedOperationException(); }
	private void tryTeleportNear(BlockPos pos) { throw new UnsupportedOperationException(); }
	private boolean tryTeleportTo(int x, int y, int z) { throw new UnsupportedOperationException(); }
	private boolean canTeleportTo(BlockPos pos) { throw new UnsupportedOperationException(); }
	public final boolean cannotFollowOwner() { throw new UnsupportedOperationException(); }
	protected boolean canTeleportOntoLeaves() { throw new UnsupportedOperationException(); }
	public class TameableEscapeDangerGoal extends EscapeDangerGoal {
		public TameableEscapeDangerGoal(double speed, TagKey<DamageType> dangerousDamageTypes) { throw new UnsupportedOperationException(); }
		public TameableEscapeDangerGoal(double speed) { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public TameableEscapeDangerGoal() {}
	}
	public TameableEntity() {}
}
