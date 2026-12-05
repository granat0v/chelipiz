package net.minecraft.server.dedicated.management.schema;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.command.permission.PermissionLevel;
import net.minecraft.server.dedicated.management.RpcDiscover;
import net.minecraft.server.dedicated.management.RpcKickReason;
import net.minecraft.server.dedicated.management.RpcPlayer;
import net.minecraft.server.dedicated.management.UriUtil;
import net.minecraft.server.dedicated.management.dispatch.*;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.Uuids;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.world.Difficulty;
import net.minecraft.world.GameMode;
import net.minecraft.world.rule.GameRuleType;
import java.net.URI;
import java.util.*;
import java.util.Map.Entry;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public record RpcSchema<T>(Optional<URI> reference, List<String> type, Optional<RpcSchema<?>> items, Map<String, RpcSchema<?>> properties, List<String> enumValues, Codec<T> codec) {
	public static Codec<RpcSchema<?>> CODEC;
	private static List<RpcSchemaEntry<?>> REGISTERED_SCHEMAS;
	public static RpcSchema<Boolean> BOOLEAN;
	public static RpcSchema<Integer> INTEGER;
	public static RpcSchema<Either<Boolean, Integer>> GAME_RULE_VALUE;
	public static RpcSchema<Float> NUMBER;
	public static RpcSchema<String> STRING;
	public static RpcSchema<UUID> PLAYER_ID;
	public static RpcSchema<RpcDiscover.Document> DOCUMENT;
	public static RpcSchemaEntry<Difficulty> DIFFICULTY;
	public static RpcSchemaEntry<GameMode> GAME_MODE;
	public static RpcSchema<PermissionLevel> PERMISSION_LEVEL;
	public static RpcSchemaEntry<RpcPlayer> PLAYER;
	public static RpcSchemaEntry<RpcDiscover.Info> VERSION;
	public static RpcSchemaEntry<ServerRpcDispatcher.RpcStatus> SERVER_STATE;
	public static RpcSchema<GameRuleType> GAME_RULE_TYPE;
	public static RpcSchemaEntry<GameRuleRpcDispatcher.RuleEntry<?>> TYPED_GAME_RULE;
	public static RpcSchemaEntry<GameRuleRpcDispatcher.RuleEntry<?>> UNTYPED_GAME_RULE;
	public static RpcSchemaEntry<RpcKickReason> MESSAGE;
	public static RpcSchemaEntry<ServerRpcDispatcher.RpcSystemMessage> SYSTEM_MESSAGE;
	public static RpcSchemaEntry<PlayersRpcDispatcher.RpcEntry> KICK_PLAYER;
	public static RpcSchemaEntry<OperatorsRpcDispatcher.RpcEntry> OPERATOR;
	public static RpcSchemaEntry<IpBansRpcDispatcher.IncomingRpcIpBanData> INCOMING_IP_BAN;
	public static RpcSchemaEntry<IpBansRpcDispatcher.IpBanData> IP_BAN;
	public static RpcSchemaEntry<PlayerBansRpcDispatcher.RpcEntry> USER_BAN;
	public static <T>Codec<RpcSchema<T>> getCodec() { throw new UnsupportedOperationException(); }
	public RpcSchema<T> copy() { throw new UnsupportedOperationException(); }
	private static <T>RpcSchemaEntry<T> registerEntry(String reference, RpcSchema<T> schema) { throw new UnsupportedOperationException(); }
	public static List<RpcSchemaEntry<?>> getRegisteredSchemas() { throw new UnsupportedOperationException(); }
	public static <T>RpcSchema<T> ofReference(URI reference, Codec<T> codec) { throw new UnsupportedOperationException(); }
	public static <T>RpcSchema<T> ofLiteral(String literal, Codec<T> codec) { throw new UnsupportedOperationException(); }
	public static <T>RpcSchema<T> ofLiterals(List<String> literals, Codec<T> codec) { throw new UnsupportedOperationException(); }
	public static <E extends Enum<E> & StringIdentifiable>RpcSchema<E> ofEnum(Supplier<E[]> enumValues) { throw new UnsupportedOperationException(); }
	public static <E extends Enum<E> & StringIdentifiable>RpcSchema<E> ofEnum(Supplier<E[]> values, Codec<E> codec) { throw new UnsupportedOperationException(); }
	public static <T>RpcSchema<T> ofList(List<String> values, Codec<T> codec) { throw new UnsupportedOperationException(); }
	public static <T>RpcSchema<List<T>> ofArray(RpcSchema<?> itemSchema, Codec<T> codec) { throw new UnsupportedOperationException(); }
	public static <T>RpcSchema<T> ofObject(Codec<T> codec) { throw new UnsupportedOperationException(); }
	private static <T>RpcSchema<T> ofObjectWithProperties(Map<String, RpcSchema<?>> itemSchemaMap, Codec<T> codec) { throw new UnsupportedOperationException(); }
	public RpcSchema<T> withProperty(String reference, RpcSchema<?> schema) { throw new UnsupportedOperationException(); }
	public RpcSchema<List<T>> asArray() { throw new UnsupportedOperationException(); }
}
