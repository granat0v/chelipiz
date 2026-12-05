package net.minecraft.server.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.GameVersion;
import net.minecraft.SharedConstants;
import net.minecraft.resource.ResourceType;
import net.minecraft.text.Text;
import java.util.function.Consumer;

public class VersionCommand {
	private static Text HEADER_TEXT;
	private static Text STABLE_YES_TEXT;
	private static Text STABLE_NO_TEXT;
	public static void register(CommandDispatcher<ServerCommandSource> dispatcher, boolean dedicated) { throw new UnsupportedOperationException(); }
	public static void acceptInfo(Consumer<Text> sender) { throw new UnsupportedOperationException(); }
}
