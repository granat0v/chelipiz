package net.minecraft.entity.projectile.thrown;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.*;
import net.minecraft.entity.mob.EndermiteEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.PositionFlag;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.TeleportTarget;
import net.minecraft.world.World;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import java.util.UUID;

public class EnderPearlEntity extends ThrownItemEntity {
	private static float TELEPORT_DAMAGE;
	private static int ENDERMITE_SPAWN_CHANCE;
	private static int PORTAL_PARTICLE_COUNT;
	private static double PORTAL_PARTICLE_Y_SPREAD;
	private long chunkTicketExpiryTicks;
	public EnderPearlEntity(EntityType<? extends EnderPearlEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public EnderPearlEntity(World world, LivingEntity owner, ItemStack stack) { throw new UnsupportedOperationException(); }
	protected Item getDefaultItem() { throw new UnsupportedOperationException(); }
	protected void setOwner(LazyEntityReference<Entity> owner) { throw new UnsupportedOperationException(); }
	private void removeFromOwner() { throw new UnsupportedOperationException(); }
	private void addToOwner() { throw new UnsupportedOperationException(); }
	public Entity getOwner() { throw new UnsupportedOperationException(); }
	private static Entity getPlayer(ServerWorld world, UUID uuid) { throw new UnsupportedOperationException(); }
	protected void onEntityHit(EntityHitResult entityHitResult) { throw new UnsupportedOperationException(); }
	protected void onCollision(HitResult hitResult) { throw new UnsupportedOperationException(); }
	private void spawnPortalParticles() { throw new UnsupportedOperationException(); }
	private void teleportPlayer(ServerPlayerEntity player, ServerWorld world, Vec3d destination) { throw new UnsupportedOperationException(); }
	private void trySpawnEndermite(ServerPlayerEntity player, ServerWorld world, Vec3d destination) { throw new UnsupportedOperationException(); }
	private void teleportEntity(Entity entity, ServerWorld world, Vec3d destination) { throw new UnsupportedOperationException(); }
	private static boolean canTeleportEntityTo(Entity entity, World world) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private void playTeleportSound(World world, Vec3d pos) { throw new UnsupportedOperationException(); }
	public Entity teleportTo(TeleportTarget teleportTarget) { throw new UnsupportedOperationException(); }
	public boolean canTeleportBetween(World from, World to) { throw new UnsupportedOperationException(); }
	protected void onBlockCollision(BlockState state) { throw new UnsupportedOperationException(); }
	public void onRemove(Entity.RemovalReason reason) { throw new UnsupportedOperationException(); }
	public void onBubbleColumnSurfaceCollision(boolean drag, BlockPos pos) { throw new UnsupportedOperationException(); }
	public void onBubbleColumnCollision(boolean drag) { throw new UnsupportedOperationException(); }
	public EnderPearlEntity() {}
}
