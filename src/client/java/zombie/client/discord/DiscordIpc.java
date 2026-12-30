package zombie.client.discord;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.multiplayer.AddServerScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;

import java.io.IOException;
import java.net.StandardProtocolFamily;
import java.net.UnixDomainSocketAddress;
import java.net.URLEncoder;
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
 * Discord Rich Presence, following the ThunderHack-Recode DiscordRPC logic: the
 * player avatar rides in the small image as an external minotar helm URL with the
 * nickname as its hover text, the details line follows the current screen (menu
 * phrases, server address, singleplayer), and presence is refreshed every 2 s.
 * Transport is the local IPC pipe/socket instead of the native discord-rpc library;
 * external images are passed in the {@code mp:external/<app id>/<url>} form the SDK
 * would produce. Best effort and silent when Discord is not running.
 */
public final class DiscordIpc {
    // Discord application id (ThunderHack-Recode's, from their RPC module);
    // override with -Dzombie.discord.appid=<your app id>.
    private static final String APP_ID = System.getProperty("zombie.discord.appid", "1093053626198523935").trim();
    private static final String LARGE_IMAGE_URL = "https://i.imgur.com/yY0z2Uq.gif";
    private static final String REPO_URL = "https://github.com/granat0v/chelipiz";
    private static final String[] MENU_PHRASES = {
            "Parkour", "Reporting cheaters", "Touching grass", "Asking how to bind", "Reporting bugs", "Watching streams"
    };
    private static final Object WRITE_LOCK = new Object();

    private static volatile boolean running;
    private static volatile boolean connected;
    private static volatile FileChannel pipe;
    private static volatile SocketChannel sock;
    private static volatile String snapDetails = "";
    private static volatile String snapSmallText = "";
    private static volatile String snapAvatarUrl = "";
    private static volatile String snapDiscordName = "";
    private static volatile String snapDiscordId = "";
    private static volatile String snapDiscordAvatarUrl = "";
    private static long startedAt;
    private static long lastPhraseAt;
    private static int phraseIdx;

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

    /** Refreshes the presence snapshot from the client state; called every client tick. */
    public static void tick(MinecraftClient client) {
        if (!running || client == null) {
            return;
        }
        String name = "";
        try {
            if (client.getSession() != null) {
                name = client.getSession().getUsername();
            }
        } catch (Throwable ignored) {
        }
        if (name == null) {
            name = "";
        }
        snapDetails = computeDetails(client);
        snapSmallText = name.isEmpty() ? "" : "logged as - " + name;
        snapAvatarUrl = name.isEmpty() ? "" : "https://minotar.net/helm/" + name + "/100.png";
    }

    private static String computeDetails(MinecraftClient client) {
        try {
            if (client.currentScreen instanceof TitleScreen
                    || client.currentScreen instanceof MultiplayerScreen
                    || client.currentScreen instanceof AddServerScreen) {
                long now = System.currentTimeMillis();
                if (now - lastPhraseAt > 60_000L) {
                    lastPhraseAt = now;
                    phraseIdx = (int) (Math.random() * MENU_PHRASES.length);
                }
                return MENU_PHRASES[phraseIdx];
            }
            if (client.getCurrentServerEntry() != null) {
                return "Playing on " + client.getCurrentServerEntry().address;
            }
            if (client.isInSingleplayer()) {
                return "Playing singleplayer";
            }
        } catch (Throwable ignored) {
        }
        return "";
    }

    private static void loop() {
        while (running) {
            try {
                if (connect()) {
                    connected = true;
                    Thread reader = new Thread(DiscordIpc::readLoop, "Zombie-DiscordIPC-Reader");
                    reader.setDaemon(true);
                    reader.start();
                    while (connected) {
                        sendActivity();
                        Thread.sleep(2000L);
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

    private static void readLoop() {
        try {
            ByteBuffer header = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN);
            while (connected) {
                header.clear();
                if (!readExactly(header)) {
                    break;
                }
                header.flip();
                int op = header.getInt();
                int len = header.getInt();
                if (len < 0 || len > 1_048_576) {
                    break;
                }
                ByteBuffer payload = ByteBuffer.allocate(len);
                if (!readExactly(payload)) {
                    break;
                }
                if (op == 1 && len > 0) {
                    parseReady(new String(payload.array(), 0, len, StandardCharsets.UTF_8));
                }
            }
        } catch (Throwable ignored) {
        } finally {
            connected = false;
            closeQuietly();
        }
    }

    private static boolean readExactly(ByteBuffer buf) throws IOException {
        while (buf.hasRemaining()) {
            int n = pipe != null ? pipe.read(buf) : sock != null ? sock.read(buf) : -1;
            if (n < 0) {
                return false;
            }
        }
        return true;
    }

    /** The READY dispatch carries the signed-in Discord user: name, id and avatar hash. */
    private static void parseReady(String json) {
        try {
            JsonObject root = com.google.gson.JsonParser.parseString(json).getAsJsonObject();
            JsonObject data = root.has("data") && root.get("data").isJsonObject()
                    ? root.getAsJsonObject("data") : null;
            JsonObject user = data != null && data.has("user") && data.get("user").isJsonObject()
                    ? data.getAsJsonObject("user") : null;
            if (user == null) {
                return;
            }
            if (user.has("username")) {
                snapDiscordName = user.get("username").getAsString();
            }
            if (user.has("id")) {
                snapDiscordId = user.get("id").getAsString();
            }
            String avatar = user.has("avatar") && !user.get("avatar").isJsonNull()
                    ? user.get("avatar").getAsString() : "";
            if (!snapDiscordId.isEmpty() && !avatar.isEmpty()) {
                String ext = avatar.startsWith("a_") ? "gif" : "png";
                snapDiscordAvatarUrl = "https://cdn.discordapp.com/avatars/" + snapDiscordId
                        + "/" + avatar + "." + ext + "?size=128";
            } else {
                snapDiscordAvatarUrl = "";
            }
        } catch (Throwable ignored) {
        }
    }

    /** Discord username from the READY handshake, or "" while Discord is not connected. */
    public static String discordName() {
        return snapDiscordName == null ? "" : snapDiscordName;
    }

    /** Discord avatar CDN url (size 128), or "" when unavailable. */
    public static String discordAvatarUrl() {
        return snapDiscordAvatarUrl == null ? "" : snapDiscordAvatarUrl;
    }

    public static boolean isConnected() {
        return connected;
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

    private static String external(String url) {
        return "mp:external/" + APP_ID + "/" + URLEncoder.encode(url, StandardCharsets.UTF_8);
    }

    private static void sendActivity() {
        JsonObject activity = new JsonObject();
        String details = snapDetails;
        if (details != null && !details.isEmpty()) {
            activity.addProperty("details", details);
        }
        JsonObject assets = new JsonObject();
        assets.addProperty("large_image", external(LARGE_IMAGE_URL));
        assets.addProperty("large_text", "ZombieClient");
        String avatar = snapAvatarUrl;
        if (avatar != null && !avatar.isEmpty()) {
            assets.addProperty("small_image", external(avatar));
            String smallText = snapSmallText;
            if (smallText != null && !smallText.isEmpty()) {
                assets.addProperty("small_text", smallText);
            }
        }
        activity.add("assets", assets);
        JsonObject ts = new JsonObject();
        ts.addProperty("start", startedAt);
        activity.add("timestamps", ts);
        JsonArray buttons = new JsonArray();
        JsonObject button = new JsonObject();
        button.addProperty("label", "Download");
        button.addProperty("url", REPO_URL);
        buttons.add(button);
        activity.add("buttons", buttons);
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
