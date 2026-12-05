package net.minecraft.client.realms.dto;

import com.google.gson.JsonObject;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.realms.util.JsonUtils;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.time.Instant;
import java.util.UUID;

public record PendingInvite(String invitationId, String worldName, String worldOwnerName, UUID worldOwnerUuid, Instant date) {
	private static Logger LOGGER;
	public static PendingInvite parse(JsonObject json) { throw new UnsupportedOperationException(); }
}
