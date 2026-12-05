package net.minecraft.client.network;

import com.google.common.collect.Lists;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.command.CommandSource;
import net.minecraft.command.permission.PermissionPredicate;
import net.minecraft.network.packet.c2s.play.RequestCommandCompletionsC2SPacket;
import net.minecraft.network.packet.s2c.play.ChatSuggestionsS2CPacket;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.util.Identifier;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

public class ClientCommandSource implements CommandSource {
	private static int NO_PENDING_COMPLETION;
	private ClientPlayNetworkHandler networkHandler;
	private MinecraftClient client;
	private int completionId;
	private CompletableFuture<Suggestions> pendingCommandCompletion;
	private Set<String> chatSuggestions;
	private PermissionPredicate permissionPredicate;
	public ClientCommandSource(ClientPlayNetworkHandler networkHandler, MinecraftClient client, PermissionPredicate permissionPredicate) { throw new UnsupportedOperationException(); }
	public Collection<String> getPlayerNames() { throw new UnsupportedOperationException(); }
	public Collection<String> getChatSuggestions() { throw new UnsupportedOperationException(); }
	public Collection<String> getEntitySuggestions() { throw new UnsupportedOperationException(); }
	public Collection<String> getTeamNames() { throw new UnsupportedOperationException(); }
	public Stream<Identifier> getSoundIds() { throw new UnsupportedOperationException(); }
	public PermissionPredicate getPermissions() { throw new UnsupportedOperationException(); }
	public CompletableFuture<Suggestions> listIdSuggestions(RegistryKey<? extends Registry<?>> registryRef, CommandSource.SuggestedIdType suggestedIdType, SuggestionsBuilder builder, CommandContext<?> context) { throw new UnsupportedOperationException(); }
	public CompletableFuture<Suggestions> getCompletions(CommandContext<?> context) { throw new UnsupportedOperationException(); }
	public Collection<CommandSource.RelativePosition> getBlockPositionSuggestions() { throw new UnsupportedOperationException(); }
	public Collection<CommandSource.RelativePosition> getPositionSuggestions() { throw new UnsupportedOperationException(); }
	public Set<RegistryKey<World>> getWorldKeys() { throw new UnsupportedOperationException(); }
	public DynamicRegistryManager getRegistryManager() { throw new UnsupportedOperationException(); }
	public FeatureSet getEnabledFeatures() { throw new UnsupportedOperationException(); }
	public void onCommandSuggestions(int completionId, Suggestions suggestions) { throw new UnsupportedOperationException(); }
	public void onChatSuggestions(ChatSuggestionsS2CPacket.Action action, List<String> suggestions) { throw new UnsupportedOperationException(); }
	private static String formatDouble(double value) { throw new UnsupportedOperationException(); }
	private static String formatInt(int value) { throw new UnsupportedOperationException(); }
	public ClientCommandSource() {}
}
