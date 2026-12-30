package zombie.client.ui.menu;

import zombie.client.module.ModuleManager;
import zombie.client.module.impl.visual.BlockEsp;
import zombie.client.render.AquaRenderer;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.UiLayer;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.Icons;
import zombie.client.ui.Colors;
import zombie.client.ui.Glass;
import zombie.client.ui.Theme;
import zombie.client.ui.anim.Anim;
import zombie.client.ui.anim.Easing;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

/**
 * Dual-pane editor for {@link BlockEsp}:
 * <ul>
 *     <li>Left panel: searchable browser over every registered block with category chips.</li>
 *     <li>Right side panel: added blocks with enable switches, delete buttons, and a docked HSV color picker.</li>
 *     <li>Confirmation modal when adding a shulker box or chest: asks whether to add all variants at once (Yes / No).</li>
 * </ul>
 */
public final class BlockEspScreen extends Screen implements UiLayer {
    private static final float OUTER_PAD = 18f;
    private static final float SIDE_MIN_W = 248f;
    private static final float PANEL_GAP = 10f;
    private static final float HEADER_H = 44f;
    private static final float SEARCH_H = 26f;
    private static final float CHIP_H = 19f;
    private static final float CARD_H = 38f;
    private static final float CARD_GAP = 6f;
    private static final float ENTRY_H = 34f;
    private static final float ENTRY_GAP = 5f;
    private static final float PICKER_H = 152f;
    private static final float FOOTER_H = 36f;

    private static final int[] QUICK_COLORS = {
            0xFF38BDF8, 0xFF34D399, 0xFFFACC15, 0xFFFB923C,
            0xFFF87171, 0xFFE879F9, 0xFFA855F7, 0xFFF1F5F9
    };

    private static final String[] FILTERS = {"All", "Ores", "Containers", "Utilities"};

    private record CatalogItem(Block block, String id, String path, String name, String searchKey, int color, int icon,
                               int categoryMask) {
    }

    private enum PromptKind {
        NONE, SHULKERS, CHESTS
    }

    private static final int CAT_ORE = 1;
    private static final int CAT_CONTAINER = 2;
    private static final int CAT_UTILITY = 4;

    private final Screen parent;
    private final BlockEsp module;
    private final List<CatalogItem> catalog = new ArrayList<>();
    private final List<CatalogItem> filtered = new ArrayList<>();

    private float screenW = 960f;
    private float screenH = 540f;
    private float fade;

    private final StringBuilder search = new StringBuilder();
    private boolean searchFocused = true;
    private float caretTime;
    private int filterIdx;

    private final Anim catalogScroll = new Anim(0f, 16f);
    private final Anim sideScroll = new Anim(0f, 16f);
    private float catalogMaxScroll;
    private float sideMaxScroll;

    private Block selectedBlock;
    private float hue = 0.55f;
    private float sat = 0.72f;
    private float val = 0.96f;
    private int dragMode; // 0 none, 1 SV, 2 Hue

    private PromptKind prompt = PromptKind.NONE;
    private Block promptBlock;
    private List<Block> promptGroup = List.of();
    private final Anim promptAnim = new Anim(0f, 16f);

    public BlockEspScreen(Screen parent, BlockEsp module) {
        super(Text.literal("BlockEsp"));
        this.parent = parent;
        this.module = module;
        buildCatalog();
        applyFilter();
        List<BlockEsp.BlockEntry> initial = module.entries();
        if (!initial.isEmpty()) {
            selectBlock(initial.get(0).block);
        }
    }

    private void buildCatalog() {
        catalog.clear();
        for (Block b : Registries.BLOCK) {
            if (b == Blocks.AIR || b == Blocks.CAVE_AIR || b == Blocks.VOID_AIR) {
                continue;
            }
            Identifier idObj = Registries.BLOCK.getId(b);
            String id = idObj.toString();
            String path = idObj.getPath();
            String name = BlockEsp.displayName(b);
            String key = (name + " " + path + " " + id).toLowerCase(Locale.ROOT);
            int color = BlockEsp.defaultColorFor(b);
            int mask = 0;
            int icon = Icons.CUBE;
            if (path.contains("ore") || path.contains("ancient_debris") || path.contains("raw_")
                    || path.contains("diamond_block") || path.contains("emerald_block")
                    || path.contains("gold_block") || path.contains("netherite_block")
                    || path.contains("amethyst")) {
                mask |= CAT_ORE;
                icon = Icons.DIAMOND;
            }
            if (BlockEsp.isShulkerBox(b) || BlockEsp.isChest(b) || path.contains("barrel")
                    || path.contains("hopper") || path.contains("dispenser") || path.contains("dropper")
                    || path.contains("furnace") || path.contains("smoker")) {
                mask |= CAT_CONTAINER;
                icon = Icons.LAYERS;
            }
            if (path.contains("spawner") || path.contains("obsidian") || path.contains("bedrock")
                    || path.contains("beacon") || path.contains("portal") || path.contains("tnt")
                    || path.contains("anvil") || path.contains("bed") || path.contains("anchor")
                    || path.contains("cobweb") || path.contains("end_crystal") || path.contains("sculk")) {
                mask |= CAT_UTILITY;
                icon = Icons.SPARKLES;
            }
            catalog.add(new CatalogItem(b, id, path, name, key, color, icon, mask));
        }
        catalog.sort(Comparator.comparing(item -> item.name.toLowerCase(Locale.ROOT)));
    }

    private void applyFilter() {
        String q = search.toString().trim().toLowerCase(Locale.ROOT);
        int wantMask = switch (filterIdx) {
            case 1 -> CAT_ORE;
            case 2 -> CAT_CONTAINER;
            case 3 -> CAT_UTILITY;
            default -> 0;
        };
        filtered.clear();
        for (CatalogItem item : catalog) {
            if (wantMask != 0 && (item.categoryMask & wantMask) == 0) {
                continue;
            }
            if (!q.isEmpty() && !item.searchKey.contains(q)) {
                continue;
            }
            filtered.add(item);
        }
        catalogScroll.target(0f);
    }

    private void selectBlock(Block b) {
        selectedBlock = b;
        BlockEsp.BlockEntry e = module.entryOf(b);
        if (e != null) {
            float[] hsv = Colors.toHsv(e.color);
            if (hsv[1] > 0.01f && hsv[2] > 0.01f) {
                hue = hsv[0];
            }
            sat = hsv[1];
            val = hsv[2];
        }
    }

    private void requestAddBlock(Block block) {
        if (block == null) {
            return;
        }
        if (module.contains(block)) {
            selectBlock(block);
            return;
        }
        if (BlockEsp.isShulkerBox(block)) {
            List<Block> group = BlockEsp.allShulkerBoxes();
            if (module.hasUnadded(group)) {
                prompt = PromptKind.SHULKERS;
                promptBlock = block;
                promptGroup = group;
                return;
            }
        } else if (BlockEsp.isChest(block)) {
            List<Block> group = BlockEsp.allChests();
            if (module.hasUnadded(group)) {
                prompt = PromptKind.CHESTS;
                promptBlock = block;
                promptGroup = group;
                return;
            }
        }
        BlockEsp.BlockEntry e = module.addBlock(block, BlockEsp.defaultColorFor(block));
        if (e != null) {
            selectBlock(block);
        }
    }

    private void resolvePrompt(boolean yes) {
        if (prompt == PromptKind.NONE) {
            return;
        }
        if (yes) {
            module.addAll(promptGroup);
            if (promptBlock != null) {
                selectBlock(promptBlock);
            }
        } else if (promptBlock != null) {
            module.addBlock(promptBlock, BlockEsp.defaultColorFor(promptBlock));
            selectBlock(promptBlock);
        }
        prompt = PromptKind.NONE;
        promptBlock = null;
        promptGroup = List.of();
    }

    private Block heldBlock() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) {
            return null;
        }
        ItemStack stack = mc.player.getMainHandStack();
        if (stack.getItem() instanceof BlockItem bi) {
            Block b = bi.getBlock();
            if (b != Blocks.AIR) {
                return b;
            }
        }
        return null;
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
    }

    @Override
    public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    @Override
    public void close() {
        ModuleManager.save();
        MinecraftClient.getInstance().setScreen(parent);
    }

    // ------------------------------------------------------------------ layout math

    private float panelW() {
        return Math.min(860f, Math.max(540f, screenW - OUTER_PAD * 2f));
    }

    private float panelH() {
        return Math.min(484f, Math.max(320f, screenH - OUTER_PAD * 2f));
    }

    private float panelX() {
        return (screenW - panelW()) * 0.5f;
    }

    private float panelY() {
        return (screenH - panelH()) * 0.5f;
    }

    private float sideW() {
        return Math.max(SIDE_MIN_W, Math.min(300f, panelW() * 0.36f));
    }

    private float leftW() {
        return panelW() - sideW() - PANEL_GAP;
    }

    private float sideX() {
        return panelX() + leftW() + PANEL_GAP;
    }

    private float catalogTop() {
        return panelY() + HEADER_H + SEARCH_H + CHIP_H + 22f;
    }

    private float catalogBottom() {
        return panelY() + panelH() - 10f;
    }

    private int gridCols() {
        return leftW() >= 440f ? 3 : 2;
    }

    private float sideListTop() {
        return panelY() + HEADER_H + 4f;
    }

    private float sideListBottom() {
        boolean hasSel = selectedBlock != null && module.contains(selectedBlock);
        return panelY() + panelH() - FOOTER_H - (hasSel ? PICKER_H + 8f : 6f);
    }

    private float pickerTop() {
        return panelY() + panelH() - FOOTER_H - PICKER_H - 2f;
    }

    // ------------------------------------------------------------------ rendering

    @Override
    public void renderUi(Canvas c, float mx, float my, float dt) {
        screenW = c.width() / AquaRenderer.uiScale();
        screenH = c.height() / AquaRenderer.uiScale();
        fade = Math.min(1f, fade + dt * 6.5f);
        caretTime += dt;

        if (selectedBlock != null && !module.contains(selectedBlock)) {
            List<BlockEsp.BlockEntry> list = module.entries();
            selectedBlock = list.isEmpty() ? null : list.get(0).block;
            if (selectedBlock != null) {
                selectBlock(selectedBlock);
            }
        }

        c.pushAlpha(Easing.outCubic(fade));
        c.fill(Shape.rect(0f, 0f, screenW, screenH), 0xA805080D);

        renderLeftPane(c, mx, my, dt);
        renderSidePane(c, mx, my, dt);

        float pt = Easing.outCubic(promptAnim.update(dt, prompt != PromptKind.NONE ? 1f : 0f));
        if (pt > 0.01f) {
            renderPrompt(c, mx, my, pt);
        }
        c.popAlpha();
    }

    private void renderLeftPane(Canvas c, float mx, float my, float dt) {
        float px = panelX();
        float py = panelY();
        float pw = leftW();
        float ph = panelH();

        Glass.pane(c, Shape.rect(px, py, pw, ph, Theme.RADIUS), 24f);

        // Header
        float hy = py + HEADER_H * 0.5f;
        c.icon(Icons.LAYERS, px + 20f, hy, 13f, Theme.accent);
        c.text(Fonts.TEXT_BOLD, "BlockEsp — block picker", px + 34f, hy, 12.5f, Theme.TEXT);
        String countTxt = filtered.size() + " / " + catalog.size();
        float rightEdge = px + pw - 14f;
        Block held = heldBlock();
        if (held != null) {
            String hLabel = "+ In hand";
            float bw = Fonts.TEXT_BOLD.width(hLabel, 8.5f) + 16f;
            float bx = rightEdge - bw;
            float by = hy - 10f;
            boolean hov = inside(mx, my, bx, by, bw, 20f) && prompt == PromptKind.NONE;
            c.rect(bx, by, bw, 20f, 10f, hov ? Colors.alpha(Theme.accent, 0.34f) : Colors.alpha(Theme.accent, 0.20f));
            c.stroke(Shape.rect(bx, by, bw, 20f, 10f), 0.7f, Colors.alpha(Theme.accent, 0.55f));
            c.textCentered(Fonts.TEXT_BOLD, hLabel, bx + bw * 0.5f, hy, 8.5f, Theme.TEXT);
            rightEdge = bx - 8f;
        }
        c.textRight(Fonts.TEXT, countTxt, rightEdge, hy, 8.5f, Theme.TEXT_FAINT);

        // Search input
        float sx = px + 12f;
        float sy = py + HEADER_H;
        float sw = pw - 24f;
        Shape searchShape = Shape.rect(sx, sy, sw, SEARCH_H, 8f);
        c.fill(searchShape, Theme.WELL);
        c.stroke(searchShape, searchFocused ? 1f : 0.7f,
                searchFocused ? Colors.alpha(Theme.accent, 0.7f) : Theme.HAIRLINE);
        c.icon(Icons.SEARCH, sx + 13f, sy + SEARCH_H * 0.5f, 10f, Theme.TEXT_DIM);
        float textX = sx + 26f;
        String q = search.toString();
        if (q.isEmpty()) {
            c.text(Fonts.TEXT, "Search any block (e.g. shulker, chest, diamond_ore)...",
                    textX, sy + SEARCH_H * 0.5f, 9f, Theme.TEXT_FAINT);
        } else {
            c.text(Fonts.TEXT, q, textX, sy + SEARCH_H * 0.5f, 9.5f, Theme.TEXT);
        }
        if (searchFocused && (caretTime % 1f) < 0.55f) {
            float cw = Fonts.TEXT.width(q, 9.5f);
            c.rect(textX + cw + 1.5f, sy + 6f, 1.2f, SEARCH_H - 12f, 0.5f, Theme.accent);
        }
        if (!q.isEmpty()) {
            float cx = sx + sw - 14f;
            float cy = sy + SEARCH_H * 0.5f;
            c.icon(Icons.CLOSE, cx, cy, 8.5f, inside(mx, my, cx - 9f, cy - 9f, 18f, 18f) ? Theme.TEXT : Theme.TEXT_FAINT);
        }

        // Category chips
        float cy = sy + SEARCH_H + 7f;
        float chipX = sx;
        for (int i = 0; i < FILTERS.length; i++) {
            float cw = Fonts.TEXT_BOLD.width(FILTERS[i], 8.5f) + 18f;
            boolean sel = i == filterIdx;
            boolean hov = inside(mx, my, chipX, cy, cw, CHIP_H) && prompt == PromptKind.NONE;
            int bg = sel ? Colors.alpha(Theme.accent, 0.25f)
                    : hov ? Theme.SURFACE_HOVER : Theme.WELL;
            c.rect(chipX, cy, cw, CHIP_H, CHIP_H * 0.5f, bg);
            if (sel) {
                c.stroke(Shape.rect(chipX, cy, cw, CHIP_H, CHIP_H * 0.5f), 0.8f, Colors.alpha(Theme.accent, 0.7f));
            }
            c.textCentered(Fonts.TEXT_BOLD, FILTERS[i], chipX + cw * 0.5f, cy + CHIP_H * 0.5f, 8.5f,
                    sel ? Theme.TEXT : Theme.TEXT_DIM);
            chipX += cw + 6f;
        }

        // Scrollable catalog grid
        float top = catalogTop();
        float bottom = catalogBottom();
        float viewH = Math.max(10f, bottom - top);
        int cols = gridCols();
        int rows = (filtered.size() + cols - 1) / cols;
        float contentH = rows * (CARD_H + CARD_GAP) - CARD_GAP;
        catalogMaxScroll = Math.max(0f, contentH - viewH);
        catalogScroll.target(clamp(catalogScroll.target(), 0f, catalogMaxScroll));
        float scroll = catalogScroll.update(dt, catalogScroll.target());

        float cardW = (sw - CARD_GAP * (cols - 1) - 6f) / cols;
        c.pushClip(sx - 2f, top, sw + 4f, viewH);
        int firstRow = Math.max(0, (int) Math.floor(scroll / (CARD_H + CARD_GAP)));
        int lastRow = Math.min(rows - 1, (int) Math.ceil((scroll + viewH) / (CARD_H + CARD_GAP)));
        for (int r = firstRow; r <= lastRow; r++) {
            float ry = top + r * (CARD_H + CARD_GAP) - scroll;
            for (int col = 0; col < cols; col++) {
                int idx = r * cols + col;
                if (idx >= filtered.size()) {
                    break;
                }
                CatalogItem item = filtered.get(idx);
                float rx = sx + col * (cardW + CARD_GAP);
                BlockEsp.BlockEntry entry = module.entryOf(item.block);
                boolean added = entry != null;
                boolean hov = prompt == PromptKind.NONE
                        && my >= top && my <= bottom
                        && inside(mx, my, rx, ry, cardW, CARD_H);
                int swatchColor = added ? entry.color : item.color;
                Shape cardShape = Shape.rect(rx, ry, cardW, CARD_H, 8f);
                c.fill(cardShape, added ? Colors.alpha(swatchColor, hov ? 0.22f : 0.14f)
                        : hov ? Theme.SURFACE_HOVER : Theme.WELL);
                c.stroke(cardShape, added ? 0.9f : 0.6f,
                        added ? Colors.alpha(swatchColor, 0.72f) : hov ? Theme.HAIRLINE : Colors.alpha(0xFFFFFFFF, 0.05f));

                // 2.5D rounded block icon badge
                float bx = rx + 6f;
                float by = ry + 6f;
                float bs = CARD_H - 12f;
                Shape badge = Shape.rect(bx, by, bs, bs, 6f);
                c.fill(badge, Colors.alpha(swatchColor, 0.26f));
                c.gradientV(badge, Colors.alpha(0xFFFFFFFF, 0.20f), Colors.alpha(0xFF000000, 0.18f));
                c.stroke(badge, 0.8f, Colors.alpha(swatchColor, 0.85f));
                c.icon(item.icon, bx + bs * 0.5f, by + bs * 0.5f, 11.5f, Colors.lerp(swatchColor, 0xFFFFFFFF, 0.35f));

                float tx = bx + bs + 6f;
                float maxTextW = cardW - bs - 28f;
                c.text(Fonts.TEXT_BOLD, ellipsize(item.name, Fonts.TEXT_BOLD, 8.7f, maxTextW),
                        tx, ry + 13.5f, 8.7f, Theme.TEXT);
                c.text(Fonts.TEXT, ellipsize(item.path, Fonts.TEXT, 7.2f, maxTextW),
                        tx, ry + 26f, 7.2f, Theme.TEXT_FAINT);

                // Plus / Check indicator
                float ix = rx + cardW - 12f;
                float iy = ry + CARD_H * 0.5f;
                c.icon(added ? Icons.CHECK_CIRCLE : Icons.ADD, ix, iy, added ? 10.5f : 9.5f,
                        added ? swatchColor : hov ? Theme.TEXT : Theme.TEXT_FAINT);
            }
        }
        c.popClip();

        if (filtered.isEmpty()) {
            c.textCentered(Fonts.TEXT, "Nothing found", px + pw * 0.5f, top + viewH * 0.5f, 10.5f, Theme.TEXT_FAINT);
        }

        // Scrollbar
        if (catalogMaxScroll > 1f) {
            float sbH = Math.max(24f, viewH * viewH / (viewH + catalogMaxScroll));
            float sbY = top + (viewH - sbH) * (scroll / catalogMaxScroll);
            c.rect(px + pw - 6f, sbY, 2.5f, sbH, 1.25f, Colors.alpha(Theme.TEXT_FAINT, 0.55f));
        }
    }

    private void renderSidePane(Canvas c, float mx, float my, float dt) {
        float sx = sideX();
        float py = panelY();
        float sw = sideW();
        float ph = panelH();

        Glass.pane(c, Shape.rect(sx, py, sw, ph, Theme.RADIUS), 24f);

        List<BlockEsp.BlockEntry> list = module.entries();
        float hy = py + HEADER_H * 0.5f;
        c.icon(Icons.PALETTE, sx + 18f, hy, 12f, Theme.accent);
        c.text(Fonts.TEXT_BOLD, "Added blocks", sx + 31f, hy, 11.5f, Theme.TEXT);
        c.textRight(Fonts.TEXT_BOLD, String.valueOf(list.size()), sx + sw - 14f, hy, 9.5f, Theme.accent);

        float pad = 10f;
        float iw = sw - pad * 2f;
        float listTop = sideListTop();
        float listBottom = sideListBottom();
        float viewH = Math.max(20f, listBottom - listTop);
        float contentH = list.size() * (ENTRY_H + ENTRY_GAP) - ENTRY_GAP;
        sideMaxScroll = Math.max(0f, contentH - viewH);
        sideScroll.target(clamp(sideScroll.target(), 0f, sideMaxScroll));
        float scroll = sideScroll.update(dt, sideScroll.target());

        if (list.isEmpty()) {
            c.textCentered(Fonts.TEXT, "The list is empty", sx + sw * 0.5f, listTop + viewH * 0.45f, 10f, Theme.TEXT_DIM);
            c.textCentered(Fonts.TEXT, "Click any block on the left", sx + sw * 0.5f, listTop + viewH * 0.45f + 16f,
                    8.2f, Theme.TEXT_FAINT);
        } else {
            c.pushClip(sx + 6f, listTop, sw - 12f, viewH);
            for (int i = 0; i < list.size(); i++) {
                BlockEsp.BlockEntry e = list.get(i);
                float ry = listTop + i * (ENTRY_H + ENTRY_GAP) - scroll;
                if (ry + ENTRY_H < listTop || ry > listBottom) {
                    continue;
                }
                boolean sel = e.block == selectedBlock;
                boolean hov = prompt == PromptKind.NONE && my >= listTop && my <= listBottom
                        && inside(mx, my, sx + pad, ry, iw - 4f, ENTRY_H);
                Shape row = Shape.rect(sx + pad, ry, iw - 4f, ENTRY_H, 8f);
                c.fill(row, sel ? Colors.alpha(e.color, 0.20f)
                        : hov ? Theme.SURFACE_HOVER : Theme.WELL);
                c.stroke(row, sel ? 1.0f : 0.6f,
                        sel ? Colors.alpha(e.color, 0.85f) : Colors.alpha(0xFFFFFFFF, 0.05f));

                // Color swatch
                float swX = sx + pad + 7f;
                float swY = ry + (ENTRY_H - 18f) * 0.5f;
                Shape swShape = Shape.rect(swX, swY, 18f, 18f, 5f);
                c.fill(swShape, e.enabled ? e.color : Colors.alpha(e.color, 0.35f));
                c.stroke(swShape, 0.8f, Colors.alpha(0xFFFFFFFF, 0.28f));

                float maxW = iw - 74f;
                c.text(Fonts.TEXT_BOLD, ellipsize(e.name, Fonts.TEXT_BOLD, 8.7f, maxW),
                        swX + 24f, ry + 12f, 8.7f, e.enabled ? Theme.TEXT : Theme.TEXT_FAINT);
                c.text(Fonts.TEXT, String.format(Locale.ROOT, "#%06X", e.color & 0xFFFFFF),
                        swX + 24f, ry + 23.5f, 7.2f, Theme.TEXT_FAINT);

                // Visibility toggle eye
                float eyeX = sx + pad + iw - 38f;
                float midY = ry + ENTRY_H * 0.5f;
                c.icon(e.enabled ? Icons.EYE : Icons.EYE_OFF, eyeX, midY, 10.5f,
                        e.enabled ? Theme.TEXT_DIM : Theme.TEXT_FAINT);

                // Delete cross
                float delX = sx + pad + iw - 17f;
                boolean delHov = prompt == PromptKind.NONE && inside(mx, my, delX - 8f, midY - 9f, 16f, 18f);
                c.icon(Icons.DELETE, delX, midY, 9.5f, delHov ? 0xFFFF5E6C : Theme.TEXT_FAINT);
            }
            c.popClip();

            if (sideMaxScroll > 1f) {
                float sbH = Math.max(20f, viewH * viewH / (viewH + sideMaxScroll));
                float sbY = listTop + (viewH - sbH) * (scroll / sideMaxScroll);
                c.rect(sx + sw - 5f, sbY, 2f, sbH, 1f, Colors.alpha(Theme.TEXT_FAINT, 0.55f));
            }
        }

        // Docked per-block color picker
        BlockEsp.BlockEntry sel = selectedBlock != null ? module.entryOf(selectedBlock) : null;
        if (sel != null) {
            renderPicker(c, mx, my, sx + pad, pickerTop(), iw, sel);
        }

        // Footer buttons
        float fy = py + ph - FOOTER_H + 5f;
        float btnH = 24f;
        float clearW = 72f;
        float doneW = iw - clearW - 6f;
        boolean clearHov = prompt == PromptKind.NONE && inside(mx, my, sx + pad, fy, clearW, btnH);
        boolean doneHov = prompt == PromptKind.NONE && inside(mx, my, sx + pad + clearW + 6f, fy, doneW, btnH);
        c.rect(sx + pad, fy, clearW, btnH, 8f, clearHov ? Theme.SURFACE_ACTIVE : Theme.SURFACE_HOVER);
        c.textCentered(Fonts.TEXT_BOLD, "Clear all", sx + pad + clearW * 0.5f, fy + btnH * 0.5f, 8.8f,
                list.isEmpty() ? Theme.TEXT_FAINT : Theme.TEXT_DIM);
        c.rect(sx + pad + clearW + 6f, fy, doneW, btnH, 8f,
                doneHov ? Colors.lerp(Theme.accent, 0xFFFFFFFF, 0.14f) : Theme.accent);
        c.textCentered(Fonts.TEXT_BOLD, "Done", sx + pad + clearW + 6f + doneW * 0.5f, fy + btnH * 0.5f, 9.2f,
                Theme.ON_ACCENT);
    }

    private void renderPicker(Canvas c, float mx, float my, float px, float py, float pw, BlockEsp.BlockEntry sel) {
        Shape box = Shape.rect(px, py, pw, PICKER_H, 10f);
        c.fill(box, Colors.alpha(Theme.WELL, 0.9f));
        c.stroke(box, 0.7f, Colors.alpha(sel.color, 0.45f));

        float pad = 8f;
        float innerW = pw - pad * 2f;
        float headerY = py + 12f;
        c.text(Fonts.TEXT_BOLD, ellipsize("Colour: " + sel.name, Fonts.TEXT_BOLD, 8.5f, innerW - 56f),
                px + pad, headerY, 8.5f, Theme.TEXT);
        c.textRight(Fonts.TEXT, String.format(Locale.ROOT, "#%06X", sel.color & 0xFFFFFF),
                px + pw - pad, headerY, 8.0f, sel.color);

        float svY = py + 24f;
        float svH = 74f;
        c.saturationValueField(Shape.rect(px + pad, svY, innerW, svH, 6f), Colors.hsv(hue, 1f, 1f));
        float kx = px + pad + sat * innerW;
        float ky = svY + (1f - val) * svH;
        c.circle(kx, ky, 5f, Theme.KNOB);
        c.circle(kx, ky, 3.6f, sel.color);

        float hueY = svY + svH + 8f;
        float barH = 10f;
        c.hueBar(Shape.rect(px + pad, hueY, innerW, barH, barH * 0.5f));
        float r = barH * 0.5f;
        float hx = px + pad + r + hue * (innerW - barH);
        c.circle(hx, hueY + r, 5.8f, Theme.KNOB);
        c.circle(hx, hueY + r, 4.2f, Colors.hsv(hue, 1f, 1f));

        // Quick preset color dots
        float dotY = hueY + barH + 14f;
        float gap = (innerW - QUICK_COLORS.length * 14f) / Math.max(1, QUICK_COLORS.length - 1);
        for (int i = 0; i < QUICK_COLORS.length; i++) {
            float dx = px + pad + i * (14f + gap);
            int qc = QUICK_COLORS[i];
            boolean match = (qc & 0xFFFFFF) == (sel.color & 0xFFFFFF);
            c.circle(dx + 7f, dotY, 6.5f, qc);
            if (match || (prompt == PromptKind.NONE && inside(mx, my, dx, dotY - 7f, 14f, 14f))) {
                c.ring(dx + 7f, dotY, 7.6f, 1.3f, 0xFFFFFFFF);
            }
        }
    }

    private void renderPrompt(Canvas c, float mx, float my, float t) {
        c.pushAlpha(t);
        c.fill(Shape.rect(0f, 0f, screenW, screenH), 0x8A03060A);
        float mw = 310f;
        float mh = 128f;
        float mx0 = (screenW - mw) * 0.5f;
        float my0 = (screenH - mh) * 0.5f + (1f - t) * 10f;
        Shape modal = Shape.rect(mx0, my0, mw, mh, 14f);
        Glass.pane(c, modal, 30f);
        c.stroke(modal, 1f, Colors.alpha(Theme.accent, 0.55f));

        String title = prompt == PromptKind.SHULKERS
                ? "Add every shulker at once?"
                : "Add every chest at once?";
        String sub = prompt == PromptKind.SHULKERS
                ? "Including the plain and every coloured shulker (" + promptGroup.size() + " pcs)"
                : "Plain, trapped, ender chest and variants (" + promptGroup.size() + " pcs)";

        c.icon(Icons.LAYERS, mx0 + mw * 0.5f, my0 + 24f, 15f, Theme.accent);
        c.textCentered(Fonts.TEXT_BOLD, title, mx0 + mw * 0.5f, my0 + 48f, 12f, Theme.TEXT);
        c.textCentered(Fonts.TEXT, sub, mx0 + mw * 0.5f, my0 + 67f, 8.6f, Theme.TEXT_DIM);

        float bw = (mw - 34f) * 0.5f;
        float bh = 28f;
        float by = my0 + mh - bh - 16f;
        float yesX = mx0 + 14f;
        float noX = yesX + bw + 6f;
        boolean yesHov = inside(mx, my, yesX, by, bw, bh);
        boolean noHov = inside(mx, my, noX, by, bw, bh);
        c.rect(yesX, by, bw, bh, 9f, yesHov ? Colors.lerp(Theme.accent, 0xFFFFFFFF, 0.14f) : Theme.accent);
        c.textCentered(Fonts.TEXT_BOLD, "Yes", yesX + bw * 0.5f, by + bh * 0.5f, 10f, Theme.ON_ACCENT);
        c.rect(noX, by, bw, bh, 9f, noHov ? Theme.SURFACE_ACTIVE : Theme.SURFACE_HOVER);
        c.textCentered(Fonts.TEXT_BOLD, "No", noX + bw * 0.5f, by + bh * 0.5f, 10f, Theme.TEXT);
        c.popAlpha();
    }

    // ------------------------------------------------------------------ input

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        float mx = AquaRenderer.fromGuiScaled(click.x());
        float my = AquaRenderer.fromGuiScaled(click.y());
        int button = click.button();

        if (prompt != PromptKind.NONE) {
            if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
                float mw = 310f;
                float mh = 128f;
                float mx0 = (screenW - mw) * 0.5f;
                float my0 = (screenH - mh) * 0.5f;
                float bw = (mw - 34f) * 0.5f;
                float bh = 28f;
                float by = my0 + mh - bh - 16f;
                float yesX = mx0 + 14f;
                float noX = yesX + bw + 6f;
                if (inside(mx, my, yesX, by, bw, bh)) {
                    resolvePrompt(true);
                } else if (inside(mx, my, noX, by, bw, bh)) {
                    resolvePrompt(false);
                }
            }
            return true;
        }

        if (button != GLFW.GLFW_MOUSE_BUTTON_LEFT) {
            return true;
        }

        // Left panel header "+ In hand"
        float px = panelX();
        float py = panelY();
        float pw = leftW();
        float hy = py + HEADER_H * 0.5f;
        Block held = heldBlock();
        if (held != null) {
            String hLabel = "+ In hand";
            float bw = Fonts.TEXT_BOLD.width(hLabel, 8.5f) + 16f;
            float bx = px + pw - 14f - bw;
            if (inside(mx, my, bx, hy - 10f, bw, 20f)) {
                requestAddBlock(held);
                return true;
            }
        }

        // Search bar
        float sx = px + 12f;
        float sy = py + HEADER_H;
        float sw = pw - 24f;
        if (inside(mx, my, sx, sy, sw, SEARCH_H)) {
            if (!search.isEmpty() && mx >= sx + sw - 24f) {
                search.setLength(0);
                applyFilter();
            }
            searchFocused = true;
            caretTime = 0f;
            return true;
        }
        searchFocused = false;

        // Category filter chips
        float cy = sy + SEARCH_H + 7f;
        float chipX = sx;
        for (int i = 0; i < FILTERS.length; i++) {
            float cw = Fonts.TEXT_BOLD.width(FILTERS[i], 8.5f) + 18f;
            if (inside(mx, my, chipX, cy, cw, CHIP_H)) {
                filterIdx = i;
                applyFilter();
                return true;
            }
            chipX += cw + 6f;
        }

        // Left catalog grid
        float top = catalogTop();
        float bottom = catalogBottom();
        if (inside(mx, my, sx, top, sw, bottom - top)) {
            int cols = gridCols();
            float cardW = (sw - CARD_GAP * (cols - 1) - 6f) / cols;
            float scroll = catalogScroll.get();
            int col = (int) Math.floor((mx - sx) / (cardW + CARD_GAP));
            int row = (int) Math.floor((my - top + scroll) / (CARD_H + CARD_GAP));
            if (col >= 0 && col < cols && row >= 0) {
                float rx = sx + col * (cardW + CARD_GAP);
                float ry = top + row * (CARD_H + CARD_GAP) - scroll;
                int idx = row * cols + col;
                if (idx >= 0 && idx < filtered.size() && inside(mx, my, rx, ry, cardW, CARD_H)) {
                    requestAddBlock(filtered.get(idx).block);
                    return true;
                }
            }
        }

        // Side panel
        float rx = sideX();
        float rw = sideW();
        float pad = 10f;
        float iw = rw - pad * 2f;
        float listTop = sideListTop();
        float listBottom = sideListBottom();
        List<BlockEsp.BlockEntry> list = module.entries();
        if (inside(mx, my, rx + pad, listTop, iw, listBottom - listTop)) {
            float scroll = sideScroll.get();
            for (int i = 0; i < list.size(); i++) {
                float ry = listTop + i * (ENTRY_H + ENTRY_GAP) - scroll;
                if (inside(mx, my, rx + pad, ry, iw - 4f, ENTRY_H)) {
                    BlockEsp.BlockEntry e = list.get(i);
                    float midY = ry + ENTRY_H * 0.5f;
                    float eyeX = rx + pad + iw - 38f;
                    float delX = rx + pad + iw - 17f;
                    if (inside(mx, my, delX - 9f, midY - 11f, 18f, 22f)) {
                        module.remove(e.block);
                    } else if (inside(mx, my, eyeX - 9f, midY - 11f, 18f, 22f)) {
                        module.setEnabled(e.block, !e.enabled);
                    } else {
                        selectBlock(e.block);
                    }
                    return true;
                }
            }
        }

        // Color picker
        BlockEsp.BlockEntry sel = selectedBlock != null ? module.entryOf(selectedBlock) : null;
        if (sel != null) {
            float pt = pickerTop();
            float pPad = 8f;
            float pX = rx + pad + pPad;
            float pW = iw - pPad * 2f;
            float svY = pt + 24f;
            float svH = 74f;
            float hueY = svY + svH + 8f;
            float barH = 10f;
            float dotY = hueY + barH + 14f;
            if (inside(mx, my, pX - 3f, svY - 3f, pW + 6f, svH + 6f)) {
                dragMode = 1;
                updatePickerDrag(mx, my);
                return true;
            }
            if (inside(mx, my, pX - 3f, hueY - 4f, pW + 6f, barH + 8f)) {
                dragMode = 2;
                updatePickerDrag(mx, my);
                return true;
            }
            float gap = (pW - QUICK_COLORS.length * 14f) / Math.max(1, QUICK_COLORS.length - 1);
            for (int i = 0; i < QUICK_COLORS.length; i++) {
                float dx = pX + i * (14f + gap);
                if (inside(mx, my, dx - 1f, dotY - 8f, 16f, 16f)) {
                    int qc = QUICK_COLORS[i];
                    module.setColor(sel.block, qc);
                    float[] hsv = Colors.toHsv(qc);
                    if (hsv[1] > 0.01f) {
                        hue = hsv[0];
                    }
                    sat = hsv[1];
                    val = hsv[2];
                    return true;
                }
            }
        }

        // Footer buttons
        float fy = py + panelH() - FOOTER_H + 5f;
        float btnH = 24f;
        float clearW = 72f;
        float doneW = iw - clearW - 6f;
        if (inside(mx, my, rx + pad, fy, clearW, btnH)) {
            module.clearAll();
            selectedBlock = null;
            return true;
        }
        if (inside(mx, my, rx + pad + clearW + 6f, fy, doneW, btnH)) {
            close();
            return true;
        }
        return true;
    }

    @Override
    public boolean mouseDragged(Click click, double offsetX, double offsetY) {
        if (dragMode != 0 && selectedBlock != null && prompt == PromptKind.NONE) {
            float mx = AquaRenderer.fromGuiScaled(click.x());
            float my = AquaRenderer.fromGuiScaled(click.y());
            updatePickerDrag(mx, my);
            return true;
        }
        return super.mouseDragged(click, offsetX, offsetY);
    }

    private void updatePickerDrag(float mx, float my) {
        if (selectedBlock == null) {
            return;
        }
        float pad = 10f;
        float pPad = 8f;
        float pX = sideX() + pad + pPad;
        float pW = sideW() - pad * 2f - pPad * 2f;
        float svY = pickerTop() + 24f;
        float svH = 74f;
        if (dragMode == 1) {
            sat = clamp((mx - pX) / pW, 0f, 1f);
            val = 1f - clamp((my - svY) / svH, 0f, 1f);
        } else if (dragMode == 2) {
            float r = 5f;
            hue = clamp((mx - pX - r) / Math.max(1f, pW - r * 2f), 0f, 0.9999f);
        }
        module.setColor(selectedBlock, Colors.hsv(hue, sat, val));
    }

    @Override
    public boolean mouseReleased(Click click) {
        dragMode = 0;
        return super.mouseReleased(click);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        if (prompt != PromptKind.NONE) {
            return true;
        }
        float mx = AquaRenderer.fromGuiScaled(mouseX);
        float delta = (float) verticalAmount * 44f;
        if (mx >= sideX()) {
            sideScroll.target(clamp(sideScroll.target() - delta, 0f, sideMaxScroll));
        } else {
            catalogScroll.target(clamp(catalogScroll.target() - delta, 0f, catalogMaxScroll));
        }
        return true;
    }

    @Override
    public boolean keyPressed(KeyInput input) {
        int key = input.key();
        if (prompt != PromptKind.NONE) {
            if (key == GLFW.GLFW_KEY_ESCAPE) {
                prompt = PromptKind.NONE;
                promptBlock = null;
                promptGroup = List.of();
            } else if (key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER) {
                resolvePrompt(true);
            }
            return true;
        }
        if (key == GLFW.GLFW_KEY_ESCAPE) {
            if (!search.isEmpty() && searchFocused) {
                search.setLength(0);
                applyFilter();
            } else {
                close();
            }
            return true;
        }
        if (searchFocused && key == GLFW.GLFW_KEY_BACKSPACE && search.length() > 0) {
            if (input.hasCtrl()) {
                search.setLength(0);
            } else {
                search.setLength(search.offsetByCodePoints(search.length(), -1));
            }
            caretTime = 0f;
            applyFilter();
            return true;
        }
        if (key == GLFW.GLFW_KEY_F && input.hasCtrl()) {
            searchFocused = true;
            caretTime = 0f;
            return true;
        }
        return super.keyPressed(input);
    }

    @Override
    public boolean charTyped(CharInput input) {
        if (prompt != PromptKind.NONE || !input.isValidChar()) {
            return false;
        }
        searchFocused = true;
        if (search.length() < 40) {
            search.append(input.asString());
            caretTime = 0f;
            applyFilter();
        }
        return true;
    }

    // ------------------------------------------------------------------ helpers

    private static boolean inside(float mx, float my, float x, float y, float w, float h) {
        return mx >= x && my >= y && mx < x + w && my < y + h;
    }

    private static float clamp(float v, float lo, float hi) {
        return Math.max(lo, Math.min(hi, v));
    }

    private static String ellipsize(String text, zombie.client.render.font.SdfFont font, float size, float maxW) {
        if (text == null || text.isEmpty() || font.width(text, size) <= maxW) {
            return text == null ? "" : text;
        }
        String ell = "…";
        int end = text.length();
        while (end > 1 && font.width(text.substring(0, end) + ell, size) > maxW) {
            end = text.offsetByCodePoints(end, -1);
        }
        return text.substring(0, Math.max(1, end)) + ell;
    }
}
