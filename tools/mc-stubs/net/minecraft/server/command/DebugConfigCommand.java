package net.minecraft.server.command;

import com.mojang.authlib.GameProfile;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.command.CommandSource;
import net.minecraft.command.argument.EntityArgumentType;
import net.minecraft.command.argument.RegistryEntryArgumentType;
import net.minecraft.command.argument.UuidArgumentType;
import net.minecraft.dialog.type.Dialog;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.packet.s2c.common.ShowDialogS2CPacket;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerConfigurationNetworkHandler;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class DebugConfigCommand {
	public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess registryAccess) { throw new UnsupportedOperationException(); }
	private static Iterable<String> collectConfiguringPlayers(MinecraftServer server) { throw new UnsupportedOperationException(); }
	private static int executeConfig(ServerCommandSource source, ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	private static ServerConfigurationNetworkHandler findConfigurationNetworkHandler(MinecraftServer server, UUID uuid) { throw new UnsupportedOperationException(); }
	private static int executeUnconfig(ServerCommandSource source, UUID uuid) { throw new UnsupportedOperationException(); }
	private static int executeDialog(ServerCommandSource source, UUID uuid, RegistryEntry<Dialog> dialog) { throw new UnsupportedOperationException(); }
}
