package zombie.client.module.impl.visual;

import zombie.client.module.Category;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ColorSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.render.fx.WorldFx;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;

import java.util.ArrayList;
import java.util.List;

/**
 * Highlights safe crystal-PvP holes: 1x1 and optional 2x1 pits walled and floored by bedrock, obsidian or a mix.
 * Scans on tick only when the player moves or periodically, keeping frame rendering zero-allocation.
 */
public final class HoleEsp extends VisualModule {
    private static final int KIND_BEDROCK = 0;
    private static final int KIND_MIXED = 1;
    private static final int KIND_OBSIDIAN = 2;

    private record Hole(double x0, double y, double z0, double x1, double z1, int kind) {
    }

    private final NumberSetting range = add(new NumberSetting("Range", 12, 4, 24, 1).suffix(" bl"));
    private final ModeSetting style = add(new ModeSetting("Style", "Gradient", "Gradient", "Box", "Flat", "Outline"));
    private final NumberSetting height = add(new NumberSetting("Height", 0.40, 0.05, 1.5, 0.05).suffix(" bl")
            .visibleWhen(() -> !style.is("Flat")));
    private final BoolSetting doubleHoles = add(new BoolSetting("Double holes", true)
            .describe("Also highlight safe 2x1 holes"));
    private final ColorSetting bedrockColor = add(new ColorSetting("Bedrock colour", 0xFF34D399, false));
    private final ColorSetting mixedColor = add(new ColorSetting("Mixed colour", 0xFFFBBF24, false));
    private final ColorSetting obsidianColor = add(new ColorSetting("Obsidian colour", 0xFFF87171, false));
    private final NumberSetting fillOpacity = add(new NumberSetting("Fill opacity", 34, 0, 80, 2).suffix("%"));
    private final NumberSetting lineWidth = add(new NumberSetting("Line width", 2.0, 0.5, 5.0, 0.25).suffix("px"));
    private final BoolSetting throughWalls = add(new BoolSetting("Through blocks", false));
    private final BoolSetting glow = add(new BoolSetting("Glow", true));
    private final BoolSetting pulse = add(new BoolSetting("Pulse", true));

    private final BlockPos.Mutable cursor = new BlockPos.Mutable();
    private final List<Hole> holes = new ArrayList<>();
    private int scanCooldown;
    private int lastPx = Integer.MIN_VALUE;
    private int lastPy = Integer.MIN_VALUE;
    private int lastPz = Integer.MIN_VALUE;

    public HoleEsp() {
        super("HoleEsp", "Highlights safe bedrock, obsidian and mixed crystal-PvP holes", Category.VISUALS, false);
    }

    @Override
    public String getSuffix() {
        return style.get();
    }

    @Override
    protected void onDisable() {
        holes.clear();
        lastPx = Integer.MIN_VALUE;
    }

    private boolean isSafeWall(int x, int y, int z) {
        Block b = mc.world.getBlockState(cursor.set(x, y, z)).getBlock();
        return b == Blocks.BEDROCK || b == Blocks.OBSIDIAN;
    }

    private boolean isBedrock(int x, int y, int z) {
        return mc.world.getBlockState(cursor.set(x, y, z)).getBlock() == Blocks.BEDROCK;
    }

    private boolean isOpen(int x, int y, int z) {
        return mc.world.getBlockState(cursor.set(x, y, z)).isReplaceable();
    }

    private int checkSingle(int x, int y, int z) {
        if (!isOpen(x, y, z) || !isOpen(x, y + 1, z)) {
            return -1;
        }
        if (!isSafeWall(x, y - 1, z)
                || !isSafeWall(x - 1, y, z) || !isSafeWall(x + 1, y, z)
                || !isSafeWall(x, y, z - 1) || !isSafeWall(x, y, z + 1)) {
            return -1;
        }
        boolean allBedrock = isBedrock(x, y - 1, z)
                && isBedrock(x - 1, y, z) && isBedrock(x + 1, y, z)
                && isBedrock(x, y, z - 1) && isBedrock(x, y, z + 1);
        if (allBedrock) {
            return KIND_BEDROCK;
        }
        boolean allObsidian = !isBedrock(x, y - 1, z)
                && !isBedrock(x - 1, y, z) && !isBedrock(x + 1, y, z)
                && !isBedrock(x, y, z - 1) && !isBedrock(x, y, z + 1);
        return allObsidian ? KIND_OBSIDIAN : KIND_MIXED;
    }

    private int checkDouble(int x, int y, int z, int dx, int dz) {
        int x2 = x + dx;
        int z2 = z + dz;
        if (!isOpen(x, y, z) || !isOpen(x, y + 1, z) || !isOpen(x2, y, z2) || !isOpen(x2, y + 1, z2)) {
            return -1;
        }
        if (!isSafeWall(x, y - 1, z) || !isSafeWall(x2, y - 1, z2)) {
            return -1;
        }
        // Check all 6 perimeter walls around the 2x1 pair
        int[][] sides = {
                {x - dx, z - dz},
                {x2 + dx, z2 + dz},
                {x + dz, z + dx},
                {x - dz, z - dx},
                {x2 + dz, z2 + dx},
                {x2 - dz, z2 - dx}
        };
        boolean anyBedrock = isBedrock(x, y - 1, z) || isBedrock(x2, y - 1, z2);
        boolean anyObsidian = !isBedrock(x, y - 1, z) || !isBedrock(x2, y - 1, z2);
        for (int[] s : sides) {
            if (!isSafeWall(s[0], y, s[1])) {
                return -1;
            }
            if (isBedrock(s[0], y, s[1])) {
                anyBedrock = true;
            } else {
                anyObsidian = true;
            }
        }
        return !anyObsidian ? KIND_BEDROCK : !anyBedrock ? KIND_OBSIDIAN : KIND_MIXED;
    }

    @Override
    public void onTick() {
        if (mc.world == null || mc.player == null) {
            holes.clear();
            return;
        }
        int px = mc.player.getBlockX();
        int py = mc.player.getBlockY();
        int pz = mc.player.getBlockZ();
        boolean moved = px != lastPx || py != lastPy || pz != lastPz;
        if (!moved && scanCooldown > 0) {
            scanCooldown--;
            return;
        }
        lastPx = px;
        lastPy = py;
        lastPz = pz;
        scanCooldown = 6;

        holes.clear();
        int r = range.getInt();
        int r2 = r * r;
        int minY = Math.max(mc.world.getBottomY() + 1, py - Math.min(r, 8));
        int maxY = Math.min(mc.world.getBottomY() + mc.world.getHeight() - 3, py + Math.min(r, 8));
        boolean dbl = doubleHoles.isEnabled();
        for (int x = px - r; x <= px + r; x++) {
            int dx = x - px;
            for (int z = pz - r; z <= pz + r; z++) {
                int dz = z - pz;
                if (dx * dx + dz * dz > r2 || !mc.world.isChunkLoaded(x >> 4, z >> 4)) {
                    continue;
                }
                for (int y = minY; y <= maxY; y++) {
                    int single = checkSingle(x, y, z);
                    if (single >= 0) {
                        holes.add(new Hole(x, y, z, x + 1.0, z + 1.0, single));
                        continue;
                    }
                    if (dbl && holes.size() < 160) {
                        // Only emit in +X and +Z directions so each 2x1 hole is added once
                        int hx = checkDouble(x, y, z, 1, 0);
                        if (hx >= 0 && checkSingle(x + 1, y, z) < 0) {
                            holes.add(new Hole(x, y, z, x + 2.0, z + 1.0, hx));
                        }
                        int hz = checkDouble(x, y, z, 0, 1);
                        if (hz >= 0 && checkSingle(x, y, z + 1) < 0) {
                            holes.add(new Hole(x, y, z, x + 1.0, z + 2.0, hz));
                        }
                    }
                }
            }
        }
    }

    private int colorFor(int kind) {
        return switch (kind) {
            case KIND_BEDROCK -> bedrockColor.argb() | 0xFF000000;
            case KIND_MIXED -> mixedColor.argb() | 0xFF000000;
            default -> obsidianColor.argb() | 0xFF000000;
        };
    }

    @Override
    public void renderFx(float tickDelta) {
        if (mc.world == null || mc.player == null || holes.isEmpty()) {
            return;
        }
        String st = style.get();
        float h = height.getFloat();
        float baseFill = fillOpacity.getFloat() / 100f;
        float lw = lineWidth.getFloat();
        float t = WorldFx.time();
        boolean doPulse = pulse.isEnabled();

        WorldFx.xray(throughWalls.isEnabled());
        WorldFx.glow(glow.isEnabled() ? 1.15f : 0f);
        for (int i = 0; i < holes.size(); i++) {
            Hole hole = holes.get(i);
            double x0 = hole.x0 + 0.02;
            double z0 = hole.z0 + 0.02;
            double x1 = hole.x1 - 0.02;
            double z1 = hole.z1 - 0.02;
            double y0 = hole.y + 0.015;
            double y1 = hole.y + h;
            double cx = (x0 + x1) * 0.5;
            double cz = (z0 + z1) * 0.5;
            double dist = Math.max(0.8, WorldFx.distance(cx, y0 + h * 0.4, cz));
            float line = (float) Math.min(0.14, lw * 0.0028 * dist);
            float p = doPulse ? (0.86f + 0.14f * (float) Math.sin(t * 2.8 + i * 0.65)) : 1f;
            int col = colorFor(hole.kind);
            int fill = alpha(col, baseFill * p);
            int edge = alpha(col, 0.90f * p);
            float w = (float) (x1 - x0);
            float d = (float) (z1 - z0);

            switch (st) {
                case "Flat" -> {
                    WorldFx.quad(true, WorldFx.FILL, x0, y0, z0, fill, x1, y0, z0, fill, x1, y0, z1, fill,
                            x0, y0, z1, fill);
                    WorldFx.edgeFace(true, WorldFx.EDGE, edge, line, w, d,
                            x0, y0, z0, x1, y0, z0, x1, y0, z1, x0, y0, z1);
                }
                case "Outline" -> WorldFx.edgeBox(x0, y0, z0, x1, y1, z1, edge, line, WorldFx.EDGE, true);
                case "Box" -> WorldFx.box(x0, y0, z0, x1, y1, z1, fill, edge, line, true);
                default -> {
                    // Gradient: bright floor + vertical walls fading softly to 0 at height h
                    int bot = alpha(col, baseFill * 1.15f * p);
                    int top = alpha(col, 0f);
                    WorldFx.quad(true, WorldFx.SOLID, x0, y0, z0, bot, x1, y0, z0, bot, x1, y1, z0, top, x0, y1, z0, top);
                    WorldFx.quad(true, WorldFx.SOLID, x0, y0, z1, bot, x1, y0, z1, bot, x1, y1, z1, top, x0, y1, z1, top);
                    WorldFx.quad(true, WorldFx.SOLID, x0, y0, z0, bot, x0, y0, z1, bot, x0, y1, z1, top, x0, y1, z0, top);
                    WorldFx.quad(true, WorldFx.SOLID, x1, y0, z0, bot, x1, y0, z1, bot, x1, y1, z1, top, x1, y1, z0, top);
                    WorldFx.quad(true, WorldFx.FILL, x0, y0, z0, fill, x1, y0, z0, fill, x1, y0, z1, fill,
                            x0, y0, z1, fill);
                    WorldFx.edgeFace(true, WorldFx.EDGE, edge, line, w, d,
                            x0, y0, z0, x1, y0, z0, x1, y0, z1, x0, y0, z1);
                }
            }
        }
        WorldFx.glow(0f);
    }
}
