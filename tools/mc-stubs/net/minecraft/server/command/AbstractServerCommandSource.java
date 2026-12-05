package net.minecraft.server.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.ResultConsumer;
import com.mojang.brigadier.exceptions.CommandExceptionType;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.command.ReturnValueConsumer;
import net.minecraft.command.permission.PermissionSource;
import net.minecraft.server.function.Tracer;
import org.jspecify.annotations.Nullable;

public interface AbstractServerCommandSource<T> extends PermissionSource {
	T withReturnValueConsumer(ReturnValueConsumer returnValueConsumer);
	ReturnValueConsumer getReturnValueConsumer();
	default T withDummyReturnValueConsumer() { throw new UnsupportedOperationException(); }
	CommandDispatcher<T> getDispatcher();
	void handleException(CommandExceptionType type, Message message, boolean silent, Tracer tracer);
	boolean isSilent();
	default void handleException(CommandSyntaxException exception, boolean silent, Tracer tracer) { throw new UnsupportedOperationException(); }
	static <T extends AbstractServerCommandSource<T>>ResultConsumer<T> asResultConsumer() { throw new UnsupportedOperationException(); }
}
