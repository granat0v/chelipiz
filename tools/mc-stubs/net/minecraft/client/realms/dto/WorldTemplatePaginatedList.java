package net.minecraft.client.realms.dto;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.realms.util.JsonUtils;
import net.minecraft.util.LenientJsonParser;
import org.slf4j.Logger;
import java.util.ArrayList;
import java.util.List;

public record WorldTemplatePaginatedList(List<WorldTemplate> templates, int page, int size, int total) {
	private static Logger LOGGER;
	public boolean isLastPage() { throw new UnsupportedOperationException(); }
	public static WorldTemplatePaginatedList parse(String json) { throw new UnsupportedOperationException(); }
}
