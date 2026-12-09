package aquamarine.aquamarine2.client.account;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import aquamarine.aquamarine2.mixin.client.MinecraftClientAccountAccessor;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.authlib.yggdrasil.ProfileResult;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.session.ProfileKeys;
import net.minecraft.client.session.Session;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ThreadLocalRandom;
import java.util.regex.Pattern;

/**
 * Offline (no licence check) accounts: a saved list of nicknames to play singleplayer and on servers with
 * {@code online-mode=false} under another name. The account the launcher started the game with is remembered, so it
 * is always one click away. Accounts are stored in {@code config/aquamarine2/accounts.json}.
 * <p>
 * Switching replaces the client session; the profile of the launcher account and its chat-signing keys are put aside
 * for offline names (they belong to another player) and come back with it.
 */
public final class AccountManager {
    public static final AccountManager INSTANCE = new AccountManager();
    private static final Logger LOGGER = LoggerFactory.getLogger("Aquamarine/Accounts");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
    private static final Pattern NAME = Pattern.compile("[A-Za-z0-9_]{3,16}");
    private static final String[] FIRST = {"Swift", "Silent", "Neon", "Lunar", "Frost", "Crimson", "Amber", "Shadow",
            "Pixel", "Cosmic", "Velvet", "Rapid", "Misty", "Golden", "Wild", "Quiet", "Ocean", "Ember", "Storm", "Aqua"};
    private static final String[] SECOND = {"Fox", "Otter", "Raven", "Wolf", "Lynx", "Koi", "Hawk", "Moth", "Panda",
            "Tiger", "Comet", "Drift", "Pulse", "Spark", "Wave", "Blade", "Echo", "Nova", "Reef", "Shark"};

    /** A saved offline account. */
    public record Account(String name, long added, long lastUsed) {
        public UUID uuid() {
            return offlineUuid(name);
        }
    }

    private final List<Account> accounts = new ArrayList<>();
    private boolean loaded;
    private Session original;
    private CompletableFuture<ProfileResult> originalProfile;
    private ProfileKeys originalKeys;
    /** Name of the offline account in use, or null while the launcher account is active. */
    private String active;
    /** Offline account chosen last time; it is put back on the next start. */
    private String remembered;

    private AccountManager() {
    }

    // ------------------------------------------------------------------ queries

    public List<Account> accounts() {
        ensureLoaded();
        return Collections.unmodifiableList(accounts);
    }

    /** The nickname the game currently plays as. */
    public String currentName() {
        Session session = MinecraftClient.getInstance().getSession();
        return session == null ? "" : session.getUsername();
    }

    /** Nickname of the account the launcher started the game with. */
    public String originalName() {
        captureOriginal();
        return original == null ? currentName() : original.getUsername();
    }

    public boolean originalActive() {
        return active == null;
    }

    public boolean isActive(String name) {
        return active != null && active.equalsIgnoreCase(name);
    }

    public static boolean validName(String name) {
        return name != null && NAME.matcher(name).matches();
    }

    /** The UUID Minecraft gives an offline player. */
    public static UUID offlineUuid(String name) {
        return UUID.nameUUIDFromBytes(("OfflinePlayer:" + name).getBytes(StandardCharsets.UTF_8));
    }

    public String randomName() {
        ThreadLocalRandom r = ThreadLocalRandom.current();
        for (int attempt = 0; attempt < 20; attempt++) {
            String name = FIRST[r.nextInt(FIRST.length)] + SECOND[r.nextInt(SECOND.length)] + r.nextInt(10, 1000);
            if (name.length() <= 16 && find(name) < 0) {
                return name;
            }
        }
        return "Player" + r.nextInt(1000, 100000);
    }

    // ------------------------------------------------------------------ changes

    /** Adds an offline account; false when the name is invalid or already saved. */
    public boolean add(String name) {
        ensureLoaded();
        if (!validName(name) || find(name) >= 0) {
            return false;
        }
        accounts.add(0, new Account(name, System.currentTimeMillis(), 0L));
        save();
        return true;
    }

    public void remove(String name) {
        ensureLoaded();
        int i = find(name);
        if (i < 0) {
            return;
        }
        if (isActive(name)) {
            restoreOriginal();
        }
        accounts.remove(i);
        save();
    }

    /** Plays as the offline account {@code name} from now on (takes effect for the next world or server). */
    public void login(String name) {
        ensureLoaded();
        if (!validName(name)) {
            return;
        }
        captureOriginal();
        MinecraftClient client = MinecraftClient.getInstance();
        MinecraftClientAccountAccessor access = (MinecraftClientAccountAccessor) client;
        Session session = new Session(name, offlineUuid(name), "0", Optional.empty(), Optional.empty());
        access.aquamarine$setSession(session);
        // the launcher profile and its chat keys belong to someone else now
        access.aquamarine$setGameProfileFuture(CompletableFuture.completedFuture(null));
        access.aquamarine$setProfileKeys(ProfileKeys.MISSING);
        active = name;
        remembered = name;
        int i = find(name);
        if (i >= 0) {
            Account a = accounts.get(i);
            accounts.set(i, new Account(a.name(), a.added(), System.currentTimeMillis()));
            save();
        }
        LOGGER.info("Playing as offline account {}", name);
    }

    /** Back to the account the launcher started the game with. */
    public void restoreOriginal() {
        if (active == null || original == null) {
            active = null;
            return;
        }
        MinecraftClientAccountAccessor access = (MinecraftClientAccountAccessor) MinecraftClient.getInstance();
        access.aquamarine$setSession(original);
        access.aquamarine$setGameProfileFuture(originalProfile);
        access.aquamarine$setProfileKeys(originalKeys);
        active = null;
        remembered = null;
        save();
        LOGGER.info("Back to the launcher account {}", original.getUsername());
    }

    // ------------------------------------------------------------------ storage

    private void captureOriginal() {
        if (original != null || active != null) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        MinecraftClientAccountAccessor access = (MinecraftClientAccountAccessor) client;
        original = client.getSession();
        originalProfile = access.aquamarine$getGameProfileFuture();
        originalKeys = access.aquamarine$getProfileKeys();
    }

    private int find(String name) {
        for (int i = 0; i < accounts.size(); i++) {
            if (accounts.get(i).name().equalsIgnoreCase(name)) {
                return i;
            }
        }
        return -1;
    }

    private Path file() {
        return FabricLoader.getInstance().getConfigDir().resolve("aquamarine2").resolve("accounts.json");
    }

    private void ensureLoaded() {
        if (loaded) {
            return;
        }
        loaded = true;
        Path path = file();
        if (!Files.isRegularFile(path)) {
            return;
        }
        try {
            JsonElement root = JsonParser.parseString(Files.readString(path, StandardCharsets.UTF_8));
            JsonArray list = root.isJsonObject() && root.getAsJsonObject().has("accounts")
                    ? root.getAsJsonObject().getAsJsonArray("accounts") : new JsonArray();
            for (JsonElement e : list) {
                if (!e.isJsonObject()) {
                    continue;
                }
                JsonObject o = e.getAsJsonObject();
                String name = o.has("name") ? o.get("name").getAsString() : "";
                if (validName(name) && find(name) < 0) {
                    accounts.add(new Account(name, o.has("added") ? o.get("added").getAsLong() : 0L,
                            o.has("lastUsed") ? o.get("lastUsed").getAsLong() : 0L));
                }
            }
            if (root.isJsonObject() && root.getAsJsonObject().has("active")) {
                String name = root.getAsJsonObject().get("active").getAsString();
                remembered = validName(name) ? name : null;
            }
        } catch (IOException | RuntimeException e) {
            LOGGER.warn("Could not read {}: {}", path, e.toString());
        }
    }

    /** Puts back the offline account that was in use when the game was closed (called once, at startup). */
    public void restoreRemembered() {
        ensureLoaded();
        if (remembered != null && active == null && find(remembered) >= 0) {
            login(remembered);
        }
    }

    private void save() {
        JsonArray list = new JsonArray();
        for (Account a : accounts) {
            JsonObject o = new JsonObject();
            o.addProperty("name", a.name());
            o.addProperty("added", a.added());
            o.addProperty("lastUsed", a.lastUsed());
            list.add(o);
        }
        JsonObject root = new JsonObject();
        root.addProperty("type", "offline");
        root.add("accounts", list);
        if (remembered != null) {
            root.addProperty("active", remembered);
        }
        Path path = file();
        try {
            Files.createDirectories(path.getParent());
            Files.writeString(path, GSON.toJson(root), StandardCharsets.UTF_8);
        } catch (IOException e) {
            LOGGER.warn("Could not save {}: {}", path, e.toString());
        }
    }
}
