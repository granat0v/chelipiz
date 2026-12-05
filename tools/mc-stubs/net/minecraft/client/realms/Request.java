package net.minecraft.client.realms;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.realms.exception.RealmsHttpException;
import org.jspecify.annotations.Nullable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public abstract class Request<T> {
	private static int READ_TIMEOUT_MS;
	private static int CONNECT_TIMEOUT_MS;
	private static int DEFAULT_RETRY_AFTER_SECONDS;
	private static int DRAIN_BUFFER_SIZE;
	private static int HTTP_ERROR_THRESHOLD;
	private static String HEADER_COOKIE;
	private static String HEADER_IS_PRERELEASE;
	private static String HEADER_RETRY_AFTER;
	protected HttpURLConnection connection;
	protected String url;
	private boolean connected;
	public Request(String url, int connectTimeout, int readTimeout) { throw new UnsupportedOperationException(); }
	public void cookie(String key, String value) { throw new UnsupportedOperationException(); }
	public static void cookie(HttpURLConnection connection, String key, String value) { throw new UnsupportedOperationException(); }
	public void prerelease(boolean prerelease) { throw new UnsupportedOperationException(); }
	public int getRetryAfterHeader() { throw new UnsupportedOperationException(); }
	public static int getRetryAfterHeader(HttpURLConnection connection) { throw new UnsupportedOperationException(); }
	public int responseCode() { throw new UnsupportedOperationException(); }
	public String text() { throw new UnsupportedOperationException(); }
	private String read(InputStream in) throws IOException { throw new UnsupportedOperationException(); }
	private void dispose() { throw new UnsupportedOperationException(); }
	protected T connect() { throw new UnsupportedOperationException(); }
	protected abstract T doConnect();
	public static Request<?> get(String url) { throw new UnsupportedOperationException(); }
	public static Request<?> get(String url, int connectTimeoutMillis, int readTimeoutMillis) { throw new UnsupportedOperationException(); }
	public static Request<?> post(String uri, String content) { throw new UnsupportedOperationException(); }
	public static Request<?> post(String uri, String content, int connectTimeoutMillis, int readTimeoutMillis) { throw new UnsupportedOperationException(); }
	public static Request<?> delete(String url) { throw new UnsupportedOperationException(); }
	public static Request<?> put(String url, String content) { throw new UnsupportedOperationException(); }
	public static Request<?> put(String url, String content, int connectTimeoutMillis, int readTimeoutMillis) { throw new UnsupportedOperationException(); }
	public String getHeader(String header) { throw new UnsupportedOperationException(); }
	public static String getHeader(HttpURLConnection connection, String header) { throw new UnsupportedOperationException(); }
	public static class Delete extends Request<Request.Delete> {
		public Delete(String url, int connectTimeout, int readTimeout) { throw new UnsupportedOperationException(); }
		public Request.Delete doConnect() { throw new UnsupportedOperationException(); }
		public Delete() {}
	}
	public static class Get extends Request<Request.Get> {
		public Get(String url, int connectTimeout, int readTimeout) { throw new UnsupportedOperationException(); }
		public Request.Get doConnect() { throw new UnsupportedOperationException(); }
		public Get() {}
	}
	public static class Post extends Request<Request.Post> {
		private String content;
		public Post(String uri, String content, int connectTimeout, int readTimeout) { throw new UnsupportedOperationException(); }
		public Request.Post doConnect() { throw new UnsupportedOperationException(); }
		public Post() {}
	}
	public static class Put extends Request<Request.Put> {
		private String content;
		public Put(String uri, String content, int connectTimeout, int readTimeout) { throw new UnsupportedOperationException(); }
		public Request.Put doConnect() { throw new UnsupportedOperationException(); }
		public Put() {}
	}
	public Request() {}
}
