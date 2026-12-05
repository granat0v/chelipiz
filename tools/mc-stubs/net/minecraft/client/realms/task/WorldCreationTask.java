package net.minecraft.client.realms.task;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.realms.RealmsClient;
import net.minecraft.client.realms.exception.RealmsServiceException;
import net.minecraft.text.Text;
import org.slf4j.Logger;

public class WorldCreationTask extends LongRunningTask {
	private static Logger LOGGER;
	private static Text TITLE;
	private String name;
	private String motd;
	private long worldId;
	public WorldCreationTask(long worldId, String name, String motd) { throw new UnsupportedOperationException(); }
	public void run() { throw new UnsupportedOperationException(); }
	public Text getTitle() { throw new UnsupportedOperationException(); }
	public WorldCreationTask() {}
}
