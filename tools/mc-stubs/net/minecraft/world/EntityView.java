package net.minecraft.world;

import com.google.common.collect.ImmutableList;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.util.TypeFilter;
import net.minecraft.util.function.BooleanBiFunction;
import net.minecraft.util.math.Box;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.UUID;
import java.util.function.Predicate;

public interface EntityView {
	List<Entity> getOtherEntities(Entity except, Box box, Predicate<? super Entity> predicate);
	<T extends Entity>List<T> getEntitiesByType(TypeFilter<Entity, T> filter, Box box, Predicate<? super T> predicate);
	default <T extends Entity>List<T> getEntitiesByClass(Class<T> entityClass, Box box, Predicate<? super T> predicate) { throw new UnsupportedOperationException(); }
	List<? extends PlayerEntity> getPlayers();
	default List<Entity> getOtherEntities(Entity except, Box box) { throw new UnsupportedOperationException(); }
	default boolean doesNotIntersectEntities(Entity except, VoxelShape shape) { throw new UnsupportedOperationException(); }
	default <T extends Entity>List<T> getNonSpectatingEntities(Class<T> entityClass, Box box) { throw new UnsupportedOperationException(); }
	default List<VoxelShape> getEntityCollisions(Entity entity, Box box) { throw new UnsupportedOperationException(); }
	default PlayerEntity getClosestPlayer(double x, double y, double z, double maxDistance, Predicate<Entity> targetPredicate) { throw new UnsupportedOperationException(); }
	default PlayerEntity getClosestPlayer(Entity entity, double maxDistance) { throw new UnsupportedOperationException(); }
	default PlayerEntity getClosestPlayer(double x, double y, double z, double maxDistance, boolean ignoreCreative) { throw new UnsupportedOperationException(); }
	default boolean isPlayerInRange(double x, double y, double z, double range) { throw new UnsupportedOperationException(); }
	default PlayerEntity getPlayerByUuid(UUID uuid) { throw new UnsupportedOperationException(); }
}
