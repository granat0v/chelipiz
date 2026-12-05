package net.minecraft.server.filter;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.microsoft.aad.msal4j.*;
import com.microsoft.aad.msal4j.ConfidentialClientApplication.Builder;
import net.minecraft.util.JsonHelper;
import org.jspecify.annotations.Nullable;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ExecutorService;

public class V1TextFilterer extends AbstractTextFilterer {
	private ConfidentialClientApplication application;
	private ClientCredentialParameters credentialParameters;
	private Set<String> fullyFilteredEvents;
	private int readTimeoutMs;
	public V1TextFilterer(URL url, AbstractTextFilterer.MessageEncoder messageEncoder, AbstractTextFilterer.HashIgnorer hashIgnorer, ExecutorService threadPool, ConfidentialClientApplication application, ClientCredentialParameters credentialParameters, Set<String> fullyFilteredEvents, int readTimeoutMs) { throw new UnsupportedOperationException(); }
	public static AbstractTextFilterer load(String config) { throw new UnsupportedOperationException(); }
	private IAuthenticationResult getAuthToken() { throw new UnsupportedOperationException(); }
	protected void addAuthentication(HttpURLConnection connection) { throw new UnsupportedOperationException(); }
	protected FilteredMessage filter(String raw, AbstractTextFilterer.HashIgnorer hashIgnorer, JsonObject response) { throw new UnsupportedOperationException(); }
	protected int getReadTimeout() { throw new UnsupportedOperationException(); }
	public V1TextFilterer() {}
}
