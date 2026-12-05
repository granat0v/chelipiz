package net.minecraft.server.command;

import com.mojang.authlib.GameProfile;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.command.argument.UuidArgumentType;
import net.minecraft.component.type.ProfileComponent;
import net.minecraft.nbt.NbtOps;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.server.GameProfileResolver;
import net.minecraft.server.MinecraftServer;
import net.minecraft.text.*;
import net.minecraft.text.object.PlayerTextObjectContents;
import net.minecraft.util.Formatting;
import net.minecraft.util.Util;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class FetchProfileCommand {
	public static void register(CommandDispatcher<ServerCommandSource> dispatcher) { throw new UnsupportedOperationException(); }
	private static void sendResult(ServerCommandSource source, GameProfile profile, String successText, Text inputText) { throw new UnsupportedOperationException(); }
	private static int executeName(ServerCommandSource source, String name) { throw new UnsupportedOperationException(); }
	private static int executeId(ServerCommandSource source, UUID id) { throw new UnsupportedOperationException(); }
}
