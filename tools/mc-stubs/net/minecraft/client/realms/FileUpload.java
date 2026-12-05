package net.minecraft.client.realms;

import com.google.gson.JsonElement;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.realms.dto.UploadInfo;
import net.minecraft.client.realms.util.UploadProgress;
import net.minecraft.client.realms.util.UploadResult;
import net.minecraft.client.session.Session;
import net.minecraft.util.LenientJsonParser;
import net.minecraft.util.Util;
import org.apache.commons.io.input.CountingInputStream;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpRequest.BodyPublisher;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

public class FileUpload implements AutoCloseable {
	private static Logger LOGGER;
	private static int MAX_ATTEMPTS;
	private static long CONNECT_TIMEOUT_SECONDS;
	private static long REQUEST_TIMEOUT_MINUTES;
	private static int HTTP_UNAUTHORIZED;
	private static String UPLOAD_PATH;
	private static String CONTENT_TYPE_OCTET_STREAM;
	private File file;
	private long worldId;
	private int slotId;
	private UploadInfo uploadInfo;
	private String sessionId;
	private String username;
	private String clientVersion;
	private String worldVersion;
	private UploadProgress uploadStatus;
	private HttpClient httpClient;
	public FileUpload(File file, long worldId, int slotId, UploadInfo uploadInfo, Session session, String clientVersion, String worldVersion, UploadProgress uploadStatus) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public CompletableFuture<UploadResult> upload() { throw new UnsupportedOperationException(); }
	private CompletableFuture<UploadResult> requestUpload(int currentAttempt, long size) { throw new UnsupportedOperationException(); }
	private static BodyPublisher getPublisher(Supplier< InputStream> inputSupplier, long size) { throw new UnsupportedOperationException(); }
	private String getCookie() { throw new UnsupportedOperationException(); }
	private UploadResult handleResponse(HttpResponse<String> response) { throw new UnsupportedOperationException(); }
	private boolean shouldRetry(long retryDelaySeconds, int currentAttempt) { throw new UnsupportedOperationException(); }
	private long getRetryDelaySeconds(HttpResponse<?> response) { throw new UnsupportedOperationException(); }
	static class ProgressInputStream extends CountingInputStream {
		private UploadProgress progress;
		public ProgressInputStream(InputStream stream, UploadProgress progress) { throw new UnsupportedOperationException(); }
		protected void afterRead(int bytesRead) throws IOException { throw new UnsupportedOperationException(); }
		public ProgressInputStream() {}
	}
	public FileUpload() {}
}
