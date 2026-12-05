package net.minecraft.test;

import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.command.permission.LeveledPermissionPredicate;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryElementCodec;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.function.CommandFunction;
import net.minecraft.server.function.CommandFunctionManager;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.world.rule.GameRule;
import net.minecraft.world.rule.ServerGameRules;
import org.slf4j.Logger;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public interface TestEnvironmentDefinition {
	public static final Codec<TestEnvironmentDefinition> CODEC = null;
	public static final Codec<RegistryEntry<TestEnvironmentDefinition>> ENTRY_CODEC = null;
	static MapCodec<? extends TestEnvironmentDefinition> registerAndGetDefault(Registry<MapCodec<? extends TestEnvironmentDefinition>> registry) { throw new UnsupportedOperationException(); }
	void setup(ServerWorld world);
	default void teardown(ServerWorld world) { throw new UnsupportedOperationException(); }
	MapCodec<? extends TestEnvironmentDefinition> getCodec();
	record AllOf(List<RegistryEntry<TestEnvironmentDefinition>> definitions) implements TestEnvironmentDefinition {
		public static MapCodec<AllOf> CODEC;
		public void setup(ServerWorld world) { throw new UnsupportedOperationException(); }
		public void teardown(ServerWorld world) { throw new UnsupportedOperationException(); }
		public MapCodec<AllOf> getCodec() { throw new UnsupportedOperationException(); }
	}
	record Function(Optional<Identifier> setupFunction, Optional<Identifier> teardownFunction) implements TestEnvironmentDefinition {
		private static Logger LOGGER;
		public static MapCodec<Function> CODEC;
		public void setup(ServerWorld world) { throw new UnsupportedOperationException(); }
		public void teardown(ServerWorld world) { throw new UnsupportedOperationException(); }
		private static void executeFunction(ServerWorld world, Identifier functionId) { throw new UnsupportedOperationException(); }
		public MapCodec<Function> getCodec() { throw new UnsupportedOperationException(); }
	}
	record GameRules(ServerGameRules gameRulesMap) implements TestEnvironmentDefinition {
		public static MapCodec<GameRules> CODEC;
		public void setup(ServerWorld world) { throw new UnsupportedOperationException(); }
		public void teardown(ServerWorld world) { throw new UnsupportedOperationException(); }
		private <T>void resetValue(ServerWorld world, GameRule<T> rule) { throw new UnsupportedOperationException(); }
		public MapCodec<GameRules> getCodec() { throw new UnsupportedOperationException(); }
	}
	record TimeOfDay(int time) implements TestEnvironmentDefinition {
		public static MapCodec<TimeOfDay> CODEC;
		public void setup(ServerWorld world) { throw new UnsupportedOperationException(); }
		public MapCodec<TimeOfDay> getCodec() { throw new UnsupportedOperationException(); }
	}
	record Weather(Weather.State weather) implements TestEnvironmentDefinition {
		public static MapCodec<Weather> CODEC;
		public void setup(ServerWorld world) { throw new UnsupportedOperationException(); }
		public void teardown(ServerWorld world) { throw new UnsupportedOperationException(); }
		public MapCodec<Weather> getCodec() { throw new UnsupportedOperationException(); }
		public enum State implements StringIdentifiable {
			CLEAR, RAIN, THUNDER;
			State() {}
			public static Codec<State> CODEC;
			private String name;
			private int clearDuration;
			private int rainDuration;
			private boolean raining;
			private boolean thundering;
			State(String name, int clearDuration, int rainDuration, boolean raining, boolean thundering) { throw new UnsupportedOperationException(); }
			void apply(ServerWorld world) { throw new UnsupportedOperationException(); }
			public String asString() { throw new UnsupportedOperationException(); }
		}
	}
}
