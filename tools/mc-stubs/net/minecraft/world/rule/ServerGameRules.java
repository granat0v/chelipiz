package net.minecraft.world.rule;

import com.mojang.serialization.Codec;
import it.unimi.dsi.fastutil.objects.Reference2ObjectMap;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import net.minecraft.registry.Registries;
import org.jspecify.annotations.Nullable;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Stream;

public final class ServerGameRules {
	public static Codec<ServerGameRules> CODEC;
	private Reference2ObjectMap<GameRule<?>, Object> ruleValues;
	public ServerGameRules(Reference2ObjectMap<GameRule<?>, Object> ruleValues) { throw new UnsupportedOperationException(); }
	private static ServerGameRules of(Map<GameRule<?>, Object> ruleValues) { throw new UnsupportedOperationException(); }
	public static ServerGameRules of() { throw new UnsupportedOperationException(); }
	public static ServerGameRules ofDefault(Stream<GameRule<?>> rules) { throw new UnsupportedOperationException(); }
	public static ServerGameRules copyOf(ServerGameRules rules) { throw new UnsupportedOperationException(); }
	public boolean contains(GameRule<?> rule) { throw new UnsupportedOperationException(); }
	public <T>T get(GameRule<T> rule) { throw new UnsupportedOperationException(); }
	public <T>void put(GameRule<T> rule, T value) { throw new UnsupportedOperationException(); }
	public <T>T remove(GameRule<T> rule) { throw new UnsupportedOperationException(); }
	public Set<GameRule<?>> keySet() { throw new UnsupportedOperationException(); }
	public int size() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public ServerGameRules withOverride(ServerGameRules override) { throw new UnsupportedOperationException(); }
	public void copyFrom(ServerGameRules rules, Predicate<GameRule<?>> predicate) { throw new UnsupportedOperationException(); }
	private static <T>void setFrom(ServerGameRules source, GameRule<T> rule, ServerGameRules target) { throw new UnsupportedOperationException(); }
	private Map<GameRule<?>, Object> getRuleValues() { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public static class Builder {
		public Reference2ObjectMap<GameRule<?>, Object> ruleValues;
		public <T>Builder put(GameRule<T> rule, T value) { throw new UnsupportedOperationException(); }
		public ServerGameRules build() { throw new UnsupportedOperationException(); }
	}
	public ServerGameRules() {}
}
