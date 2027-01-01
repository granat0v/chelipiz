package zombie.client.aqua.hud;

import zombie.client.aqua.TopHud;
import zombie.client.aqua.config.ConfigManager;
import zombie.client.ui.menu.ClickGuiScreen;
import zombie.client.ui.menu.HudEditorScreen;
import zombie.mixin.client.BossBarHudAccessor;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.ModuleManager;
import zombie.client.module.impl.Hud;
import zombie.client.aqua.GuiSettings;
import zombie.client.module.impl.Scoreboard;
import zombie.client.module.setting.KeybindUtil;
import zombie.client.aqua.render.AquaPipelines;
import zombie.client.aqua.render.BlurRenderer;
import zombie.client.aqua.render.ColorUtil;
import zombie.client.aqua.render.FontManager;
import zombie.client.aqua.render.IconManager;
import zombie.client.aqua.render.MathUtil;
import zombie.client.aqua.render.OdometerRenderer;
import zombie.client.aqua.render.Render2DEngine;
import zombie.client.aqua.render.RichTextRenderer;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.PlayerSkinDrawer;
import net.minecraft.client.gui.hud.ClientBossBar;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.boss.BossBar;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardEntry;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.Team;
import net.minecraft.scoreboard.number.NumberFormat;
import net.minecraft.scoreboard.number.StyledNumberFormat;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Arm;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;
import org.joml.Vector2f;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

/**
 * Aquamarine HUD v3 Orchestrator:
 * - Registered BEFORE VanillaHudElements.CHAT so HUD never covers chat.
 * - Global HUD scale, physical drag inertia/tilt, hover-only contextual hints.
 * - Rolling odometer digit animations across all numeric counters.
 * - Dynamic Island v3 (larger/rounder, borderless side Time/Ping, BossBar expansion).
 * - Working OS MediaPlayer (with Under-Island docking & clickable Prev/Play/Next).
 * - Clipped 3D TargetHud entity viewport + distance toggle.
 * - Dedicated Scoreboard module with full RichText symbols/colors & server title header.
 * - Minimalist Potions, compact texture-tight Armor, ArrayList, smooth headerless Hotbar,
 *   and fixed bottom-corner headerless Speed+XYZ bar lifting cleanly on Chat open.
 */
public final class HudManager {
    public static final HudManager INSTANCE = new HudManager();

    private static final DateTimeFormatter TIME_FMT = DateTimeFormatter.ofPattern("HH:mm");
    private static final EquipmentSlot[] ARMOR_SLOTS = {
            EquipmentSlot.HEAD,
            EquipmentSlot.CHEST,
            EquipmentSlot.LEGS,
            EquipmentSlot.FEET
    };
    private static final Comparator<ScoreboardEntry> SCOREBOARD_COMPARATOR = Comparator
            .comparing(ScoreboardEntry::value)
            .reversed()
            .thenComparing(ScoreboardEntry::owner, String.CASE_INSENSITIVE_ORDER);

    public final HudPanelBox islandBox;
    public final HudPanelBox mediaBox;
    public final HudPanelBox keybindsBox;
    public final HudPanelBox cooldownsBox;
    public final HudPanelBox potionsBox;
    public final HudPanelBox inventoryBox;
    public final HudPanelBox armorBox;
    public final HudPanelBox targetBox;
    public final HudPanelBox arrayListBox;
    public final HudPanelBox scoreboardBox;
    public final HudPanelBox hotbarBox;
    public final HudPanelBox notificationsBox;

    private final List<HudPanelBox> allBoxes;

    private final long sessionStartMs = System.currentTimeMillis();
    private long lastFrameNs = 0L;

    // Island v3 smooth state & BossBar tracking
    private float islandCenterW = 166.0f;
    private float islandCenterH = 30.0f;
    private float islandPlaneAnim = 0.0f;
    private float islandBossAnim = 0.0f;
    /** Client-name reveal on the island (v1 behaviour: hover the logo). */
    private float islandNameAnim = 0.0f;
    /** Unscaled offset of the island capsule centre inside its cluster bounds. */
    private float islandCenterOffsetX = 0.0f;
    private float lastIslandCenterMidX = 240.0f;
    private float lastIslandBottomY = 38.0f;
    private final Map<UUID, Float> smoothBossPercents = new HashMap<>();

    // MediaPlayer interactive button hit rects (in logical HUD coordinates)
    private float mediaPrevX, mediaPrevY, mediaBtnSize;
    private float mediaPlayX, mediaPlayY;
    private float mediaNextX, mediaNextY;
    private boolean mediaButtonsVisible = false;
    private float mediaSmoothProgress = 0.0f;

    // Target HUD combat tracking & smooth HP
    private LivingEntity trackedTarget = null;
    private long lastTargetSeenMs = 0L;
    private float targetSmoothHp = 20.0f;
    private float targetSmoothAbsorb = 0.0f;

    // Potion max-duration cache
    private final Map<RegistryEntry<StatusEffect>, Integer> potionMaxTicks = new HashMap<>();

    // ArrayList per-module slide animation
    private final Map<String, Float> arraySlideAnims = new HashMap<>();

    // Hotbar snappy smooth slot highlight & chat lift animation
    private float smoothHotbarSlot = 0.0f;
    private boolean hotbarInitialized = false;
    private float bottomInfoPresence = 1.0f;
    private float chatLiftAnim = 0.0f;

    // Scoreboard smooth presence
    private float scoreboardPresence = 0.0f;

    // Drag, snap & hover-only contextual hint state
    private HudPanelBox draggingBox = null;
    private HudPanelBox lastHoveredBox = null;
    private float hoverHintAlpha = 0.0f;
    private float dragOffsetX = 0.0f;
    private float dragOffsetY = 0.0f;
    private boolean snappedCenterX = false;
    private boolean snappedCenterY = false;

    // Per-element resize in the editor: corner-handle drag / mouse wheel
    private HudPanelBox resizingBox = null;
    private float resizeStartScale = 1.0f;
    private float resizeStartDist = 1.0f;
    private float resizeAnchorX = 0.0f;
    private float resizeAnchorY = 0.0f;
    private boolean scalesDirty = false;

    private HudManager() {
        Hud hud = Hud.INSTANCE;
        Scoreboard sb = Scoreboard.INSTANCE;

        islandBox = new HudPanelBox("island", "Island", "zombie_logo", hud.showIsland, null, 0.500f, 0.008f);
        mediaBox = new HudPanelBox("media", "Media", "music", hud.showMedia, hud.headerMedia, 0.500f, 0.090f);
        keybindsBox = new HudPanelBox("keybinds", "Keybinds", "keyboard", hud.showKeybinds, hud.headerKeybinds, 0.012f, 0.020f);
        cooldownsBox = new HudPanelBox("cooldowns", "Cooldowns", "timer", hud.showCooldowns, hud.headerCooldowns, 0.012f, 0.280f);

        arrayListBox = new HudPanelBox("arraylist", "ArrayList", "list", hud.showArrayList, null, 0.988f, 0.018f);
        potionsBox = new HudPanelBox("potions", "Potions", "flask", hud.showPotions, hud.headerPotions, 0.988f, 0.165f);
        scoreboardBox = new HudPanelBox("scoreboard", "Scoreboard", "trophy",
                sb::isEnabled, sb.showHeader, 0.988f, 0.460f);
        inventoryBox = new HudPanelBox("inventory", "Inventory", "package_box", hud.showInventory, hud.headerInventory, 0.988f, 0.785f);

        armorBox = new HudPanelBox("armor", "Armor", "shield", hud.showArmor, null, 0.585f, 0.912f);
        targetBox = new HudPanelBox("target", "Target", "crosshair", hud.showTarget, hud.headerTarget, 0.500f, 0.720f);
        hotbarBox = new HudPanelBox("hotbar", "Hotbar", "layers", hud.showHotbar, null, 0.500f, 0.992f);
        notificationsBox = new HudPanelBox("notifications", "Notifications", "bell", hud.showNotifications, null, 0.985f, 0.880f);

        allBoxes = List.of(
                islandBox,
                mediaBox,
                keybindsBox,
                cooldownsBox,
                arrayListBox,
                potionsBox,
                scoreboardBox,
                inventoryBox,
                armorBox,
                targetBox,
                hotbarBox,
                notificationsBox
        );
    }

    public void register() {
        // Attach BEFORE VanillaHudElements.CHAT so Chat history & Chat input ALWAYS render above HUD elements!
        HudElementRegistry.attachElementBefore(
                VanillaHudElements.CHAT,
                Identifier.of(TopHud.MOD_ID, "hud"),
                this::onHudRender
        );
    }

    public List<HudPanelBox> getAllBoxes() {
        return allBoxes;
    }

    public void resetAllPositions() {
        for (HudPanelBox box : allBoxes) {
            box.resetPosition();
            box.setScale(1.0f);
        }
        ConfigManager.save();
    }

    public void onClientTick(MinecraftClient client) {
        NotificationManager.INSTANCE.onClientTick(client);
        if (client.player == null || client.world == null) {
            trackedTarget = null;
            return;
        }
        Entity aimed = client.targetedEntity;
        if (aimed instanceof LivingEntity living && living.isAlive() && living != client.player) {
            trackedTarget = living;
            lastTargetSeenMs = System.currentTimeMillis();
        } else {
            LivingEntity attacked = client.player.getAttacking();
            if (attacked != null && attacked.isAlive() && attacked != client.player
                    && client.player.squaredDistanceTo(attacked) <= 64.0) {
                trackedTarget = attacked;
                lastTargetSeenMs = System.currentTimeMillis();
            }
        }

        if (trackedTarget != null) {
            boolean expired = (System.currentTimeMillis() - lastTargetSeenMs) > 3500L;
            if (!trackedTarget.isAlive() || trackedTarget.isRemoved() || expired
                    || client.player.squaredDistanceTo(trackedTarget) > 100.0) {
                trackedTarget = null;
            }
        }
    }

    private void onHudRender(DrawContext context, RenderTickCounter tickCounter) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.player == null || client.options.hudHidden) {
            return;
        }
        if (client.currentScreen instanceof HudEditorScreen) {
            return;
        }
        if (!Hud.INSTANCE.isEnabled() && !Scoreboard.INSTANCE.isEnabled()) {
            return;
        }
        boolean editOverlay = client.currentScreen instanceof ChatScreen;
        double mx = client.mouse.getScaledX(client.getWindow());
        double my = client.mouse.getScaledY(client.getWindow());
        renderAll(context, client, tickCounter.getTickProgress(false), editOverlay, (float) mx, (float) my);
    }

    private float currentScale() {
        return MathUtil.clamp(Hud.INSTANCE.hudScale.getValue() / 100.0f, 0.70f, 1.40f);
    }

    public void renderAll(
            DrawContext context,
            MinecraftClient client,
            float tickDelta,
            boolean editorMode,
            float rawMouseX,
            float rawMouseY
    ) {
        Render2DEngine.clearScissors();
        OdometerRenderer.beginFrame();
        mediaButtonsVisible = false;

        long nowNs = System.nanoTime();
        float dt = lastFrameNs == 0L ? 0.016f : (nowNs - lastFrameNs) / 1_000_000_000.0f;
        lastFrameNs = nowNs;
        dt = MathUtil.clamp(dt, 0.001f, 0.08f);
        float timeSeconds = (System.currentTimeMillis() - sessionStartMs) / 1000.0f;

        GuiSettings ui = GuiSettings.INSTANCE;
        boolean smooth = ui.smoothAnimations.getValue();
        float speedMul = ui.animationSpeed.getValue();
        float animSpeed = 14.0f * speedMul;

        float hudScale = currentScale();
        float sw = context.getScaledWindowWidth() / hudScale;
        float sh = context.getScaledWindowHeight() / hudScale;
        float mouseX = rawMouseX / hudScale;
        float mouseY = rawMouseY / hudScale;

        // Single shared Dual-Gaussian blur capture for all HUD & Scoreboard panels this frame
        GpuTextureView blurredView = null;
        if (ui.blurEnabled.getValue() && ui.blurStrength.getValue() > 0.1f && !(client.currentScreen instanceof ClickGuiScreen)) {
            blurredView = BlurRenderer.captureAndBlur(ui.blurStrength.getValue());
        }

        context.getMatrices().pushMatrix();
        context.getMatrices().scale(hudScale, hudScale);

        // Center snap guide lines when actively dragging
        if (editorMode && draggingBox != null) {
            int guideCol = ColorUtil.withAlphaFloat(ui.accentColor.getArgb(), 0.40f);
            if (snappedCenterX) {
                Render2DEngine.drawRoundedRect(context, sw * 0.5f - 0.5f, 0.0f, 1.0f, sh, 0.0f, guideCol);
            }
            if (snappedCenterY) {
                Render2DEngine.drawRoundedRect(context, 0.0f, sh * 0.5f - 0.5f, sw, 1.0f, 0.0f, guideCol);
            }
        }

        for (HudPanelBox box : allBoxes) {
            float hTarget = box.isHeaderEnabled() ? 1.0f : 0.0f;
            box.setHeaderAnim(smooth ? MathUtil.approach(box.getHeaderAnim(), hTarget, animSpeed, dt) : hTarget);
            if (!box.isEnabled()) {
                box.recordBounds(0f, 0f, 0f, 0f);
            }
        }

        lastIslandCenterMidX = sw * 0.5f;
        lastIslandBottomY = 6.0f;

        if (Hud.INSTANCE.isEnabled()) {
            // 1. Dynamic Island v3 + Borderless Side Time/Ping + BossBar
            renderIsland(context, client, sw, sh, dt, timeSeconds, smooth, speedMul, animSpeed, blurredView, editorMode, mouseX, mouseY);

            // 2. Working OS MediaPlayer (Under-Island or Free mode)
            renderMediaPlayer(context, client, sw, sh, dt, smooth, speedMul, animSpeed, blurredView, editorMode, mouseX, mouseY);

            // 3. Cooldowns
            renderCooldowns(context, client, tickDelta, sw, sh, dt, smooth, speedMul, animSpeed, blurredView, editorMode, mouseX, mouseY);

            // 4. Target HUD (with clipped live 3D entity model & distance toggle)
            renderTargetHud(context, client, sw, sh, hudScale, dt, smooth, speedMul, animSpeed, blurredView, editorMode, mouseX, mouseY);

            // 5. Inventory
            renderInventory(context, client, sw, sh, dt, smooth, animSpeed, blurredView, editorMode, mouseX, mouseY);

            // 6. Keybinds
            renderKeybinds(context, sw, sh, dt, smooth, animSpeed, blurredView, editorMode, mouseX, mouseY);

            // 7. Minimalist Potions
            renderPotions(context, client, sw, sh, dt, smooth, speedMul, animSpeed, blurredView, editorMode, mouseX, mouseY);

            // 8. Compact Texture-Tight Armor
            renderArmor(context, client, sw, sh, dt, smooth, animSpeed, blurredView, editorMode, mouseX, mouseY);

            // 9. Animated ArrayList
            renderArrayList(context, sw, sh, dt, timeSeconds, smooth, animSpeed, blurredView, editorMode, mouseX, mouseY);

            // 10. Custom Headerless Smooth Hotbar
            renderHotbar(context, client, tickDelta, sw, sh, dt, smooth, blurredView, editorMode, mouseX, mouseY);

            // 11. Fixed Bottom-Corner Headerless Speed + XYZ (lifts smoothly when Chat opens!)
            renderBottomSpeedAndCoords(context, client, sw, sh, dt, smooth, speedMul, animSpeed, blurredView);

            // 12. Minimalist Notifications HUD Element
            float underIslandY = lastIslandBottomY + 6.0f;
            if (Hud.INSTANCE.showMedia.getValue()
                    && Hud.INSTANCE.mediaPlacement.is("Под островком")
                    && mediaBox.getLastH() > 1.0f) {
                underIslandY = mediaBox.getLastY() + mediaBox.getLastH() + 6.0f;
            }
            NotificationManager.INSTANCE.render(
                    context, client, notificationsBox,
                    lastIslandCenterMidX, underIslandY,
                    sw, sh, dt, smooth, speedMul, animSpeed,
                    blurredView, editorMode, draggingBox == notificationsBox, mouseX, mouseY
            );
        } else {
            for (HudPanelBox box : allBoxes) {
                if (box != scoreboardBox) {
                    box.recordBounds(0f, 0f, 0f, 0f);
                }
            }
        }

        // 12. Dedicated Scoreboard Module
        renderScoreboard(context, client, sw, sh, dt, smooth, speedMul, animSpeed, blurredView, editorMode, mouseX, mouseY);

        // Hover-ONLY contextual hint pill ("и подсказку рендерь только при наведении на панель")
        renderHoverOnlyHint(context, sw, sh, dt, smooth, animSpeed, editorMode, mouseX, mouseY);
        renderEditorScaleHandle(context, editorMode, mouseX, mouseY);

        context.getMatrices().popMatrix();
    }

    private void renderHoverOnlyHint(
            DrawContext context,
            float sw, float sh,
            float dt, boolean smooth, float animSpeed,
            boolean editorMode, float mouseX, float mouseY
    ) {
        HudPanelBox hovered = null;
        if (editorMode) {
            if (draggingBox != null) {
                hovered = draggingBox;
            } else {
                for (int i = allBoxes.size() - 1; i >= 0; i--) {
                    HudPanelBox b = allBoxes.get(i);
                    if (!isBoxDraggable(b)) {
                        continue;
                    }
                    if (b.isEnabled() && b.contains(mouseX, mouseY)) {
                        hovered = b;
                        break;
                    }
                }
            }
        }

        if (hovered != null) {
            lastHoveredBox = hovered;
        }
        float targetAlpha = (editorMode && hovered != null) ? 1.0f : 0.0f;
        hoverHintAlpha = smooth ? MathUtil.approach(hoverHintAlpha, targetAlpha, animSpeed * 1.2f, dt) : targetAlpha;

        if (hoverHintAlpha <= 0.02f || lastHoveredBox == null || lastHoveredBox.getLastW() <= 1.0f) {
            return;
        }

        GuiSettings ui = GuiSettings.INSTANCE;
        boolean hasHdrToggle = lastHoveredBox.getHeaderSetting() != null && lastHoveredBox.getHeaderSetting().isVisible();
        String hint = hasHdrToggle
                ? "ЛКМ — переместить  •  колесо/уголок — масштаб  •  ПКМ — заголовок"
                : "ЛКМ — переместить  •  колесо/уголок — масштаб";

        float pillH = 19.0f;
        float pillW = FontManager.MEDIUM.getWidth(hint, 10.5f) + 16.0f;
        float bx = lastHoveredBox.getLastX() + (lastHoveredBox.getLastW() - pillW) * 0.5f;
        bx = MathUtil.clamp(bx, 6.0f, Math.max(6.0f, sw - pillW - 6.0f));

        float aboveY = lastHoveredBox.getLastY() - pillH - 5.0f;
        float belowY = lastHoveredBox.getLastY() + lastHoveredBox.getLastH() + 5.0f;
        float by = aboveY >= 4.0f ? aboveY : Math.min(sh - pillH - 4.0f, belowY);

        Render2DEngine.drawSoftShadow(context, bx, by, pillW, pillH, 6.0f, 5.0f,
                ColorUtil.withAlphaFloat(0xFF000000, 0.35f * hoverHintAlpha));
        Render2DEngine.drawRoundedRect(context, bx, by, pillW, pillH, 6.0f,
                ColorUtil.withAlphaFloat(ui.windowColor.getArgb(), 0.90f * hoverHintAlpha));
        Render2DEngine.drawRoundedOutline(context, bx, by, pillW, pillH, 6.0f, 1.0f,
                ColorUtil.withAlphaFloat(ui.accentColor.getArgb(), 0.52f * hoverHintAlpha));
        FontManager.MEDIUM.drawCentered(context, hint, bx + pillW * 0.5f, by, pillH, 10.5f,
                ColorUtil.multiplyAlpha(ui.primaryTextColor.getArgb(), hoverHintAlpha));
    }

    /**
     * Bottom-right resize handle shown on the hovered/resizing panel in the
     * editor. Drag it (or scroll the wheel over the panel) to scale the
     * element around its top-left corner; the size persists per element.
     */
    private void renderEditorScaleHandle(DrawContext context, boolean editorMode, float mouseX, float mouseY) {
        if (!editorMode) {
            return;
        }
        HudPanelBox box = resizingBox != null ? resizingBox : editorBoxAt(mouseX, mouseY);
        if (box == null || box.getLastW() <= 1.0f) {
            return;
        }
        GuiSettings ui = GuiSettings.INSTANCE;
        float hx = box.getLastX() + box.getLastW() - 6.0f;
        float hy = box.getLastY() + box.getLastH() - 6.0f;
        float hs = 12.0f;
        boolean active = resizingBox == box;
        Render2DEngine.drawRoundedRect(context, hx, hy, hs, hs, 3.0f,
                ColorUtil.withAlphaFloat(ui.accentColor.getArgb(), active ? 1.0f : 0.85f));
        Render2DEngine.drawRoundedOutline(context, hx, hy, hs, hs, 3.0f, 1.0f,
                ColorUtil.withAlphaFloat(0xFFFFFFFF, 0.9f));
        if (active) {
            String pct = Math.round(box.getScale() * 100.0f) + "%";
            float pw = FontManager.MEDIUM.getWidth(pct, 10.5f) + 10.0f;
            float px = hx + hs - pw;
            float py = hy - 22.0f;
            Render2DEngine.drawRoundedRect(context, px, py, pw, 16.0f, 4.0f,
                    ColorUtil.withAlphaFloat(ui.windowColor.getArgb(), 0.92f));
            FontManager.MEDIUM.drawCentered(context, pct, px + pw * 0.5f, py, 16.0f, 10.5f,
                    ColorUtil.multiplyAlpha(ui.primaryTextColor.getArgb(), 1.0f));
        }
    }

    private HudPanelBox editorBoxAt(float mouseX, float mouseY) {
        for (int i = allBoxes.size() - 1; i >= 0; i--) {
            HudPanelBox b = allBoxes.get(i);
            // Scaling also applies to fixed-placement elements (e.g. media
            // under the island): they record bounds even though they don't drag.
            if (b.isEnabled() && b.contains(mouseX, mouseY)) {
                return b;
            }
        }
        return null;
    }

    private boolean inResizeHandle(HudPanelBox box, double mouseX, double mouseY) {
        float hx = box.getLastX() + box.getLastW() - 6.0f;
        float hy = box.getLastY() + box.getLastH() - 6.0f;
        return MathUtil.isHovered(mouseX, mouseY, hx - 3.0f, hy - 3.0f, 18.0f, 18.0f);
    }

    private boolean isBoxDraggable(HudPanelBox box) {
        if (box == mediaBox && Hud.INSTANCE.mediaPlacement.is("Под островком")) {
            return false;
        }
        if (box == notificationsBox && !Hud.INSTANCE.notifPlacement.is("Свободно")) {
            return false;
        }
        return true;
    }

    // =================================================================================================
    // 1. DYNAMIC ISLAND v3 (Larger, Rounder, Borderless Side Time/Ping, BossBar Expansion)
    // =================================================================================================

    private void renderIsland(
            DrawContext context,
            MinecraftClient client,
            float sw, float sh,
            float dt, float timeSeconds, boolean smooth, float speedMul, float animSpeed,
            GpuTextureView blurredView,
            boolean editorMode, float mouseX, float mouseY
    ) {
        Hud hud = Hud.INSTANCE;
        float targetVis = hud.showIsland.getValue() ? 1.0f : 0.0f;
        islandBox.setPresenceAnim(smooth ? MathUtil.approach(islandBox.getPresenceAnim(), targetVis, animSpeed, dt) : targetVis);
        float alpha = islandBox.getPresenceAnim();
        if (alpha <= 0.01f) {
            islandBox.recordBounds(0f, 0f, 0f, 0f);
            return;
        }

        GuiSettings ui = GuiSettings.INSTANCE;
        int accent = ui.accentColor.getArgb();
        int textPrimary = ColorUtil.multiplyAlpha(ui.primaryTextColor.getArgb(), alpha);
        int textSecondary = ColorUtil.multiplyAlpha(ui.secondaryTextColor.getArgb(), alpha);

        float basePillH = 30.0f;
        float pillR = ui.cornerRadius.getValue() <= 0.5f
                ? 0.0f
                : Math.min(15.0f, Math.max(9.5f, ui.cornerRadius.getValue() * 0.95f));

        boolean showLogo = hud.islandWatermark.getValue();
        boolean showName = hud.islandClientName.getValue();
        boolean showFps = hud.islandFps.getValue();
        if (!showLogo && !showName && !showFps) {
            showLogo = true;
        }

        String fpsStr = client.getCurrentFps() + " FPS";

        // v1 island behaviour: the client name is revealed by hovering the
        // island (logo); without a cursor over it, only logo + FPS remain.
        boolean nameHovered = showName && (editorMode || client.currentScreen != null)
                && (draggingBox == islandBox || resizingBox == islandBox || islandBox.contains(mouseX, mouseY));
        islandNameAnim = smooth
                ? MathUtil.approach(islandNameAnim, nameHovered ? 1.0f : 0.0f, animSpeed * 1.5f, dt)
                : (nameHovered ? 1.0f : 0.0f);
        float nameEase = showName ? MathUtil.easeOutQuint(MathUtil.clamp(islandNameAnim, 0.0f, 1.0f)) : 0.0f;
        float nameFullW = showName ? FontManager.SEMIBOLD.getWidth(TopHud.CLIENT_NAME, 13.5f) : 0.0f;
        float fpsLead = showName ? nameEase : (showLogo ? 1.0f : 0.0f);

        float topRowContentW = 24.0f; // 12px left + 12px right padding
        if (showLogo) {
            topRowContentW += 16.5f;
        }
        if (showName) {
            if (showLogo) topRowContentW += 7.0f * nameEase;
            topRowContentW += nameFullW * nameEase;
        }
        if (showFps) {
            if (showLogo || showName) topRowContentW += 16.0f * fpsLead;
            topRowContentW += OdometerRenderer.getWidth(FontManager.MONO, fpsStr, 11.5f);
        }

        // Collect active BossBars when islandBossBar is enabled
        List<ClientBossBar> activeBosses = new ArrayList<>();
        if (hud.islandBossBar.getValue() && client.inGameHud != null && client.inGameHud.getBossBarHud() != null) {
            Map<UUID, ClientBossBar> map = ((BossBarHudAccessor) client.inGameHud.getBossBarHud()).zombie$bossBars();
            if (map != null && !map.isEmpty()) {
                for (ClientBossBar bar : map.values()) {
                    activeBosses.add(bar);
                    if (activeBosses.size() >= 2) {
                        break;
                    }
                }
            }
        }

        float bossTarget = activeBosses.isEmpty() ? 0.0f : 1.0f;
        islandBossAnim = smooth ? MathUtil.approach(islandBossAnim, bossTarget, animSpeed, dt) : bossTarget;

        float bossMaxNeededW = 0.0f;
        for (ClientBossBar b : activeBosses) {
            float nameW = Math.min(190.0f, RichTextRenderer.getWidth(b.getName(), 11.0f));
            bossMaxNeededW = Math.max(bossMaxNeededW, nameW + 64.0f);
        }

        float targetW = Math.max(topRowContentW, bossMaxNeededW * MathUtil.easeOutQuint(islandBossAnim));
        float extraBossH = activeBosses.isEmpty() ? 0.0f : (activeBosses.size() * 22.0f + 4.0f);
        float targetH = basePillH + extraBossH * MathUtil.easeOutQuint(islandBossAnim);

        islandCenterW = smooth ? MathUtil.approach(islandCenterW, targetW, animSpeed, dt) : targetW;
        islandCenterH = smooth ? MathUtil.approach(islandCenterH, targetH, animSpeed, dt) : targetH;

        // Borderless Side Time (Left) & Ping / Plane (Right)
        boolean showTime = hud.islandTime.getValue();
        String timeStr = LocalTime.now().format(TIME_FMT);
        float leftW = showTime ? (13.0f + 5.0f + OdometerRenderer.getWidth(FontManager.MONO, timeStr, 11.5f)) : 0.0f;

        boolean showPing = hud.islandPing.getValue();
        int pingMs = getPlayerLatency(client);
        boolean planeMode = client.isInSingleplayer() || pingMs <= 0;
        islandPlaneAnim = smooth
                ? MathUtil.approach(islandPlaneAnim, planeMode ? 1.0f : 0.0f, 10.5f, dt)
                : (planeMode ? 1.0f : 0.0f);

        String pingStr = Math.max(1, pingMs) + " ms";
        float pingTextW = 13.0f + 5.0f + OdometerRenderer.getWidth(FontManager.MONO, pingStr, 11.5f);
        float rightW = MathUtil.lerp(pingTextW, 16.0f, MathUtil.easeOutQuint(islandPlaneAnim));

        float sideGap = 10.0f;
        float anchorCenterX = 6.0f + (sw - 12.0f) * islandBox.getNormX();
        float targetCenterX = MathUtil.clamp(
                anchorCenterX - islandCenterW * 0.5f,
                6.0f + (showTime ? leftW + sideGap : 0.0f),
                sw - 6.0f - islandCenterW - (showPing ? rightW + sideGap : 0.0f)
        );
        float targetY = islandBox.resolveY(sh, islandCenterH * islandBox.getScale());

        islandBox.stepPhysics(targetCenterX, targetY, draggingBox == islandBox, smooth, dt);
        float centerX = islandBox.getPhysicsX();
        float y = islandBox.getPhysicsY();

        float leftX = centerX - sideGap - leftW;
        float rightX = centerX + islandCenterW + sideGap;
        float clusterMinX = showTime ? leftX : centerX;
        float clusterMaxX = showPing ? (rightX + rightW) : (centerX + islandCenterW);
        islandBox.recordBounds(clusterMinX, y, clusterMaxX - clusterMinX, islandCenterH);

        // Anchors for media/notifications under the island are in visual
        // (scaled) pixels: the whole cluster scales around its top-left.
        float islandScale = islandBox.getScale();
        islandCenterOffsetX = (centerX + islandCenterW * 0.5f) - clusterMinX;
        lastIslandCenterMidX = clusterMinX + islandCenterOffsetX * islandScale;
        lastIslandBottomY = y + islandCenterH * islandScale;

        boolean hovered = editorMode && (draggingBox == islandBox || islandBox.contains(mouseX, mouseY));

        pushPanelPhysics(context, islandBox);

        // Central Dynamic Island Frosted Capsule
        float dynamicR = Math.min(pillR, Math.min(islandCenterW, islandCenterH) * 0.5f);
        drawGlassCapsule(context, blurredView, centerX, y, islandCenterW, islandCenterH, dynamicR, alpha, hovered);

        Render2DEngine.pushScissor(context, centerX + 1.0f, y, islandCenterW - 2.0f, islandCenterH);

        float topStartX = centerX + (islandCenterW - topRowContentW) * 0.5f + 12.0f;
        float cx = topStartX;
        if (showLogo) {
            Render2DEngine.drawGradientIcon(context, "zombie_logo", cx, y + (basePillH - 16.5f) * 0.5f, 16.5f,
                    accent, ColorUtil.lerp(accent, 0xFFFFFFFF, 0.55f), timeSeconds, alpha);
            cx += 16.5f + 7.0f * nameEase;
        }
        if (showName && nameEase > 0.02f) {
            Render2DEngine.pushScissor(context, cx, y, nameFullW * nameEase + 2.0f, basePillH);
            FontManager.SEMIBOLD.drawVCentered(context, TopHud.CLIENT_NAME, cx, y, basePillH, 13.5f,
                    ColorUtil.multiplyAlpha(ui.primaryTextColor.getArgb(), alpha));
            Render2DEngine.popScissor(context);
            cx += nameFullW * nameEase;
        }
        if (showFps) {
            if ((showLogo || showName) && fpsLead > 0.02f) {
                cx += 7.5f * fpsLead;
                Render2DEngine.drawRoundedRect(context, cx, y + (basePillH - 11.0f) * 0.5f, 1.0f, 11.0f, 0.5f,
                        ColorUtil.withAlphaFloat(ui.borderColor.getArgb(), 0.18f * alpha * fpsLead));
                cx += 8.5f * fpsLead;
            }
            OdometerRenderer.drawVCentered(context, "island.fps", FontManager.MONO, fpsStr,
                    cx, y + 0.5f, basePillH, 11.5f, textSecondary, dt, smooth, speedMul, false);
        }

        // Expanded BossBar section inside Dynamic Island
        if (islandBossAnim > 0.03f && !activeBosses.isEmpty()) {
            float bAlpha = alpha * islandBossAnim;
            float bx = centerX + 12.0f;
            float bw = islandCenterW - 24.0f;
            float by = y + basePillH - 1.0f;

            for (int i = 0; i < activeBosses.size(); i++) {
                ClientBossBar bar = activeBosses.get(i);
                float targetPct = MathUtil.clamp(bar.getPercent(), 0.0f, 1.0f);
                float prevPct = smoothBossPercents.getOrDefault(bar.getUuid(), targetPct);
                float sPct = smooth ? MathUtil.approach(prevPct, targetPct, 12.0f, dt) : targetPct;
                smoothBossPercents.put(bar.getUuid(), sPct);

                int barCol = bossBarArgb(bar.getColor(), accent);
                String pctStr = Math.round(sPct * 100.0f) + "%";
                float pctW = OdometerRenderer.getWidth(FontManager.MONO, pctStr, 10.0f);

                Render2DEngine.pushScissor(context, bx, by, Math.max(10.0f, bw - pctW - 6.0f), 14.0f);
                RichTextRenderer.drawVCentered(context, bar.getName(), bx, by, 13.0f, 11.0f, ui.primaryTextColor.getArgb(), bAlpha);
                Render2DEngine.popScissor(context);

                OdometerRenderer.drawVCentered(context, "boss.pct." + i, FontManager.MONO, pctStr,
                        bx + bw - pctW, by + 0.5f, 13.0f, 10.0f,
                        ColorUtil.multiplyAlpha(ui.secondaryTextColor.getArgb(), islandBossAnim), dt, smooth, speedMul, false);

                float trackY = by + 14.5f;
                Render2DEngine.drawRoundedRect(context, bx, trackY, bw, 4.5f, 2.25f,
                        ColorUtil.multiplyAlpha(ui.controlColor.getArgb(), 0.88f * bAlpha));
                float fillW = bw * sPct;
                if (fillW > 1.0f) {
                    Render2DEngine.drawRoundedRect(context, bx, trackY, Math.max(4.5f, fillW), 4.5f, 2.25f,
                            ColorUtil.withAlphaFloat(barCol, bAlpha));
                }
                by += 22.0f;
            }
        }

        Render2DEngine.popScissor(context);

        // Borderless Left Side Text: Time ("сбоку плашки сделай без фона(только текст)")
        if (showTime) {
            IconManager.drawIcon(context, "clock", leftX + 0.6f, y + (basePillH - 12.5f) * 0.5f + 0.7f, 12.5f,
                    ColorUtil.withAlphaFloat(0xFF000000, 0.42f * alpha));
            IconManager.drawIcon(context, "clock", leftX, y + (basePillH - 12.5f) * 0.5f, 12.5f,
                    ColorUtil.multiplyAlpha(accent, alpha));
            OdometerRenderer.drawVCentered(context, "island.time", FontManager.MONO, timeStr,
                    leftX + 18.0f, y + 0.5f, basePillH, 11.5f, textPrimary, dt, smooth, speedMul, true);
        }

        // Borderless Right Side Text: Ping <-> Right-Pointing Airplane
        if (showPing) {
            float pingAlpha = (1.0f - islandPlaneAnim) * alpha;
            if (pingAlpha > 0.02f) {
                float slideX = -islandPlaneAnim * 5.0f;
                IconManager.drawIcon(context, "wifi", rightX + slideX + 0.6f, y + (basePillH - 12.5f) * 0.5f + 0.7f, 12.5f,
                        ColorUtil.withAlphaFloat(0xFF000000, 0.42f * pingAlpha));
                IconManager.drawIcon(context, "wifi", rightX + slideX, y + (basePillH - 12.5f) * 0.5f, 12.5f,
                        ColorUtil.multiplyAlpha(accent, pingAlpha));
                OdometerRenderer.drawVCentered(context, "island.ping", FontManager.MONO, pingStr,
                        rightX + 18.0f + slideX, y + 0.5f, basePillH, 11.5f,
                        ColorUtil.multiplyAlpha(ui.primaryTextColor.getArgb(), pingAlpha), dt, smooth, speedMul, true);
            }

            float planeAlpha = islandPlaneAnim * alpha;
            if (planeAlpha > 0.02f) {
                float planeSize = 14.5f;
                float glideX = -(1.0f - MathUtil.easeOutQuint(islandPlaneAnim)) * 5.0f;
                float px = rightX + glideX;
                float py = y + (basePillH - planeSize) * 0.5f;
                IconManager.drawIcon(context, "plane_right", px + 0.6f, py + 0.7f, planeSize,
                        ColorUtil.withAlphaFloat(0xFF000000, 0.42f * planeAlpha));
                IconManager.drawIcon(context, "plane_right", px, py, planeSize,
                        ColorUtil.multiplyAlpha(accent, planeAlpha));
            }
        }

        popPanelPhysics(context);
    }

    private static int bossBarArgb(BossBar.Color color, int clientAccent) {
        if (color == null) {
            return clientAccent;
        }
        return switch (color) {
            case PINK -> 0xFFFF5CA8;
            case BLUE -> clientAccent;
            case RED -> ColorUtil.SCARLET_NEGATIVE;
            case GREEN -> 0xFF34D888;
            case YELLOW -> 0xFFFFC940;
            case PURPLE -> 0xFFA96EFF;
            case WHITE -> 0xFFEFF4FA;
        };
    }

    // =================================================================================================
    // 2. REAL WORKING MEDIA PLAYER (OS SMTC / MPRIS + Cover Art + Under-Island Mode)
    // =================================================================================================

    private void renderMediaPlayer(
            DrawContext context,
            MinecraftClient client,
            float sw, float sh,
            float dt, boolean smooth, float speedMul, float animSpeed,
            GpuTextureView blurredView,
            boolean editorMode, float mouseX, float mouseY
    ) {
        Hud hud = Hud.INSTANCE;
        if (!hud.showMedia.getValue()) {
            mediaBox.setPresenceAnim(0.0f);
            mediaBox.recordBounds(0f, 0f, 0f, 0f);
            return;
        }

        MediaSessionTracker.MediaSnapshot snap = MediaSessionTracker.INSTANCE.pollRenderSnapshot();
        boolean preview = !snap.active() && editorMode;
        float targetVis = (snap.active() || preview) ? 1.0f : 0.0f;
        mediaBox.setPresenceAnim(smooth ? MathUtil.approach(mediaBox.getPresenceAnim(), targetVis, animSpeed, dt) : targetVis);
        float alpha = mediaBox.getPresenceAnim();
        if (alpha <= 0.01f) {
            mediaBox.recordBounds(0f, 0f, 0f, 0f);
            return;
        }

        GuiSettings ui = GuiSettings.INSTANCE;
        boolean underIsland = hud.mediaPlacement.is("Под островком");
        boolean showControls = hud.mediaControls.getValue();

        String trackTitle = snap.active() ? snap.title() : "Нет активного медиа";
        String trackArtist = snap.active()
                ? (snap.artist().isBlank() ? "Системный плеер" : snap.artist())
                : "Включите трек или видео";

        float posSec = snap.active() ? snap.positionSec() : 0.0f;
        float durSec = snap.active() ? snap.durationSec() : 0.0f;
        float targetProg = durSec > 0.5f ? MathUtil.clamp(posSec / durSec, 0.0f, 1.0f) : (snap.playing() ? 1.0f : 0.0f);
        mediaSmoothProgress = smooth ? MathUtil.approach(mediaSmoothProgress, targetProg, 10.0f, dt) : targetProg;

        int barAccent = (hud.mediaDynamicAccent.getValue() && snap.active() && snap.coverTextureView() != null)
                ? snap.dominantColor()
                : ui.accentColor.getArgb();

        float contentW = showControls ? 214.0f : 182.0f;
        float bodyH = 48.0f;

        PanelFrame frame;
        if (underIsland) {
            float r = ui.cornerRadius.getValue() <= 0.5f ? 0.0f : Math.min(13.0f, Math.max(6.0f, ui.cornerRadius.getValue() * 0.80f));
            float anchorMidX = hud.showIsland.getValue() ? lastIslandCenterMidX : sw * 0.5f;
            float anchorTopY = hud.showIsland.getValue() ? (lastIslandBottomY + 6.0f) : 6.0f;
            float ms = mediaBox.getScale();
            float tx = MathUtil.clamp(anchorMidX - contentW * ms * 0.5f, 6.0f, Math.max(6.0f, sw - contentW * ms - 6.0f));
            float ty = MathUtil.clamp(anchorTopY, 6.0f, Math.max(6.0f, sh - bodyH * ms - 6.0f));

            mediaBox.stepPhysics(tx, ty, false, smooth, dt);
            float fx = mediaBox.getPhysicsX();
            float fy = mediaBox.getPhysicsY();
            mediaBox.recordBounds(fx, fy, contentW, bodyH);
            pushPanelPhysics(context, mediaBox);
            drawGlassCapsule(context, blurredView, fx, fy, contentW, bodyH, r, alpha, false);
            frame = new PanelFrame(fx, fy, contentW, bodyH, fy);
        } else {
            frame = drawWrappedPanel(context, mediaBox, null, sw, sh, contentW, bodyH, blurredView, alpha, editorMode, mouseX, mouseY, smooth, dt);
        }

        if (!underIsland) {
            pushPanelPhysics(context, mediaBox);
        }

        float pad = 7.0f;
        float coverSize = 34.0f;
        float cx = frame.x + pad;
        float cy = frame.bodyTop + (bodyH - coverSize) * 0.5f;

        // Cover Art / Video Thumbnail rounded frame
        Render2DEngine.drawRoundedRect(context, cx, cy, coverSize, coverSize, 6.0f,
                ColorUtil.multiplyAlpha(ui.controlColor.getArgb(), 0.90f * alpha));
        if (snap.coverTextureView() != null) {
            Render2DEngine.pushScissor(context, cx + 0.5f, cy + 0.5f, coverSize - 1.0f, coverSize - 1.0f);
            GpuSampler linear = RenderSystem.getSamplerCache().get(FilterMode.LINEAR);
            Render2DEngine.drawTexturedQuad(
                    context,
                    RenderPipelines.GUI_TEXTURED,
                    TextureSetup.of(snap.coverTextureView(), linear),
                    cx, cy, cx + coverSize, cy + coverSize,
                    0.0f, 0.0f, 1.0f, 1.0f,
                    ColorUtil.withAlphaFloat(0xFFFFFFFF, alpha)
            );
            Render2DEngine.popScissor(context);
        } else {
            IconManager.drawIcon(context, "music", cx + 10.0f, cy + 10.0f, 14.0f,
                    ColorUtil.multiplyAlpha(barAccent, alpha));
        }
        Render2DEngine.drawRoundedOutline(context, cx, cy, coverSize, coverSize, 6.0f, 1.0f,
                ColorUtil.withAlphaFloat(barAccent, 0.35f * alpha));

        float rx = cx + coverSize + 8.0f;
        float rw = frame.w - pad * 2.0f - coverSize - 8.0f;

        float controlsW = showControls ? 50.0f : 0.0f;
        float textMaxW = Math.max(40.0f, rw - controlsW - (showControls ? 6.0f : 0.0f));

        String tTrim = FontManager.SEMIBOLD.trimToWidth(trackTitle, textMaxW, 11.5f);
        String aTrim = FontManager.REGULAR.trimToWidth(trackArtist, textMaxW, 10.0f);
        FontManager.SEMIBOLD.drawVCentered(context, tTrim, rx, cy + 0.5f, 13.0f, 11.5f,
                ColorUtil.multiplyAlpha(ui.primaryTextColor.getArgb(), alpha));
        FontManager.REGULAR.drawVCentered(context, aTrim, rx, cy + 13.0f, 12.0f, 10.0f,
                ColorUtil.multiplyAlpha(ui.secondaryTextColor.getArgb(), alpha));

        // Interactive Prev / Play-Pause / Next buttons
        if (showControls) {
            float btnSz = 15.0f;
            float bGap = 2.5f;
            float bx0 = rx + rw - (btnSz * 3.0f + bGap * 2.0f);
            float by0 = cy + 3.0f;

            // Buttons render inside the panel's scaled matrix; keep their
            // hit-boxes in visual (scaled) pixels around the frame origin.
            float bs2 = mediaBox.getScale();
            float anx = frame.x();
            float any = frame.y();
            mediaBtnSize = btnSz * bs2;
            mediaPrevX = anx + (bx0 - anx) * bs2;
            mediaPrevY = any + (by0 - any) * bs2;
            mediaPlayX = anx + (bx0 + btnSz + bGap - anx) * bs2;
            mediaPlayY = mediaPrevY;
            mediaNextX = anx + (bx0 + (btnSz + bGap) * 2.0f - anx) * bs2;
            mediaNextY = mediaPrevY;
            mediaButtonsVisible = alpha > 0.5f;

            drawMediaControlBtn(context, mediaPrevX, mediaPrevY, btnSz, "skip_back",
                    editorMode && MathUtil.isHovered(mouseX, mouseY, mediaPrevX, mediaPrevY, btnSz, btnSz), ui, barAccent, alpha);
            drawMediaControlBtn(context, mediaPlayX, mediaPlayY, btnSz, snap.playing() ? "pause" : "play",
                    editorMode && MathUtil.isHovered(mouseX, mouseY, mediaPlayX, mediaPlayY, btnSz, btnSz), ui, barAccent, alpha);
            drawMediaControlBtn(context, mediaNextX, mediaNextY, btnSz, "skip_forward",
                    editorMode && MathUtil.isHovered(mouseX, mouseY, mediaNextX, mediaNextY, btnSz, btnSz), ui, barAccent, alpha);
        }

        // Timeline progress bar + rolling odometer timecode
        String timeCode = durSec > 0.5f
                ? formatSecMmSs(posSec) + " / " + formatSecMmSs(durSec)
                : (snap.playing() ? "LIVE" : "0:00");
        float tcW = OdometerRenderer.getWidth(FontManager.MONO, timeCode, 9.5f);
        float barW = Math.max(24.0f, rw - tcW - 6.0f);
        float barY = cy + coverSize - 5.5f;

        Render2DEngine.drawRoundedRect(context, rx, barY, barW, 3.5f, 1.75f,
                ColorUtil.multiplyAlpha(ui.controlColor.getArgb(), 0.88f * alpha));
        float fillW = barW * mediaSmoothProgress;
        if (fillW > 1.0f) {
            Render2DEngine.drawRoundedRect(context, rx, barY, Math.max(3.5f, fillW), 3.5f, 1.75f,
                    ColorUtil.withAlphaFloat(barAccent, alpha));
        }

        OdometerRenderer.drawVCentered(context, "media.time", FontManager.MONO, timeCode,
                rx + rw - tcW, barY - 4.5f, 12.0f, 9.5f,
                ColorUtil.multiplyAlpha(ui.secondaryTextColor.getArgb(), alpha), dt, smooth, speedMul, false);

        popPanelPhysics(context);
    }

    private void drawMediaControlBtn(
            DrawContext context,
            float x, float y, float size,
            String icon, boolean hovered,
            GuiSettings ui, int accent, float alpha
    ) {
        Render2DEngine.drawRoundedRect(context, x, y, size, size, 4.5f,
                ColorUtil.multiplyAlpha(ui.controlColor.getArgb(), (hovered ? 0.98f : 0.72f) * alpha));
        int icCol = hovered
                ? ColorUtil.withAlphaFloat(accent, alpha)
                : ColorUtil.multiplyAlpha(ui.primaryTextColor.getArgb(), 0.90f * alpha);
        IconManager.drawIcon(context, icon, x + 3.0f, y + 3.0f, size - 6.0f, icCol);
    }

    // =================================================================================================
    // 3. COOLDOWNS
    // =================================================================================================

    private void renderCooldowns(
            DrawContext context,
            MinecraftClient client,
            float tickDelta,
            float sw, float sh,
            float dt, boolean smooth, float speedMul, float animSpeed,
            GpuTextureView blurredView,
            boolean editorMode, float mouseX, float mouseY
    ) {
        if (!cooldownsBox.isEnabled()) {
            cooldownsBox.setPresenceAnim(0.0f);
            return;
        }
        List<CooldownTracker.ActiveCooldown> list = CooldownTracker.updateAndCollect(client, tickDelta, dt, smooth, editorMode);
        float targetVis = list.isEmpty() ? 0.0f : 1.0f;
        cooldownsBox.setPresenceAnim(smooth ? MathUtil.approach(cooldownsBox.getPresenceAnim(), targetVis, animSpeed, dt) : targetVis);
        float alpha = cooldownsBox.getPresenceAnim();
        if (alpha <= 0.01f || list.isEmpty()) {
            cooldownsBox.recordBounds(0f, 0f, 0f, 0f);
            return;
        }

        GuiSettings ui = GuiSettings.INSTANCE;
        boolean showBar = Hud.INSTANCE.cooldownsBar.getValue();
        float rowH = showBar ? 23.0f : 17.0f;
        float rowGap = 5.0f;
        float pad = 8.0f;
        float contentW = 156.0f;
        float bodyH = pad * 2.0f + list.size() * rowH + Math.max(0, list.size() - 1) * rowGap;

        PanelFrame frame = drawWrappedPanel(context, cooldownsBox, null, sw, sh, contentW, bodyH, blurredView, alpha, editorMode, mouseX, mouseY, smooth, dt);
        pushPanelPhysics(context, cooldownsBox);

        int accent = ColorUtil.multiplyAlpha(ui.accentColor.getArgb(), alpha);
        int textPrimary = ColorUtil.multiplyAlpha(ui.primaryTextColor.getArgb(), alpha);
        int textSecondary = ColorUtil.multiplyAlpha(ui.secondaryTextColor.getArgb(), alpha);
        int trackBg = ColorUtil.multiplyAlpha(ui.controlColor.getArgb(), 0.85f * alpha);

        float ry = frame.bodyTop + pad;
        float rx = frame.x + pad;
        float rw = frame.w - pad * 2.0f;

        for (CooldownTracker.ActiveCooldown cd : list) {
            float rAlpha = alpha * (cd.preview ? 0.90f : cd.presenceAnim);
            drawScaledItem(context, cd.stack, rx, ry + 1.0f, 13.0f);

            String secStr = String.format(Locale.US, "%.1fs", cd.remainingSeconds);
            float secW = OdometerRenderer.getWidth(FontManager.MONO, secStr, 10.5f);
            String itemName = FontManager.MEDIUM.trimToWidth(cd.stack.getName().getString(), rw - 18.0f - secW - 6.0f, 11.5f);

            FontManager.MEDIUM.drawVCentered(context, itemName, rx + 18.0f, ry, 14.0f, 11.5f, ColorUtil.multiplyAlpha(textPrimary, rAlpha));
            OdometerRenderer.drawVCentered(context, "cd." + cd.groupId, FontManager.MONO, secStr,
                    rx + rw - secW, ry + 0.5f, 14.0f, 10.5f, ColorUtil.multiplyAlpha(textSecondary, rAlpha), dt, smooth, speedMul, false);

            if (showBar) {
                float barY = ry + 18.0f;
                float barH = 3.5f;
                Render2DEngine.drawRoundedRect(context, rx, barY, rw, barH, 1.75f, ColorUtil.multiplyAlpha(trackBg, rAlpha));
                float fillW = rw * MathUtil.clamp(cd.smoothProgress, 0.0f, 1.0f);
                if (fillW > 1.0f) {
                    Render2DEngine.drawRoundedRect(context, rx, barY, Math.max(3.5f, fillW), barH, 1.75f, ColorUtil.multiplyAlpha(accent, rAlpha));
                }
            }

            ry += rowH + rowGap;
        }

        popPanelPhysics(context);
    }

    // =================================================================================================
    // 4. TARGET HUD (Clipped 3D Entity Model + Distance Toggle + Rolling Odometer HP)
    // =================================================================================================

    private void renderTargetHud(
            DrawContext context,
            MinecraftClient client,
            float sw, float sh, float hudScale,
            float dt, boolean smooth, float speedMul, float animSpeed,
            GpuTextureView blurredView,
            boolean editorMode, float mouseX, float mouseY
    ) {
        Hud hud = Hud.INSTANCE;
        if (!targetBox.isEnabled()) {
            targetBox.setPresenceAnim(0.0f);
            return;
        }
        LivingEntity target = trackedTarget;
        if (target == null && editorMode) {
            target = client.player;
        }

        float targetVis = target != null ? 1.0f : 0.0f;
        targetBox.setPresenceAnim(smooth ? MathUtil.approach(targetBox.getPresenceAnim(), targetVis, animSpeed, dt) : targetVis);
        float alpha = targetBox.getPresenceAnim();
        if (alpha <= 0.01f || target == null) {
            targetBox.recordBounds(0f, 0f, 0f, 0f);
            return;
        }

        float maxHp = Math.max(1.0f, target.getMaxHealth());
        float curHp = MathUtil.clamp(target.getHealth(), 0.0f, maxHp);
        float curAbs = Math.max(0.0f, target.getAbsorptionAmount());
        targetSmoothHp = smooth ? MathUtil.approach(targetSmoothHp, curHp, 12.0f, dt) : curHp;
        targetSmoothAbsorb = smooth ? MathUtil.approach(targetSmoothAbsorb, curAbs, 12.0f, dt) : curAbs;

        GuiSettings ui = GuiSettings.INSTANCE;
        float pad = 8.0f;
        float viewW = 40.0f;
        float viewH = 50.0f;
        float contentW = 196.0f;
        float bodyH = viewH + pad * 2.0f;

        PanelFrame frame = drawWrappedPanel(context, targetBox, null, sw, sh, contentW, bodyH, blurredView, alpha, editorMode, mouseX, mouseY, smooth, dt);
        pushPanelPhysics(context, targetBox);

        float vx = frame.x + pad;
        float vy = frame.bodyTop + pad;
        float hurtFlash = target.hurtTime > 0 ? (target.hurtTime / 10.0f) : 0.0f;

        // 3D Model Viewport Container (strictly clipped so nothing protrudes!)
        int avatarBg = ColorUtil.multiplyAlpha(ui.controlColor.getArgb(), 0.85f * alpha);
        Render2DEngine.drawRoundedRect(context, vx, vy, viewW, viewH, 6.0f, avatarBg);

        if (hud.target3dModel.getValue() && alpha > 0.35f) {
            // Transform viewport rectangle to real GUI screen coordinates for DrawContext.addEntity
            Vector2f tl = context.getMatrices().transformPosition(new Vector2f(vx + 2.0f, vy + 2.0f));
            Vector2f br = context.getMatrices().transformPosition(new Vector2f(vx + viewW - 2.0f, vy + viewH - 2.0f));
            int gx1 = Math.round(Math.min(tl.x, br.x));
            int gy1 = Math.round(Math.min(tl.y, br.y));
            int gx2 = Math.round(Math.max(tl.x, br.x));
            int gy2 = Math.round(Math.max(tl.y, br.y));

            if (gx2 > gx1 + 4 && gy2 > gy1 + 4) {
                float entityDim = Math.max(0.85f, Math.max(target.getHeight(), target.getWidth() * 1.65f));
                int entityScale = Math.max(6, Math.round(18.5f * (1.8f / entityDim) * hudScale));
                float lookX = (gx1 + gx2) * 0.5f - 18.0f * hudScale;
                float lookY = gy1 + (gy2 - gy1) * 0.34f;

                Render2DEngine.pushScissor(context, vx + 1.5f, vy + 1.5f, viewW - 3.0f, viewH - 3.0f);
                try {
                    InventoryScreen.drawEntity(context, gx1, gy1, gx2, gy2, entityScale, 0.0625f, lookX, lookY, target);
                } catch (Exception ignored) {
                }
                Render2DEngine.popScissor(context);
            }
        } else if (target instanceof AbstractClientPlayerEntity acp) {
            int skinTint = ColorUtil.withAlphaFloat(ColorUtil.lerp(0xFFFFFFFF, 0xFFFF7A7A, hurtFlash * 0.75f), alpha);
            PlayerSkinDrawer.draw(context, acp.getSkin(), Math.round(vx + 4.0f), Math.round(vy + 9.0f), 32, skinTint);
        } else {
            int iconCol = ColorUtil.lerp(ui.accentColor.getArgb(), ColorUtil.SCARLET_NEGATIVE, hurtFlash);
            IconManager.drawIcon(context, "crosshair", vx + 11.0f, vy + 16.0f, 18.0f, ColorUtil.multiplyAlpha(iconCol, alpha));
        }

        Render2DEngine.drawRoundedOutline(context, vx, vy, viewW, viewH, 6.0f, 1.0f,
                ColorUtil.withAlphaFloat(hurtFlash > 0.05f ? ColorUtil.SCARLET_NEGATIVE : ui.borderColor.getArgb(),
                        (hurtFlash > 0.05f ? 0.72f : 0.22f) * alpha));

        float rx = vx + viewW + 8.0f;
        float rw = frame.w - pad * 2.0f - viewW - 8.0f;

        // Target Name + Optional Distance Toggle
        boolean showDist = hud.targetShowDistance.getValue();
        float distW = 0.0f;
        String distStr = "";
        if (showDist) {
            float dist = client.player != null && target != client.player ? client.player.distanceTo(target) : 0.0f;
            distStr = String.format(Locale.US, "%.1fm", dist);
            distW = OdometerRenderer.getWidth(FontManager.MONO, distStr, 10.0f);
        }

        String tName = FontManager.SEMIBOLD.trimToWidth(target.getName().getString(), rw - (showDist ? distW + 6.0f : 0.0f), 12.0f);
        FontManager.SEMIBOLD.drawVCentered(context, tName, rx, vy + 1.0f, 14.0f, 12.0f,
                ColorUtil.multiplyAlpha(ui.primaryTextColor.getArgb(), alpha));
        if (showDist) {
            OdometerRenderer.drawVCentered(context, "target.dist", FontManager.MONO, distStr,
                    rx + rw - distW, vy + 1.5f, 14.0f, 10.0f,
                    ColorUtil.multiplyAlpha(ui.secondaryTextColor.getArgb(), alpha), dt, smooth, speedMul, false);
        }

        // Equipped items + Rolling Odometer HP
        float itemY = vy + 19.0f;
        if (hud.targetShowEquipment.getValue()) {
            float itemX = rx;
            ItemStack mainHand = target.getMainHandStack();
            if (!mainHand.isEmpty()) {
                drawScaledItem(context, mainHand, itemX, itemY, 11.5f);
                itemX += 13.0f;
            }
            for (EquipmentSlot slot : ARMOR_SLOTS) {
                ItemStack eq = target.getEquippedStack(slot);
                if (!eq.isEmpty()) {
                    drawScaledItem(context, eq, itemX, itemY, 11.5f);
                    itemX += 13.0f;
                }
            }
        }

        String hpText = String.format(Locale.US, "%.1f HP", curHp + curAbs);
        float hpTextW = OdometerRenderer.getWidth(FontManager.MONO, hpText, 10.0f);
        OdometerRenderer.drawVCentered(context, "target.hp", FontManager.MONO, hpText,
                rx + rw - hpTextW, itemY, 13.0f, 10.0f,
                ColorUtil.multiplyAlpha(ui.secondaryTextColor.getArgb(), alpha), dt, smooth, speedMul, false);

        // Smooth Health + Absorption Bar
        float barY = vy + viewH - 8.5f;
        float barH = 6.5f;
        Render2DEngine.drawRoundedRect(context, rx, barY, rw, barH, 3.25f,
                ColorUtil.multiplyAlpha(ui.controlColor.getArgb(), 0.90f * alpha));

        float hpFrac = MathUtil.clamp(targetSmoothHp / maxHp, 0.0f, 1.0f);
        if (hpFrac > 0.005f) {
            int hpCol = hpFrac < 0.28f
                    ? ColorUtil.lerp(ColorUtil.SCARLET_NEGATIVE, ui.accentColor.getArgb(), hpFrac / 0.28f)
                    : ui.accentColor.getArgb();
            Render2DEngine.drawRoundedRect(context, rx, barY, Math.max(5.5f, rw * hpFrac), barH, 3.25f,
                    ColorUtil.multiplyAlpha(hpCol, alpha));
        }
        if (targetSmoothAbsorb > 0.05f) {
            float absFrac = MathUtil.clamp(targetSmoothAbsorb / 20.0f, 0.0f, 1.0f);
            Render2DEngine.drawRoundedRect(context, rx, barY, Math.max(5.5f, rw * absFrac), barH, 3.25f,
                    ColorUtil.withAlphaFloat(0xFFFFC845, 0.85f * alpha));
        }

        popPanelPhysics(context);
    }

    // =================================================================================================
    // 5. INVENTORY
    // =================================================================================================

    private void renderInventory(
            DrawContext context,
            MinecraftClient client,
            float sw, float sh,
            float dt, boolean smooth, float animSpeed,
            GpuTextureView blurredView,
            boolean editorMode, float mouseX, float mouseY
    ) {
        float targetVis = inventoryBox.isEnabled() ? 1.0f : 0.0f;
        inventoryBox.setPresenceAnim(smooth ? MathUtil.approach(inventoryBox.getPresenceAnim(), targetVis, animSpeed, dt) : targetVis);
        float alpha = inventoryBox.getPresenceAnim();
        if (alpha <= 0.01f || client.player == null) {
            inventoryBox.recordBounds(0f, 0f, 0f, 0f);
            return;
        }

        GuiSettings ui = GuiSettings.INSTANCE;
        float pad = 7.0f;
        float cell = 18.0f;
        float gap = 2.0f;
        float gridW = 9 * cell + 8 * gap;
        float gridH = 3 * cell + 2 * gap;
        float contentW = gridW + pad * 2.0f;
        float bodyH = gridH + pad * 2.0f;

        PanelFrame frame = drawWrappedPanel(context, inventoryBox, null, sw, sh, contentW, bodyH, blurredView, alpha, editorMode, mouseX, mouseY, smooth, dt);
        pushPanelPhysics(context, inventoryBox);

        float startX = frame.x + (frame.w - gridW) * 0.5f;
        float startY = frame.bodyTop + pad;
        boolean showCells = Hud.INSTANCE.inventoryCellBg.getValue();
        int cellBg = ColorUtil.multiplyAlpha(ui.controlColor.getArgb(), 0.50f * alpha);
        float cellR = ui.cornerRadius.getValue() <= 0.5f ? 0.0f : 4.0f;

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                int slotIdx = 9 + row * 9 + col;
                float cx = startX + col * (cell + gap);
                float cy = startY + row * (cell + gap);
                if (showCells) {
                    Render2DEngine.drawRoundedRect(context, cx, cy, cell, cell, cellR, cellBg);
                }
                ItemStack stack = client.player.getInventory().getStack(slotIdx);
                if (!stack.isEmpty() && alpha > 0.35f) {
                    int ix = Math.round(cx + 1.0f);
                    int iy = Math.round(cy + 1.0f);
                    context.drawItem(stack, ix, iy);
                    context.drawStackOverlay(client.textRenderer, stack, ix, iy);
                }
            }
        }

        popPanelPhysics(context);
    }

    // =================================================================================================
    // 6. KEYBINDS
    // =================================================================================================

    private void renderKeybinds(
            DrawContext context,
            float sw, float sh,
            float dt, boolean smooth, float animSpeed,
            GpuTextureView blurredView,
            boolean editorMode, float mouseX, float mouseY
    ) {
        if (!keybindsBox.isEnabled()) {
            keybindsBox.setPresenceAnim(0.0f);
            return;
        }

        List<Module> boundActive = new ArrayList<>();
        for (Module m : ModuleManager.all()) {
            if (!m.isAlwaysSettingsPanel() && m.hasKeyBind() && m.isEnabled()) {
                boundActive.add(m);
            }
        }

        boolean showPreview = boundActive.isEmpty() && editorMode;
        float targetVis = (!boundActive.isEmpty() || showPreview) ? 1.0f : 0.0f;
        keybindsBox.setPresenceAnim(smooth ? MathUtil.approach(keybindsBox.getPresenceAnim(), targetVis, animSpeed, dt) : targetVis);
        float alpha = keybindsBox.getPresenceAnim();
        if (alpha <= 0.01f) {
            keybindsBox.recordBounds(0f, 0f, 0f, 0f);
            return;
        }

        GuiSettings ui = GuiSettings.INSTANCE;
        int rows = showPreview ? 1 : boundActive.size();
        float pad = 7.0f;
        float rowH = 19.0f;
        float rowGap = 4.0f;
        float contentW = 146.0f;
        float bodyH = pad * 2.0f + rows * rowH + Math.max(0, rows - 1) * rowGap;

        PanelFrame frame = drawWrappedPanel(context, keybindsBox, null, sw, sh, contentW, bodyH, blurredView, alpha, editorMode, mouseX, mouseY, smooth, dt);
        pushPanelPhysics(context, keybindsBox);

        int accent = ColorUtil.multiplyAlpha(ui.accentColor.getArgb(), alpha);
        int textPrimary = ColorUtil.multiplyAlpha(ui.primaryTextColor.getArgb(), alpha);
        int badgeBg = ColorUtil.multiplyAlpha(ui.controlColor.getArgb(), 0.85f * alpha);

        float rx = frame.x + pad;
        float rw = frame.w - pad * 2.0f;
        float ry = frame.bodyTop + pad;

        if (showPreview) {
            String keyLabel = "[" + GuiSettings.INSTANCE.clickGuiBind.formatKey() + "]";
            drawKeybindRow(context, rx, ry, rw, rowH, "ClickGUI", keyLabel, accent, textPrimary, badgeBg);
        } else {
            for (Module m : boundActive) {
                String keyLabel = "[" + KeybindUtil.formatKey(m.getKeyBind()) + "]";
                drawKeybindRow(context, rx, ry, rw, rowH, m.getName(), keyLabel, accent, textPrimary, badgeBg);
                ry += rowH + rowGap;
            }
        }

        popPanelPhysics(context);
    }

    private void drawKeybindRow(
            DrawContext context,
            float rx, float ry, float rw, float rowH,
            String modName, String keyLabel,
            int accent, int textPrimary, int badgeBg
    ) {
        Render2DEngine.drawRoundedRect(context, rx, ry + (rowH - 9.0f) * 0.5f, 2.0f, 9.0f, 1.0f, accent);
        float kw = FontManager.MONO.getWidth(keyLabel, 9.5f) + 9.0f;
        float kx = rx + rw - kw;
        Render2DEngine.drawRoundedRect(context, kx, ry + 2.0f, kw, rowH - 4.0f, 4.0f, badgeBg);
        FontManager.MONO.drawCentered(context, keyLabel, kx + kw * 0.5f, ry + 2.0f, rowH - 4.0f, 9.5f, accent);

        String trimmed = FontManager.MEDIUM.trimToWidth(modName, rw - kw - 12.0f, 11.5f);
        FontManager.MEDIUM.drawVCentered(context, trimmed, rx + 7.0f, ry, rowH, 11.5f, textPrimary);
    }

    // =================================================================================================
    // 7. MINIMALIST POTIONS (Suppresses vanilla top-right icons via InGameHudMixin)
    // =================================================================================================

    private record PotionDisplayRow(
            RegistryEntry<StatusEffect> effectEntry,
            String keyId,
            String title,
            String timeText,
            float progress,
            boolean harmful
    ) {
    }

    private void renderPotions(
            DrawContext context,
            MinecraftClient client,
            float sw, float sh,
            float dt, boolean smooth, float speedMul, float animSpeed,
            GpuTextureView blurredView,
            boolean editorMode, float mouseX, float mouseY
    ) {
        Hud hud = Hud.INSTANCE;
        if (!potionsBox.isEnabled() || client.player == null) {
            potionsBox.setPresenceAnim(0.0f);
            return;
        }

        Collection<StatusEffectInstance> effects = client.player.getStatusEffects();
        List<PotionDisplayRow> rows = new ArrayList<>();
        for (StatusEffectInstance inst : effects) {
            StatusEffect effect = inst.getEffectType().value();
            boolean harmful = effect.getCategory() == StatusEffectCategory.HARMFUL || !effect.isBeneficial();
            int dur = inst.getDuration();
            int maxDur = potionMaxTicks.merge(inst.getEffectType(), Math.max(20, dur), Math::max);
            float prog = inst.isInfinite() ? 1.0f : MathUtil.clamp((float) dur / (float) maxDur, 0.0f, 1.0f);
            String amp = formatAmplifier(inst.getAmplifier());
            String title = effect.getName().getString() + (amp.isEmpty() ? "" : " " + amp);
            String durText = inst.isInfinite() ? "∞" : formatTicksMmSs(dur);
            String keyId = inst.getEffectType().getIdAsString();
            rows.add(new PotionDisplayRow(inst.getEffectType(), keyId, title, durText, prog, harmful));
        }
        rows.sort(Comparator.comparing(PotionDisplayRow::harmful).thenComparing(PotionDisplayRow::title));

        if (rows.isEmpty() && editorMode) {
            rows.add(new PotionDisplayRow(StatusEffects.SPEED, "speed", StatusEffects.SPEED.value().getName().getString() + " II", "1:42", 0.72f, false));
            rows.add(new PotionDisplayRow(StatusEffects.POISON, "poison", StatusEffects.POISON.value().getName().getString() + " I", "0:18", 0.38f, true));
        }

        float targetVis = rows.isEmpty() ? 0.0f : 1.0f;
        potionsBox.setPresenceAnim(smooth ? MathUtil.approach(potionsBox.getPresenceAnim(), targetVis, animSpeed, dt) : targetVis);
        float alpha = potionsBox.getPresenceAnim();
        if (alpha <= 0.01f || rows.isEmpty()) {
            potionsBox.recordBounds(0f, 0f, 0f, 0f);
            return;
        }

        GuiSettings ui = GuiSettings.INSTANCE;
        boolean compact = hud.potionsCompact.getValue();
        boolean scarletBad = hud.potionsScarletBad.getValue();

        float pad = 7.0f;
        float rowH = compact ? 16.5f : 22.0f;
        float rowGap = compact ? 3.5f : 5.0f;
        float maxNeededW = 132.0f;
        for (PotionDisplayRow pr : rows) {
            float w = 17.0f + FontManager.MEDIUM.getWidth(pr.title(), 11.0f) + 12.0f
                    + OdometerRenderer.getWidth(FontManager.MONO, pr.timeText(), 10.0f) + pad * 2.0f;
            maxNeededW = Math.max(maxNeededW, Math.min(182.0f, w));
        }
        float bodyH = pad * 2.0f + rows.size() * rowH + Math.max(0, rows.size() - 1) * rowGap;

        PanelFrame frame = drawWrappedPanel(context, potionsBox, null, sw, sh, maxNeededW, bodyH, blurredView, alpha, editorMode, mouseX, mouseY, smooth, dt);
        pushPanelPhysics(context, potionsBox);

        float rx = frame.x + pad;
        float rw = frame.w - pad * 2.0f;
        float ry = frame.bodyTop + pad;

        for (PotionDisplayRow pr : rows) {
            boolean tintRed = pr.harmful && scarletBad;
            int rowAccent = tintRed ? ColorUtil.SCARLET_NEGATIVE : ui.accentColor.getArgb();
            int nameColor = tintRed
                    ? ColorUtil.lerp(ui.primaryTextColor.getArgb(), ColorUtil.SCARLET_NEGATIVE, 0.82f)
                    : ui.primaryTextColor.getArgb();
            int timerColor = tintRed ? ColorUtil.SCARLET_NEGATIVE : ui.secondaryTextColor.getArgb();

            Identifier sprite = InGameHud.getEffectTexture(pr.effectEntry());
            context.drawGuiTexture(
                    RenderPipelines.GUI_TEXTURED,
                    sprite,
                    Math.round(rx),
                    Math.round(ry + 1.5f),
                    13, 13,
                    ColorUtil.withAlphaFloat(0xFFFFFFFF, alpha)
            );

            float durW = OdometerRenderer.getWidth(FontManager.MONO, pr.timeText(), 10.0f);
            String trimmedName = FontManager.MEDIUM.trimToWidth(pr.title(), rw - 17.0f - durW - 6.0f, 11.0f);

            FontManager.MEDIUM.drawVCentered(context, trimmedName, rx + 17.0f, ry, 15.5f, 11.0f,
                    ColorUtil.multiplyAlpha(nameColor, alpha));
            OdometerRenderer.drawVCentered(context, "pot." + pr.keyId(), FontManager.MONO, pr.timeText(),
                    rx + rw - durW, ry + 0.5f, 15.5f, 10.0f,
                    ColorUtil.multiplyAlpha(timerColor, alpha), dt, smooth, speedMul, false);

            if (!compact) {
                float barY = ry + 17.5f;
                Render2DEngine.drawRoundedRect(context, rx, barY, rw, 2.5f, 1.25f,
                        ColorUtil.multiplyAlpha(ui.controlColor.getArgb(), 0.85f * alpha));
                float fillW = rw * pr.progress();
                if (fillW > 1.0f) {
                    Render2DEngine.drawRoundedRect(context, rx, barY, Math.max(2.5f, fillW), 2.5f, 1.25f,
                            ColorUtil.multiplyAlpha(rowAccent, alpha));
                }
            }

            ry += rowH + rowGap;
        }

        popPanelPhysics(context);
    }

    // =================================================================================================
    // 8. COMPACT TEXTURE-TIGHT ARMOR ("по размеру текстурок брони, чтобы занимал минимум места")
    // =================================================================================================

    private void renderArmor(
            DrawContext context,
            MinecraftClient client,
            float sw, float sh,
            float dt, boolean smooth, float animSpeed,
            GpuTextureView blurredView,
            boolean editorMode, float mouseX, float mouseY
    ) {
        Hud hud = Hud.INSTANCE;
        if (!armorBox.isEnabled() || client.player == null) {
            armorBox.setPresenceAnim(0.0f);
            return;
        }

        List<ItemStack> equipped = new ArrayList<>(4);
        for (EquipmentSlot slot : ARMOR_SLOTS) {
            ItemStack st = client.player.getEquippedStack(slot);
            if (!st.isEmpty()) {
                equipped.add(st);
            }
        }
        if (equipped.isEmpty() && editorMode) {
            equipped.add(new ItemStack(Items.NETHERITE_HELMET));
            equipped.add(new ItemStack(Items.NETHERITE_CHESTPLATE));
            equipped.add(new ItemStack(Items.NETHERITE_LEGGINGS));
            equipped.add(new ItemStack(Items.NETHERITE_BOOTS));
        }

        float targetVis = equipped.isEmpty() ? 0.0f : 1.0f;
        armorBox.setPresenceAnim(smooth ? MathUtil.approach(armorBox.getPresenceAnim(), targetVis, animSpeed, dt) : targetVis);
        float alpha = armorBox.getPresenceAnim();
        if (alpha <= 0.01f || equipped.isEmpty()) {
            armorBox.recordBounds(0f, 0f, 0f, 0f);
            return;
        }

        GuiSettings ui = GuiSettings.INSTANCE;
        boolean horizontal = hud.armorOrientation.is("Горизонтально");
        boolean showBar = hud.armorDurabilityBar.getValue();

        float pad = 3.5f;
        float gap = 2.0f;
        float cellW = 18.0f;
        float cellH = showBar ? 20.5f : 18.0f;
        int n = equipped.size();

        float w = horizontal ? (pad * 2.0f + n * cellW + (n - 1) * gap) : (pad * 2.0f + cellW);
        float h = horizontal ? (pad * 2.0f + cellH) : (pad * 2.0f + n * cellH + (n - 1) * gap);
        float r = ui.cornerRadius.getValue() <= 0.5f ? 0.0f : Math.min(8.0f, Math.max(4.0f, ui.cornerRadius.getValue() * 0.55f));

        float tx = armorBox.resolveX(sw, w * armorBox.getScale());
        float ty = armorBox.resolveY(sh, h * armorBox.getScale());
        armorBox.stepPhysics(tx, ty, draggingBox == armorBox, smooth, dt);
        float x = armorBox.getPhysicsX();
        float y = armorBox.getPhysicsY();
        armorBox.recordBounds(x, y, w, h);

        boolean hovered = editorMode && (draggingBox == armorBox || armorBox.contains(mouseX, mouseY));
        pushPanelPhysics(context, armorBox);
        drawGlassCapsule(context, blurredView, x, y, w, h, r, alpha, hovered);

        for (int i = 0; i < n; i++) {
            ItemStack eq = equipped.get(i);
            float cx = horizontal ? (x + pad + i * (cellW + gap)) : (x + pad);
            float cy = horizontal ? (y + pad) : (y + pad + i * (cellH + gap));

            context.drawItem(eq, Math.round(cx + 1.0f), Math.round(cy + 0.5f));
            if (showBar && eq.isDamageable()) {
                float durFrac = MathUtil.clamp(1.0f - (float) eq.getDamage() / (float) eq.getMaxDamage(), 0.0f, 1.0f);
                int barCol = durFrac < 0.22f
                        ? ColorUtil.SCARLET_NEGATIVE
                        : (durFrac < 0.48f ? 0xFFFFB038 : ui.accentColor.getArgb());
                float bw = 15.0f;
                float bx = cx + 1.5f;
                float by = cy + 17.5f;
                Render2DEngine.drawRoundedRect(context, bx, by, bw, 2.0f, 1.0f,
                        ColorUtil.multiplyAlpha(ui.windowColor.getArgb(), 0.90f * alpha));
                Render2DEngine.drawRoundedRect(context, bx, by, Math.max(2.0f, bw * durFrac), 2.0f, 1.0f,
                        ColorUtil.multiplyAlpha(barCol, alpha));
            }
        }

        popPanelPhysics(context);
    }

    // =================================================================================================
    // 9. ANIMATED ARRAYLIST
    // =================================================================================================

    private record ArrayEntry(String id, String label, float width, float anim) {
    }

    private void renderArrayList(
            DrawContext context,
            float sw, float sh,
            float dt, float timeSeconds, boolean smooth, float animSpeed,
            GpuTextureView blurredView,
            boolean editorMode, float mouseX, float mouseY
    ) {
        Hud hud = Hud.INSTANCE;
        if (!arrayListBox.isEnabled()) {
            arrayListBox.setPresenceAnim(0.0f);
            arrayListBox.recordBounds(0f, 0f, 0f, 0f);
            return;
        }

        boolean lower = hud.arrayLowercase.getValue();
        boolean hideRender = hud.arrayHideRender.getValue();
        List<ArrayEntry> active = new ArrayList<>();

        for (Module m : ModuleManager.all()) {
            if (m.isAlwaysSettingsPanel()) {
                continue;
            }
            if (hideRender && m.getCategory() == Category.VISUALS) {
                continue;
            }
            boolean on = m.isEnabled();
            float prev = arraySlideAnims.getOrDefault(m.getId(), on ? 1.0f : 0.0f);
            float cur = smooth ? MathUtil.approach(prev, on ? 1.0f : 0.0f, animSpeed, dt) : (on ? 1.0f : 0.0f);
            arraySlideAnims.put(m.getId(), cur);

            if (cur > 0.02f) {
                String lbl = lower ? m.getName().toLowerCase(Locale.ROOT) : m.getName();
                float tw = FontManager.MEDIUM.getWidth(lbl, 11.5f);
                active.add(new ArrayEntry(m.getId(), lbl, tw, cur));
            }
        }

        if (active.isEmpty() && editorMode) {
            String previewLbl = lower ? "aquamarine" : "Aquamarine";
            active.add(new ArrayEntry("_preview", previewLbl, FontManager.MEDIUM.getWidth(previewLbl, 11.5f), 1.0f));
        }

        if (hud.arraySort.is("По длине")) {
            active.sort(Comparator.comparingDouble(ArrayEntry::width).reversed());
        } else {
            active.sort(Comparator.comparing(ArrayEntry::label, String.CASE_INSENSITIVE_ORDER));
        }

        float targetVis = active.isEmpty() ? 0.0f : 1.0f;
        arrayListBox.setPresenceAnim(smooth ? MathUtil.approach(arrayListBox.getPresenceAnim(), targetVis, animSpeed, dt) : targetVis);
        float alpha = arrayListBox.getPresenceAnim();
        if (alpha <= 0.01f || active.isEmpty()) {
            arrayListBox.recordBounds(0f, 0f, 0f, 0f);
            return;
        }

        GuiSettings ui = GuiSettings.INSTANCE;
        boolean alignRight = arrayListBox.getNormX() >= 0.5f;
        boolean accentBar = hud.arrayAccentBar.getValue();
        float rowH = 19.0f;
        float rowGap = 2.5f;

        float maxRowW = 60.0f;
        float totalH = 0.0f;
        for (int i = 0; i < active.size(); i++) {
            ArrayEntry e = active.get(i);
            maxRowW = Math.max(maxRowW, e.width() + (accentBar ? 16.0f : 13.0f));
            totalH += rowH * e.anim() + (i > 0 ? rowGap * e.anim() : 0.0f);
        }

        float tx = arrayListBox.resolveX(sw, maxRowW * arrayListBox.getScale());
        float ty = arrayListBox.resolveY(sh, totalH * arrayListBox.getScale());
        arrayListBox.stepPhysics(tx, ty, draggingBox == arrayListBox, smooth, dt);
        float boxX = arrayListBox.getPhysicsX();
        float boxY = arrayListBox.getPhysicsY();
        arrayListBox.recordBounds(boxX, boxY, maxRowW, totalH);

        boolean hovered = editorMode && (draggingBox == arrayListBox || arrayListBox.contains(mouseX, mouseY));
        pushPanelPhysics(context, arrayListBox);

        float r = ui.cornerRadius.getValue() <= 0.5f ? 0.0f : Math.min(6.0f, Math.max(3.5f, ui.cornerRadius.getValue() * 0.42f));
        float cy = boxY;

        for (int i = 0; i < active.size(); i++) {
            ArrayEntry e = active.get(i);
            float eAlpha = alpha * e.anim();
            float pillW = e.width() + (accentBar ? 16.0f : 13.0f);
            float slideOffset = (1.0f - MathUtil.easeOutQuint(e.anim())) * 14.0f * (alignRight ? 1.0f : -1.0f);
            float px = (alignRight ? (boxX + maxRowW - pillW) : boxX) + slideOffset;

            drawGlassCapsule(context, blurredView, px, cy, pillW, rowH, r, eAlpha, hovered);

            int waveAccent = ColorUtil.brandShimmer(
                    ui.accentColor.getArgb(),
                    ui.primaryTextColor.getArgb(),
                    i * 0.16f,
                    timeSeconds,
                    eAlpha
            );
            if (accentBar) {
                float barX = alignRight ? (px + pillW - 3.0f) : (px + 1.5f);
                Render2DEngine.drawRoundedRect(context, barX, cy + 3.5f, 2.0f, rowH - 7.0f, 1.0f, waveAccent);
            }

            float textX = alignRight
                    ? (px + 6.5f)
                    : (px + (accentBar ? 7.5f : 6.5f));
            FontManager.MEDIUM.drawVCentered(context, e.label(), textX, cy, rowH, 11.5f,
                    ColorUtil.multiplyAlpha(ui.primaryTextColor.getArgb(), eAlpha));

            cy += (rowH + rowGap) * e.anim();
        }

        popPanelPhysics(context);
    }

    // =================================================================================================
    // 10. CUSTOM HEADERLESS HOTBAR (Smooth, Fast Slot Transition)
    // =================================================================================================

    private void renderHotbar(
            DrawContext context,
            MinecraftClient client,
            float tickDelta,
            float sw, float sh,
            float dt, boolean smooth,
            GpuTextureView blurredView,
            boolean editorMode, float mouseX, float mouseY
    ) {
        Hud hud = Hud.INSTANCE;
        float targetVis = hud.showHotbar.getValue() ? 1.0f : 0.0f;
        hotbarBox.setPresenceAnim(smooth ? MathUtil.approach(hotbarBox.getPresenceAnim(), targetVis, 16.0f, dt) : targetVis);
        float alpha = hotbarBox.getPresenceAnim();
        if (alpha <= 0.01f || client.player == null) {
            hotbarBox.recordBounds(0f, 0f, 0f, 0f);
            return;
        }

        GuiSettings ui = GuiSettings.INSTANCE;
        int selectedSlot = MathUtil.clamp(client.player.getInventory().getSelectedSlot(), 0, 8);
        if (!hotbarInitialized || !smooth) {
            smoothHotbarSlot = selectedSlot;
            hotbarInitialized = true;
        } else {
            // Fast, responsive, non-sluggish slot glide (~100ms settle)
            float slotSpeed = 24.0f * hud.hotbarAnimSpeed.getValue();
            smoothHotbarSlot = MathUtil.approach(smoothHotbarSlot, selectedSlot, slotSpeed, dt);
        }

        float cell = 20.0f;
        float pad = 2.0f;
        float barW = 9 * cell + pad * 2.0f; // 184
        float barH = cell + pad * 2.0f;     // 24
        float barR = ui.cornerRadius.getValue() <= 0.5f ? 0.0f : Math.min(9.0f, Math.max(5.0f, ui.cornerRadius.getValue() * 0.58f));

        float freeX = Math.max(0.0f, sw - barW * hotbarBox.getScale() - 4.0f);
        float freeY = Math.max(0.0f, sh - barH * hotbarBox.getScale() - 2.0f);
        float tx = 2.0f + freeX * hotbarBox.getNormX();
        float ty = 1.0f + freeY * hotbarBox.getNormY();

        hotbarBox.stepPhysics(tx, ty, draggingBox == hotbarBox, smooth, dt);
        float hx = hotbarBox.getPhysicsX();
        float hy = hotbarBox.getPhysicsY();
        hotbarBox.recordBounds(hx, hy, barW, barH);

        boolean hovered = editorMode && (draggingBox == hotbarBox || hotbarBox.contains(mouseX, mouseY));
        pushPanelPhysics(context, hotbarBox);

        drawGlassCapsule(context, blurredView, hx, hy, barW, barH, barR, alpha, hovered);

        boolean slotCells = hud.hotbarSlotCells.getValue();
        float innerR = Math.max(0.0f, barR - 2.0f);
        if (slotCells) {
            int cellBg = ColorUtil.multiplyAlpha(ui.controlColor.getArgb(), 0.40f * alpha);
            for (int i = 0; i < 9; i++) {
                Render2DEngine.drawRoundedRect(context, hx + pad + i * cell + 1.0f, hy + pad + 1.0f,
                        cell - 2.0f, cell - 2.0f, innerR, cellBg);
            }
        }

        // Smooth Gliding Selected Slot Highlight Pill
        float selX = hx + pad + smoothHotbarSlot * cell;
        float selY = hy + pad;
        int selFill = ColorUtil.withAlphaFloat(
                ColorUtil.lerp(ui.controlColor.getArgb(), ui.accentColor.getArgb(), 0.28f),
                0.92f * alpha
        );
        Render2DEngine.drawRoundedRect(context, selX, selY, cell, cell, innerR, selFill);
        Render2DEngine.drawRoundedOutline(context, selX, selY, cell, cell, innerR, 1.0f,
                ColorUtil.withAlphaFloat(ui.accentColor.getArgb(), 0.65f * alpha));

        // Render 9 Hotbar Items + Overlays
        for (int i = 0; i < 9; i++) {
            ItemStack st = client.player.getInventory().getStack(i);
            if (!st.isEmpty()) {
                int ix = Math.round(hx + pad + i * cell + 2.0f);
                int iy = Math.round(hy + pad + 2.0f);
                context.drawItem(client.player, st, ix, iy, i + 1);
                context.drawStackOverlay(client.textRenderer, st, ix, iy);
            }
        }

        // Optional Offhand Capsule
        ItemStack offhand = client.player.getOffHandStack();
        if (hud.hotbarOffhand.getValue() && !offhand.isEmpty()) {
            boolean leftHand = client.player.getMainArm().getOpposite() == Arm.LEFT;
            float ox = leftHand ? (hx - barH - 5.0f) : (hx + barW + 5.0f);
            ox = MathUtil.clamp(ox, 2.0f, sw - barH - 2.0f);
            drawGlassCapsule(context, blurredView, ox, hy, barH, barH, barR, alpha, hovered);
            int oix = Math.round(ox + (barH - 16.0f) * 0.5f);
            int oiy = Math.round(hy + (barH - 16.0f) * 0.5f);
            context.drawItem(client.player, offhand, oix, oiy, 10);
            context.drawStackOverlay(client.textRenderer, offhand, oix, oiy);
        }

        popPanelPhysics(context);
    }

    // =================================================================================================
    // 11. FIXED BOTTOM-CORNER SPEED + XYZ (Headerless, Non-Draggable, Lifts on Chat Open)
    // =================================================================================================

    private void renderBottomSpeedAndCoords(
            DrawContext context,
            MinecraftClient client,
            float sw, float sh,
            float dt, boolean smooth, float speedMul, float animSpeed,
            GpuTextureView blurredView
    ) {
        Hud hud = Hud.INSTANCE;
        float targetVis = hud.showBottomInfo.getValue() ? 1.0f : 0.0f;
        bottomInfoPresence = smooth ? MathUtil.approach(bottomInfoPresence, targetVis, animSpeed, dt) : targetVis;
        if (bottomInfoPresence <= 0.01f || client.player == null || client.world == null) {
            return;
        }

        // Lift smoothly upward when ChatScreen opens so chat input bar never overlaps!
        boolean chatOpen = client.currentScreen instanceof ChatScreen;
        chatLiftAnim = smooth
                ? MathUtil.approach(chatLiftAnim, chatOpen ? 1.0f : 0.0f, 15.0f, dt)
                : (chatOpen ? 1.0f : 0.0f);

        GuiSettings ui = GuiSettings.INSTANCE;
        float alpha = bottomInfoPresence;

        double dx = client.player.getX() - client.player.lastX;
        double dz = client.player.getZ() - client.player.lastZ;
        double bps = Math.hypot(dx, dz) * 20.0;
        String speedStr = String.format(Locale.US, "%.2f b/s", bps);

        int px = (int) Math.floor(client.player.getX());
        int py = (int) Math.floor(client.player.getY());
        int pz = (int) Math.floor(client.player.getZ());
        String xyzStr = px + "  " + py + "  " + pz;

        boolean inNether = client.world.getRegistryKey() == World.NETHER;
        int altX = inNether ? px * 8 : Math.round(px / 8.0f);
        int altZ = inNether ? pz * 8 : Math.round(pz / 8.0f);
        String netherStr = "[" + altX + ", " + altZ + "]";
        String dirStr = cardinalDirection(client.player.getYaw());

        boolean showSpd = hud.bottomShowSpeed.getValue();
        boolean showNet = hud.bottomShowNether.getValue();
        boolean showDir = hud.bottomShowDir.getValue();

        float spdW = showSpd ? (11.5f + 4.5f + OdometerRenderer.getWidth(FontManager.MONO, speedStr, 10.5f)) : 0.0f;
        float xyzW = 11.5f + 4.5f + OdometerRenderer.getWidth(FontManager.MONO, xyzStr, 10.5f);
        float netW = showNet ? (5.0f + OdometerRenderer.getWidth(FontManager.MONO, netherStr, 9.5f)) : 0.0f;
        float dirW = showDir ? (6.0f + FontManager.MONO.getWidth(dirStr, 9.5f) + 8.0f) : 0.0f;

        float sepW = showSpd ? 13.0f : 0.0f;
        float pillW = 16.0f + spdW + sepW + xyzW + netW + dirW;
        float pillH = 22.0f;
        float pillR = ui.cornerRadius.getValue() <= 0.5f ? 0.0f : Math.min(8.5f, Math.max(4.5f, ui.cornerRadius.getValue() * 0.56f));

        boolean rightCorner = hud.bottomCorner.is("Справа");
        float bx = rightCorner ? (sw - pillW - 6.0f) : 6.0f;
        float liftPx = 15.0f * MathUtil.easeOutQuint(chatLiftAnim);
        float by = sh - pillH - 5.0f - liftPx;

        drawGlassCapsule(context, blurredView, bx, by, pillW, pillH, pillR, alpha, false);

        int accent = ColorUtil.multiplyAlpha(ui.accentColor.getArgb(), alpha);
        int textPrimary = ColorUtil.multiplyAlpha(ui.primaryTextColor.getArgb(), alpha);
        int textSecondary = ColorUtil.multiplyAlpha(ui.secondaryTextColor.getArgb(), alpha);

        float cx = bx + 8.0f;
        if (showSpd) {
            IconManager.drawIcon(context, "gauge", cx, by + (pillH - 11.5f) * 0.5f, 11.5f, accent);
            cx += 16.0f;
            OdometerRenderer.drawVCentered(context, "btm.spd", FontManager.MONO, speedStr,
                    cx, by + 0.5f, pillH, 10.5f, textPrimary, dt, smooth, speedMul, false);
            cx += OdometerRenderer.getWidth(FontManager.MONO, speedStr, 10.5f) + 6.0f;
            Render2DEngine.drawRoundedRect(context, cx, by + (pillH - 10.0f) * 0.5f, 1.0f, 10.0f, 0.5f,
                    ColorUtil.withAlphaFloat(ui.borderColor.getArgb(), 0.18f * alpha));
            cx += 7.0f;
        }

        IconManager.drawIcon(context, "navigation", cx, by + (pillH - 11.5f) * 0.5f, 11.5f, accent);
        cx += 16.0f;
        OdometerRenderer.drawVCentered(context, "btm.xyz", FontManager.MONO, xyzStr,
                cx, by + 0.5f, pillH, 10.5f, textPrimary, dt, smooth, speedMul, false);
        cx += OdometerRenderer.getWidth(FontManager.MONO, xyzStr, 10.5f);

        if (showNet) {
            cx += 5.0f;
            OdometerRenderer.drawVCentered(context, "btm.net", FontManager.MONO, netherStr,
                    cx, by + 0.5f, pillH, 9.5f, textSecondary, dt, smooth, speedMul, false);
            cx += OdometerRenderer.getWidth(FontManager.MONO, netherStr, 9.5f);
        }

        if (showDir) {
            cx += 6.0f;
            float badgeW = FontManager.MONO.getWidth(dirStr, 9.5f) + 8.0f;
            Render2DEngine.drawRoundedRect(context, cx, by + 4.0f, badgeW, pillH - 8.0f, 3.5f,
                    ColorUtil.multiplyAlpha(ui.controlColor.getArgb(), 0.85f * alpha));
            FontManager.MONO.drawCentered(context, dirStr, cx + badgeW * 0.5f, by + 4.0f, pillH - 8.0f, 9.5f, accent);
        }
    }

    // =================================================================================================
    // 12. DEDICATED SCOREBOARD MODULE (All lines, RGB colors, custom symbols & Server Title Header)
    // =================================================================================================

    private record SbLine(Text leftText, Text rightScore) {
    }

    private void renderScoreboard(
            DrawContext context,
            MinecraftClient client,
            float sw, float sh,
            float dt, boolean smooth, float speedMul, float animSpeed,
            GpuTextureView blurredView,
            boolean editorMode, float mouseX, float mouseY
    ) {
        Scoreboard sbMod = Scoreboard.INSTANCE;
        if (!sbMod.isEnabled() || client.world == null || client.player == null) {
            scoreboardPresence = 0.0f;
            scoreboardBox.recordBounds(0f, 0f, 0f, 0f);
            return;
        }

        net.minecraft.scoreboard.Scoreboard scoreboard = client.world.getScoreboard();
        ScoreboardObjective objective = null;
        Team playerTeam = scoreboard.getScoreHolderTeam(client.player.getNameForScoreboard());
        if (playerTeam != null) {
            ScoreboardDisplaySlot teamSlot = ScoreboardDisplaySlot.fromFormatting(playerTeam.getColor());
            if (teamSlot != null) {
                objective = scoreboard.getObjectiveForSlot(teamSlot);
            }
        }
        if (objective == null) {
            objective = scoreboard.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
        }

        List<SbLine> lines = new ArrayList<>();
        Text headerServerTitle = null;

        if (objective != null) {
            Text objTitle = objective.getDisplayName();
            if (objTitle != null && !objTitle.getString().trim().isEmpty()) {
                headerServerTitle = objTitle;
            } else if (!client.isInSingleplayer() && client.getCurrentServerEntry() != null
                    && client.getCurrentServerEntry().address != null && !client.getCurrentServerEntry().address.isBlank()) {
                headerServerTitle = Text.literal(client.getCurrentServerEntry().address);
            }

            NumberFormat nf = objective.getNumberFormatOr(StyledNumberFormat.RED);
            List<ScoreboardEntry> rawEntries = new ArrayList<>();
            for (ScoreboardEntry e : scoreboard.getScoreboardEntries(objective)) {
                if (!e.hidden()) {
                    rawEntries.add(e);
                }
            }
            rawEntries.sort(SCOREBOARD_COMPARATOR);
            int limit = Math.min(15, rawEntries.size());
            for (int i = 0; i < limit; i++) {
                ScoreboardEntry e = rawEntries.get(i);
                Team entryTeam = scoreboard.getScoreHolderTeam(e.owner());
                MutableText decorated = Team.decorateName(entryTeam, e.name());
                MutableText scoreFormatted = e.formatted(nf);
                lines.add(new SbLine(decorated, scoreFormatted));
            }
        } else if (editorMode) {
            String srv = (!client.isInSingleplayer() && client.getCurrentServerEntry() != null)
                    ? client.getCurrentServerEntry().address
                    : "Aquamarine.gg";
            headerServerTitle = Text.literal(srv);
            lines.add(new SbLine(Text.literal("Игрок: " + client.player.getName().getString()), Text.literal("3")));
            lines.add(new SbLine(Text.literal("Ранг: Aquamarine"), Text.literal("2")));
            lines.add(new SbLine(Text.literal("Баланс: 12 450"), Text.literal("1")));
        }

        float targetVis = lines.isEmpty() ? 0.0f : 1.0f;
        scoreboardPresence = smooth ? MathUtil.approach(scoreboardPresence, targetVis, animSpeed, dt) : targetVis;
        float alpha = scoreboardPresence;
        if (alpha <= 0.01f || lines.isEmpty()) {
            scoreboardBox.recordBounds(0f, 0f, 0f, 0f);
            return;
        }

        // If server/scoreboard has no title at all, hide header tab cleanly
        float desiredHdr = (sbMod.showHeader.getValue() && headerServerTitle != null) ? 1.0f : 0.0f;
        scoreboardBox.setHeaderAnim(smooth ? MathUtil.approach(scoreboardBox.getHeaderAnim(), desiredHdr, animSpeed, dt) : desiredHdr);

        GuiSettings ui = GuiSettings.INSTANCE;
        boolean showNums = sbMod.showNumbers.getValue();
        float pad = 8.0f;
        float rowH = 15.0f;
        float rowGap = 2.0f;

        float maxRowW = 110.0f;
        for (SbLine ln : lines) {
            float lw = RichTextRenderer.getWidth(ln.leftText(), 11.0f);
            float rw = (showNums && ln.rightScore() != null && !ln.rightScore().getString().isEmpty())
                    ? (8.0f + RichTextRenderer.getWidth(ln.rightScore(), 10.5f))
                    : 0.0f;
            maxRowW = Math.max(maxRowW, lw + rw);
        }
        float contentW = Math.min(280.0f, maxRowW + pad * 2.0f);
        float bodyH = pad * 2.0f + lines.size() * rowH + Math.max(0, lines.size() - 1) * rowGap;

        PanelFrame frame = drawWrappedPanel(
                context, scoreboardBox, headerServerTitle,
                sw, sh, contentW, bodyH, blurredView, alpha, editorMode, mouseX, mouseY, smooth, dt
        );
        pushPanelPhysics(context, scoreboardBox);

        float rx = frame.x + pad;
        float innerW = frame.w - pad * 2.0f;
        float ry = frame.bodyTop + pad;

        for (SbLine ln : lines) {
            float rightW = 0.0f;
            if (showNums && ln.rightScore() != null && !ln.rightScore().getString().isEmpty()) {
                rightW = RichTextRenderer.getWidth(ln.rightScore(), 10.5f);
                RichTextRenderer.drawVCentered(
                        context, ln.rightScore(),
                        rx + innerW - rightW, ry, rowH, 10.5f,
                        ColorUtil.SCARLET_NEGATIVE, alpha
                );
            }
            float clipW = Math.max(16.0f, innerW - (rightW > 0.0f ? rightW + 6.0f : 0.0f));
            Render2DEngine.pushScissor(context, rx - 1.0f, ry - 1.0f, clipW + 2.0f, rowH + 2.0f);
            RichTextRenderer.drawVCentered(
                    context, ln.leftText(),
                    rx, ry, rowH, 11.0f,
                    ui.primaryTextColor.getArgb(), alpha
            );
            Render2DEngine.popScissor(context);
            ry += rowH + rowGap;
        }

        popPanelPhysics(context);
    }

    // =================================================================================================
    // SHARED PANEL & PHYSICS RENDERING HELPERS
    // =================================================================================================

    private record PanelFrame(float x, float y, float w, float totalH, float bodyTop) {
    }

    private void pushPanelPhysics(DrawContext context, HudPanelBox box) {
        float tilt = box.getTiltRadians();
        float lift = 1.0f + 0.024f * box.getDragScaleAnim();
        // Per-element scale (editor): shrink/grow the whole panel around its
        // top-left corner. Recorded bounds are already scaled, so the tilt/
        // lift pivot below converts back to layout-space sizes.
        float elemScale = box.getScale();
        context.getMatrices().pushMatrix();
        if (Math.abs(elemScale - 1.0f) > 0.0005f) {
            float ax = box.getLastX();
            float ay = box.getLastY();
            context.getMatrices().translate(ax, ay);
            context.getMatrices().scale(elemScale, elemScale);
            context.getMatrices().translate(-ax, -ay);
        }
        if (Math.abs(tilt) > 0.0005f || Math.abs(lift - 1.0f) > 0.0005f) {
            float inv = elemScale > 0.0005f ? 1.0f / elemScale : 1.0f;
            float cx = box.getLastX() + box.getLastW() * inv * 0.5f;
            float cy = box.getLastY() + box.getLastH() * inv * 0.5f;
            context.getMatrices().translate(cx, cy);
            if (Math.abs(tilt) > 0.0005f) {
                context.getMatrices().rotate(tilt);
            }
            if (Math.abs(lift - 1.0f) > 0.0005f) {
                context.getMatrices().scale(lift, lift);
            }
            context.getMatrices().translate(-cx, -cy);
        }
    }

    private void popPanelPhysics(DrawContext context) {
        context.getMatrices().popMatrix();
    }

    /**
     * Renders a unified wrapped-header frosted-glass HUD panel WITH header icon and WITHOUT any divider line
     * between header and body ("Убери разделение между заголовком и основным содержанием панелей, а также в заголовки добавь иконки").
     */
    private PanelFrame drawWrappedPanel(
            DrawContext context,
            HudPanelBox box,
            Text richHeaderOverride,
            float sw, float sh,
            float contentW, float bodyH,
            GpuTextureView blurredView,
            float alpha,
            boolean editorMode, float mouseX, float mouseY,
            boolean smooth, float dt
    ) {
        GuiSettings ui = GuiSettings.INSTANCE;
        float winR = ui.cornerRadius.getValue();
        float bodyR = winR <= 0.5f ? 0.0f : Math.min(13.0f, Math.max(4.5f, winR * 0.78f));

        float hAnim = box.getHeaderAnim();
        float easedHdr = MathUtil.easeOutQuint(hAnim);
        float tabH = 20.0f * easedHdr;

        float iconSize = 11.5f;
        float iconGap = 5.0f;
        float rawTitleW = richHeaderOverride != null
                ? Math.min(175.0f, RichTextRenderer.getWidth(richHeaderOverride, 11.5f))
                : FontManager.SEMIBOLD.getWidth(box.getEnglishTitle(), 11.5f);
        float headerGroupW = iconSize + iconGap + rawTitleW;
        float tabW = headerGroupW + 22.0f;

        float minShoulderW = hAnim > 0.02f ? (tabW + Math.max(24.0f, bodyR * 2.0f + 10.0f)) : 0.0f;
        float w = Math.max(contentW, minShoulderW);
        float totalH = tabH + bodyH;

        float tx = box.resolveX(sw, w * box.getScale());
        float ty = box.resolveY(sh, totalH * box.getScale());
        box.stepPhysics(tx, ty, draggingBox == box, smooth, dt);
        float x = box.getPhysicsX();
        float y = box.getPhysicsY();
        box.recordBounds(x, y, w, totalH);

        boolean hovered = editorMode && (draggingBox == box || box.contains(mouseX, mouseY));

        pushPanelPhysics(context, box);

        if (ui.ambientShadow.getValue()) {
            float shadowAlpha = (0.38f + 0.14f * box.getDragScaleAnim()) * alpha;
            Render2DEngine.drawHudPanelShadow(
                    context, x, y, w, totalH, bodyR, tabW, tabH,
                    ColorUtil.withAlphaFloat(0xFF000000, shadowAlpha)
            );
        }

        float glassDensity = (ui.windowOpacity.getValue() / 100.0f) * ColorUtil.alphaFloat(ui.windowColor.getArgb());
        int glassTint = ColorUtil.withAlphaFloat(ui.windowColor.getArgb(), glassDensity * alpha);

        if (blurredView != null && alpha > 0.94f) {
            Render2DEngine.drawHudPanelBlur(context, blurredView, x, y, w, totalH, bodyR, tabW, tabH,
                    ColorUtil.withAlphaFloat(ui.windowColor.getArgb(), glassDensity));
        } else {
            Render2DEngine.drawHudPanelFill(context, x, y, w, totalH, bodyR, tabW, tabH, glassTint);
        }

        if (ui.surfaceOutline.getValue() || hovered) {
            float outAlpha = hovered
                    ? 0.78f * alpha
                    : (ui.outlineOpacity.getValue() / 100.0f) * ColorUtil.alphaFloat(ui.borderColor.getArgb()) * alpha;
            int outCol = hovered
                    ? ColorUtil.withAlphaFloat(ui.accentColor.getArgb(), outAlpha)
                    : ColorUtil.withAlphaFloat(ui.borderColor.getArgb(), outAlpha);
            Render2DEngine.drawHudPanelOutline(context, x, y, w, totalH, bodyR, tabW, tabH, outCol);
        }

        // Crisp Header Icon + Title inside wrapped tab (NO separator line below!)
        if (hAnim > 0.04f) {
            float hdrAlpha = hAnim * alpha;
            float startX = x + (w - headerGroupW) * 0.5f;
            float hdrRowY = y + 1.5f;
            IconManager.drawIcon(
                    context, box.getHeaderIcon(),
                    startX, hdrRowY + (tabH - iconSize) * 0.5f, iconSize,
                    ColorUtil.multiplyAlpha(ui.accentColor.getArgb(), hdrAlpha)
            );

            float textX = startX + iconSize + iconGap;
            if (richHeaderOverride != null) {
                Render2DEngine.pushScissor(context, textX - 1.0f, y, rawTitleW + 2.0f, tabH + 2.0f);
                RichTextRenderer.drawVCentered(
                        context, richHeaderOverride,
                        textX, hdrRowY, tabH, 11.5f,
                        ui.primaryTextColor.getArgb(), hdrAlpha
                );
                Render2DEngine.popScissor(context);
            } else {
                FontManager.SEMIBOLD.drawVCentered(
                        context, box.getEnglishTitle(),
                        textX, hdrRowY, tabH, 11.5f,
                        ColorUtil.multiplyAlpha(ui.primaryTextColor.getArgb(), hdrAlpha)
                );
            }
        }

        popPanelPhysics(context);

        return new PanelFrame(x, y, w, totalH, y + tabH);
    }

    private void drawGlassCapsule(
            DrawContext context,
            GpuTextureView blurredView,
            float x, float y, float w, float h, float r,
            float alpha, boolean hovered
    ) {
        GuiSettings ui = GuiSettings.INSTANCE;
        if (ui.ambientShadow.getValue()) {
            Render2DEngine.drawSoftShadow(context, x, y, w, h, r, 7.5f, ColorUtil.withAlphaFloat(0xFF000000, 0.38f * alpha));
        }
        float glassDensity = (ui.windowOpacity.getValue() / 100.0f) * ColorUtil.alphaFloat(ui.windowColor.getArgb());
        if (blurredView != null && alpha > 0.94f) {
            Render2DEngine.drawRoundedBlur(context, blurredView, x, y, w, h, r, ColorUtil.withAlphaFloat(ui.windowColor.getArgb(), glassDensity));
        } else {
            Render2DEngine.drawRoundedRect(context, x, y, w, h, r, ColorUtil.withAlphaFloat(ui.windowColor.getArgb(), glassDensity * alpha));
        }
        if (ui.surfaceOutline.getValue() || hovered) {
            int rim = hovered
                    ? ColorUtil.withAlphaFloat(ui.accentColor.getArgb(), 0.78f * alpha)
                    : ColorUtil.withAlphaFloat(ui.borderColor.getArgb(),
                    (ui.outlineOpacity.getValue() / 100.0f) * ColorUtil.alphaFloat(ui.borderColor.getArgb()) * alpha);
            Render2DEngine.drawRoundedOutline(context, x, y, w, h, r, 1.0f, rim);
        }
    }

    private static void drawScaledItem(DrawContext context, ItemStack stack, float x, float y, float targetSize) {
        if (stack == null || stack.isEmpty()) {
            return;
        }
        float s = targetSize / 16.0f;
        context.getMatrices().pushMatrix();
        context.getMatrices().translate(x, y);
        context.getMatrices().scale(s, s);
        context.drawItem(stack, 0, 0);
        context.getMatrices().popMatrix();
    }

    private static int getPlayerLatency(MinecraftClient client) {
        if (client.isInSingleplayer() || client.getNetworkHandler() == null || client.player == null) {
            return -1;
        }
        PlayerListEntry entry = client.getNetworkHandler().getPlayerListEntry(client.player.getUuid());
        return entry != null ? entry.getLatency() : -1;
    }

    private static String formatAmplifier(int amplifier) {
        if (amplifier <= 0) return "";
        return switch (amplifier) {
            case 1 -> "II";
            case 2 -> "III";
            case 3 -> "IV";
            case 4 -> "V";
            default -> String.valueOf(amplifier + 1);
        };
    }

    private static String formatTicksMmSs(int ticks) {
        int totalSec = Math.max(0, ticks / 20);
        return String.format(Locale.US, "%d:%02d", totalSec / 60, totalSec % 60);
    }

    private static String formatSecMmSs(float seconds) {
        int totalSec = Math.max(0, Math.round(seconds));
        return String.format(Locale.US, "%d:%02d", totalSec / 60, totalSec % 60);
    }

    private static String cardinalDirection(float yaw) {
        float norm = ((yaw % 360.0f) + 360.0f) % 360.0f;
        String[] dirs = {"S", "SW", "W", "NW", "N", "NE", "E", "SE"};
        int idx = Math.round(norm / 45.0f) % 8;
        return dirs[idx];
    }

    // =================================================================================================
    // INTERACTIVE DRAG, HEADER TOGGLE & MEDIA CONTROL API (Scaled-Aware!)
    // =================================================================================================

    public boolean handleMouseClick(double rawMouseX, double rawMouseY, int button) {
        float scale = currentScale();
        double mouseX = rawMouseX / scale;
        double mouseY = rawMouseY / scale;

        // 1. Check clickable MediaPlayer transport buttons first!
        if (button == 0 && mediaButtonsVisible && Hud.INSTANCE.isEnabled() && Hud.INSTANCE.showMedia.getValue()) {
            if (MathUtil.isHovered(mouseX, mouseY, mediaPrevX, mediaPrevY, mediaBtnSize, mediaBtnSize)) {
                MediaSessionTracker.INSTANCE.sendCommand("PREV");
                return true;
            }
            if (MathUtil.isHovered(mouseX, mouseY, mediaPlayX, mediaPlayY, mediaBtnSize, mediaBtnSize)) {
                MediaSessionTracker.INSTANCE.sendCommand("TOGGLE");
                return true;
            }
            if (MathUtil.isHovered(mouseX, mouseY, mediaNextX, mediaNextY, mediaBtnSize, mediaBtnSize)) {
                MediaSessionTracker.INSTANCE.sendCommand("NEXT");
                return true;
            }
        }

        // 1b. Editor corner handle: grabbing it scales the panel instead of moving it.
        if (button == 0) {
            HudPanelBox hovered = editorBoxAt((float) mouseX, (float) mouseY);
            if (hovered != null && inResizeHandle(hovered, mouseX, mouseY)) {
                resizingBox = hovered;
                resizeStartScale = hovered.getScale();
                resizeAnchorX = hovered.getLastX();
                resizeAnchorY = hovered.getLastY();
                resizeStartDist = Math.max(8.0f,
                        (float) Math.hypot(mouseX - resizeAnchorX, mouseY - resizeAnchorY));
                return true;
            }
        }

        // 2. Check draggable HUD & Scoreboard panels
        for (int i = allBoxes.size() - 1; i >= 0; i--) {
            HudPanelBox box = allBoxes.get(i);
            if (box != scoreboardBox && !Hud.INSTANCE.isEnabled()) {
                continue;
            }
            if (!isBoxDraggable(box) || !box.isEnabled() || !box.contains(mouseX, mouseY)) {
                continue;
            }
            if (button == 0) {
                draggingBox = box;
                dragOffsetX = (float) mouseX - box.getLastX();
                dragOffsetY = (float) mouseY - box.getLastY();
                return true;
            } else if (button == 1 && box.getHeaderSetting() != null && box.getHeaderSetting().isVisible()) {
                box.toggleHeader();
                ConfigManager.save();
                return true;
            }
        }
        return false;
    }

    public boolean handleMouseDrag(double rawMouseX, double rawMouseY, float rawScreenW, float rawScreenH) {
        if (resizingBox != null) {
            float scale = currentScale();
            float mx = (float) rawMouseX / scale;
            float my = (float) rawMouseY / scale;
            float dist = (float) Math.hypot(mx - resizeAnchorX, my - resizeAnchorY);
            resizingBox.setScale(resizeStartScale * dist / resizeStartDist);
            scalesDirty = true;
            return true;
        }
        if (draggingBox == null) {
            return false;
        }
        float scale = currentScale();
        float mouseX = (float) rawMouseX / scale;
        float mouseY = (float) rawMouseY / scale;
        float screenW = rawScreenW / scale;
        float screenH = rawScreenH / scale;

        snappedCenterX = false;
        snappedCenterY = false;

        if (draggingBox == islandBox) {
            float centerMouseX = mouseX - dragOffsetX + islandCenterOffsetX * islandBox.getScale();
            if (Math.abs(centerMouseX - screenW * 0.5f) < 7.0f) {
                centerMouseX = screenW * 0.5f;
                snappedCenterX = true;
            }
            float ny = mouseY - dragOffsetY;
            islandBox.setPositionFromPixels(islandBox.getLastX(), ny, screenW, screenH, islandBox.getLastW(), islandBox.getLastH());
            islandBox.setNormX((centerMouseX - 6.0f) / Math.max(1.0f, screenW - 12.0f));
            return true;
        }

        float nx = mouseX - dragOffsetX;
        float ny = mouseY - dragOffsetY;
        float w = draggingBox.getLastW();
        float h = draggingBox.getLastH();

        if (Math.abs((nx + w * 0.5f) - screenW * 0.5f) < 6.0f) {
            nx = screenW * 0.5f - w * 0.5f;
            snappedCenterX = true;
        }
        if (Math.abs((ny + h * 0.5f) - screenH * 0.5f) < 6.0f) {
            ny = screenH * 0.5f - h * 0.5f;
            snappedCenterY = true;
        }

        if (draggingBox == hotbarBox) {
            float freeX = Math.max(1.0f, screenW - w - 4.0f);
            float freeY = Math.max(1.0f, screenH - h - 2.0f);
            hotbarBox.setNormX((nx - 2.0f) / freeX);
            hotbarBox.setNormY((ny - 1.0f) / freeY);
            return true;
        }

        draggingBox.setPositionFromPixels(nx, ny, screenW, screenH, w, h);
        return true;
    }

    public boolean handleMouseRelease() {
        boolean handled = false;
        if (resizingBox != null) {
            resizingBox = null;
            handled = true;
        }
        if (draggingBox != null) {
            draggingBox = null;
            snappedCenterX = false;
            snappedCenterY = false;
            handled = true;
        }
        if (handled || scalesDirty) {
            scalesDirty = false;
            ConfigManager.save();
            return true;
        }
        return false;
    }

    /** Editor mouse wheel over a panel: scale it by one notch (persisted on release). */
    public boolean handleMouseScrolled(double rawMouseX, double rawMouseY, double verticalAmount) {
        if (verticalAmount == 0.0) {
            return false;
        }
        float scale = currentScale();
        float mouseX = (float) rawMouseX / scale;
        float mouseY = (float) rawMouseY / scale;
        HudPanelBox box = editorBoxAt(mouseX, mouseY);
        if (box == null) {
            return false;
        }
        box.setScale(box.getScale() + (float) verticalAmount * 0.06f);
        scalesDirty = true;
        return true;
    }

    public boolean isDragging() {
        return draggingBox != null || resizingBox != null;
    }
}
