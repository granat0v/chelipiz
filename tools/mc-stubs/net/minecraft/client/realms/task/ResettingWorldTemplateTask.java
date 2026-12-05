package net.minecraft.client.realms.task;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.realms.RealmsClient;
import net.minecraft.client.realms.dto.WorldTemplate;
import net.minecraft.client.realms.exception.RealmsServiceException;
import net.minecraft.text.Text;

public class ResettingWorldTemplateTask extends ResettingWorldTask {
	private WorldTemplate template;
	public ResettingWorldTemplateTask(WorldTemplate template, long serverId, Text title, Runnable callback) { throw new UnsupportedOperationException(); }
	protected void resetWorld(RealmsClient client, long worldId) throws RealmsServiceException { throw new UnsupportedOperationException(); }
	public ResettingWorldTemplateTask() {}
}
