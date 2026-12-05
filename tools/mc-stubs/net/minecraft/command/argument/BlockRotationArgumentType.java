package net.minecraft.command.argument;

import com.mojang.brigadier.context.CommandContext;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.util.BlockRotation;

public class BlockRotationArgumentType extends EnumArgumentType<BlockRotation> {
	public BlockRotationArgumentType() { throw new UnsupportedOperationException(); }
	public static BlockRotationArgumentType blockRotation() { throw new UnsupportedOperationException(); }
	public static BlockRotation getBlockRotation(CommandContext<ServerCommandSource> context, String id) { throw new UnsupportedOperationException(); }
}
