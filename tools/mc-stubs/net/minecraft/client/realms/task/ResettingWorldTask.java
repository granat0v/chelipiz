package net.minecraft.client.realms.task;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.realms.RealmsClient;
import net.minecraft.client.realms.exception.RealmsServiceException;
import net.minecraft.client.realms.exception.RetryCallException;
import net.minecraft.text.Text;
import org.slf4j.Logger;

public abstract class ResettingWorldTask extends LongRunningTask {
	private static Logger LOGGER;
	private long serverId;
	private Text title;
	private Runnable callback;
	public ResettingWorldTask(long serverId, Text title, Runnable callback) { throw new UnsupportedOperationException(); }
	protected abstract void resetWorld(RealmsClient client, long worldId) throws RealmsServiceException;
	public void run() { throw new UnsupportedOperationException(); }
	public Text getTitle() { throw new UnsupportedOperationException(); }
	public ResettingWorldTask() {}
}
