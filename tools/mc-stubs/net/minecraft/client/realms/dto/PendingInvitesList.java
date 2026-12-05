package net.minecraft.client.realms.dto;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.LenientJsonParser;
import org.slf4j.Logger;
import java.util.ArrayList;
import java.util.List;

public record PendingInvitesList(List<PendingInvite> pendingInvites) {
	private static Logger LOGGER;
	public static PendingInvitesList parse(String json) { throw new UnsupportedOperationException(); }
}
