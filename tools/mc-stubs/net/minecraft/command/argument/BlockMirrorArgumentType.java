package net.minecraft.command.argument;

import com.mojang.brigadier.context.CommandContext;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.util.BlockMirror;

public class BlockMirrorArgumentType extends EnumArgumentType<BlockMirror> {
	public BlockMirrorArgumentType() { throw new UnsupportedOperationException(); }
	public static EnumArgumentType<BlockMirror> blockMirror() { throw new UnsupportedOperationException(); }
	public static BlockMirror getBlockMirror(CommandContext<ServerCommandSource> context, String id) { throw new UnsupportedOperationException(); }
}
