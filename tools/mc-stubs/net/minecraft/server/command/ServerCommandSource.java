package net.minecraft.server.command;

import com.google.common.collect.Lists;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandExceptionType;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.minecraft.advancement.AdvancementEntry;
import net.minecraft.command.CommandSource;
import net.minecraft.command.ReturnValueConsumer;
import net.minecraft.command.argument.EntityAnchorArgumentType;
import net.minecraft.command.permission.PermissionPredicate;
import net.minecraft.entity.Entity;
import net.minecraft.network.message.MessageType;
import net.minecraft.network.message.SentMessage;
import net.minecraft.network.message.SignedCommandArguments;
import net.minecraft.registry.*;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.function.Tracer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.text.Text;
import net.minecraft.text.Texts;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.thread.FutureQueue;
import net.minecraft.world.World;
import net.minecraft.world.dimension.DimensionType;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import java.util.Collection;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.BinaryOperator;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class ServerCommandSource implements AbstractServerCommandSource<ServerCommandSource>, CommandSource {
	public static SimpleCommandExceptionType REQUIRES_PLAYER_EXCEPTION;
	public static SimpleCommandExceptionType REQUIRES_ENTITY_EXCEPTION;
	private CommandOutput output;
	private Vec3d position;
	private ServerWorld world;
	private PermissionPredicate permissions;
	private String name;
	private Text displayName;
	private MinecraftServer server;
	private boolean silent;
	private Entity entity;
	private ReturnValueConsumer returnValueConsumer;
	private EntityAnchorArgumentType.EntityAnchor entityAnchor;
	private Vec2f rotation;
	private SignedCommandArguments signedArguments;
	private FutureQueue messageChainTaskQueue;
	public ServerCommandSource(CommandOutput output, Vec3d pos, Vec2f rot, ServerWorld world, PermissionPredicate permissions, String name, Text displayName, MinecraftServer server, Entity entity) { throw new UnsupportedOperationException(); }
	public ServerCommandSource(CommandOutput output, Vec3d pos, Vec2f rot, ServerWorld world, PermissionPredicate permissions, String name, Text displayName, MinecraftServer server, Entity entity, boolean silent, ReturnValueConsumer resultStorer, EntityAnchorArgumentType.EntityAnchor entityAnchor, SignedCommandArguments signedArguments, FutureQueue messageChainTaskQueue) { throw new UnsupportedOperationException(); }
	public ServerCommandSource withOutput(CommandOutput output) { throw new UnsupportedOperationException(); }
	public ServerCommandSource withEntity(Entity entity) { throw new UnsupportedOperationException(); }
	public ServerCommandSource withPosition(Vec3d position) { throw new UnsupportedOperationException(); }
	public ServerCommandSource withRotation(Vec2f rotation) { throw new UnsupportedOperationException(); }
	public ServerCommandSource withReturnValueConsumer(ReturnValueConsumer returnValueConsumer) { throw new UnsupportedOperationException(); }
	public ServerCommandSource mergeReturnValueConsumers(ReturnValueConsumer returnValueConsumer, BinaryOperator<ReturnValueConsumer> merger) { throw new UnsupportedOperationException(); }
	public ServerCommandSource withSilent() { throw new UnsupportedOperationException(); }
	public ServerCommandSource withPermissions(PermissionPredicate permissions) { throw new UnsupportedOperationException(); }
	public ServerCommandSource withAdditionalPermissions(PermissionPredicate permissions) { throw new UnsupportedOperationException(); }
	public ServerCommandSource withEntityAnchor(EntityAnchorArgumentType.EntityAnchor anchor) { throw new UnsupportedOperationException(); }
	public ServerCommandSource withWorld(ServerWorld world) { throw new UnsupportedOperationException(); }
	public ServerCommandSource withLookingAt(Entity entity, EntityAnchorArgumentType.EntityAnchor anchor) { throw new UnsupportedOperationException(); }
	public ServerCommandSource withLookingAt(Vec3d position) { throw new UnsupportedOperationException(); }
	public ServerCommandSource withSignedArguments(SignedCommandArguments signedArguments, FutureQueue messageChainTaskQueue) { throw new UnsupportedOperationException(); }
	public Text getDisplayName() { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
	public PermissionPredicate getPermissions() { throw new UnsupportedOperationException(); }
	public Vec3d getPosition() { throw new UnsupportedOperationException(); }
	public ServerWorld getWorld() { throw new UnsupportedOperationException(); }
	public Entity getEntity() { throw new UnsupportedOperationException(); }
	public Entity getEntityOrThrow() throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public ServerPlayerEntity getPlayerOrThrow() throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public ServerPlayerEntity getPlayer() { throw new UnsupportedOperationException(); }
	public boolean isExecutedByPlayer() { throw new UnsupportedOperationException(); }
	public Vec2f getRotation() { throw new UnsupportedOperationException(); }
	public MinecraftServer getServer() { throw new UnsupportedOperationException(); }
	public EntityAnchorArgumentType.EntityAnchor getEntityAnchor() { throw new UnsupportedOperationException(); }
	public SignedCommandArguments getSignedArguments() { throw new UnsupportedOperationException(); }
	public FutureQueue getMessageChainTaskQueue() { throw new UnsupportedOperationException(); }
	public boolean shouldFilterText(ServerPlayerEntity recipient) { throw new UnsupportedOperationException(); }
	public void sendChatMessage(SentMessage message, boolean filterMaskEnabled, MessageType.Parameters params) { throw new UnsupportedOperationException(); }
	public void sendMessage(Text message) { throw new UnsupportedOperationException(); }
	public void sendFeedback(Supplier<Text> feedbackSupplier, boolean broadcastToOps) { throw new UnsupportedOperationException(); }
	private void sendToOps(Text message) { throw new UnsupportedOperationException(); }
	public void sendError(Text message) { throw new UnsupportedOperationException(); }
	public ReturnValueConsumer getReturnValueConsumer() { throw new UnsupportedOperationException(); }
	public Collection<String> getPlayerNames() { throw new UnsupportedOperationException(); }
	public Collection<String> getTeamNames() { throw new UnsupportedOperationException(); }
	public Stream<Identifier> getSoundIds() { throw new UnsupportedOperationException(); }
	public CompletableFuture<Suggestions> getCompletions(CommandContext<?> context) { throw new UnsupportedOperationException(); }
	public CompletableFuture<Suggestions> listIdSuggestions(RegistryKey<? extends Registry<?>> registryRef, CommandSource.SuggestedIdType suggestedIdType, SuggestionsBuilder builder, CommandContext<?> context) { throw new UnsupportedOperationException(); }
	private Optional<? extends RegistryWrapper<?>> getRegistry(RegistryKey<? extends Registry<?>> registryRef) { throw new UnsupportedOperationException(); }
	public Set<RegistryKey<World>> getWorldKeys() { throw new UnsupportedOperationException(); }
	public DynamicRegistryManager getRegistryManager() { throw new UnsupportedOperationException(); }
	public FeatureSet getEnabledFeatures() { throw new UnsupportedOperationException(); }
	public CommandDispatcher<ServerCommandSource> getDispatcher() { throw new UnsupportedOperationException(); }
	public void handleException(CommandExceptionType type, Message message, boolean silent, Tracer tracer) { throw new UnsupportedOperationException(); }
	public boolean isSilent() { throw new UnsupportedOperationException(); }
	public ServerCommandSource() {}
}
