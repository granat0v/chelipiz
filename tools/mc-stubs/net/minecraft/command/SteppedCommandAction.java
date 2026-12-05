package net.minecraft.command;

import java.util.List;

public class SteppedCommandAction<T, P> implements CommandAction<T> {
	private ActionWrapper<T, P> wrapper;
	private List<P> actions;
	private CommandQueueEntry<T> selfCommandQueueEntry;
	private int nextActionIndex;
	public SteppedCommandAction(ActionWrapper<T, P> wrapper, List<P> actions, Frame frame) { throw new UnsupportedOperationException(); }
	public void execute(CommandExecutionContext<T> context, Frame frame) { throw new UnsupportedOperationException(); }
	public static <T, P>void enqueueCommands(CommandExecutionContext<T> context, Frame frame, List<P> actions, ActionWrapper<T, P> wrapper) { throw new UnsupportedOperationException(); }
	public interface ActionWrapper<T, P> {
		CommandQueueEntry<T> create(Frame frame, P action);
	}
	public SteppedCommandAction() {}
}
