package net.minecraft.client.realms.task;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.realms.exception.RealmsServiceException;
import net.minecraft.client.realms.gui.screen.RealmsGenericErrorScreen;
import net.minecraft.client.realms.gui.screen.RealmsMainScreen;
import net.minecraft.text.Text;
import org.slf4j.Logger;

public abstract class LongRunningTask implements Runnable {
	protected static int MAX_RETRIES;
	private static Logger LOGGER;
	private boolean aborted;
	protected static void pause(long seconds) { throw new UnsupportedOperationException(); }
	public static void setScreen(Screen screen) { throw new UnsupportedOperationException(); }
	protected void error(Text message) { throw new UnsupportedOperationException(); }
	protected void error(Exception exception) { throw new UnsupportedOperationException(); }
	protected void error(RealmsServiceException exception) { throw new UnsupportedOperationException(); }
	public abstract Text getTitle();
	public boolean aborted() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public void init() { throw new UnsupportedOperationException(); }
	public void abortTask() { throw new UnsupportedOperationException(); }
}
