package zombie.client.hud;

import zombie.client.hud.element.ArmorElement;
import zombie.client.hud.element.ChatElement;
import zombie.client.hud.element.CooldownsElement;
import zombie.client.hud.element.EffectsElement;
import zombie.client.hud.element.HotbarElement;
import zombie.client.hud.element.InventoryElement;
import zombie.client.hud.element.TargetHudElement;
import zombie.client.hud.element.WatermarkElement;
import zombie.client.hud.element.InfoElement;
import zombie.client.hud.element.IslandElement;
import zombie.client.hud.element.KeyBindsElement;
import zombie.client.hud.element.LyricsElement;
import zombie.client.hud.element.MediaPlayerElement;
import zombie.client.hud.element.ModuleListElement;
import zombie.client.hud.element.NotificationsElement;
import zombie.client.hud.element.ScoreboardElement;
import zombie.client.module.ModuleManager;
import zombie.client.module.impl.HudModule;
import zombie.client.render.Canvas;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.util.Window;
import net.minecraft.client.gui.DrawContext;
import zombie.client.render.AquaRenderer;
import zombie.client.module.setting.Setting;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/** Owns the HUD elements, their saved layout and the per-frame rendering outside of the editor. */
public final class HudManager {
    private static final Logger LOG = LoggerFactory.getLogger("zombie/hud");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    public static final IslandElement ISLAND = new IslandElement();
    public static final WatermarkElement WATERMARK = new WatermarkElement();
    public static final NotificationsElement NOTIFICATIONS = new NotificationsElement();
    public static final InfoElement INFO = new InfoElement();
    public static final ScoreboardElement SCOREBOARD = new ScoreboardElement();
    public static final ModuleListElement MODULES = new ModuleListElement();
    public static final EffectsElement EFFECTS = new EffectsElement();
    public static final ChatElement CHAT = new ChatElement();
    public static final HotbarElement HOTBAR = new HotbarElement();
    public static final TargetHudElement TARGET = new TargetHudElement();
    public static final CooldownsElement COOLDOWNS = new CooldownsElement();
    public static final ArmorElement ARMOR = new ArmorElement();
    public static final InventoryElement INVENTORY = new InventoryElement();
    public static final MediaPlayerElement MEDIA = new MediaPlayerElement();
    public static final LyricsElement LYRICS = new LyricsElement();
    public static final KeyBindsElement KEYBINDS = new KeyBindsElement();

    private static final List<HudElement> ELEMENTS = List.of(CHAT, HOTBAR, ISLAND, WATERMARK, MODULES, EFFECTS, SCOREBOARD, INFO,
            TARGET, COOLDOWNS, ARMOR, INVENTORY, MEDIA, LYRICS, KEYBINDS, NOTIFICATIONS);

    /** Top edge and width of our hotbar in GUI-scaled units, or -1 while it is not drawn. */
    private static float hotbarTop = -1f;
    private static float hotbarWidth;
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

    /** Our hotbar replaces the vanilla one while the HUD and the block are on. */
    public static boolean replacesHotbar() {
        return isActive() && HOTBAR.visible();
    }

    /** The island shows the boss bars instead of the vanilla ones. */
    public static boolean replacesBossBars() {
        return isActive() && ISLAND.visible() && ISLAND.showsBossBars();
    }

    /** Our chat replaces the vanilla chat lines while the HUD and the block are on. */
    public static boolean replacesChat() {
        return isActive() && CHAT.visible();
    }

    /**
     * Moves (and optionally scales) the vanilla hearts, hunger, armor, air, the experience bar, the
     * held item name and the action bar so they sit right above our hotbar instead of the vanilla one.
     */
    public static void fitStatusBars(DrawContext context) {
        if (!replacesHotbar() || hotbarTop < 0f || HOTBAR.barsMode().equals(HotbarElement.BARS_VANILLA)) {
            return;
        }
        float gh = context.getScaledWindowHeight();
        float cx = context.getScaledWindowWidth() * 0.5f;
        float s = 1f;
        if (HOTBAR.barsMode().equals(HotbarElement.BARS_FIT)) {
            s = Math.max(0.5f, Math.min(1.5f, hotbarWidth / 182f));
        }
        float base = gh - 22f;
        float top = hotbarTop - 1f;
        context.getMatrices().translate(cx - s * cx, top - s * base);
        context.getMatrices().scale(s, s);
    }

    public static boolean isActive() {
        return ModuleManager.get(HudModule.class).isEnabled();
    }

    /**
     * Whether the in-game HUD should be drawn this frame: like the vanilla HUD it stays under every
     * screen (the pause menu, inventories), which dim and blur it the same way.
     */
    public static boolean shouldRender(MinecraftClient client) {
        return client.player != null && client.world != null && !client.options.hudHidden && isActive();
    }

    private static boolean updated;
    private static long lastUpdate = -1L;

    /** The current frame state; valid after {@link #update}. */
    static HudFrame frame() {
        return FRAME;
    }

    /**
     * Runs at the end of the vanilla HUD pass: lays out and places every block, then lets blocks add
     * vanilla pieces (items, faces, models) on top of where their panels will be drawn.
     */
    public static void update(MinecraftClient client, DrawContext context) {
        overPending = false;
        if (!shouldRender(client)) {
            return;
        }
        long now = System.nanoTime();
        float dt = lastUpdate < 0L ? 0f : Math.min((now - lastUpdate) / 1.0e9f, 0.1f);
        lastUpdate = now;
        float scale = AquaRenderer.scaleNow();
        Window window = client.getWindow();
        // the layout editor lives in the open chat: blocks with nothing to show draw a sample there
        boolean editor = client.currentScreen instanceof ChatScreen && HudEditor.chatEnabled();
        FRAME.client = client;
        FRAME.player = client.player;
        FRAME.settings = ModuleManager.get(HudModule.class);
        FRAME.screenW = window.getFramebufferWidth() / scale;
        FRAME.screenH = window.getFramebufferHeight() / scale;
        FRAME.dt = dt;
        FRAME.editing = editor;

        boolean chat = client.currentScreen instanceof ChatScreen;
        FRAME.chatOpen = chat && HudEditor.chatEnabled();
        FRAME.mouseX = (float) (client.mouse.getX() * window.getFramebufferWidth() / Math.max(1, window.getWidth()) / scale);
        FRAME.mouseY = (float) (client.mouse.getY() * window.getFramebufferHeight() / Math.max(1, window.getHeight()) / scale);
        zombie.client.media.MediaArtwork.update();
        if (chatWasOpen && !chat) {
            HudEditor.CHAT.reset();
        }
        chatWasOpen = chat;
        List<float[]> areas = chat && FRAME.settings.avoidChat.enabled() ? ChatArea.areas(client) : List.of();
        HudElement dragged = chat ? HudEditor.CHAT.dragging() : null;
        List<float[]> inputOnly = areas.isEmpty() ? areas : areas.subList(0, 1);
        TAKEN.clear();
        for (HudElement element : ELEMENTS) {
            prepare(element, FRAME);
            boolean show = element.visible() && element.hasContent(FRAME);
            element.presence.update(dt, show ? 1f : 0f);
            place(element, FRAME, element == dragged ? List.of() : element == CHAT ? inputOnly : areas);
        }

        // vanilla pieces: local element units map to GUI-scaled units through g
        float g = (float) (scale / window.getScaleFactor());
        HudElement bar = HOTBAR;
        boolean hotbar = replacesHotbar() && bar.presence.get() > 0.5f;
        hotbarTop = hotbar ? bar.drawY.get() * g : -1f;
        hotbarWidth = bar.boxW() * g;
        for (HudElement element : ELEMENTS) {
            if (element.presence.get() > 0.5f && element.visible()) {
                element.vanilla(context, FRAME, g);
            }
        }
        updated = true;
        overPending = true;
    }

    /**
     * Whether there is a HUD to draw this frame. Not tied to {@link #update} having run in this very frame: a frame
     * where the vanilla HUD pass is skipped (or runs after us) keeps the last layout instead of dropping every panel,
     * which showed as the HUD blinking.
     */
    public static boolean shouldDraw(MinecraftClient client) {
        return updated || lastUpdate >= 0L && FRAME.player == client.player && shouldRender(client);
    }

    /**
     * Whether a shown block covers part of the rectangle (HUD canvas units). Pieces of the effects layer that the
     * vanilla pass draws (item icons, glyphs) would land on top of the block there, so they are left out.
     */
    public static boolean covers(float x, float y, float w, float h) {
        if (lastUpdate < 0L || !isActive()) {
            return false;
        }
        for (HudElement element : ELEMENTS) {
            if (element.presence.get() < 0.3f || !element.visible()) {
                continue;
            }
            float[] b = element.bounds();
            if (x < b[0] + b[2] && x + w > b[0] && y < b[1] + b[3] && y + h > b[1]) {
                return true;
            }
        }
        return false;
    }

    /** Draws the panels of every block; called before the vanilla GUI pass. */
    public static void render(Canvas c) {
        updated = false;
        for (HudElement element : ELEMENTS) {
            float p = element.presence.get();
            if (p > 0.004f) {
                c.pushAlpha(element.opacity());
                element.draw(c, FRAME);
                c.popAlpha();
            }
        }
        zombie.client.gps.Gps.draw(c, FRAME);
    }

    private static boolean overPending;

    /** Whether blocks have pieces to draw over the vanilla items this frame (also on our own UI layers such as ClickGui). */
    public static boolean hasOver(MinecraftClient client) {
        return (overPending || lastUpdate >= 0L && FRAME.player == client.player && shouldRender(client))
                && (client.currentScreen == null || client.currentScreen instanceof ChatScreen
                    || client.currentScreen instanceof zombie.client.render.UiLayer);
    }

    /** Draws what goes over the vanilla items; called after the GUI pass. */
    public static void renderOver(Canvas c) {
        overPending = false;
        for (HudElement element : ELEMENTS) {
            float p = element.presence.get();
            if (p > 0.004f && element.visible()) {
                c.pushAlpha(element.opacity());
                element.drawOver(c, FRAME);
                c.popAlpha();
            }
        }
    }

    /** Layout editing while the chat is open. */
    public static boolean hasOverlay(MinecraftClient client) {
        return client.currentScreen instanceof ChatScreen && HudEditor.chatEnabled() && shouldRender(client);
    }

    public static void renderOverlay(Canvas c, float mx, float my, float dt) {
        HudEditor.CHAT.render(c, FRAME, mx, my, dt, 1f, false);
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
        if (element == MEDIA && MEDIA.underIsland() && ISLAND.visible()) {
            float[] ib = ISLAND.bounds();
            tx = Math.max(HudElement.MARGIN, Math.min(frame.screenW - HudElement.MARGIN - element.boxW(),
                    ib[0] + (ib[2] - element.boxW()) * 0.5f));
            ty = Math.max(HudElement.MARGIN, Math.min(frame.screenH - HudElement.MARGIN - element.boxH(),
                    ib[1] + ib[3] + 4f));
        } else {
            if (!areas.isEmpty()) {
                ty -= ChatArea.lift(areas, tx, ty, element.boxW(), element.boxH());
            }
            float[] spot = avoid(element, frame, tx, ty);
            tx = spot[0];
            ty = spot[1];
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

    /** Boxes of the blocks already placed this frame (x, y, w, h), in priority order. */
    private static final List<float[]> TAKEN = new java.util.ArrayList<>();
    private static final float AVOID_GAP = 4f;

    /**
     * Keeps blocks from piling on top of each other: a block that would overlap one placed before it (a growing
     * module list running into the key binds, say) moves just past it - down when it lives in the upper half of
     * the screen, up in the lower half. When that side has no room, the other side is tried, and when neither
     * vertical side fits it steps beside the block in its way, toward the middle of the screen. It slides back
     * once there is room. The editor shows the true positions.
     */
    private static float[] avoid(HudElement element, HudFrame frame, float tx, float ty) {
        float w = element.boxW();
        float h = element.boxH();
        boolean solid = element.presence.get() > 0.5f && element != CHAT && element != HOTBAR && element != ISLAND
                && w > 1f && h > 1f;
        if (!solid) {
            return new float[]{tx, ty};
        }
        if (!frame.editing) {
            boolean down = ty + h * 0.5f < frame.screenH * 0.5f;
            float y = slide(tx, ty, w, h, down, frame.screenH);
            if (Float.isNaN(y)) {
                y = slide(tx, ty, w, h, !down, frame.screenH);
            }
            if (Float.isNaN(y)) {
                // no room above or below: beside the first block in the way, toward the middle
                boolean right = tx + w * 0.5f > frame.screenW * 0.5f;
                for (int pass = 0; pass < 4; pass++) {
                    float[] hit = firstOverlap(tx, ty, w, h);
                    if (hit == null) {
                        break;
                    }
                    tx = right ? hit[0] - w - AVOID_GAP : hit[0] + hit[2] + AVOID_GAP;
                }
                tx = Math.max(0f, Math.min(frame.screenW - w, tx));
                y = ty;
            }
            ty = Math.max(0f, Math.min(frame.screenH - h, y));
        }
        TAKEN.add(new float[]{tx, ty, w, h});
        return new float[]{tx, ty};
    }

    /** Moves the box past the blocks in its way in one direction; NaN when it would leave the screen. */
    private static float slide(float tx, float ty, float w, float h, boolean down, float screenH) {
        for (int pass = 0; pass < 6; pass++) {
            float[] r = firstOverlap(tx, ty, w, h);
            if (r == null) {
                return ty < -0.5f || ty + h > screenH + 0.5f ? Float.NaN : ty;
            }
            ty = down ? r[1] + r[3] + AVOID_GAP : r[1] - h - AVOID_GAP;
        }
        return Float.NaN;
    }

    private static float[] firstOverlap(float tx, float ty, float w, float h) {
        for (float[] r : TAKEN) {
            boolean overlapX = tx < r[0] + r[2] && tx + w > r[0];
            boolean overlapY = ty < r[1] + r[3] + AVOID_GAP && ty + h + AVOID_GAP > r[1];
            if (overlapX && overlapY) {
                return r;
            }
        }
        return null;
    }

    public static void tick(MinecraftClient client) {
        HudEvents.tick(client);
        zombie.client.media.MediaSession.tick();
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
        return FabricLoader.getInstance().getConfigDir().resolve("zombie").resolve("hud.json");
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
