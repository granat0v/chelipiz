package net.minecraft.entity.projectile;

import com.mojang.datafixers.util.Either;
import net.minecraft.component.type.AttackRangeComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ArrowItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

public final class ProjectileUtil {
	public static float DEFAULT_MARGIN;
	private static float ROTATION_OFFSET_YAW;
	private static float ROTATION_OFFSET_PITCH;
	private static float HALF_ROTATION;
	private static float FULL_ROTATION;
	private static float TOLERANCE_RAMP_TICKS;
	private static int TOLERANCE_RAMP_START_AGE;
	public static HitResult getCollision(Entity entity, Predicate<Entity> predicate) { throw new UnsupportedOperationException(); }
	public static Either<BlockHitResult, Collection<EntityHitResult>> collectPiercingCollisions(Entity entity, AttackRangeComponent attackRange, Predicate<Entity> hitPredicate, RaycastContext.ShapeType shapeType) { throw new UnsupportedOperationException(); }
	public static HitResult getCollision(Entity entity, Predicate<Entity> predicate, RaycastContext.ShapeType raycastShapeType) { throw new UnsupportedOperationException(); }
	public static HitResult getCollision(Entity entity, Predicate<Entity> predicate, double range) { throw new UnsupportedOperationException(); }
	private static HitResult getCollision(Vec3d pos, Entity entity, Predicate<Entity> predicate, Vec3d velocity, World world, float margin, RaycastContext.ShapeType raycastShapeType) { throw new UnsupportedOperationException(); }
	private static Either<BlockHitResult, Collection<EntityHitResult>> collectPiercingCollisions(Entity entity, Vec3d pos, Vec3d minReach, Predicate<Entity> hitPredicate, Vec3d maxReach, float hitboxMargin, RaycastContext.ShapeType shapeType) { throw new UnsupportedOperationException(); }
	public static EntityHitResult raycast(Entity entity, Vec3d min, Vec3d max, Box box, Predicate<Entity> predicate, double maxDistance) { throw new UnsupportedOperationException(); }
	public static EntityHitResult getEntityCollision(World world, ProjectileEntity projectile, Vec3d min, Vec3d max, Box box, Predicate<Entity> predicate) { throw new UnsupportedOperationException(); }
	public static float getToleranceMargin(Entity entity) { throw new UnsupportedOperationException(); }
	public static EntityHitResult getEntityCollision(World world, Entity entity, Vec3d min, Vec3d max, Box box, Predicate<Entity> predicate, float margin) { throw new UnsupportedOperationException(); }
	public static Collection<EntityHitResult> collectPiercingCollisions(World world, Entity entity, Vec3d from, Vec3d to, Box box, Predicate<Entity> hitPredicate, boolean skipRaycast) { throw new UnsupportedOperationException(); }
	public static Collection<EntityHitResult> collectPiercingCollisions(World world, Entity entity, Vec3d from, Vec3d to, Box box, Predicate<Entity> hitPredicate, float hitboxMargin, RaycastContext.ShapeType shapeType, boolean skipRaycast) { throw new UnsupportedOperationException(); }
	public static void setRotationFromVelocity(Entity entity, float tickProgress) { throw new UnsupportedOperationException(); }
	public static Hand getHandPossiblyHolding(LivingEntity entity, Item item) { throw new UnsupportedOperationException(); }
	public static PersistentProjectileEntity createArrowProjectile(LivingEntity entity, ItemStack stack, float damageModifier, ItemStack bow) { throw new UnsupportedOperationException(); }
}
