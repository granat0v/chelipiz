package zombie.client.hud;

import zombie.client.module.setting.MultiSetting;
import zombie.client.render.Canvas;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.Icons;
import zombie.client.ui.Colors;
import zombie.client.ui.Odometer;
import zombie.client.ui.Theme;
import zombie.client.ui.anim.Anim;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.world.World;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Small live values shared by the info block and the island: FPS, ping, speed, position, heading,
 * clock and server. Each value sits in a cell as wide as the value itself (digits are tabular), so
 * there are no empty gaps; a cell grows smoothly at once when a value gets longer, and shrinks only
 * after the shorter value has held for a moment, so flickering values never make the layout breathe.
 */
public final class Readouts {
    public static final List<String> OPTIONS = List.of("FPS", "Пинг", "Скорость", "Координаты", "Координаты Ада",
            "Направление", "Часы", "Сервер");

    private static final java.util.Map<String, String> KEYS = java.util.Map.of("FPS", "fps", "Пинг", "ping",
            "Скорость", "speed", "Координаты", "xyz", "Координаты Ада", "nether", "Направление", "dir", "Часы", "clock",
            "Сервер", "server");

    /** Key of the item produced for a selection option, or null. */
    public static String keyOf(String option) {
        return KEYS.get(option);
    }

    /** Icon id drawn by hand: three rounded bars of a connection. */
    public static final int ICON_SIGNAL = -1;

    public static final float ICON = 8.4f;
    public static final float ICON_GAP = 4.0f;
    public static final float VALUE = 8.2f;
    public static final float UNIT = 6.9f;
    private static final float VALUE_GAP = 3.5f;
    private static final float UNIT_GAP = 2.0f;
    private static final float SHRINK_DELAY = 1.4f;
    private static final String[] DIRECTIONS = {"South", "West", "North", "East"};
    private static final String[] AXES = {"+Z", "-X", "-Z", "+X"};

    /**
     * One readout. {@code text} marks words, drawn without an odometer. {@code level} is the
     * connection quality (1..3) for the signal icon.
     */
    public record Item(String key, int icon, String label, String[] values, String unit, boolean text, int level) {
    }

    private final Map<String, Cell> cells = new HashMap<>();
    private final Map<String, Odometer> odometers = new HashMap<>();

    private final double[] speeds = new double[10];
    private int speedIndex;
    private double lastX = Double.NaN;
    private double lastZ;

    private static final class Cell {
        float target = -1f;
        float hold;
        final Anim width = new Anim(-1f, 14f);
    }

    // ------------------------------------------------------------------ sampling

    public void tick(MinecraftClient client) {
        ClientPlayerEntity player = client.player;
        if (player == null) {
            lastX = Double.NaN;
            return;
        }
        if (!Double.isNaN(lastX)) {
            double dx = player.getX() - lastX;
            double dz = player.getZ() - lastZ;
            speeds[speedIndex] = Math.sqrt(dx * dx + dz * dz) * 20.0;
            speedIndex = (speedIndex + 1) % speeds.length;
        }
        lastX = player.getX();
        lastZ = player.getZ();
    }

    private double speed() {
        double sum = 0;
        for (double s : speeds) {
            sum += s;
        }
        return sum / speeds.length;
    }

    /** Current items for the selection, in the order of {@link #OPTIONS}. */
    public List<Item> collect(HudFrame frame, MultiSetting selection) {
        List<Item> items = new ArrayList<>();
        MinecraftClient client = frame.client;
        ClientPlayerEntity player = frame.player;
        if (selection.has("FPS")) {
            items.add(new Item("fps", Icons.GAUGE, "FPS", new String[]{String.valueOf(client.getCurrentFps())}, "fps", false, 0));
        }
        if (selection.has("Пинг")) {
            int ping = 0;
            if (player != null && client.getNetworkHandler() != null) {
                PlayerListEntry entry = client.getNetworkHandler().getPlayerListEntry(player.getUuid());
                ping = entry == null ? 0 : entry.getLatency();
            }
            int level = ping < 90 ? 3 : ping < 200 ? 2 : 1;
            items.add(new Item("ping", ICON_SIGNAL, "Ping", new String[]{String.valueOf(ping)}, "ms", false, level));
        }
        if (selection.has("Скорость")) {
            items.add(new Item("speed", Icons.FOOT, "Speed", new String[]{String.format(Locale.ROOT, "%.1f", speed())},
                    "bps", false, 0));
        }
        if (player != null) {
            boolean nether = client.world != null && client.world.getRegistryKey() == World.NETHER;
            if (selection.has("Координаты")) {
                items.add(coords("xyz", Icons.LOCATION, nether ? "Nether" : "World", player.getX(), player.getY(), player.getZ()));
            }
            if (selection.has("Координаты Ада") && client.world != null
                    && (nether || client.world.getRegistryKey() == World.OVERWORLD)) {
                double k = nether ? 8.0 : 0.125;
                items.add(coords("nether", Icons.FIRE, nether ? "World" : "Nether", player.getX() * k, player.getY(), player.getZ() * k));
            }
            if (selection.has("Направление")) {
                int q = Math.floorMod(Math.round(player.getYaw() / 90f), 4);
                items.add(new Item("dir", Icons.COMPASS, "Facing", new String[]{DIRECTIONS[q], AXES[q]}, "", true, 0));
            }
        }
        if (selection.has("Часы")) {
            LocalTime now = LocalTime.now();
            items.add(new Item("clock", Icons.CLOCK, "Time",
                    new String[]{String.format(Locale.ROOT, "%02d:%02d", now.getHour(), now.getMinute())}, "", false, 0));
        }
        if (selection.has("Сервер")) {
            items.add(new Item("server", Icons.SERVER, "Server", new String[]{serverName(client)}, "", true, 0));
        }
        return items;
    }

    private static String serverName(MinecraftClient client) {
        if (client.isInSingleplayer()) {
            return "Singleplayer";
        }
        ServerInfo info = client.getCurrentServerEntry();
        if (info == null) {
            return "No server";
        }
        String address = info.address;
        if (address.endsWith(":25565")) {
            address = address.substring(0, address.length() - 6);
        }
        return address.toLowerCase(Locale.ROOT);
    }

    private static Item coords(String key, int icon, String label, double x, double y, double z) {
        return new Item(key, icon, label, new String[]{String.valueOf((int) Math.floor(x)),
                String.valueOf((int) Math.floor(y)), String.valueOf((int) Math.floor(z))}, "", false, 0);
    }

    // ------------------------------------------------------------------ measuring

    /** Advances the cell animations; call once per frame before measuring. */
    public void update(List<Item> items, float dt) {
        for (Item item : items) {
            for (int i = 0; i < item.values.length; i++) {
                Cell cell = cells.computeIfAbsent(item.key + i, k -> new Cell());
                float need = Fonts.TEXT_BOLD.width(item.values[i], VALUE);
                if (cell.target < 0f || need > cell.target) {
                    cell.target = need;
                    cell.hold = 0f;
                } else if (need < cell.target - 0.01f) {
                    cell.hold += dt;
                    if (cell.hold > SHRINK_DELAY) {
                        cell.target = need;
                        cell.hold = 0f;
                    }
                } else {
                    cell.hold = 0f;
                }
                if (cell.width.get() < 0f) {
                    cell.width.snap(cell.target);
                }
                cell.width.update(dt, cell.target);
            }
        }
    }

    private float cell(Item item, int i) {
        Cell cell = cells.get(item.key + i);
        return cell == null || cell.width.get() < 0f ? Fonts.TEXT_BOLD.width(item.values[i], VALUE) : cell.width.get();
    }

    /** Width of the values and the unit, without the icon. */
    public float valuesWidth(Item item) {
        float w = 0f;
        for (int i = 0; i < item.values.length; i++) {
            w += cell(item, i) + (i > 0 ? VALUE_GAP : 0f);
        }
        if (!item.unit.isEmpty()) {
            w += UNIT_GAP + Fonts.TEXT.width(item.unit, UNIT);
        }
        return w;
    }

    /** Icon, gap and values. */
    public float itemWidth(Item item) {
        return ICON + ICON_GAP + valuesWidth(item);
    }

    /** Width of a row of items with dividers of {@code gap} on each side. */
    public float rowWidth(List<Item> items, float gap) {
        float w = 0f;
        for (int i = 0; i < items.size(); i++) {
            w += itemWidth(items.get(i)) + (i > 0 ? gap * 2f + 1f : 0f);
        }
        return w;
    }

    // ------------------------------------------------------------------ drawing

    /** Draws items left to right from {@code left}, separated by hairlines. Returns the right edge. */
    public float drawRow(Canvas c, List<Item> items, float left, float cy, float gap, float dt) {
        float px = left;
        for (int i = 0; i < items.size(); i++) {
            Item item = items.get(i);
            if (i > 0) {
                px += gap;
                c.rect(px, cy - 4.5f, 1f, 9f, 0.5f, Theme.HAIRLINE);
                px += 1f + gap;
            }
            drawIcon(c, item, px + ICON * 0.5f, cy);
            drawValues(c, item, px + ICON + ICON_GAP, cy, dt);
            px += itemWidth(item);
        }
        return px;
    }

    public void drawIcon(Canvas c, Item item, float cx, float cy) {
        if (item.icon == ICON_SIGNAL) {
            signal(c, cx, cy, item.level);
        } else {
            c.icon(item.icon, cx, cy, ICON, Colors.alpha(Theme.TEXT_DIM, 0.92f));
        }
    }

    /** Three rounded bars rising to the right; bars above the quality level are dimmed. */
    public static void signal(Canvas c, float cx, float cy, int level) {
        float bw = 1.9f;
        float gap = 1.3f;
        float left = cx - (bw * 3f + gap * 2f) * 0.5f;
        float bottom = cy + 3.2f;
        for (int i = 0; i < 3; i++) {
            float h = 2.8f + i * 2.0f;
            int color = i < level ? Colors.alpha(Theme.TEXT_DIM, 0.92f) : Colors.alpha(Theme.TEXT_FAINT, 0.30f);
            c.rect(left + i * (bw + gap), bottom - h, bw, h, bw * 0.5f, color);
        }
    }

    /** Values from {@code left}, crisp instant tabular digits (zero mid-roll clip artifacts). */
    public void drawValues(Canvas c, Item item, float left, float cy, float dt) {
        float px = left;
        for (int v = 0; v < item.values.length; v++) {
            if (v > 0) {
                px += VALUE_GAP;
            }
            float cw = cell(item, v);
            if (item.text) {
                c.text(Fonts.TEXT_BOLD, item.values[v], px, cy + 0.05f, VALUE,
                        v == 0 ? Theme.TEXT : Theme.TEXT_DIM);
            } else {
                // Keep Odometer only for slow clock digits; telemetry (FPS/ping/speed) renders crisp & instant
                boolean instant = "fps".equals(item.key) || "ping".equals(item.key) || "speed".equals(item.key)
                        || "xyz".equals(item.key) || "nether".equals(item.key);
                if (instant) {
                    c.textRight(Fonts.TEXT_BOLD, item.values[v], px + cw, cy + 0.05f, VALUE, Theme.TEXT);
                } else {
                    Odometer odometer = odometers.computeIfAbsent(item.key + v, k -> new Odometer());
                    odometer.draw(c, Fonts.TEXT_BOLD, item.values[v], px + cw, cy + 0.05f, VALUE, Theme.TEXT, dt);
                }
            }
            px += cw;
        }
        if (!item.unit.isEmpty()) {
            c.text(Fonts.TEXT, item.unit, px + UNIT_GAP, cy + 0.2f, UNIT, Colors.alpha(Theme.TEXT_DIM, 0.78f));
        }
    }

    /**
     * Splits items into two rows with the first one shorter than the second, as balanced as possible.
     * Returns the index where the second row starts.
     */
    public int splitShortFirst(List<Item> items, float gap) {
        int best = items.size() <= 1 ? 0 : 1;
        float bestFirst = -1f;
        for (int k = 1; k < items.size(); k++) {
            float first = rowWidth(items.subList(0, k), gap);
            float second = rowWidth(items.subList(k, items.size()), gap);
            if (first < second && first > bestFirst) {
                bestFirst = first;
                best = k;
            }
        }
        return best;
    }
}
