package net.minecraft.command;

import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import net.minecraft.command.argument.IdentifierArgumentType;
import net.minecraft.command.argument.NbtPathArgumentType;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtHelper;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.DataCommand;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import java.util.Locale;
import java.util.function.Function;

public class StorageDataObject implements DataCommandObject {
	static SuggestionProvider<ServerCommandSource> SUGGESTION_PROVIDER;
	public static Function<String, DataCommand.ObjectType> TYPE_FACTORY;
	private DataCommandStorage storage;
	private Identifier id;
	static DataCommandStorage of(CommandContext<ServerCommandSource> context) { throw new UnsupportedOperationException(); }
	public StorageDataObject(DataCommandStorage storage, Identifier id) { throw new UnsupportedOperationException(); }
	public void setNbt(NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public NbtCompound getNbt() { throw new UnsupportedOperationException(); }
	public Text feedbackModify() { throw new UnsupportedOperationException(); }
	public Text feedbackQuery(NbtElement element) { throw new UnsupportedOperationException(); }
	public Text feedbackGet(NbtPathArgumentType.NbtPath path, double scale, int result) { throw new UnsupportedOperationException(); }
	public StorageDataObject() {}
}
