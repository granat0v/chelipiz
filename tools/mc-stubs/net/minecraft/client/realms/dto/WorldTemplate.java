package net.minecraft.client.realms.dto;

import com.google.gson.JsonObject;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.realms.util.JsonUtils;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;

public record WorldTemplate(String id, String name, String version, String author, String link, String image, String trailer, String recommendedPlayers, WorldTemplate.WorldTemplateType type) {
	private static Logger LOGGER;
	public static WorldTemplate parse(JsonObject node) { throw new UnsupportedOperationException(); }
	public static enum WorldTemplateType {
		WORLD_TEMPLATE, MINIGAME, ADVENTUREMAP, EXPERIENCE, INSPIRATION;
	}
}
