package net.minecraft.server.filter;

import com.google.common.collect.ImmutableList;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.internal.Streams;
import com.google.gson.stream.JsonWriter;
import com.mojang.authlib.GameProfile;
import com.mojang.logging.LogUtils;
import net.minecraft.SharedConstants;
import net.minecraft.network.message.FilterMask;
import net.minecraft.server.dedicated.ServerPropertiesHandler;
import net.minecraft.util.JsonHelper;
import net.minecraft.util.LenientJsonParser;
import net.minecraft.util.StringHelper;
import net.minecraft.util.Util;
import net.minecraft.util.thread.SimpleConsecutiveExecutor;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class AbstractTextFilterer implements AutoCloseable {
	private static int READ_TIMEOUT_MS;
	private static int CONNECT_TIMEOUT_MS;
	private static int HTTP_NO_CONTENT;
	private static int HTTP_SUCCESS_MIN;
	private static int HTTP_SUCCESS_MAX;
	protected static Logger LOGGER;
	private static AtomicInteger WORKER_ID;
	private static ThreadFactory THREAD_FACTORY;
	private URL url;
	private AbstractTextFilterer.MessageEncoder messageEncoder;
	public AbstractTextFilterer.HashIgnorer hashIgnorer;
	public ExecutorService threadPool;
	protected static ExecutorService newThreadPool(int threadCount) { throw new UnsupportedOperationException(); }
	public AbstractTextFilterer(URL url, AbstractTextFilterer.MessageEncoder messageEncoder, AbstractTextFilterer.HashIgnorer hashIgnorer, ExecutorService threadPool) { throw new UnsupportedOperationException(); }
	protected static URL resolveEndpoint(URI uri, JsonObject endpoints, String key, String defaultPath) throws MalformedURLException { throw new UnsupportedOperationException(); }
	protected static String getEndpointPath(JsonObject endpoints, String key, String defaultPath) { throw new UnsupportedOperationException(); }
	public static AbstractTextFilterer createTextFilter(ServerPropertiesHandler properties) { throw new UnsupportedOperationException(); }
	protected CompletableFuture<FilteredMessage> filter(GameProfile profile, String raw, AbstractTextFilterer.HashIgnorer hashIgnorer, Executor executor) { throw new UnsupportedOperationException(); }
	protected abstract FilteredMessage filter(String raw, AbstractTextFilterer.HashIgnorer hashIgnorer, JsonObject response);
	protected FilterMask createFilterMask(String raw, JsonArray redactedTextIndex, AbstractTextFilterer.HashIgnorer hashIgnorer) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	protected void discardRestOfInput(InputStream stream) throws IOException { throw new UnsupportedOperationException(); }
	private JsonObject request(JsonObject requestBody, URL endpoint) throws IOException { throw new UnsupportedOperationException(); }
	protected HttpURLConnection openConnection(JsonObject requestBody, URL endpoint) throws IOException { throw new UnsupportedOperationException(); }
	protected abstract void addAuthentication(HttpURLConnection connection);
	protected int getReadTimeout() { throw new UnsupportedOperationException(); }
	protected HttpURLConnection openConnection(URL endpoint) throws IOException { throw new UnsupportedOperationException(); }
	public TextStream createFilterer(GameProfile profile) { throw new UnsupportedOperationException(); }
	protected static class FailedHttpRequestException extends RuntimeException {
		public FailedHttpRequestException(String message) { throw new UnsupportedOperationException(); }
		public FailedHttpRequestException() {}
	}
	public interface HashIgnorer {
		public static final AbstractTextFilterer.HashIgnorer NEVER_IGNORE = null;
		public static final AbstractTextFilterer.HashIgnorer IGNORE_IF_MATCHES_ALL = null;
		static AbstractTextFilterer.HashIgnorer internalDropHashes(int hashesToDrop) { throw new UnsupportedOperationException(); }
		static AbstractTextFilterer.HashIgnorer dropHashes(int hashesToDrop) { throw new UnsupportedOperationException(); }
		boolean shouldIgnore(String hashes, int hashesSize);
	}
	protected interface MessageEncoder {
		JsonObject encode(GameProfile gameProfile, String message);
	}
	protected class StreamImpl implements TextStream {
		protected GameProfile gameProfile;
		protected Executor executor;
		public StreamImpl(GameProfile gameProfile) { throw new UnsupportedOperationException(); }
		public CompletableFuture<List<FilteredMessage>> filterTexts(List<String> texts) { throw new UnsupportedOperationException(); }
		public CompletableFuture<FilteredMessage> filterText(String text) { throw new UnsupportedOperationException(); }
		public StreamImpl() {}
	}
	public AbstractTextFilterer() {}
}
