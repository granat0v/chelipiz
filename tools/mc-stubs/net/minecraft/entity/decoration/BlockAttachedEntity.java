package net.minecraft.entity.decoration;

import com.mojang.logging.LogUtils;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LightningEntity;
import net.minecraft.entity.MovementType;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.explosion.Explosion;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;

public abstract class BlockAttachedEntity extends Entity {
	private static Logger LOGGER;
	private static int ATTACH_CHECK_INTERVAL;
	private int attachCheckTimer;
	protected BlockPos attachedBlockPos;
	public BlockAttachedEntity(EntityType<? extends BlockAttachedEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public BlockAttachedEntity(EntityType<? extends BlockAttachedEntity> type, World world, BlockPos attachedBlockPos) { throw new UnsupportedOperationException(); }
	protected abstract void updateAttachmentPosition();
	public void tick() { throw new UnsupportedOperationException(); }
	public abstract boolean canStayAttached();
	public boolean canHit() { throw new UnsupportedOperationException(); }
	public boolean handleAttack(Entity attacker) { throw new UnsupportedOperationException(); }
	public boolean clientDamage(DamageSource source) { throw new UnsupportedOperationException(); }
	public boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public boolean isImmuneToExplosion(Explosion explosion) { throw new UnsupportedOperationException(); }
	public void move(MovementType type, Vec3d movement) { throw new UnsupportedOperationException(); }
	public void addVelocity(double deltaX, double deltaY, double deltaZ) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public abstract void onBreak(ServerWorld world, Entity breaker);
	protected boolean shouldSetPositionOnLoad() { throw new UnsupportedOperationException(); }
	public void setPosition(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public BlockPos getAttachedBlockPos() { throw new UnsupportedOperationException(); }
	public void onStruckByLightning(ServerWorld world, LightningEntity lightning) { throw new UnsupportedOperationException(); }
	public void calculateDimensions() { throw new UnsupportedOperationException(); }
	public BlockAttachedEntity() {}
}
