package net.minecraft.client.realms.dto;

import com.google.gson.JsonObject;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.realms.util.JsonUtils;
import net.minecraft.util.LenientJsonParser;
import org.slf4j.Logger;

public record WorldDownload(String downloadLink, String resourcePackUrl, String resourcePackHash) {
	private static Logger LOGGER;
	public static WorldDownload parse(String json) { throw new UnsupportedOperationException(); }
}
