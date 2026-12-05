package net.minecraft.command;

import com.google.common.collect.Maps;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import com.mojang.logging.LogUtils;
import net.minecraft.advancement.AdvancementEntry;
import net.minecraft.advancement.AdvancementProgress;
import net.minecraft.advancement.PlayerAdvancementTracker;
import net.minecraft.advancement.criterion.CriterionProgress;
import net.minecraft.entity.EntityType;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.context.LootContextParameters;
import net.minecraft.loot.context.LootContextTypes;
import net.minecraft.loot.context.LootWorldContext;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtHelper;
import net.minecraft.nbt.StringNbtReader;
import net.minecraft.predicate.NumberRange;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.scoreboard.AbstractTeam;
import net.minecraft.scoreboard.ReadableScoreboardScore;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.server.ServerAdvancementLoader;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.storage.NbtWriteView;
import net.minecraft.text.Text;
import net.minecraft.util.ErrorReporter;
import net.minecraft.util.Identifier;
import net.minecraft.world.GameMode;
import org.slf4j.Logger;
import java.util.*;
import java.util.Map.Entry;
import java.util.function.Predicate;

public class EntitySelectorOptions {
	private static Logger LOGGER;
	private static Map<String, EntitySelectorOptions.SelectorOption> OPTIONS;
	public static DynamicCommandExceptionType UNKNOWN_OPTION_EXCEPTION;
	public static DynamicCommandExceptionType INAPPLICABLE_OPTION_EXCEPTION;
	public static SimpleCommandExceptionType NEGATIVE_DISTANCE_EXCEPTION;
	public static SimpleCommandExceptionType NEGATIVE_LEVEL_EXCEPTION;
	public static SimpleCommandExceptionType TOO_SMALL_LEVEL_EXCEPTION;
	public static DynamicCommandExceptionType IRREVERSIBLE_SORT_EXCEPTION;
	public static DynamicCommandExceptionType INVALID_MODE_EXCEPTION;
	public static DynamicCommandExceptionType INVALID_TYPE_EXCEPTION;
	private static void putOption(String id, EntitySelectorOptions.SelectorHandler handler, Predicate<EntitySelectorReader> condition, Text description) { throw new UnsupportedOperationException(); }
	public static void register() { throw new UnsupportedOperationException(); }
	public static EntitySelectorOptions.SelectorHandler getHandler(EntitySelectorReader reader, String option, int restoreCursor) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static void suggestOptions(EntitySelectorReader reader, SuggestionsBuilder suggestionBuilder) { throw new UnsupportedOperationException(); }
	public interface SelectorHandler {
		void handle(EntitySelectorReader reader) throws CommandSyntaxException;
	}
	record SelectorOption(EntitySelectorOptions.SelectorHandler handler, Predicate<EntitySelectorReader> condition, Text description) {
	}
}
