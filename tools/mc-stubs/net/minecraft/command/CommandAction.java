package net.minecraft.command;

public interface CommandAction<T> {
	void execute(CommandExecutionContext<T> context, Frame frame);
}
