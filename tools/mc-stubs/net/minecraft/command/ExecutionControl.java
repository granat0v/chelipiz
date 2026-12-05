package net.minecraft.command;

import net.minecraft.server.command.AbstractServerCommandSource;
import net.minecraft.server.function.Tracer;
import org.jspecify.annotations.Nullable;

public interface ExecutionControl<T> {
	void enqueueAction(CommandAction<T> action);
	void setTracer(Tracer tracer);
	Tracer getTracer();
	Frame getFrame();
	static <T extends AbstractServerCommandSource<T>>ExecutionControl<T> of(CommandExecutionContext<T> context, Frame frame) { throw new UnsupportedOperationException(); }
}
