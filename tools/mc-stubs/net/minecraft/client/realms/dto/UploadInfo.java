package net.minecraft.client.realms.dto;

import com.google.common.annotations.VisibleForTesting;
import com.google.gson.JsonObject;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.realms.util.JsonUtils;
import net.minecraft.util.LenientJsonParser;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public record UploadInfo(boolean worldClosed, String token, URI uploadEndpoint) {
	private static Logger LOGGER;
	private static String HTTP_PROTOCOL;
	private static int DEFAULT_PORT;
	private static int NO_PORT;
	private static Pattern PROTOCOL_PATTERN;
	public static UploadInfo parse(String json) { throw new UnsupportedOperationException(); }
	public static URI getUrl(String url, int port) { throw new UnsupportedOperationException(); }
	private static int getPort(int explicitPort, int urlPort) { throw new UnsupportedOperationException(); }
	private static String getUrlWithProtocol(String url, Matcher matcher) { throw new UnsupportedOperationException(); }
	public static String createRequestContent(String token) { throw new UnsupportedOperationException(); }
}
