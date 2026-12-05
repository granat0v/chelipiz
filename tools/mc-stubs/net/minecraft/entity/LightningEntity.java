package net.minecraft.entity;

import com.google.common.collect.Sets;
import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.block.AbstractFireBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.LightningRodBlock;
import net.minecraft.block.Oxidizable;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.item.HoneycombItem;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Difficulty;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Stream;

public class LightningEntity extends Entity {
	private static int INITIAL_AMBIENT_TICK;
	private static double STRIKE_RADIUS;
	private static double EFFECT_RADIUS;
	private static double EFFECT_BOX_HEIGHT_EXTRA;
	private static float THUNDER_VOLUME;
	private static float IMPACT_VOLUME;
	private static float CRITERIA_TRIGGER_RADIUS;
	private int ambientTick;
	public long seed;
	private int remainingActions;
	private boolean cosmetic;
	private ServerPlayerEntity channeler;
	private Set<Entity> struckEntities;
	private int blocksSetOnFire;
	public LightningEntity(EntityType<? extends LightningEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public void setCosmetic(boolean cosmetic) { throw new UnsupportedOperationException(); }
	public SoundCategory getSoundCategory() { throw new UnsupportedOperationException(); }
	public ServerPlayerEntity getChanneler() { throw new UnsupportedOperationException(); }
	public void setChanneler(ServerPlayerEntity channeler) { throw new UnsupportedOperationException(); }
	private void powerLightningRod() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private BlockPos getAffectedBlockPos() { throw new UnsupportedOperationException(); }
	private void spawnFire(int spreadAttempts) { throw new UnsupportedOperationException(); }
	private static void cleanOxidation(World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private static void cleanOxidationAround(World world, BlockPos pos, BlockPos.Mutable mutablePos, int count) { throw new UnsupportedOperationException(); }
	private static Optional<BlockPos> cleanOxidationAround(World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean shouldRender(double distance) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	public int getBlocksSetOnFire() { throw new UnsupportedOperationException(); }
	public Stream<Entity> getStruckEntities() { throw new UnsupportedOperationException(); }
	public final boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public LightningEntity() {}
}
