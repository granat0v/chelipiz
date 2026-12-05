package net.minecraft.entity.passive;

import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.block.Blocks;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.stat.Stats;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockRenderView;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.WorldView;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public abstract class AnimalEntity extends PassiveEntity {
	protected static int BREEDING_COOLDOWN;
	private static int LOVE_TICKS_DURATION;
	private static int LOVE_PARTICLE_INTERVAL;
	private static int BREED_STATUS_ID;
	private static int BREED_PARTICLE_COUNT;
	private static int MIN_LIGHT_LEVEL_FOR_SPAWN;
	private static int MAX_BREEDING_XP;
	private int loveTicks;
	private LazyEntityReference<ServerPlayerEntity> lovingPlayer;
	public AnimalEntity(EntityType<? extends AnimalEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createAnimalAttributes() { throw new UnsupportedOperationException(); }
	protected void mobTick(ServerWorld world) { throw new UnsupportedOperationException(); }
	public void tickMovement() { throw new UnsupportedOperationException(); }
	protected void applyDamage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public float getPathfindingFavor(BlockPos pos, WorldView world) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public static boolean isValidNaturalSpawn(EntityType<? extends AnimalEntity> type, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected static boolean isLightLevelValidForNaturalSpawn(BlockRenderView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public int getMinAmbientSoundDelay() { throw new UnsupportedOperationException(); }
	public boolean canImmediatelyDespawn(double distanceSquared) { throw new UnsupportedOperationException(); }
	protected int getExperienceToDrop(ServerWorld world) { throw new UnsupportedOperationException(); }
	public abstract boolean isBreedingItem(ItemStack stack);
	public ActionResult interactMob(PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	protected void playEatSound() { throw new UnsupportedOperationException(); }
	public boolean canEat() { throw new UnsupportedOperationException(); }
	public void lovePlayer(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public void setLoveTicks(int loveTicks) { throw new UnsupportedOperationException(); }
	public int getLoveTicks() { throw new UnsupportedOperationException(); }
	public ServerPlayerEntity getLovingPlayer() { throw new UnsupportedOperationException(); }
	public boolean isInLove() { throw new UnsupportedOperationException(); }
	public void resetLoveTicks() { throw new UnsupportedOperationException(); }
	public boolean canBreedWith(AnimalEntity other) { throw new UnsupportedOperationException(); }
	public void breed(ServerWorld world, AnimalEntity other) { throw new UnsupportedOperationException(); }
	public void breed(ServerWorld world, AnimalEntity other, PassiveEntity baby) { throw new UnsupportedOperationException(); }
	public void handleStatus(byte status) { throw new UnsupportedOperationException(); }
	public Vec3d updatePassengerForDismount(LivingEntity passenger) { throw new UnsupportedOperationException(); }
	public AnimalEntity() {}
}
