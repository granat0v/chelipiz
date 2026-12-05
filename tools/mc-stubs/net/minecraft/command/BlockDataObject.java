package net.minecraft.command;

import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.logging.LogUtils;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.command.argument.BlockPosArgumentType;
import net.minecraft.command.argument.NbtPathArgumentType;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtHelper;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.DataCommand;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.storage.NbtReadView;
import net.minecraft.text.Text;
import net.minecraft.util.ErrorReporter;
import net.minecraft.util.math.BlockPos;
import org.slf4j.Logger;
import java.util.Locale;
import java.util.function.Function;

public class BlockDataObject implements DataCommandObject {
	private static Logger LOGGER;
	static SimpleCommandExceptionType INVALID_BLOCK_EXCEPTION;
	public static Function<String, DataCommand.ObjectType> TYPE_FACTORY;
	private BlockEntity blockEntity;
	private BlockPos pos;
	public BlockDataObject(BlockEntity blockEntity, BlockPos pos) { throw new UnsupportedOperationException(); }
	public void setNbt(NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public NbtCompound getNbt() { throw new UnsupportedOperationException(); }
	public Text feedbackModify() { throw new UnsupportedOperationException(); }
	public Text feedbackQuery(NbtElement element) { throw new UnsupportedOperationException(); }
	public Text feedbackGet(NbtPathArgumentType.NbtPath path, double scale, int result) { throw new UnsupportedOperationException(); }
	public BlockDataObject() {}
}
