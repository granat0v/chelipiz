package net.minecraft.client.realms.task;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.realms.RealmsClient;
import net.minecraft.client.realms.dto.RealmsServer;
import net.minecraft.client.realms.exception.RetryCallException;
import net.minecraft.client.realms.gui.screen.RealmsConfigureWorldScreen;
import net.minecraft.text.Text;
import org.slf4j.Logger;

public class CloseServerTask extends LongRunningTask {
	private static Logger LOGGER;
	private static Text TITLE;
	private RealmsServer serverData;
	private RealmsConfigureWorldScreen configureScreen;
	public CloseServerTask(RealmsServer realmsServer, RealmsConfigureWorldScreen configureWorldScreen) { throw new UnsupportedOperationException(); }
	public void run() { throw new UnsupportedOperationException(); }
	public Text getTitle() { throw new UnsupportedOperationException(); }
	public CloseServerTask() {}
}
