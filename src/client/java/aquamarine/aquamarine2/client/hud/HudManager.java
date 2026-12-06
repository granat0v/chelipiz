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

    private static boolean isActive() {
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

    /** Draws every visible element in game. */
    public static void render(Canvas c, float scale, float dt) {
        HudFrame frame = frame(MinecraftClient.getInstance(), c, scale, dt, false);
        for (HudElement element : ELEMENTS) {
            element.layout(frame);
            boolean show = element.visible && element.hasContent(frame);
            float p = element.presence.update(dt, show ? 1f : 0f);
            place(element, frame, false);
            if (p > 0.004f) {
                c.pushAlpha(p);
                element.render(c, frame, element.drawX.get(), element.drawY.get());
                c.popAlpha();
            }
        }
    }

    /** Moves the smoothed position toward the stored one; snaps on first use. */
    static void place(HudElement element, HudFrame frame, boolean dragging) {
        float tx = element.targetX(frame.screenW);
        float ty = element.targetY(frame.screenH);
        if (Float.isNaN(element.drawX.get()) || Float.isNaN(element.drawY.get())) {
            element.drawX.snap(tx);
            element.drawY.snap(ty);
            return;
        }
        if (dragging) {
            element.drawX.snap(tx);
            element.drawY.snap(ty);
        } else {
            element.drawX.update(frame.dt, tx);
            element.drawY.update(frame.dt, ty);
        }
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
            element.visible = !o.has("visible") || o.get("visible").getAsBoolean();
        }
    }

    public static JsonObject toJson() {
        JsonObject root = new JsonObject();
        for (HudElement element : ELEMENTS) {
            JsonObject o = new JsonObject();
            o.addProperty("x", element.fx);
            o.addProperty("y", element.fy);
            o.addProperty("visible", element.visible);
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
