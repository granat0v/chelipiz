package net.minecraft.entity;

import net.minecraft.component.EnchantmentEffectComponentTypes;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.TypeFilter;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Optional;

public class ExperienceOrbEntity extends Entity {
	protected static TrackedData<Integer> VALUE;
	private static int DESPAWN_AGE;
	private static int EXPENSIVE_UPDATE_INTERVAL;
	private static int PLAYER_TRACKING_RANGE;
	private static int MERGING_CHANCE_FRACTION;
	private static double MERGE_SEARCH_RADIUS;
	private static short DEFAULT_HEALTH;
	private static short DEFAULT_AGE;
	private static short DEFAULT_VALUE;
	private static int DEFAULT_COUNT;
	private int orbAge;
	private int health;
	private int pickingCount;
	private PlayerEntity target;
	private PositionInterpolator interpolator;
	public ExperienceOrbEntity(World world, double x, double y, double z, int amount) { throw new UnsupportedOperationException(); }
	public ExperienceOrbEntity(World world, Vec3d pos, Vec3d velocity, int amount) { throw new UnsupportedOperationException(); }
	public ExperienceOrbEntity(EntityType<? extends ExperienceOrbEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected void tryMoveToOpenSpace(double boundingBoxLength) { throw new UnsupportedOperationException(); }
	protected Entity.MoveEffect getMoveEffect() { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	protected double getGravity() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private void moveTowardsPlayer() { throw new UnsupportedOperationException(); }
	public BlockPos getVelocityAffectingPos() { throw new UnsupportedOperationException(); }
	private void expensiveUpdate() { throw new UnsupportedOperationException(); }
	public static void spawn(ServerWorld world, Vec3d pos, int amount) { throw new UnsupportedOperationException(); }
	public static void spawn(ServerWorld world, Vec3d pos, Vec3d velocity, int amount) { throw new UnsupportedOperationException(); }
	private static boolean wasMergedIntoExistingOrb(ServerWorld world, Vec3d pos, int amount) { throw new UnsupportedOperationException(); }
	private boolean isMergeable(ExperienceOrbEntity other) { throw new UnsupportedOperationException(); }
	private static boolean isMergeable(ExperienceOrbEntity orb, int seed, int amount) { throw new UnsupportedOperationException(); }
	private void merge(ExperienceOrbEntity other) { throw new UnsupportedOperationException(); }
	private void applyWaterMovement() { throw new UnsupportedOperationException(); }
	protected void onSwimmingStart() { throw new UnsupportedOperationException(); }
	public final boolean clientDamage(DamageSource source) { throw new UnsupportedOperationException(); }
	public final boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public void onPlayerCollision(PlayerEntity player) { throw new UnsupportedOperationException(); }
	private int repairPlayerGears(ServerPlayerEntity player, int amount) { throw new UnsupportedOperationException(); }
	public int getValue() { throw new UnsupportedOperationException(); }
	private void setValue(int value) { throw new UnsupportedOperationException(); }
	public int getOrbSize() { throw new UnsupportedOperationException(); }
	public static int roundToOrbSize(int value) { throw new UnsupportedOperationException(); }
	public boolean isAttackable() { throw new UnsupportedOperationException(); }
	public SoundCategory getSoundCategory() { throw new UnsupportedOperationException(); }
	public PositionInterpolator getInterpolator() { throw new UnsupportedOperationException(); }
	public ExperienceOrbEntity() {}
}
