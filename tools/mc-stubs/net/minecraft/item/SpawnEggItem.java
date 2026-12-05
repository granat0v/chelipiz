package net.minecraft.item;

import com.google.common.collect.Iterables;
import com.google.common.collect.Maps;
import net.minecraft.block.BlockState;
import net.minecraft.block.FluidBlock;
import net.minecraft.block.entity.Spawner;
import net.minecraft.command.DefaultPermissions;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.TypedEntityData;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.stat.Stats;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Difficulty;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import org.jspecify.annotations.Nullable;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public class SpawnEggItem extends Item {
	private static Map<EntityType<?>, SpawnEggItem> SPAWN_EGGS;
	public SpawnEggItem(Item.Settings settings) { throw new UnsupportedOperationException(); }
	public ActionResult useOnBlock(ItemUsageContext context) { throw new UnsupportedOperationException(); }
	private ActionResult useOnBlockServer(ItemUsageContext context, ServerWorld serverWorld) { throw new UnsupportedOperationException(); }
	private ActionResult useOnSpawner(ItemUsageContext context, ServerWorld serverWorld, ItemStack stack, BlockPos pos, BlockState blockState, Spawner spawner) { throw new UnsupportedOperationException(); }
	private ActionResult spawnMobEntity(LivingEntity entity, ItemStack stack, World world, BlockPos pos, boolean onGround, boolean offsetY) { throw new UnsupportedOperationException(); }
	public ActionResult use(World world, PlayerEntity user, Hand hand) { throw new UnsupportedOperationException(); }
	private ActionResult useOnFluidServer(ServerWorld serverWorld, PlayerEntity user, ItemStack stack, BlockHitResult hitResult) { throw new UnsupportedOperationException(); }
	public boolean isOfSameEntityType(ItemStack stack, EntityType<?> entityType) { throw new UnsupportedOperationException(); }
	public static SpawnEggItem forEntity(EntityType<?> type) { throw new UnsupportedOperationException(); }
	public static Iterable<SpawnEggItem> getAll() { throw new UnsupportedOperationException(); }
	public EntityType<?> getEntityType(ItemStack stack) { throw new UnsupportedOperationException(); }
	public FeatureSet getRequiredFeatures() { throw new UnsupportedOperationException(); }
	public Optional<MobEntity> spawnBaby(PlayerEntity user, MobEntity entity, EntityType<? extends MobEntity> entityType, ServerWorld world, Vec3d pos, ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean shouldShowOperatorBlockWarnings(ItemStack stack, PlayerEntity player) { throw new UnsupportedOperationException(); }
	public SpawnEggItem() {}
}
