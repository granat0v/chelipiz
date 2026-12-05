package net.minecraft.server.filter;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.mojang.authlib.GameProfile;
import net.minecraft.network.message.FilterMask;
import net.minecraft.util.JsonHelper;
import org.jspecify.annotations.Nullable;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

public class V0TextFilterer extends AbstractTextFilterer {
	private static String LEGACY_CHAT_ENDPOINT;
	public URL joinEndpoint;
	public V0TextFilterer.ProfileEncoder joinEncoder;
	public URL leaveEndpoint;
	public V0TextFilterer.ProfileEncoder leaveEncoder;
	private String encodedApiKey;
	public V0TextFilterer(URL chatEndpoint, AbstractTextFilterer.MessageEncoder messageEncoder, URL joinEndpoint, V0TextFilterer.ProfileEncoder joinEncoder, URL leaveEndpoint, V0TextFilterer.ProfileEncoder leaveEncoder, String encodedApiKey, AbstractTextFilterer.HashIgnorer ignorer, ExecutorService threadPool) { throw new UnsupportedOperationException(); }
	public static AbstractTextFilterer load(String config) { throw new UnsupportedOperationException(); }
	public TextStream createFilterer(GameProfile profile) { throw new UnsupportedOperationException(); }
	void sendJoinOrLeaveRequest(GameProfile gameProfile, URL endpoint, V0TextFilterer.ProfileEncoder profileEncoder, Executor executor) { throw new UnsupportedOperationException(); }
	private void sendRequest(JsonObject payload, URL endpoint) throws IOException { throw new UnsupportedOperationException(); }
	protected void addAuthentication(HttpURLConnection connection) { throw new UnsupportedOperationException(); }
	protected FilteredMessage filter(String raw, AbstractTextFilterer.HashIgnorer hashIgnorer, JsonObject response) { throw new UnsupportedOperationException(); }
	interface ProfileEncoder {
		JsonObject encode(GameProfile gameProfile);
	}
	public V0TextFilterer() {}
}
