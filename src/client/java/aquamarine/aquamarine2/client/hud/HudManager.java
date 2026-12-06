package aquamarine.aquamarine2.client.hud;

import aquamarine.aquamarine2.client.hud.element.EffectsElement;
import aquamarine.aquamarine2.client.hud.element.InfoElement;
import aquamarine.aquamarine2.client.hud.element.IslandElement;
import aquamarine.aquamarine2.client.hud.element.ModuleListElement;
import aquamarine.aquamarine2.client.hud.element.NotificationsElement;
import aquamarine.aquamarine2.client.hud.element.ScoreboardElement;
import aquamarine.aquamarine2.client.module.ModuleManager;
import aquamarine.aquamarine2.client.module.impl.HudModule;
import aquamarine.aquamarine2.client.render.Canvas;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.util.Window;
import aquamarine.aquamarine2.client.module.setting.Setting;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/** Owns the HUD elements, their saved layout and the per-frame rendering outside of the editor. */
public final class HudManager {
    private static final Logger LOG = LoggerFactory.getLogger("aquamarine2/hud");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    public static final IslandElement ISLAND = new IslandElement();
    public static final NotificationsElement NOTIFICATIONS = new NotificationsElement();
    public static final InfoElement INFO = new InfoElement();
    public static final ScoreboardElement SCOREBOARD = new ScoreboardElement();
    public static final ModuleListElement MODULES = new ModuleListElement();
    public static final EffectsElement EFFECTS = new EffectsElement();

    private static final List<HudElement> ELEMENTS = List.of(ISLAND, MODULES, EFFECTS, SCOREBOARD, INFO, NOTIFICATIONS);
    private static final HudFrame FRAME = new HudFrame();

    private HudManager() {
    }

    public static List<HudElement> elements() {
        return ELEMENTS;
    }

    /**
     * True while the HUD is on: the vanilla sidebar is replaced by ours, and hiding our block
     * in the editor hides the sidebar completely instead of bringing the vanilla one back.
     */
    public static boolean replacesScoreboard() {
        return isActive();
    }

    /** Same rule for the vanilla effect icons. */
    public static boolean replacesEffects() {
        return isActive();
    }

    public static boolean isActive() {
        return ModuleManager.get(HudModule.class).isEnabled();
    }

    /** Whether the in-game HUD should be drawn this frame (no vanilla screen covers the world). */
    public static boolean shouldRender(MinecraftClient client) {
        if (client.player == null || client.world == null || client.options.hudHidden || !isActive()) {
            return false;
        }
        return client.currentScreen == null || client.currentScreen instanceof ChatScreen
                || client.currentScreen instanceof aquamarine.aquamarine2.client.ui.clickgui.ClickGuiScreen;
    }

    static HudFrame frame(MinecraftClient client, Canvas c, float scale, float dt, boolean editing) {
        FRAME.client = client;
        FRAME.player = client.player;
        FRAME.settings = ModuleManager.get(HudModule.class);
        FRAME.screenW = c.width() / scale;
        FRAME.screenH = c.height() / scale;
        FRAME.dt = dt;
        FRAME.editing = editing;
        return FRAME;
    }

    /** Draws every visible element in game; while the chat is open the layout can be edited too. */
    public static void render(Canvas c, float scale, float dt) {
        MinecraftClient client = MinecraftClient.getInstance();
        HudFrame frame = frame(client, c, scale, dt, false);
        boolean chat = client.currentScreen instanceof ChatScreen;
        boolean editing = chat && HudEditor.chatEnabled();
        if (chatWasOpen && !chat) {
            HudEditor.CHAT.reset();
        }
        chatWasOpen = chat;
        List<float[]> areas = frame.settings.avoidChat.enabled() ? ChatArea.areas(client) : List.of();
        HudElement dragged = editing ? HudEditor.CHAT.dragging() : null;
        for (HudElement element : ELEMENTS) {
            prepare(element, frame);
            boolean show = element.visible() && element.hasContent(frame);
            float p = element.presence.update(dt, show ? 1f : 0f);
            place(element, frame, element == dragged ? List.of() : areas);
            if (p > 0.004f) {
                c.pushAlpha(p);
                element.draw(c, frame);
                c.popAlpha();
            }
        }
        if (editing) {
            Window window = client.getWindow();
            float mx = (float) (client.mouse.getX() * c.width() / Math.max(1, window.getWidth()) / scale);
            float my = (float) (client.mouse.getY() * c.height() / Math.max(1, window.getHeight()) / scale);
            HudEditor.CHAT.render(c, frame, mx, my, dt, 1f, false);
        }
    }

    private static boolean chatWasOpen;

    /** Per-frame work before layout: header intro state, scale animation and the layout itself. */
    static void prepare(HudElement element, HudFrame frame) {
        element.headerView.update(frame.dt, element.headerOn() && element.presence.get() > 0.05f);
        element.updateScale(frame.dt);
        element.layout(frame);
    }

    /**
     * Moves the spring position toward the stored one, lifted out of the chat areas; snaps on first
     * use so blocks do not fly in from the corner.
     */
    static void place(HudElement element, HudFrame frame, List<float[]> areas) {
        float tx = element.targetX(frame.screenW);
        float ty = element.targetY(frame.screenH);
        if (!areas.isEmpty()) {
            ty -= ChatArea.lift(areas, tx, ty, element.boxW(), element.boxH());
        }
        if (!element.placed) {
            element.placed = true;
            element.drawX.snap(tx);
            element.drawY.snap(ty);
            return;
        }
        element.drawX.target(tx);
        element.drawY.target(ty);
        element.drawX.update(frame.dt);
        element.drawY.update(frame.dt);
    }

    public static void tick(MinecraftClient client) {
        HudEvents.tick(client);
        for (HudElement element : ELEMENTS) {
            if (element instanceof Ticking ticking) {
                ticking.tick(client);
            }
        }
    }

    /** Elements that sample game state at tick rate (speed, averages). */
    public interface Ticking {
        void tick(MinecraftClient client);
    }

    // ------------------------------------------------------------------ persistence

    private static Path file() {
        return FabricLoader.getInstance().getConfigDir().resolve("aquamarine2").resolve("hud.json");
    }

    public static void load() {
        Path path = file();
        if (!Files.exists(path)) {
            return;
        }
        try {
            apply(JsonParser.parseString(Files.readString(path, StandardCharsets.UTF_8)).getAsJsonObject());
        } catch (RuntimeException | IOException e) {
            LOG.warn("Could not read HUD layout {}", path, e);
        }
    }

    /** Applies a saved layout to the elements present in it. */
    public static void apply(JsonObject root) {
        for (HudElement element : ELEMENTS) {
            if (!root.has(element.id())) {
                continue;
            }
            JsonObject o = root.getAsJsonObject(element.id());
            element.fx = clamp(o.get("x").getAsFloat());
            element.fy = clamp(o.get("y").getAsFloat());
            element.shown.set(!o.has("visible") || o.get("visible").getAsBoolean());
            if (o.has("settings")) {
                JsonObject settings = o.getAsJsonObject("settings");
                for (Setting<?> setting : element.settings()) {
                    if (settings.has(setting.name())) {
                        ModuleManager.read(setting, settings.get(setting.name()));
                    }
                }
            }
        }
    }

    public static JsonObject toJson() {
        JsonObject root = new JsonObject();
        for (HudElement element : ELEMENTS) {
            JsonObject o = new JsonObject();
            o.addProperty("x", element.fx);
            o.addProperty("y", element.fy);
            o.addProperty("visible", element.visible());
            JsonObject settings = new JsonObject();
            for (Setting<?> setting : element.settings()) {
                ModuleManager.write(settings, setting);
            }
            o.add("settings", settings);
            root.add(element.id(), o);
        }
        return root;
    }

    public static void save() {
        JsonObject root = toJson();
        Path path = file();
        try {
            Files.createDirectories(path.getParent());
            Files.writeString(path, GSON.toJson(root), StandardCharsets.UTF_8);
        } catch (IOException e) {
            LOG.warn("Could not save HUD layout {}", path, e);
        }
    }

    public static void resetLayout() {
        for (HudElement element : ELEMENTS) {
            element.resetPosition();
        }
    }

    private static float clamp(float v) {
        return Float.isNaN(v) ? 0f : Math.max(0f, Math.min(1f, v));
    }
}
