package net.minecraft.entity.decoration;

import net.minecraft.block.AbstractFireBlock;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.boss.dragon.EnderDragonEntity;
import net.minecraft.entity.boss.dragon.EnderDragonFight;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public class EndCrystalEntity extends Entity {
	private static TrackedData<Optional<BlockPos>> BEAM_TARGET;
	private static TrackedData<Boolean> SHOW_BOTTOM;
	private static float EXPLOSION_RADIUS;
	public int endCrystalAge;
	public EndCrystalEntity(EntityType<? extends EndCrystalEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public EndCrystalEntity(World world, double x, double y, double z) { throw new UnsupportedOperationException(); }
	protected Entity.MoveEffect getMoveEffect() { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public boolean canHit() { throw new UnsupportedOperationException(); }
	public final boolean clientDamage(DamageSource source) { throw new UnsupportedOperationException(); }
	public final boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public void kill(ServerWorld world) { throw new UnsupportedOperationException(); }
	private void crystalDestroyed(ServerWorld world, DamageSource source) { throw new UnsupportedOperationException(); }
	public void setBeamTarget(BlockPos beamTarget) { throw new UnsupportedOperationException(); }
	public BlockPos getBeamTarget() { throw new UnsupportedOperationException(); }
	public void setShowBottom(boolean showBottom) { throw new UnsupportedOperationException(); }
	public boolean shouldShowBottom() { throw new UnsupportedOperationException(); }
	public boolean shouldRender(double distance) { throw new UnsupportedOperationException(); }
	public ItemStack getPickBlockStack() { throw new UnsupportedOperationException(); }
	public EndCrystalEntity() {}
}
