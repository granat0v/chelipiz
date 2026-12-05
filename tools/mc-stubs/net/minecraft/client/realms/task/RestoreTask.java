package net.minecraft.client.realms.task;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.realms.RealmsClient;
import net.minecraft.client.realms.dto.Backup;
import net.minecraft.client.realms.exception.RealmsServiceException;
import net.minecraft.client.realms.exception.RetryCallException;
import net.minecraft.client.realms.gui.screen.RealmsConfigureWorldScreen;
import net.minecraft.client.realms.gui.screen.RealmsGenericErrorScreen;
import net.minecraft.text.Text;
import org.slf4j.Logger;

public class RestoreTask extends LongRunningTask {
	private static Logger LOGGER;
	private static Text TITLE;
	private Backup backup;
	private long backupIndex;
	private RealmsConfigureWorldScreen lastScreen;
	public RestoreTask(Backup backup, long l, RealmsConfigureWorldScreen realmsConfigureWorldScreen) { throw new UnsupportedOperationException(); }
	public void run() { throw new UnsupportedOperationException(); }
	public Text getTitle() { throw new UnsupportedOperationException(); }
	public RestoreTask() {}
}
