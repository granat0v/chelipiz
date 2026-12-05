package net.minecraft.server.dedicated.management.dispatch;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.registry.Registries;
import net.minecraft.server.dedicated.management.RpcException;
import net.minecraft.server.dedicated.management.network.ManagementConnectionId;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.world.rule.GameRule;
import net.minecraft.world.rule.GameRuleType;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class GameRuleRpcDispatcher {
	public static List<GameRuleRpcDispatcher.RuleEntry<?>> get(ManagementHandlerDispatcher dispatcher) { throw new UnsupportedOperationException(); }
	private static <T>void add(ManagementHandlerDispatcher dispatcher, GameRule<T> rule, List<GameRuleRpcDispatcher.RuleEntry<?>> results) { throw new UnsupportedOperationException(); }
	public static <T>GameRuleRpcDispatcher.RuleEntry<T> toEntry(ManagementHandlerDispatcher dispatcher, GameRule<T> rule, T value) { throw new UnsupportedOperationException(); }
	public static <T>GameRuleRpcDispatcher.RuleEntry<T> updateRule(ManagementHandlerDispatcher dispatcher, GameRuleRpcDispatcher.RuleEntry<T> rule, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public record RuleEntry<T>(GameRule<T> gameRule, T value) {
		public static Codec<GameRuleRpcDispatcher.RuleEntry<?>> TYPED_CODEC;
		public static Codec<GameRuleRpcDispatcher.RuleEntry<?>> UNTYPED_CODEC;
		private static <T>MapCodec<? extends GameRuleRpcDispatcher.RuleEntry<T>> untypedCodec(GameRule<T> rule) { throw new UnsupportedOperationException(); }
		private static <T>MapCodec<? extends GameRuleRpcDispatcher.RuleEntry<T>> typedCodec(GameRule<T> rule) { throw new UnsupportedOperationException(); }
		private static <T>GameRuleRpcDispatcher.RuleEntry<T> validateType(GameRule<T> rule, GameRuleType type, T value) { throw new UnsupportedOperationException(); }
	}
}
