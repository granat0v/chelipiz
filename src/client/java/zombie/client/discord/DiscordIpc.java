package zombie.client.discord;

import com.google.gson.JsonObject;
import net.minecraft.client.MinecraftClient;

import java.io.IOException;
import java.net.StandardProtocolFamily;
import java.net.UnixDomainSocketAddress;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.channels.SocketChannel;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.Locale;
import java.util.UUID;

/**
 * Discord Rich Presence over the local IPC pipe/socket, connected once at game start.
 * Best effort and silent: without Discord running, or without an app id
 * ({@code -Dzombie.discord.appid=...} from discord.dev), nothing happens.
 */
public final class DiscordIpc {
    private static final String APP_ID = System.getProperty("zombie.discord.appid", "").trim();
    private static final Object WRITE_LOCK = new Object();

    private static volatile boolean running;
    private static volatile boolean connected;
    private static volatile FileChannel pipe;
    private static volatile SocketChannel sock;
    private static long startedAt;
    private static String lastState = "";
    private static String lastDetails = "";

    private DiscordIpc() {
    }

    public static void start() {
        if (APP_ID.isEmpty() || running) {
            return;
        }
        running = true;
        startedAt = System.currentTimeMillis() / 1000L;
        Thread t = new Thread(DiscordIpc::loop, "Zombie-DiscordIPC");
        t.setDaemon(true);
        t.start();
    }

    public static void tick(MinecraftClient client) {
        if (!running || !connected || client == null) {
            return;
        }
        String name = client.getSession() != null ? client.getSession().getUsername() : "";
        String state = client.world != null ? "В игре" : "В главном меню";
        if (!state.equals(lastState) || !name.equals(lastDetails)) {
            sendActivity(name, state);
        }
    }

    private static void loop() {
        while (running) {
            try {
                if (connect()) {
                    connected = true;
                    lastState = "";
                    lastDetails = "";
                    sendActivity("", "В главном меню");
                    ByteBuffer buf = ByteBuffer.allocate(8192);
                    while (connected && readMore(buf) >= 0) {
                        // Discord frames are discarded; we only keep the pipe alive.
                    }
                }
            } catch (Throwable ignored) {
            } finally {
                connected = false;
                closeQuietly();
            }
            try {
                Thread.sleep(15000L);
            } catch (InterruptedException e) {
                return;
            }
        }
    }

    private static boolean connect() throws IOException {
        String os = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
        if (os.contains("win")) {
            for (int i = 0; i < 4 && pipe == null; i++) {
                try {
                    pipe = FileChannel.open(Paths.get("\\\\.\\pipe\\discord-ipc-" + i),
                            StandardOpenOption.READ, StandardOpenOption.WRITE);
                } catch (Throwable ignored) {
                }
            }
            if (pipe == null) {
                return false;
            }
        } else {
            String dir = System.getenv("XDG_RUNTIME_DIR");
            String[] bases = {dir != null ? dir : "/tmp", "/tmp", System.getProperty("java.io.tmpdir")};
            outer:
            for (String base : bases) {
                for (int i = 0; i < 4; i++) {
                    try {
                        Path p = Paths.get(base, "discord-ipc-" + i);
                        sock = SocketChannel.open(StandardProtocolFamily.UNIX);
                        sock.connect(UnixDomainSocketAddress.of(p));
                        break outer;
                    } catch (Throwable ignored) {
                        closeQuietly();
                    }
                }
            }
            if (sock == null) {
                return false;
            }
        }
        sendFrame(0, "{\"v\":1,\"client_id\":\"" + APP_ID + "\"}");
        return true;
    }

    private static void sendActivity(String details, String state) {
        lastDetails = details;
        lastState = state;
        JsonObject activity = new JsonObject();
        if (!details.isEmpty()) {
            activity.addProperty("details", details);
        }
        activity.addProperty("state", state);
        JsonObject ts = new JsonObject();
        ts.addProperty("start", startedAt);
        activity.add("timestamps", ts);
        activity.addProperty("instance", false);
        JsonObject args = new JsonObject();
        args.addProperty("pid", ProcessHandle.current().pid());
        args.add("activity", activity);
        JsonObject root = new JsonObject();
        root.addProperty("cmd", "SET_ACTIVITY");
        root.add("args", args);
        root.addProperty("nonce", UUID.randomUUID().toString());
        try {
            sendFrame(1, root.toString());
        } catch (Throwable ignored) {
        }
    }

    private static void sendFrame(int op, String json) throws IOException {
        byte[] payload = json.getBytes(StandardCharsets.UTF_8);
        ByteBuffer buf = ByteBuffer.allocate(8 + payload.length).order(ByteOrder.LITTLE_ENDIAN);
        buf.putInt(op);
        buf.putInt(payload.length);
        buf.put(payload);
        buf.flip();
        synchronized (WRITE_LOCK) {
            if (pipe != null) {
                while (buf.hasRemaining()) {
                    pipe.write(buf);
                }
            } else if (sock != null) {
                while (buf.hasRemaining()) {
                    sock.write(buf);
                }
            }
        }
    }

    private static int readMore(ByteBuffer buf) throws IOException {
        buf.clear();
        if (pipe != null) {
            return pipe.read(buf);
        }
        if (sock != null) {
            return sock.read(buf);
        }
        return -1;
    }

    private static void closeQuietly() {
        try {
            if (pipe != null) {
                pipe.close();
            }
        } catch (Throwable ignored) {
        }
        try {
            if (sock != null) {
                sock.close();
            }
        } catch (Throwable ignored) {
        }
        pipe = null;
        sock = null;
    }
}
