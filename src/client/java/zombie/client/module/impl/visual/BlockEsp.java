package zombie.client.module.impl.visual;

import zombie.client.module.Category;
import zombie.client.module.impl.Optimazer;
import zombie.client.module.setting.ActionSetting;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.module.setting.StringSetting;
import zombie.client.render.font.Icons;
import zombie.client.render.fx.WorldFx;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Highlights any chosen blocks through walls with individual per-block colours.
 * Managed through {@link zombie.client.ui.menu.BlockEspScreen}, opened via the "Open block menu" button.
 * The block list persists inside a hidden {@link StringSetting}, so it travels inside saved configs automatically.
 */
public final class BlockEsp extends VisualModule {
    public static final class BlockEntry {
        public final String id;
        public final Block block;
        public final String name;
        public int color;
        public boolean enabled;

        BlockEntry(String id, Block block, String name, int color, boolean enabled) {
            this.id = id;
            this.block = block;
            this.name = name;
            this.color = color | 0xFF000000;
            this.enabled = enabled;
        }
    }

    private record FoundBlock(int x, int y, int z, Block block) {
    }

    private final ActionSetting openEditor = add(new ActionSetting("Open block menu", Icons.LAYERS,
            () -> mc.execute(() -> mc.setScreen(new zombie.client.ui.menu.BlockEspScreen(mc.currentScreen, this))))
            .describe("Browse all blocks, pick a colour for each, and quickly add all shulkers or chests"));
    private final StringSetting entriesData = add(new StringSetting("Blocks", "")
            .visibleWhen(() -> false));
    private final NumberSetting range = add(new NumberSetting("Range", 48, 8, 96, 4).suffix(" bl"));
    private final NumberSetting maxBoxes = add(new NumberSetting("Max blocks", 512, 64, 2048, 64));
    private final ModeSetting style = add(new ModeSetting("Style", "Both", "Both", "Outline", "Fill"));
    private final NumberSetting fillOpacity = add(new NumberSetting("Fill opacity", 22, 0, 80, 2).suffix("%")
            .visibleWhen(() -> !style.is("Outline")));
    private final NumberSetting lineWidth = add(new NumberSetting("Line width", 2.0, 0.5, 6.0, 0.25).suffix("px")
            .visibleWhen(() -> !style.is("Fill")));
    private final BoolSetting throughWalls = add(new BoolSetting("Through blocks", true)
            .describe("Draw highlighted blocks over terrain in front of them"));
    private final BoolSetting glow = add(new BoolSetting("Glow", true));
    private final BoolSetting tracers = add(new BoolSetting("Tracers", false)
            .describe("Subtle guide lines from the centre of view to highlighted blocks"));

    private final Map<Block, BlockEntry> entries = new LinkedHashMap<>();
    private final List<BlockEntry> entryList = new ArrayList<>();
    private String lastSerialized = null;

    // Incremental double-buffered chunk-column scanner (zero frame spikes even at large ranges).
    private final BlockPos.Mutable cursor = new BlockPos.Mutable();
    private final Map<Long, FoundBlock> foundMap = new HashMap<>();
    private final Map<Long, FoundBlock> sweepMap = new HashMap<>();
    private final List<FoundBlock> renderList = new ArrayList<>();
    private final List<long[]> columns = new ArrayList<>();
    private int colIdx;
    private int lx;
    private int lz;
    private int ly;
    private int scanMinY;
    private int scanMaxY;
    private int scanPx;
    private int scanPy;
    private int scanPz;
    private int scanRange;
    private boolean sweeping;
    private int rescanCooldown;
    private ClientWorld lastWorld;

    public BlockEsp() {
        super("BlockEsp", "Highlights any chosen blocks through walls with custom colours", Category.VISUALS, false);
    }

    @Override
    public String getSuffix() {
        syncFromSetting();
        int active = 0;
        for (BlockEntry e : entryList) {
            if (e.enabled) {
                active++;
            }
        }
        return active == 0 ? "" : String.valueOf(active);
    }

    // ------------------------------------------------------------------ block classification & defaults

    public static String displayName(Block block) {
        if (block == null) {
            return "";
        }
        try {
            String n = block.getName().getString();
            if (n != null && !n.isEmpty()) {
                return n;
            }
        } catch (RuntimeException ignored) {
        }
        return Registries.BLOCK.getId(block).getPath().replace('_', ' ');
    }

    public static boolean isShulkerBox(Block block) {
        if (block == null) {
            return false;
        }
        String path = Registries.BLOCK.getId(block).getPath();
        return path.equals("shulker_box") || path.endsWith("_shulker_box");
    }

    public static boolean isChest(Block block) {
        if (block == null) {
            return false;
        }
        String path = Registries.BLOCK.getId(block).getPath();
        return path.equals("chest") || path.endsWith("_chest");
    }

    public static List<Block> allShulkerBoxes() {
        List<Block> out = new ArrayList<>();
        for (Block b : Registries.BLOCK) {
            if (isShulkerBox(b)) {
                out.add(b);
            }
        }
        out.sort(Comparator.comparing(b -> Registries.BLOCK.getId(b).getPath()));
        return out;
    }

    public static List<Block> allChests() {
        List<Block> out = new ArrayList<>();
        for (Block b : Registries.BLOCK) {
            if (isChest(b)) {
                out.add(b);
            }
        }
        out.sort(Comparator.comparing(b -> Registries.BLOCK.getId(b).getPath()));
        return out;
    }

    public static int defaultColorFor(Block block) {
        String p = Registries.BLOCK.getId(block).getPath().toLowerCase(Locale.ROOT);
        if (p.equals("shulker_box")) return 0xFFC084FC;
        if (p.endsWith("_shulker_box")) {
            if (p.startsWith("white_")) return 0xFFF1F5F9;
            if (p.startsWith("orange_")) return 0xFFFB923C;
            if (p.startsWith("magenta_")) return 0xFFE879F9;
            if (p.startsWith("light_blue_")) return 0xFF38BDF8;
            if (p.startsWith("yellow_")) return 0xFFFACC15;
            if (p.startsWith("lime_")) return 0xFF4ADE80;
            if (p.startsWith("pink_")) return 0xFFF472B6;
            if (p.startsWith("gray_")) return 0xFF94A3B8;
            if (p.startsWith("light_gray_")) return 0xFFCBD5E1;
            if (p.startsWith("cyan_")) return 0xFF22D3EE;
            if (p.startsWith("purple_")) return 0xFFA855F7;
            if (p.startsWith("blue_")) return 0xFF60A5FA;
            if (p.startsWith("brown_")) return 0xFFB45309;
            if (p.startsWith("green_")) return 0xFF22C55E;
            if (p.startsWith("red_")) return 0xFFF87171;
            if (p.startsWith("black_")) return 0xFF64748B;
        }
        if (p.equals("ender_chest")) return 0xFFA855F7;
        if (p.equals("trapped_chest")) return 0xFFFF6B5B;
        if (p.equals("chest")) return 0xFFFFC94A;
        if (p.contains("copper_chest")) return 0xFFEA580C;
        if (p.contains("barrel")) return 0xFFD97706;
        if (p.contains("diamond")) return 0xFF38BDF8;
        if (p.contains("emerald")) return 0xFF34D399;
        if (p.contains("gold") || p.contains("raw_gold")) return 0xFFFBBF24;
        if (p.contains("ancient_debris") || p.contains("netherite")) return 0xFFFB923C;
        if (p.contains("redstone")) return 0xFFEF4444;
        if (p.contains("lapis")) return 0xFF60A5FA;
        if (p.contains("iron")) return 0xFFE2E8F0;
        if (p.contains("copper")) return 0xFFF97316;
        if (p.contains("coal")) return 0xFF64748B;
        if (p.contains("quartz")) return 0xFFF8FAFC;
        if (p.contains("amethyst")) return 0xFFC084FC;
        if (p.contains("spawner")) return 0xFFD946EF;
        if (p.contains("obsidian")) return 0xFF8B5CF6;
        if (p.contains("bedrock")) return 0xFF64748B;
        if (p.contains("beacon")) return 0xFF2DD4BF;
        if (p.contains("end_portal") || p.contains("portal")) return 0xFF818CF8;
        if (p.contains("tnt")) return 0xFFFF4D5E;
        if (p.contains("bed")) return 0xFFFB7185;
        if (p.contains("anvil")) return 0xFF94A3B8;
        // Deterministic bright hue from block id path so any block gets a readable colour
        int h = Math.abs(p.hashCode());
        float hue = (h % 360) / 360f;
        return zombie.client.ui.Colors.hsv(hue, 0.65f, 0.96f);
    }

    // ------------------------------------------------------------------ entry CRUD & persistence

    private void syncFromSetting() {
        String raw = entriesData.get();
        if (raw == null) {
            raw = "";
        }
        if (raw.equals(lastSerialized)) {
            return;
        }
        lastSerialized = raw;
        entries.clear();
        entryList.clear();
        if (!raw.isEmpty()) {
            String[] parts = raw.split(";");
            for (String part : parts) {
                if (part.isEmpty()) {
                    continue;
                }
                String[] f = part.split("\\|");
                if (f.length < 2) {
                    continue;
                }
                Identifier id = Identifier.tryParse(f[0].trim());
                if (id == null || !Registries.BLOCK.containsId(id)) {
                    continue;
                }
                Block block = Registries.BLOCK.get(id);
                if (entries.containsKey(block)) {
                    continue;
                }
                int color = defaultColorFor(block);
                try {
                    color = (int) Long.parseLong(f[1].trim(), 16) | 0xFF000000;
                } catch (NumberFormatException ignored) {
                }
                boolean on = f.length < 3 || !"0".equals(f[2].trim());
                BlockEntry entry = new BlockEntry(id.toString(), block, displayName(block), color, on);
                entries.put(block, entry);
                entryList.add(entry);
            }
        }
        restartScan(true);
    }

    private void persistEntries() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < entryList.size(); i++) {
            BlockEntry e = entryList.get(i);
            if (i > 0) {
                sb.append(';');
            }
            sb.append(e.id)
                    .append('|')
                    .append(String.format(Locale.ROOT, "%06X", e.color & 0xFFFFFF))
                    .append('|')
                    .append(e.enabled ? '1' : '0');
        }
        String s = sb.toString();
        lastSerialized = s;
        entriesData.set(s);
    }

    public List<BlockEntry> entries() {
        syncFromSetting();
        return Collections.unmodifiableList(entryList);
    }

    public boolean contains(Block block) {
        syncFromSetting();
        return entries.containsKey(block);
    }

    public BlockEntry entryOf(Block block) {
        syncFromSetting();
        return entries.get(block);
    }

    public boolean hasUnadded(List<Block> blocks) {
        syncFromSetting();
        for (Block b : blocks) {
            if (!entries.containsKey(b)) {
                return true;
            }
        }
        return false;
    }

    public BlockEntry addBlock(Block block, int argb) {
        syncFromSetting();
        if (block == null) {
            return null;
        }
        BlockEntry existing = entries.get(block);
        if (existing != null) {
            existing.enabled = true;
            persistEntries();
            return existing;
        }
        Identifier id = Registries.BLOCK.getId(block);
        BlockEntry entry = new BlockEntry(id.toString(), block, displayName(block), argb | 0xFF000000, true);
        entries.put(block, entry);
        entryList.add(entry);
        persistEntries();
        restartScan(false);
        return entry;
    }

    public int addAll(List<Block> blocks) {
        syncFromSetting();
        int added = 0;
        for (Block b : blocks) {
            if (b != null && !entries.containsKey(b)) {
                Identifier id = Registries.BLOCK.getId(b);
                BlockEntry entry = new BlockEntry(id.toString(), b, displayName(b), defaultColorFor(b), true);
                entries.put(b, entry);
                entryList.add(entry);
                added++;
            }
        }
        if (added > 0) {
            persistEntries();
            restartScan(false);
        }
        return added;
    }

    public void setColor(Block block, int argb) {
        syncFromSetting();
        BlockEntry e = entries.get(block);
        if (e != null) {
            e.color = argb | 0xFF000000;
            persistEntries();
        }
    }

    public void setEnabled(Block block, boolean on) {
        syncFromSetting();
        BlockEntry e = entries.get(block);
        if (e != null && e.enabled != on) {
            e.enabled = on;
            persistEntries();
            if (on) {
                restartScan(false);
            }
        }
    }

    public void remove(Block block) {
        syncFromSetting();
        BlockEntry removed = entries.remove(block);
        if (removed != null) {
            entryList.remove(removed);
            persistEntries();
            foundMap.values().removeIf(f -> f.block == block);
            sweepMap.values().removeIf(f -> f.block == block);
            restartScan(false);
        }
    }

    public void clearAll() {
        syncFromSetting();
        entries.clear();
        entryList.clear();
        foundMap.clear();
        sweepMap.clear();
        renderList.clear();
        persistEntries();
        sweeping = false;
    }

    // ------------------------------------------------------------------ lifecycle & incremental scanning

    @Override
    protected void onEnable() {
        syncFromSetting();
        restartScan(true);
    }

    @Override
    protected void onDisable() {
        foundMap.clear();
        sweepMap.clear();
        renderList.clear();
        columns.clear();
        sweeping = false;
    }

    private void restartScan(boolean clearExisting) {
        if (clearExisting) {
            foundMap.clear();
            renderList.clear();
        }
        sweepMap.clear();
        columns.clear();
        colIdx = 0;
        lx = 0;
        lz = 0;
        sweeping = false;
        rescanCooldown = 0;
    }

    private void beginSweep() {
        if (mc.world == null || mc.player == null || entries.isEmpty()) {
            sweeping = false;
            return;
        }
        boolean anyEnabled = false;
        for (BlockEntry e : entryList) {
            if (e.enabled) {
                anyEnabled = true;
                break;
            }
        }
        if (!anyEnabled) {
            foundMap.clear();
            renderList.clear();
            sweeping = false;
            return;
        }
        scanRange = Math.max(8, range.getInt());
        scanPx = mc.player.getBlockX();
        scanPy = mc.player.getBlockY();
        scanPz = mc.player.getBlockZ();
        int bottom = mc.world.getBottomY();
        int top = bottom + mc.world.getHeight() - 1;
        scanMinY = Math.max(bottom, scanPy - scanRange);
        scanMaxY = Math.min(top, scanPy + scanRange);

        int pcx = scanPx >> 4;
        int pcz = scanPz >> 4;
        int cr = (scanRange >> 4) + 1;
        columns.clear();
        for (int dx = -cr; dx <= cr; dx++) {
            for (int dz = -cr; dz <= cr; dz++) {
                int cx = pcx + dx;
                int cz = pcz + dz;
                if (mc.world.isChunkLoaded(cx, cz)) {
                    columns.add(new long[]{cx, cz, (long) dx * dx + (long) dz * dz});
                }
            }
        }
        columns.sort(Comparator.comparingLong(a -> a[2]));
        sweepMap.clear();
        colIdx = 0;
        lx = 0;
        lz = 0;
        ly = scanMinY;
        sweeping = !columns.isEmpty();
    }

    @Override
    public void onTick() {
        syncFromSetting();
        if (mc.world == null || mc.player == null) {
            foundMap.clear();
            sweepMap.clear();
            renderList.clear();
            columns.clear();
            sweeping = false;
            lastWorld = null;
            return;
        }
        if (mc.world != lastWorld) {
            lastWorld = mc.world;
            restartScan(true);
        }
        if (entries.isEmpty()) {
            foundMap.clear();
            renderList.clear();
            return;
        }
        if (!sweeping) {
            if (rescanCooldown > 0) {
                rescanCooldown--;
                return;
            }
            beginSweep();
            if (!sweeping) {
                return;
            }
        }
        int r2 = scanRange * scanRange;
        int budget = Optimazer.isLowPower() ? 9000 : 18000;
        int checked = 0;
        while (checked < budget && colIdx < columns.size()) {
            long[] col = columns.get(colIdx);
            int cx = (int) col[0];
            int cz = (int) col[1];
            if (!mc.world.isChunkLoaded(cx, cz)) {
                colIdx++;
                lx = 0;
                lz = 0;
                ly = scanMinY;
                continue;
            }
            int baseX = cx << 4;
            int baseZ = cz << 4;
            while (lz < 16 && checked < budget) {
                int bz = baseZ + lz;
                int dz = bz - scanPz;
                int dz2 = dz * dz;
                if (dz2 > r2) {
                    lz++;
                    lx = 0;
                    ly = scanMinY;
                    continue;
                }
                while (lx < 16 && checked < budget) {
                    int bx = baseX + lx;
                    int dx = bx - scanPx;
                    if (dx * dx + dz2 > r2) {
                        lx++;
                        ly = scanMinY;
                        continue;
                    }
                    while (ly <= scanMaxY && checked < budget) {
                        BlockState state = mc.world.getBlockState(cursor.set(bx, ly, bz));
                        checked++;
                        if (!state.isAir()) {
                            Block b = state.getBlock();
                            BlockEntry entry = entries.get(b);
                            if (entry != null && entry.enabled) {
                                long key = BlockPos.asLong(bx, ly, bz);
                                FoundBlock fb = new FoundBlock(bx, ly, bz, b);
                                sweepMap.put(key, fb);
                                // Surface newly discovered matches right away so close blocks appear immediately
                                foundMap.put(key, fb);
                            }
                        }
                        ly++;
                    }
                    if (ly > scanMaxY) {
                        ly = scanMinY;
                        lx++;
                    }
                }
                if (lx >= 16) {
                    lx = 0;
                    lz++;
                }
            }
            if (lz >= 16) {
                lz = 0;
                colIdx++;
            }
        }
        if (colIdx >= columns.size()) {
            // Completed full sweep: swap cleanly so mined/unloaded blocks disappear
            foundMap.clear();
            foundMap.putAll(sweepMap);
            sweepMap.clear();
            sweeping = false;
            rescanCooldown = Optimazer.isLowPower() ? 24 : 12;
        }
    }

    // ------------------------------------------------------------------ rendering

    @Override
    public boolean fxActive() {
        return super.fxActive() && !entries.isEmpty();
    }

    @Override
    public void renderFx(float tickDelta) {
        if (mc.world == null || mc.player == null || foundMap.isEmpty()) {
            return;
        }
        syncFromSetting();
        double px = mc.player.getX();
        double py = mc.player.getY();
        double pz = mc.player.getZ();
        double maxDist = range.getFloat() + 2.0;
        double maxDist2 = maxDist * maxDist;

        renderList.clear();
        for (FoundBlock fb : foundMap.values()) {
            BlockEntry entry = entries.get(fb.block);
            if (entry == null || !entry.enabled) {
                continue;
            }
            double dx = fb.x + 0.5 - px;
            double dy = fb.y + 0.5 - py;
            double dz = fb.z + 0.5 - pz;
            if (dx * dx + dy * dy + dz * dz > maxDist2) {
                continue;
            }
            if (!mc.world.isChunkLoaded(fb.x >> 4, fb.z >> 4)) {
                continue;
            }
            // Instant live check so mined blocks vanish on the very next frame
            if (mc.world.getBlockState(cursor.set(fb.x, fb.y, fb.z)).getBlock() != fb.block) {
                continue;
            }
            renderList.add(fb);
        }
        if (renderList.isEmpty()) {
            return;
        }
        int cap = maxBoxes.getInt();
        if (renderList.size() > cap) {
            renderList.sort(Comparator.comparingDouble(fb -> {
                double dx = fb.x + 0.5 - px;
                double dy = fb.y + 0.5 - py;
                double dz = fb.z + 0.5 - pz;
                return dx * dx + dy * dy + dz * dz;
            }));
        }
        boolean drawFill = !style.is("Outline");
        boolean drawEdge = !style.is("Fill");
        float fillA = fillOpacity.getFloat() / 100f;
        float lw = lineWidth.getFloat();
        boolean drawTracers = tracers.isEnabled();
        Vec3d look = drawTracers ? Vec3d.fromPolar(mc.player.getPitch(tickDelta), mc.player.getYaw(tickDelta)) : null;
        double tx = drawTracers ? ix(mc.player, tickDelta) + look.x * 1.2 : 0.0;
        double ty = drawTracers ? iy(mc.player, tickDelta) + mc.player.getStandingEyeHeight() + look.y * 1.2 : 0.0;
        double tz = drawTracers ? iz(mc.player, tickDelta) + look.z * 1.2 : 0.0;

        WorldFx.xray(throughWalls.isEnabled());
        WorldFx.glow(glow.isEnabled() ? 1.15f : 0f);
        int count = Math.min(renderList.size(), cap);
        for (int i = 0; i < count; i++) {
            FoundBlock fb = renderList.get(i);
            BlockEntry entry = entries.get(fb.block);
            if (entry == null) {
                continue;
            }
            BlockState state = mc.world.getBlockState(cursor.set(fb.x, fb.y, fb.z));
            VoxelShape shape = state.getOutlineShape(mc.world, cursor);
            double x0, y0, z0, x1, y1, z1;
            if (!shape.isEmpty()) {
                Box b = shape.getBoundingBox();
                x0 = fb.x + b.minX;
                y0 = fb.y + b.minY;
                z0 = fb.z + b.minZ;
                x1 = fb.x + b.maxX;
                y1 = fb.y + b.maxY;
                z1 = fb.z + b.maxZ;
            } else {
                x0 = fb.x;
                y0 = fb.y;
                z0 = fb.z;
                x1 = fb.x + 1.0;
                y1 = fb.y + 1.0;
                z1 = fb.z + 1.0;
            }
            double cx = (x0 + x1) * 0.5;
            double cy = (y0 + y1) * 0.5;
            double cz = (z0 + z1) * 0.5;
            double dist = Math.max(0.8, WorldFx.distance(cx, cy, cz));
            float line = (float) Math.min(0.16, lw * 0.0028 * dist);
            int c = entry.color;
            int fill = drawFill ? alpha(c, fillA) : 0;
            int edge = drawEdge ? alpha(c, 0.92f) : 0;
            WorldFx.box(x0, y0, z0, x1, y1, z1, fill, edge, line, false);
            if (drawTracers) {
                float tw = (float) Math.min(0.06, 0.0016 * dist);
                WorldFx.streak(true, WorldFx.BEAM, tx, ty, tz, cx, cy, cz, tw, alpha(c, 0.0f), alpha(c, 0.65f));
            }
        }
        WorldFx.glow(0f);
    }
}
