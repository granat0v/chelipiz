package aquamarine.aquamarine2.client.hud.element;

import aquamarine.aquamarine2.client.hud.HudElement;
import aquamarine.aquamarine2.client.hud.HudFrame;
import aquamarine.aquamarine2.client.hud.HudManager;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.render.font.Icons;
import aquamarine.aquamarine2.client.ui.Odometer;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Anim;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.world.World;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * FPS, ping, speed, position and heading, as one row with hairline dividers or as a column with labels
 * (HUD setting). Every value sits in a cell sized for a typical value of that metric with tabular digits,
 * so the block keeps its width while numbers roll on their odometers; it only grows, smoothly, when a
 * value outgrows its cell.
 */
public final class InfoElement extends HudElement implements HudManager.Ticking {
    private static final float PAD = 8f;
    private static final float ROW_H = 24f;
    private static final float LINE = 15f;
    private static final float ICON = 10f;
    private static final float LABEL = 8.5f;
    private static final float VALUE = 9.5f;
    private static final float UNIT = 8f;
    private static final float VALUE_GAP = 5f;
    private static final float DIVIDER = 9f;
    private static final String[] DIRECTIONS = {"Юг", "Запад", "Север", "Восток"};
    private static final String[] AXES = {"+Z", "-X", "-Z", "+X"};

    private final Anim panelW = new Anim(-1f, 12f);
    private final Anim panelH = new Anim(-1f, 12f);
    private final List<Item> items = new ArrayList<>();
    private final Odometer[] odometers = new Odometer[16];
    private boolean row;

    private final double[] speeds = new double[10];
    private int speedIndex;
    private double lastX = Double.NaN;
    private double lastZ;

    /**
     * One metric. {@code templates} give the reserved cell of each value, {@code text} marks values that
     * are words rather than numbers and are drawn without an odometer.
     */
    private record Item(int icon, String label, String[] values, String[] templates, String unit, boolean text) {
    }

    public InfoElement() {
        super("info", "Информация", Icons.GAUGE, 0f, 0f);
        for (int i = 0; i < odometers.length; i++) {
            odometers[i] = new Odometer();
        }
    }

    @Override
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

    @Override
    protected boolean hasContent(HudFrame frame) {
        return !frame.settings.info.get().isEmpty();
    }

    private void collect(HudFrame frame) {
        items.clear();
        ClientPlayerEntity player = frame.player;
        if (frame.settings.info.has("FPS")) {
            items.add(new Item(Icons.GAUGE, "FPS", new String[]{String.valueOf(frame.client.getCurrentFps())},
                    new String[]{"000"}, "fps", false));
        }
        if (frame.settings.info.has("Пинг")) {
            int ping = 0;
            if (player != null && frame.client.getNetworkHandler() != null) {
                PlayerListEntry entry = frame.client.getNetworkHandler().getPlayerListEntry(player.getUuid());
                ping = entry == null ? 0 : entry.getLatency();
            }
            items.add(new Item(Icons.SIGNAL, "Пинг", new String[]{String.valueOf(ping)}, new String[]{"000"}, "мс", false));
        }
        if (frame.settings.info.has("Скорость")) {
            items.add(new Item(Icons.FOOT, "Скорость", new String[]{String.format(Locale.ROOT, "%.1f", speed())},
                    new String[]{"00.0"}, "б/с", false));
        }
        if (player == null) {
            return;
        }
        boolean nether = frame.client.world != null && frame.client.world.getRegistryKey() == World.NETHER;
        if (frame.settings.info.has("Координаты")) {
            items.add(coords(Icons.LOCATION, nether ? "Ад" : "Мир", player.getX(), player.getY(), player.getZ()));
        }
        if (frame.settings.info.has("Координаты Ада") && frame.client.world != null
                && (nether || frame.client.world.getRegistryKey() == World.OVERWORLD)) {
            double k = nether ? 8.0 : 0.125;
            items.add(coords(Icons.FIRE, nether ? "Мир" : "Ад", player.getX() * k, player.getY(), player.getZ() * k));
        }
        if (frame.settings.info.has("Направление")) {
            int q = Math.floorMod(Math.round(player.getYaw() / 90f), 4);
            items.add(new Item(Icons.COMPASS, "Взгляд", new String[]{DIRECTIONS[q], AXES[q]},
                    new String[]{"Восток", "+Z"}, "", true));
        }
    }

    private static Item coords(int icon, String label, double x, double y, double z) {
        return new Item(icon, label,
                new String[]{String.valueOf((int) Math.floor(x)), String.valueOf((int) Math.floor(y)), String.valueOf((int) Math.floor(z))},
                new String[]{"-0000", "000", "-0000"}, "", false);
    }

    // ------------------------------------------------------------------ measuring

    /** Width of a string with digits at the tabular advance. */
    private static float tabular(String s) {
        float digit = Fonts.TEXT_BOLD.digitAdvance() * VALUE / Fonts.TEXT_BOLD.base();
        float w = 0f;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            w += ch >= '0' && ch <= '9' ? digit : Fonts.TEXT_BOLD.width(String.valueOf(ch), VALUE);
        }
        return w;
    }

    private static float cell(Item item, int i) {
        return Math.max(tabular(item.templates[i]), tabular(item.values[i]));
    }

    private static float valuesWidth(Item item) {
        float w = 0f;
        for (int i = 0; i < item.values.length; i++) {
            w += cell(item, i) + (i > 0 ? VALUE_GAP : 0f);
        }
        if (!item.unit.isEmpty()) {
            w += 3f + Fonts.TEXT.width(item.unit, UNIT);
        }
        return w;
    }

    private static float itemWidth(Item item) {
        return ICON + 5f + valuesWidth(item);
    }

    @Override
    protected void layout(HudFrame frame) {
        collect(frame);
        row = frame.settings.infoLayout.is("Строкой");
        float tw;
        float th;
        if (row) {
            tw = PAD + 2f;
            for (int i = 0; i < items.size(); i++) {
                tw += itemWidth(items.get(i)) + (i > 0 ? DIVIDER * 2f + 1f : 0f);
            }
            tw += PAD + 2f;
            th = ROW_H;
        } else {
            float labelW = 0f;
            float valueW = 0f;
            for (Item item : items) {
                labelW = Math.max(labelW, Fonts.TEXT.width(item.label, LABEL));
                valueW = Math.max(valueW, valuesWidth(item));
            }
            tw = PAD + ICON + 6f + labelW + 16f + valueW + PAD + 2f;
            th = PAD * 2f + items.size() * LINE - 2f;
        }
        if (panelW.get() < 0f) {
            panelW.snap(tw);
            panelH.snap(th);
        }
        width = Math.max(40f, panelW.update(frame.dt, tw));
        height = Math.max(LINE, panelH.update(frame.dt, th));
    }

    // ------------------------------------------------------------------ drawing

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        if (items.isEmpty()) {
            return;
        }
        frame.panel(c, Shape.rect(x, y, width, height, row ? height * 0.5f : 10f));
        c.pushClip(x, y, width, height);
        int[] odo = {0};
        if (row) {
            float cy = y + height * 0.5f;
            float px = x + PAD + 2f;
            for (int i = 0; i < items.size(); i++) {
                Item item = items.get(i);
                if (i > 0) {
                    px += DIVIDER;
                    c.rect(px, cy - 5f, 1f, 10f, 0f, Theme.HAIRLINE);
                    px += 1f + DIVIDER;
                }
                c.icon(item.icon, px + ICON * 0.5f, cy, ICON, Theme.TEXT_FAINT);
                drawValues(c, frame, item, px + ICON + 5f, cy, odo);
                px += itemWidth(item);
            }
        } else {
            float right = x + width - PAD - 2f;
            for (int i = 0; i < items.size(); i++) {
                Item item = items.get(i);
                float cy = y + PAD + LINE * 0.5f - 1f + i * LINE;
                c.icon(item.icon, x + PAD + ICON * 0.5f, cy, ICON, Theme.TEXT_FAINT);
                c.text(Fonts.TEXT, item.label, x + PAD + ICON + 6f, cy, LABEL, Theme.TEXT_DIM);
                drawValues(c, frame, item, right - valuesWidth(item), cy, odo);
            }
        }
        c.popClip();
    }

    /** Values left to right from {@code left}, each right-aligned in its reserved cell, then the unit. */
    private void drawValues(Canvas c, HudFrame frame, Item item, float left, float cy, int[] odo) {
        float px = left;
        for (int v = 0; v < item.values.length; v++) {
            if (v > 0) {
                px += VALUE_GAP;
            }
            float cw = cell(item, v);
            if (item.text) {
                c.text(Fonts.TEXT_BOLD, item.values[v], px, cy, VALUE, v == 0 ? Theme.TEXT : Theme.TEXT_DIM);
            } else {
                Odometer odometer = odometers[Math.min(odo[0]++, odometers.length - 1)];
                odometer.draw(c, Fonts.TEXT_BOLD, item.values[v], px + cw, cy, VALUE, Theme.TEXT, frame.dt);
            }
            px += cw;
        }
        if (!item.unit.isEmpty()) {
            c.text(Fonts.TEXT, item.unit, px + 3f, cy, UNIT, Theme.TEXT_FAINT);
        }
    }
}
