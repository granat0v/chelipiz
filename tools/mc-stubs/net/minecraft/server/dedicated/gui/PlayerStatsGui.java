package net.minecraft.server.dedicated.gui;

import net.minecraft.server.MinecraftServer;
import net.minecraft.util.TimeHelper;
import org.jspecify.annotations.Nullable;
import javax.swing.*;
import java.awt.*;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public class PlayerStatsGui extends JComponent {
	private static DecimalFormat AVG_TICK_FORMAT;
	private int[] memoryUsePercentage;
	private int memoryUsePercentagePos;
	private String[] lines;
	private MinecraftServer server;
	private Timer timer;
	public PlayerStatsGui(MinecraftServer server) { throw new UnsupportedOperationException(); }
	private void update() { throw new UnsupportedOperationException(); }
	public void paint(Graphics graphics) { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	public PlayerStatsGui() {}
}
