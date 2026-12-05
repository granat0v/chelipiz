package net.minecraft.world.rule;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.serialization.Codec;
import net.minecraft.SharedConstants;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.server.MinecraftServer;
import org.jspecify.annotations.Nullable;
import java.util.Objects;
import java.util.function.ToIntFunction;
import java.util.stream.Stream;

public class GameRules {
	public static GameRule<Boolean> ADVANCE_TIME;
	public static GameRule<Boolean> ADVANCE_WEATHER;
	public static GameRule<Boolean> ALLOW_ENTERING_NETHER_USING_PORTALS;
	public static GameRule<Boolean> DO_TILE_DROPS;
	public static GameRule<Boolean> BLOCK_EXPLOSION_DROP_DECAY;
	public static GameRule<Boolean> COMMAND_BLOCKS_WORK;
	public static GameRule<Boolean> COMMAND_BLOCK_OUTPUT;
	public static GameRule<Boolean> DROWNING_DAMAGE;
	public static GameRule<Boolean> ELYTRA_MOVEMENT_CHECK;
	public static GameRule<Boolean> ENDER_PEARLS_VANISH_ON_DEATH;
	public static GameRule<Boolean> ENTITY_DROPS;
	public static GameRule<Boolean> FALL_DAMAGE;
	public static GameRule<Boolean> FIRE_DAMAGE;
	public static GameRule<Integer> FIRE_SPREAD_RADIUS_AROUND_PLAYER;
	public static GameRule<Boolean> FORGIVE_DEAD_PLAYERS;
	public static GameRule<Boolean> FREEZE_DAMAGE;
	public static GameRule<Boolean> GLOBAL_SOUND_EVENTS;
	public static GameRule<Boolean> DO_IMMEDIATE_RESPAWN;
	public static GameRule<Boolean> KEEP_INVENTORY;
	public static GameRule<Boolean> LAVA_SOURCE_CONVERSION;
	public static GameRule<Boolean> LIMITED_CRAFTING;
	public static GameRule<Boolean> LOCATOR_BAR;
	public static GameRule<Boolean> LOG_ADMIN_COMMANDS;
	public static GameRule<Integer> MAX_BLOCK_MODIFICATIONS;
	public static GameRule<Integer> MAX_COMMAND_FORKS;
	public static GameRule<Integer> MAX_COMMAND_SEQUENCE_LENGTH;
	public static GameRule<Integer> MAX_ENTITY_CRAMMING;
	public static GameRule<Integer> MAX_MINECART_SPEED;
	public static GameRule<Integer> MAX_SNOW_ACCUMULATION_HEIGHT;
	public static GameRule<Boolean> DO_MOB_LOOT;
	public static GameRule<Boolean> MOB_EXPLOSION_DROP_DECAY;
	public static GameRule<Boolean> DO_MOB_GRIEFING;
	public static GameRule<Boolean> NATURAL_HEALTH_REGENERATION;
	public static GameRule<Boolean> PLAYER_MOVEMENT_CHECK;
	public static GameRule<Integer> PLAYERS_NETHER_PORTAL_CREATIVE_DELAY;
	public static GameRule<Integer> PLAYERS_NETHER_PORTAL_DEFAULT_DELAY;
	public static GameRule<Integer> PLAYERS_SLEEPING_PERCENTAGE;
	public static GameRule<Boolean> PROJECTILES_CAN_BREAK_BLOCKS;
	public static GameRule<Boolean> PVP;
	public static GameRule<Boolean> DISABLE_RAIDS;
	public static GameRule<Integer> RANDOM_TICK_SPEED;
	public static GameRule<Boolean> REDUCED_DEBUG_INFO;
	public static GameRule<Integer> RESPAWN_RADIUS;
	public static GameRule<Boolean> SEND_COMMAND_FEEDBACK;
	public static GameRule<Boolean> ANNOUNCE_ADVANCEMENTS;
	public static GameRule<Boolean> SHOW_DEATH_MESSAGES;
	public static GameRule<Boolean> SPAWNER_BLOCKS_WORK;
	public static GameRule<Boolean> DO_MOB_SPAWNING;
	public static GameRule<Boolean> SPAWN_MONSTERS;
	public static GameRule<Boolean> SPAWN_PATROLS;
	public static GameRule<Boolean> SPAWN_PHANTOMS;
	public static GameRule<Boolean> SPAWN_WANDERING_TRADERS;
	public static GameRule<Boolean> SPAWN_WARDENS;
	public static GameRule<Boolean> SPECTATORS_GENERATE_CHUNKS;
	public static GameRule<Boolean> SPREAD_VINES;
	public static GameRule<Boolean> TNT_EXPLODES;
	public static GameRule<Boolean> TNT_EXPLOSION_DROP_DECAY;
	public static GameRule<Boolean> UNIVERSAL_ANGER;
	public static GameRule<Boolean> WATER_SOURCE_CONVERSION;
	private ServerGameRules rules;
	public static Codec<GameRules> createCodec(FeatureSet featureSet) { throw new UnsupportedOperationException(); }
	public GameRules(FeatureSet enabledFeatures, ServerGameRules rules) { throw new UnsupportedOperationException(); }
	public GameRules(FeatureSet enabledFeatures) { throw new UnsupportedOperationException(); }
	public Stream<GameRule<?>> streamRules() { throw new UnsupportedOperationException(); }
	public <T>T getValue(GameRule<T> rule) { throw new UnsupportedOperationException(); }
	public <T>void setValue(GameRule<T> rule, T value, MinecraftServer server) { throw new UnsupportedOperationException(); }
	public GameRules withEnabledFeatures(FeatureSet enabledFeatures) { throw new UnsupportedOperationException(); }
	public void copyFrom(GameRules source, MinecraftServer server) { throw new UnsupportedOperationException(); }
	public void copyFrom(ServerGameRules source, MinecraftServer server) { throw new UnsupportedOperationException(); }
	private <T>void copyFrom(ServerGameRules source, GameRule<T> rule, MinecraftServer server) { throw new UnsupportedOperationException(); }
	public void accept(GameRuleVisitor visitor) { throw new UnsupportedOperationException(); }
	private static GameRule<Boolean> registerBooleanRule(String name, GameRuleCategory category, boolean defaultValue) { throw new UnsupportedOperationException(); }
	private static GameRule<Integer> registerIntRule(String name, GameRuleCategory category, int defaultValue, int minValue) { throw new UnsupportedOperationException(); }
	private static GameRule<Integer> registerIntRule(String name, GameRuleCategory category, int defaultValue, int minValue, int maxValue) { throw new UnsupportedOperationException(); }
	private static GameRule<Integer> registerIntRule(String name, GameRuleCategory category, int defaultValue, int minValue, int maxValue, FeatureSet requiredFeatures) { throw new UnsupportedOperationException(); }
	private static <T>GameRule<T> register(String name, GameRuleCategory category, GameRuleType type, ArgumentType<T> argumentType, Codec<T> codec, T defaultValue, FeatureSet requiredFeatures, Acceptor<T> acceptor, ToIntFunction<T> commandResultSupplier) { throw new UnsupportedOperationException(); }
	public static GameRule<?> registerAndGetDefault(Registry<GameRule<?>> registry) { throw new UnsupportedOperationException(); }
	public <T>String getRuleValueName(GameRule<T> rule) { throw new UnsupportedOperationException(); }
	public interface Acceptor<T> {
		void call(GameRuleVisitor consumer, GameRule<T> rule);
	}
	public GameRules() {}
}
