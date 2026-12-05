package net.minecraft.server.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.PlayerManager;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.text.Texts;
import java.util.List;
import java.util.function.Function;

public class ListCommand {
	public static void register(CommandDispatcher<ServerCommandSource> dispatcher) { throw new UnsupportedOperationException(); }
	private static int executeNames(ServerCommandSource source) { throw new UnsupportedOperationException(); }
	private static int executeUuids(ServerCommandSource source) { throw new UnsupportedOperationException(); }
	private static int execute(ServerCommandSource source, Function<ServerPlayerEntity, Text> nameProvider) { throw new UnsupportedOperationException(); }
}
