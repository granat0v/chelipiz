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
 * Compact readout block: FPS, ping, speed, position. Every number rolls on its own odometer and every
 * value keeps a fixed-width cell, so the block only resizes when a value gains or loses a digit,
 * and then smoothly.
 */
public final class InfoElement extends HudElement implements HudManager.Ticking {
    private static final float ROW = 15f;
    private static final float PAD = 8f;
    private static final float LABEL = 8.5f;
    private static final float VALUE = 9.5f;
    private static final String[] DIRECTIONS = {"Юг", "Запад", "Север", "Восток"};
    private static final String[] AXES = {"+Z", "-X", "-Z", "+X"};

    private final Anim panelW = new Anim(-1f, 12f);
    private final Anim panelH = new Anim(-1f, 12f);
    private final List<Row> rows = new ArrayList<>();
    private final Odometer[] odometers = new Odometer[12];

    private final double[] speeds = new double[10];
    private int speedIndex;
    private double lastX = Double.NaN;
    private double lastZ;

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

    /** One readout line: label on the left, one or more values right-aligned. */
    private record Row(int icon, String label, String[] values) {
    }

    private void collect(HudFrame frame) {
        rows.clear();
        ClientPlayerEntity player = frame.player;
        if (frame.settings.info.has("FPS")) {
            rows.add(new Row(Icons.GAUGE, "FPS", new String[]{String.valueOf(frame.client.getCurrentFps())}));
        }
        if (frame.settings.info.has("Пинг")) {
            int ping = 0;
            if (player != null && frame.client.getNetworkHandler() != null) {
                PlayerListEntry entry = frame.client.getNetworkHandler().getPlayerListEntry(player.getUuid());
                ping = entry == null ? 0 : entry.getLatency();
            }
            rows.add(new Row(Icons.SIGNAL, "Пинг", new String[]{ping + " ms"}));
        }
        if (frame.settings.info.has("Скорость")) {
            rows.add(new Row(Icons.FOOT, "Скорость", new String[]{String.format(Locale.ROOT, "%.1f б/с", speed())}));
        }
        if (player == null) {
            return;
        }
        boolean nether = frame.client.world != null && frame.client.world.getRegistryKey() == World.NETHER;
        if (frame.settings.info.has("Координаты")) {
            rows.add(new Row(Icons.LOCATION, nether ? "Ад" : "Мир", coords(player.getX(), player.getY(), player.getZ())));
        }
        if (frame.settings.info.has("Координаты Ада") && frame.client.world != null
                && (nether || frame.client.world.getRegistryKey() == World.OVERWORLD)) {
            double k = nether ? 8.0 : 0.125;
            rows.add(new Row(Icons.FIRE, nether ? "Мир" : "Ад", coords(player.getX() * k, player.getY(), player.getZ() * k)));
        }
        if (frame.settings.info.has("Направление")) {
            int q = Math.floorMod(Math.round(player.getYaw() / 90f), 4);
            rows.add(new Row(Icons.COMPASS, "Взгляд", new String[]{DIRECTIONS[q] + " " + AXES[q]}));
        }
    }

    private static String[] coords(double x, double y, double z) {
        return new String[]{String.valueOf((int) Math.floor(x)), String.valueOf((int) Math.floor(y)), String.valueOf((int) Math.floor(z))};
    }

    private float valuesWidth(String[] values) {
        float w = 0f;
        for (int i = 0; i < values.length; i++) {
            w += Fonts.TEXT_BOLD.width(values[i], VALUE) + (i > 0 ? 7f : 0f);
        }
        return w;
    }

    @Override
    protected void layout(HudFrame frame) {
        collect(frame);
        float labelW = 0f;
        float valueW = 0f;
        for (Row row : rows) {
            labelW = Math.max(labelW, Fonts.TEXT.width(row.label, LABEL));
            valueW = Math.max(valueW, valuesWidth(row.values));
        }
        float tw = PAD + 12f + 6f + labelW + 16f + valueW + PAD + 2f;
        float th = PAD * 2f + rows.size() * ROW - 2f;
        if (panelW.get() < 0f) {
            panelW.snap(tw);
            panelH.snap(th);
        }
        width = Math.max(60f, panelW.update(frame.dt, tw));
        height = Math.max(ROW, panelH.update(frame.dt, th));
    }

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        if (rows.isEmpty()) {
            return;
        }
        frame.panel(c, Shape.rect(x, y, width, height, 10f));
        c.pushClip(x, y, width, height);
        float right = x + width - PAD - 2f;
        int odo = 0;
        for (int i = 0; i < rows.size(); i++) {
            Row row = rows.get(i);
            float cy = y + PAD + ROW * 0.5f - 1f + i * ROW;
            c.icon(row.icon, x + PAD + 6f, cy, 10f, Theme.TEXT_FAINT);
            c.text(Fonts.TEXT, row.label, x + PAD + 18f, cy, LABEL, Theme.TEXT_DIM);
            float r = right;
            for (int v = row.values.length - 1; v >= 0; v--) {
                Odometer odometer = odometers[Math.min(odo++, odometers.length - 1)];
                r -= odometer.draw(c, Fonts.TEXT_BOLD, row.values[v], r, cy, VALUE, Theme.TEXT, frame.dt) + 7f;
            }
        }
        c.popClip();
    }
}
