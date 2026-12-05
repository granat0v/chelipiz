package net.minecraft.command;

public interface SourcedCommandAction<T> {
	void execute(T source, CommandExecutionContext<T> context, Frame frame);
	default CommandAction<T> bind(T source) { throw new UnsupportedOperationException(); }
}
