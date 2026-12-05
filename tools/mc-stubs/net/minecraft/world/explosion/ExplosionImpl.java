package net.minecraft.world.explosion;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.block.AbstractFireBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.TntEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.EntityTypeTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Util;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public class ExplosionImpl implements Explosion {
	private static ExplosionBehavior DEFAULT_BEHAVIOR;
	private static int RAY_GRID_SIZE;
	private static int RAY_GRID_LAST;
	private static float RAY_STEP;
	private static float RAY_ATTENUATION_PER_STEP;
	private static float RAY_POWER_RANDOM_MIN;
	private static float RAY_POWER_RANDOM_RANGE;
	private static float MIN_DAMAGE_POWER;
	private boolean createFire;
	private Explosion.DestructionType destructionType;
	private ServerWorld world;
	private Vec3d pos;
	private Entity entity;
	private float power;
	private DamageSource damageSource;
	private ExplosionBehavior behavior;
	private Map<PlayerEntity, Vec3d> knockbackByPlayer;
	public ExplosionImpl(ServerWorld world, Entity entity, DamageSource damageSource, ExplosionBehavior behavior, Vec3d pos, float power, boolean createFire, Explosion.DestructionType destructionType) { throw new UnsupportedOperationException(); }
	public static float calculateReceivedDamage(Vec3d explosionPos, Entity entity) { throw new UnsupportedOperationException(); }
	public float getPower() { throw new UnsupportedOperationException(); }
	public Vec3d getPosition() { throw new UnsupportedOperationException(); }
	public int explode() { throw new UnsupportedOperationException(); }
	public Map<PlayerEntity, Vec3d> getKnockbackByPlayer() { throw new UnsupportedOperationException(); }
	public ServerWorld getWorld() { throw new UnsupportedOperationException(); }
	public LivingEntity getCausingEntity() { throw new UnsupportedOperationException(); }
	public Entity getEntity() { throw new UnsupportedOperationException(); }
	public DamageSource getDamageSource() { throw new UnsupportedOperationException(); }
	public Explosion.DestructionType getDestructionType() { throw new UnsupportedOperationException(); }
	public boolean canTriggerBlocks() { throw new UnsupportedOperationException(); }
	public boolean preservesDecorativeEntities() { throw new UnsupportedOperationException(); }
	public boolean isSmall() { throw new UnsupportedOperationException(); }
	private List<BlockPos> getBlocksToDestroy() { throw new UnsupportedOperationException(); }
	private void damageEntities() { throw new UnsupportedOperationException(); }
	private void destroyBlocks(List<BlockPos> positions) { throw new UnsupportedOperationException(); }
	private void createFire(List<BlockPos> positions) { throw new UnsupportedOperationException(); }
	private static void addDroppedItem(List<DroppedItem> droppedItems, ItemStack item, BlockPos pos) { throw new UnsupportedOperationException(); }
	private boolean shouldDestroyBlocks() { throw new UnsupportedOperationException(); }
	private static ExplosionBehavior resolveBehavior(Entity entity) { throw new UnsupportedOperationException(); }
	static class DroppedItem {
		public BlockPos pos;
		public ItemStack item;
		public DroppedItem(BlockPos pos, ItemStack item) { throw new UnsupportedOperationException(); }
		public void merge(ItemStack other) { throw new UnsupportedOperationException(); }
		public DroppedItem() {}
	}
	public ExplosionImpl() {}
}
