package net.minecraft.client.realms.dto;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMap.Builder;
import com.google.common.collect.Lists;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.realms.util.JsonUtils;
import net.minecraft.component.type.ProfileComponent;
import net.minecraft.util.JsonHelper;
import net.minecraft.util.LenientJsonParser;
import org.slf4j.Logger;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public record RealmsServerPlayerList(Map<Long, List<ProfileComponent>> serverIdToPlayers) {
	private static Logger LOGGER;
	public static RealmsServerPlayerList parse(String json) { throw new UnsupportedOperationException(); }
	private static List<ProfileComponent> parsePlayers(JsonArray jsonArray) { throw new UnsupportedOperationException(); }
	public List<ProfileComponent> get(long serverId) { throw new UnsupportedOperationException(); }
}
