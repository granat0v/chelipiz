package net.minecraft.command;

import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.logging.LogUtils;
import net.minecraft.command.argument.EntityArgumentType;
import net.minecraft.command.argument.NbtPathArgumentType;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtHelper;
import net.minecraft.predicate.NbtPredicate;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.DataCommand;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.storage.NbtReadView;
import net.minecraft.text.Text;
import net.minecraft.util.ErrorReporter;
import org.slf4j.Logger;
import java.util.Locale;
import java.util.UUID;
import java.util.function.Function;

public class EntityDataObject implements DataCommandObject {
	private static Logger LOGGER;
	private static SimpleCommandExceptionType INVALID_ENTITY_EXCEPTION;
	public static Function<String, DataCommand.ObjectType> TYPE_FACTORY;
	private Entity entity;
	public EntityDataObject(Entity entity) { throw new UnsupportedOperationException(); }
	public void setNbt(NbtCompound nbt) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public NbtCompound getNbt() { throw new UnsupportedOperationException(); }
	public Text feedbackModify() { throw new UnsupportedOperationException(); }
	public Text feedbackQuery(NbtElement element) { throw new UnsupportedOperationException(); }
	public Text feedbackGet(NbtPathArgumentType.NbtPath path, double scale, int result) { throw new UnsupportedOperationException(); }
	public EntityDataObject() {}
}
