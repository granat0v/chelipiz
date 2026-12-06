package aquamarine.aquamarine2.client.media;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Asynchronous HTTP for the media features. Everything runs on a small pool of daemon threads with
 * short timeouts; callers get futures and never wait on the render or client thread.
 */
public final class Net {
    public static final String USER_AGENT = "Aquamarine/2 (Minecraft client mod; https://github.com/granat0v/aquamarine2)";
    private static final AtomicInteger THREADS = new AtomicInteger();
    private static final ExecutorService POOL = Executors.newFixedThreadPool(3, r -> {
        Thread t = new Thread(r, "Aquamarine net " + THREADS.incrementAndGet());
        t.setDaemon(true);
        return t;
    });
    private static final HttpClient CLIENT = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(5))
            .followRedirects(HttpClient.Redirect.NORMAL)
            .executor(POOL)
            .build();

    private Net() {
    }

    public static ExecutorService pool() {
        return POOL;
    }

    private static HttpRequest request(String url, String body, String... headers) {
        HttpRequest.Builder b = HttpRequest.newBuilder(URI.create(url))
                .timeout(Duration.ofSeconds(8))
                .header("User-Agent", USER_AGENT)
                .header("Accept-Language", "en-US,en;q=0.8,ru;q=0.6");
        for (int i = 0; i + 1 < headers.length; i += 2) {
            b.setHeader(headers[i], headers[i + 1]);
        }
        if (body != null) {
            b.POST(HttpRequest.BodyPublishers.ofString(body, StandardCharsets.UTF_8));
        } else {
            b.GET();
        }
        return b.build();
    }

    /** Body of a GET; the future completes with null on 404 and fails on other errors. */
    public static CompletableFuture<String> getString(String url, String... headers) {
        return send(request(url, null, headers));
    }

    /** POST of a form or JSON body; same result rules as {@link #getString}. */
    public static CompletableFuture<String> post(String url, String body, String... headers) {
        return send(request(url, body, headers));
    }

    private static CompletableFuture<String> send(HttpRequest request) {
        return CLIENT.sendAsync(request, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8))
                .thenApply(r -> {
                    if (r.statusCode() == 404) {
                        return null;
                    }
                    if (r.statusCode() / 100 != 2) {
                        throw new IllegalStateException("HTTP " + r.statusCode() + " for " + r.uri().getHost());
                    }
                    return r.body();
                });
    }

    public static CompletableFuture<byte[]> getBytes(String url) {
        return CLIENT.sendAsync(request(url, null), HttpResponse.BodyHandlers.ofByteArray())
                .thenApply(r -> {
                    if (r.statusCode() / 100 != 2) {
                        throw new IllegalStateException("HTTP " + r.statusCode());
                    }
                    return r.body();
                });
    }

    public static String encode(String s) {
        return URLEncoder.encode(s == null ? "" : s, StandardCharsets.UTF_8);
    }
}
