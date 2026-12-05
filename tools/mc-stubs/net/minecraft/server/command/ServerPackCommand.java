package net.minecraft.server.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import net.minecraft.command.argument.UuidArgumentType;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.common.ResourcePackRemoveS2CPacket;
import net.minecraft.network.packet.s2c.common.ResourcePackSendS2CPacket;
import java.nio.charset.StandardCharsets;
import java.util.Optional;
import java.util.UUID;

public class ServerPackCommand {
	public static void register(CommandDispatcher<ServerCommandSource> dispatcher) { throw new UnsupportedOperationException(); }
	private static void sendToAll(ServerCommandSource source, Packet<?> packet) { throw new UnsupportedOperationException(); }
	private static int executePush(ServerCommandSource source, String url, Optional<UUID> uuid, Optional<String> hash) { throw new UnsupportedOperationException(); }
	private static int executePop(ServerCommandSource source, UUID uuid) { throw new UnsupportedOperationException(); }
}
