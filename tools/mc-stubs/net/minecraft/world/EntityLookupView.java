package net.minecraft.world;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Box;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;

public interface EntityLookupView extends EntityView {
	ServerWorld toServerWorld();
	default PlayerEntity getClosestPlayer(TargetPredicate targetPredicate, LivingEntity entity) { throw new UnsupportedOperationException(); }
	default PlayerEntity getClosestPlayer(TargetPredicate targetPredicate, LivingEntity entity, double x, double y, double z) { throw new UnsupportedOperationException(); }
	default PlayerEntity getClosestPlayer(TargetPredicate targetPredicate, double x, double y, double z) { throw new UnsupportedOperationException(); }
	default <T extends LivingEntity>T getClosestEntity(Class<? extends T> clazz, TargetPredicate targetPredicate, LivingEntity entity, double x, double y, double z, Box box) { throw new UnsupportedOperationException(); }
	default LivingEntity getClosestEntity(TagKey<EntityType<?>> type, TargetPredicate predicate, LivingEntity target, double x, double y, double z, Box box) { throw new UnsupportedOperationException(); }
	default <T extends LivingEntity>T getClosestEntity(List<? extends T> entities, TargetPredicate targetPredicate, LivingEntity entity, double x, double y, double z) { throw new UnsupportedOperationException(); }
	default List<PlayerEntity> getPlayers(TargetPredicate targetPredicate, LivingEntity entity, Box box) { throw new UnsupportedOperationException(); }
	default <T extends LivingEntity>List<T> getTargets(Class<T> clazz, TargetPredicate targetPredicate, LivingEntity entity, Box box) { throw new UnsupportedOperationException(); }
}
