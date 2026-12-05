package net.minecraft.client.realms.task;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.realms.RealmsConnection;
import net.minecraft.client.realms.dto.RealmsServer;
import net.minecraft.client.realms.dto.RealmsServerAddress;
import net.minecraft.text.Text;

public class RealmsConnectTask extends LongRunningTask {
	private static Text TITLE;
	private RealmsConnection realmsConnection;
	private RealmsServer server;
	private RealmsServerAddress address;
	public RealmsConnectTask(Screen lastScreen, RealmsServer server, RealmsServerAddress address) { throw new UnsupportedOperationException(); }
	public void run() { throw new UnsupportedOperationException(); }
	public void abortTask() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public Text getTitle() { throw new UnsupportedOperationException(); }
	public RealmsConnectTask() {}
}
