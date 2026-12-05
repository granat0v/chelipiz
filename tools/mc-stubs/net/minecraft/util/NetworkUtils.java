package net.minecraft.util;

import com.google.common.hash.Funnels;
import com.google.common.hash.HashCode;
import com.google.common.hash.HashFunction;
import com.google.common.hash.Hasher;
import com.mojang.logging.LogUtils;
import net.minecraft.util.path.PathUtil;
import org.apache.commons.io.IOUtils;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UncheckedIOException;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.ServerSocket;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.FileTime;
import java.time.Instant;
import java.util.Map;
import java.util.OptionalLong;

public class NetworkUtils {
	private static Logger LOGGER;
	private static int READ_BUFFER_SIZE;
	private static int FALLBACK_PORT;
	private static int PORT_MIN;
	private static int PORT_MAX;
	public NetworkUtils() { throw new UnsupportedOperationException(); }
	public static Path download(Path path, URL url, Map<String, String> headers, HashFunction hashFunction, HashCode hashCode, int maxBytes, Proxy proxy, DownloadListener listener) { throw new UnsupportedOperationException(); }
	private static void updateModificationTime(Path path) { throw new UnsupportedOperationException(); }
	private static HashCode hash(Path path, HashFunction hashFunction) throws IOException { throw new UnsupportedOperationException(); }
	private static boolean validateHash(Path path, HashFunction hashFunction, HashCode expected) throws IOException { throw new UnsupportedOperationException(); }
	private static Path resolve(Path directory, HashCode hashCode) { throw new UnsupportedOperationException(); }
	private static HashCode write(HashFunction hashFunction, int maxBytes, DownloadListener listener, InputStream stream, Path path) throws IOException { throw new UnsupportedOperationException(); }
	public static int findLocalPort() { throw new UnsupportedOperationException(); }
	public static boolean isPortAvailable(int port) { throw new UnsupportedOperationException(); }
	public interface DownloadListener {
		void onStart();
		void onContentLength(OptionalLong contentLength);
		void onProgress(long writtenBytes);
		void onFinish(boolean success);
	}
}
