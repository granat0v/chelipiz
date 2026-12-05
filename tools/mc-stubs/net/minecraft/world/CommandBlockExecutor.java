package net.minecraft.world;

import net.minecraft.block.entity.BlockEntity;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.server.command.CommandOutput;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import net.minecraft.util.StringHelper;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Objects;

public abstract class CommandBlockExecutor {
	private static Text DEFAULT_NAME;
	private static long NO_LAST_EXECUTION;
	private long lastExecution;
	private boolean updateLastExecution;
	private int successCount;
	private boolean trackOutput;
	public Text lastOutput;
	private String command;
	private Text customName;
	public int getSuccessCount() { throw new UnsupportedOperationException(); }
	public void setSuccessCount(int successCount) { throw new UnsupportedOperationException(); }
	public Text getLastOutput() { throw new UnsupportedOperationException(); }
	public void writeData(WriteView view) { throw new UnsupportedOperationException(); }
	public void readData(ReadView view) { throw new UnsupportedOperationException(); }
	public void setCommand(String command) { throw new UnsupportedOperationException(); }
	public String getCommand() { throw new UnsupportedOperationException(); }
	public boolean execute(ServerWorld world) { throw new UnsupportedOperationException(); }
	private CommandBlockOutput createOutput(ServerWorld serverWorld) { throw new UnsupportedOperationException(); }
	public Text getName() { throw new UnsupportedOperationException(); }
	public Text getCustomName() { throw new UnsupportedOperationException(); }
	public void setCustomName(Text customName) { throw new UnsupportedOperationException(); }
	public abstract void markDirty(ServerWorld world);
	public void setLastOutput(Text lastOutput) { throw new UnsupportedOperationException(); }
	public void setTrackOutput(boolean trackOutput) { throw new UnsupportedOperationException(); }
	public boolean isTrackingOutput() { throw new UnsupportedOperationException(); }
	public abstract ServerCommandSource getSource(ServerWorld world, CommandOutput output);
	public abstract boolean isEditable();
	protected class CommandBlockOutput implements CommandOutput, AutoCloseable {
		private static DateTimeFormatter TIME_FORMATTER;
		private ServerWorld world;
		private boolean closed;
		public CommandBlockOutput(ServerWorld world) { throw new UnsupportedOperationException(); }
		public boolean shouldReceiveFeedback() { throw new UnsupportedOperationException(); }
		public boolean shouldTrackOutput() { throw new UnsupportedOperationException(); }
		public boolean shouldBroadcastConsoleToOps() { throw new UnsupportedOperationException(); }
		public void sendMessage(Text message) { throw new UnsupportedOperationException(); }
		public void close() { throw new UnsupportedOperationException(); }
		public CommandBlockOutput() {}
	}
}
