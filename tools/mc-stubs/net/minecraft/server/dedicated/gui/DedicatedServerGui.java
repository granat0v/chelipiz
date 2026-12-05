package net.minecraft.server.dedicated.gui;

import com.google.common.collect.Lists;
import com.mojang.logging.LogQueues;
import com.mojang.logging.LogUtils;
import net.minecraft.server.dedicated.MinecraftDedicatedServer;
import net.minecraft.util.logging.UncaughtExceptionLogger;
import org.slf4j.Logger;
import javax.swing.*;
import javax.swing.border.EtchedBorder;
import javax.swing.border.TitledBorder;
import javax.swing.text.BadLocationException;
import javax.swing.text.Document;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicBoolean;

public class DedicatedServerGui extends JComponent {
	private static Font FONT_MONOSPACE;
	private static Logger LOGGER;
	private static String TITLE;
	private static String SHUTTING_DOWN_TITLE;
	private MinecraftDedicatedServer server;
	private Thread consoleUpdateThread;
	private Collection<Runnable> stopTasks;
	public AtomicBoolean stopped;
	public static DedicatedServerGui create(MinecraftDedicatedServer server) { throw new UnsupportedOperationException(); }
	public DedicatedServerGui(MinecraftDedicatedServer server) { throw new UnsupportedOperationException(); }
	public void addStopTask(Runnable task) { throw new UnsupportedOperationException(); }
	private JComponent createStatsPanel() { throw new UnsupportedOperationException(); }
	private JComponent createPlaysPanel() { throw new UnsupportedOperationException(); }
	private JComponent createLogPanel() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	void runStopTasks() { throw new UnsupportedOperationException(); }
	public void appendToConsole(JTextArea textArea, JScrollPane scrollPane, String message) { throw new UnsupportedOperationException(); }
	public DedicatedServerGui() {}
}
