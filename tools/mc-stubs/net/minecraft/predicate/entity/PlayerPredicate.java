package net.minecraft.predicate.entity;

import com.google.common.base.Suppliers;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Maps;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.Object2BooleanMap;
import it.unimi.dsi.fastutil.objects.Object2BooleanMaps;
import it.unimi.dsi.fastutil.objects.Object2BooleanOpenHashMap;
import net.minecraft.advancement.AdvancementEntry;
import net.minecraft.advancement.AdvancementProgress;
import net.minecraft.advancement.PlayerAdvancementTracker;
import net.minecraft.advancement.criterion.CriterionProgress;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.predicate.NumberRange;
import net.minecraft.recipe.Recipe;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.ServerAdvancementLoader;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.network.ServerRecipeBook;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.stat.Stat;
import net.minecraft.stat.StatHandler;
import net.minecraft.stat.StatType;
import net.minecraft.util.Identifier;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.GameModeList;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.function.Supplier;

public record PlayerPredicate(NumberRange.IntRange experienceLevel, GameModeList gameMode, List<PlayerPredicate.StatMatcher<?>> stats, Object2BooleanMap<RegistryKey<Recipe<?>>> recipes, Map<Identifier, PlayerPredicate.AdvancementPredicate> advancements, Optional<EntityPredicate> lookingAt, Optional<InputPredicate> input) implements EntitySubPredicate {
	public static int LOOKING_AT_DISTANCE;
	public static MapCodec<PlayerPredicate> CODEC;
	public boolean test(Entity entity, ServerWorld world, Vec3d pos) { throw new UnsupportedOperationException(); }
	public MapCodec<PlayerPredicate> getCodec() { throw new UnsupportedOperationException(); }
	record AdvancementCriteriaPredicate(Object2BooleanMap<String> criteria) implements PlayerPredicate.AdvancementPredicate {
		public static Codec<PlayerPredicate.AdvancementCriteriaPredicate> CODEC;
		public boolean test(AdvancementProgress advancementProgress) { throw new UnsupportedOperationException(); }
	}
	interface AdvancementPredicate extends Predicate<AdvancementProgress> {
		public static final Codec<PlayerPredicate.AdvancementPredicate> CODEC = null;
	}
	public static class Builder {
		private NumberRange.IntRange experienceLevel;
		private GameModeList gameMode;
		private ImmutableList.Builder<PlayerPredicate.StatMatcher<?>> stats;
		private Object2BooleanMap<RegistryKey<Recipe<?>>> recipes;
		private Map<Identifier, PlayerPredicate.AdvancementPredicate> advancements;
		private Optional<EntityPredicate> lookingAt;
		private Optional<InputPredicate> input;
		public static PlayerPredicate.Builder create() { throw new UnsupportedOperationException(); }
		public PlayerPredicate.Builder experienceLevel(NumberRange.IntRange experienceLevel) { throw new UnsupportedOperationException(); }
		public <T>PlayerPredicate.Builder stat(StatType<T> statType, RegistryEntry.Reference<T> value, NumberRange.IntRange range) { throw new UnsupportedOperationException(); }
		public PlayerPredicate.Builder recipe(RegistryKey<Recipe<?>> recipeKey, boolean unlocked) { throw new UnsupportedOperationException(); }
		public PlayerPredicate.Builder gameMode(GameModeList gameMode) { throw new UnsupportedOperationException(); }
		public PlayerPredicate.Builder lookingAt(EntityPredicate.Builder lookingAt) { throw new UnsupportedOperationException(); }
		public PlayerPredicate.Builder advancement(Identifier id, boolean done) { throw new UnsupportedOperationException(); }
		public PlayerPredicate.Builder advancement(Identifier id, Map<String, Boolean> criteria) { throw new UnsupportedOperationException(); }
		public PlayerPredicate.Builder input(InputPredicate input) { throw new UnsupportedOperationException(); }
		public PlayerPredicate build() { throw new UnsupportedOperationException(); }
	}
	record CompletedAdvancementPredicate(boolean done) implements PlayerPredicate.AdvancementPredicate {
		public static Codec<PlayerPredicate.CompletedAdvancementPredicate> CODEC;
		public boolean test(AdvancementProgress advancementProgress) { throw new UnsupportedOperationException(); }
	}
	record StatMatcher<T>(StatType<T> type, RegistryEntry<T> value, NumberRange.IntRange range, Supplier<Stat<T>> stat) {
		public static Codec<PlayerPredicate.StatMatcher<?>> CODEC;
		private static <T>MapCodec<PlayerPredicate.StatMatcher<T>> createCodec(StatType<T> type) { throw new UnsupportedOperationException(); }
		public boolean test(StatHandler statHandler) { throw new UnsupportedOperationException(); }
	}
}
