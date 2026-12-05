package net.minecraft.client.realms.task;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.realms.RealmsClient;
import net.minecraft.client.realms.dto.RealmsServer;
import net.minecraft.client.realms.exception.RetryCallException;
import net.minecraft.client.realms.gui.screen.RealmsConfigureWorldScreen;
import net.minecraft.client.realms.gui.screen.RealmsMainScreen;
import net.minecraft.text.Text;
import org.slf4j.Logger;

public class OpenServerTask extends LongRunningTask {
	private static Logger LOGGER;
	private static Text TITLE;
	private RealmsServer serverData;
	private Screen returnScreen;
	private boolean join;
	private MinecraftClient client;
	public OpenServerTask(RealmsServer realmsServer, Screen returnScreen, boolean join, MinecraftClient client) { throw new UnsupportedOperationException(); }
	public void run() { throw new UnsupportedOperationException(); }
	public Text getTitle() { throw new UnsupportedOperationException(); }
	public OpenServerTask() {}
}
