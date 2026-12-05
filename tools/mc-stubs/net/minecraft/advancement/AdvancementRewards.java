package net.minecraft.advancement;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.command.permission.LeveledPermissionPredicate;
import net.minecraft.entity.ItemEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.context.LootContextParameters;
import net.minecraft.loot.context.LootContextTypes;
import net.minecraft.loot.context.LootWorldContext;
import net.minecraft.recipe.Recipe;
import net.minecraft.registry.RegistryKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.function.CommandFunction;
import net.minecraft.server.function.LazyContainer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import java.util.List;
import java.util.Optional;

public record AdvancementRewards(int experience, List<RegistryKey<LootTable>> loot, List<RegistryKey<Recipe<?>>> recipes, Optional<LazyContainer> function) {
	public static Codec<AdvancementRewards> CODEC;
	public static AdvancementRewards NONE;
	public void apply(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public static class Builder {
		private int experience;
		private ImmutableList.Builder<RegistryKey<LootTable>> loot;
		private ImmutableList.Builder<RegistryKey<Recipe<?>>> recipes;
		private Optional<Identifier> function;
		public static Builder experience(int experience) { throw new UnsupportedOperationException(); }
		public Builder setExperience(int experience) { throw new UnsupportedOperationException(); }
		public static Builder loot(RegistryKey<LootTable> loot) { throw new UnsupportedOperationException(); }
		public Builder addLoot(RegistryKey<LootTable> loot) { throw new UnsupportedOperationException(); }
		public static Builder recipe(RegistryKey<Recipe<?>> recipeKey) { throw new UnsupportedOperationException(); }
		public Builder addRecipe(RegistryKey<Recipe<?>> recipeKey) { throw new UnsupportedOperationException(); }
		public static Builder function(Identifier function) { throw new UnsupportedOperationException(); }
		public Builder setFunction(Identifier function) { throw new UnsupportedOperationException(); }
		public AdvancementRewards build() { throw new UnsupportedOperationException(); }
	}
}
