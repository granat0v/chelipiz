package net.minecraft.entity.ai.brain.sensor;

import com.google.common.collect.ImmutableSet;
import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.server.world.ServerWorld;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.function.BiPredicate;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class TemptationsSensor extends Sensor<PathAwareEntity> {
	private static TargetPredicate TEMPTER_PREDICATE;
	private BiPredicate<PathAwareEntity, ItemStack> temptPredicate;
	public TemptationsSensor(Predicate<ItemStack> predicate) { throw new UnsupportedOperationException(); }
	public static TemptationsSensor breedingItem() { throw new UnsupportedOperationException(); }
	public TemptationsSensor(BiPredicate<PathAwareEntity, ItemStack> temptPredicate) { throw new UnsupportedOperationException(); }
	protected void sense(ServerWorld world, PathAwareEntity entity) { throw new UnsupportedOperationException(); }
	private boolean isTemptedBy(PathAwareEntity entity, PlayerEntity player) { throw new UnsupportedOperationException(); }
	public Set<MemoryModuleType<?>> getOutputMemoryModules() { throw new UnsupportedOperationException(); }
	public TemptationsSensor() {}
}
