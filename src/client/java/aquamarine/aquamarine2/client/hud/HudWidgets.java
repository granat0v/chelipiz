package aquamarine.aquamarine2.client.hud;

import aquamarine.aquamarine2.Aquamarine2;
import aquamarine.aquamarine2.client.Aquamarine2Client;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.render.FontAtlas;
import aquamarine.aquamarine2.client.render.RenderEngine;
import aquamarine.aquamarine2.client.render.SpriteAtlas;
import aquamarine.aquamarine2.client.setting.BooleanSetting;
import aquamarine.aquamarine2.client.setting.ModeSetting;
import aquamarine.aquamarine2.client.theme.ClientTheme;
import aquamarine.aquamarine2.client.theme.VisualStyleSettings;
import aquamarine.aquamarine2.client.util.Anim;
import aquamarine.aquamarine2.client.util.ColorUtil;
import aquamarine.aquamarine2.client.util.CpsTracker;
import aquamarine.aquamarine2.client.util.FriendManager;
import aquamarine.aquamarine2.client.util.I18nClient;
import aquamarine.aquamarine2.client.util.TpsTracker;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

public final class HudWidgets {
    private static final MinecraftClient mc = MinecraftClient.getInstance();
    private static final DateTimeFormatter TIME_FMT = DateTimeFormatter.ofPattern("HH:mm");

    private HudWidgets() {
    }

    public static int getPlayerPing() {
        if (mc.player == null || mc.getNetworkHandler() == null) return 0;
        PlayerListEntry entry = mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid());
        return entry != null ? Math.max(0, entry.getLatency()) : 0;
    }

    public static float getPlayerSpeedBps() {
        if (mc.player == null) return 0.0f;
        double dx = mc.player.getX() - mc.player.lastX;
        double dz = mc.player.getZ() - mc.player.lastZ;
        return (float) (Math.hypot(dx, dz) * 20.0);
    }

    // ==================== 1. WATERMARK ====================
    public static final class WatermarkWidget extends HudWidget {
        public final ModeSetting variant = addSetting(new ModeSetting("variant", "Стиль", "Style", 0,
                new ModeSetting.Option("wave_bar", "Волна", "Wave Header"),
                new ModeSetting.Option("pill", "Капсула", "Compact Pill")
        ));
        public final BooleanSetting showFps = addSetting(new BooleanSetting("fps", "Показывать FPS", "Show FPS", true));
        public final BooleanSetting showPing = addSetting(new BooleanSetting("ping", "Показывать пинг", "Show Ping", true));
        public final BooleanSetting showTime = addSetting(new BooleanSetting("time", "Показывать время", "Show Clock", true));
        public final BooleanSetting showUser = addSetting(new BooleanSetting("user", "Имя игрока", "Show Username", false));

        public WatermarkWidget() {
            super("watermark", "Водяной знак", "Watermark",
                    "Логотип Aquamarine, пульс производительности и время",
                    "Aquamarine mark with live FPS, ping, and clock",
                    SpriteAtlas.Icon.WAVES, 0.012f, 0.018f, true);
        }

        @Override
        public void render(RenderEngine r, float x, float y, ClientTheme theme, VisualStyleSettings style, float dt, boolean editorPreview) {
            float s = scale();
            FontAtlas med = r.fonts().medium();
            FontAtlas mono = r.fonts().mono();

            List<String> segments = new ArrayList<>();
            if (showUser.get() && mc.getSession() != null) {
                segments.add(mc.getSession().getUsername());
            }
            if (showFps.get()) {
                segments.add(mc.getCurrentFps() + " fps");
            }
            if (showPing.get()) {
                segments.add(getPlayerPing() + " ms");
            }
            if (showTime.get()) {
                segments.add(LocalTime.now().format(TIME_FMT));
            }

            String title = Aquamarine2.CLIENT_NAME;
            float titleSize = 13.5f * s;
            float metaSize = 11.5f * s;
            float logoSize = 16.0f * s;

            float totalW = 12.0f * s + logoSize + 7.0f * s + r.measureText(med, title, titleSize);
            for (String seg : segments) {
                totalW += 14.0f * s + r.measureText(mono, seg, metaSize);
            }
            totalW += 12.0f * s;
            float totalH = 28.0f * s;

            this.width = totalW / s;
            this.height = totalH / s;

            float rad = Math.min(totalH * 0.45f, style.cornerRadius * s);
            if (variant.is("wave_bar")) {
                r.drawStyledPanel(x, y, totalW, totalH, totalH, rad, theme, style, style.wavesOnHud, 0.78f, 1.1f);
            } else {
                r.drawStyledPanel(x, y, totalW, totalH, 0.0f, totalH * 0.5f, theme, style, false, 0.0f, 0.0f);
            }

            float curX = x + 11.0f * s;
            r.drawLogo(curX, y + (totalH - logoSize) * 0.5f, logoSize, theme.accent1());
            curX += logoSize + 7.0f * s;

            float titleH = r.fontHeight(med, titleSize);
            r.drawText(med, title, curX, y + (totalH - titleH) * 0.5f - 0.5f * s, titleSize, theme.textPrimary());
            curX += r.measureText(med, title, titleSize);

            float metaH = r.fontHeight(mono, metaSize);
            int dotCol = ColorUtil.withAlphaF(theme.textMuted(), 0.55f);
            for (String seg : segments) {
                r.drawCircle(curX + 7.0f * s, y + totalH * 0.5f, 1.3f * s, dotCol);
                curX += 14.0f * s;
                r.drawText(mono, seg, curX, y + (totalH - metaH) * 0.5f, metaSize, theme.textSecondary());
                curX += r.measureText(mono, seg, metaSize);
            }
        }
    }

    // ==================== 2. ACTIVE MODULES (ARRAYLIST) ====================
    public static final class ArrayListWidget extends HudWidget {
        public final BooleanSetting showSuffix = addSetting(new BooleanSetting("suffix", "Параметры модулей", "Show Suffix", true));
        public final BooleanSetting accentLine = addSetting(new BooleanSetting("accent_line", "Акцентная линия", "Side Accent Bar", true));
        public final BooleanSetting hideVisuals = addSetting(new BooleanSetting("hide_visuals", "Скрыть визуальные", "Hide Visual Category", false));

        public ArrayListWidget() {
            super("arraylist", "Активные модули", "Active Modules",
                    "Плавный список включённых функций с авто-выравниванием по краю",
                    "Animated list of active modules aligned automatically to screen edge",
                    SpriteAtlas.Icon.LAYERS, 0.988f, 0.020f, true);
        }

        @Override
        public void render(RenderEngine r, float x, float y, ClientTheme theme, VisualStyleSettings style, float dt, boolean editorPreview) {
            float s = scale();
            FontAtlas med = r.fonts().medium();
            FontAtlas mono = r.fonts().mono();
            float fontSize = 12.0f * s;
            float subSize = 11.0f * s;

            List<Module> allMods = Aquamarine2Client.INSTANCE.modules().all();
            List<Module> visible = new ArrayList<>();
            for (Module m : allMods) {
                boolean shouldShow = m.isEnabled() && m.isShownInArrayList()
                        && (!hideVisuals.get() || m.category() != aquamarine.aquamarine2.client.module.Category.VISUALS);
                m.arraySlideAnim = Anim.damp(m.arraySlideAnim, shouldShow ? 1.0f : 0.0f, 15.0f, dt);
                if (m.arraySlideAnim > 0.02f) {
                    visible.add(m);
                }
            }

            if (visible.isEmpty() && !editorPreview) {
                this.width = 120.0f;
                this.height = 24.0f;
                return;
            }

            visible.sort(Comparator.comparingDouble((Module m) -> {
                String suf = showSuffix.get() ? m.hudSuffix() : "";
                float w = r.measureText(med, m.name(), fontSize);
                if (!suf.isEmpty()) w += 5.0f * s + r.measureText(mono, suf, subSize);
                return -w;
            }));

            boolean rightAlign = anchorX() >= 0.5f;
            float rowH = 21.0f * s;
            float gap = 3.0f * s;
            float maxW = 110.0f * s;
            float totalH = 0.0f;

            for (Module m : visible) {
                String suf = showSuffix.get() ? m.hudSuffix() : "";
                float textW = r.measureText(med, m.name(), fontSize)
                        + (suf.isEmpty() ? 0.0f : (5.5f * s + r.measureText(mono, suf, subSize)));
                float boxW = textW + 18.0f * s;
                if (boxW > maxW) maxW = boxW;
                totalH += (rowH + gap) * m.arraySlideAnim;
            }

            this.width = maxW / s;
            this.height = Math.max(24.0f, totalH / s);

            float curY = y;
            int idx = 0;
            for (Module m : visible) {
                float anim = Anim.easeOutCubic(m.arraySlideAnim);
                String suf = showSuffix.get() ? m.hudSuffix() : "";
                float nameW = r.measureText(med, m.name(), fontSize);
                float sufW = suf.isEmpty() ? 0.0f : (5.5f * s + r.measureText(mono, suf, subSize));
                float boxW = nameW + sufW + 17.0f * s;

                float slideOffset = (1.0f - anim) * 20.0f * s * (rightAlign ? 1.0f : -1.0f);
                float rx = (rightAlign ? (x + maxW - boxW) : x) + slideOffset;
                float rad = Math.min(6.5f * s, style.cornerRadius * 0.5f * s);

                int glass = ColorUtil.withAlphaF(theme.surfaceBase(), style.glassOpacity * anim);
                int border = ColorUtil.withAlphaF(theme.isLight() ? 0xFF0F1720 : 0xFFFFFFFF, style.borderOpacity * anim);
                if (style.shadowEnabled && anim > 0.1f) {
                    r.drawSoftShadow(rx, curY, boxW, rowH, rad, rad, rad, rad,
                            style.shadowBlur * 0.55f, 0.0f, 2.5f * s,
                            ColorUtil.mulAlpha(style.resolveShadowColor(theme), anim * 0.7f), true);
                }
                r.drawFrostedRect(rx, curY, boxW, rowH, rad, rad, rad, rad, glass, border, 1.0f, style.blurEnabled, 0.0f);

                if (accentLine.get()) {
                    float phase = 0.5f + 0.5f * (float) Math.sin(r.timeSeconds() * 1.8f - idx * 0.45f);
                    int barCol = ColorUtil.withAlphaF(ColorUtil.lerp(theme.accent1(), theme.accent2(), phase), 0.90f * anim);
                    float barX = rightAlign ? (rx + boxW - 2.5f * s) : (rx + 1.0f * s);
                    r.drawRoundedRect(barX, curY + 4.0f * s, 1.8f * s, rowH - 8.0f * s, 0.9f * s, barCol);
                }

                float textX = rx + (rightAlign ? 8.0f * s : 9.5f * s);
                float fh = r.fontHeight(med, fontSize);
                float ty = curY + (rowH - fh) * 0.5f - 0.5f * s;
                r.drawText(med, m.name(), textX, ty, fontSize, ColorUtil.mulAlpha(theme.textPrimary(), anim));
                if (!suf.isEmpty()) {
                    r.drawText(mono, suf, textX + nameW + 5.0f * s, curY + (rowH - r.fontHeight(mono, subSize)) * 0.5f,
                            subSize, ColorUtil.mulAlpha(theme.textMuted(), anim));
                }

                curY += (rowH + gap) * m.arraySlideAnim;
                idx++;
            }
        }
    }

    // ==================== 3. TARGET HUD ====================
    public static final class TargetHudWidget extends HudWidget {
        private LivingEntity trackedTarget;
        private long lastTargetTimestamp = 0L;
        private float visibilityAnim = 0.0f;
        private float smoothHealthFrac = 1.0f;

        public TargetHudWidget() {
            super("target_hud", "Цель (TargetHUD)", "TargetHUD",
                    "Карточка цели с плавным здоровьем, дистанцией и сравнением HP",
                    "Target card displaying smooth health bar, distance, and HP delta",
                    SpriteAtlas.Icon.HEART, 0.58f, 0.62f, true);
        }

        public void recordAttackedEntity(Entity entity) {
            if (entity instanceof LivingEntity le && le != mc.player) {
                this.trackedTarget = le;
                this.lastTargetTimestamp = System.currentTimeMillis();
            }
        }

        @Override
        public void render(RenderEngine r, float x, float y, ClientTheme theme, VisualStyleSettings style, float dt, boolean editorPreview) {
            float s = scale();
            float cardW = 192.0f * s;
            float cardH = 66.0f * s;
            float headerH = 22.0f * s;
            this.width = cardW / s;
            this.height = cardH / s;

            LivingEntity activeTarget = null;
            if (mc.player != null && mc.world != null) {
                if (mc.crosshairTarget instanceof EntityHitResult ehr && ehr.getEntity() instanceof LivingEntity le && le.isAlive()) {
                    trackedTarget = le;
                    lastTargetTimestamp = System.currentTimeMillis();
                }
                if (trackedTarget != null && trackedTarget.isAlive()
                        && mc.player.distanceTo(trackedTarget) <= 18.0f
                        && (System.currentTimeMillis() - lastTargetTimestamp) < 3500L) {
                    activeTarget = trackedTarget;
                }
            }

            boolean show = activeTarget != null || editorPreview;
            visibilityAnim = Anim.damp(visibilityAnim, show ? 1.0f : 0.0f, 14.0f, dt);
            if (visibilityAnim < 0.02f) {
                return;
            }

            String targetName = activeTarget != null ? activeTarget.getName().getString() : "AquamarinePlayer";
            float hp = activeTarget != null ? activeTarget.getHealth() : 16.5f;
            float maxHp = activeTarget != null ? Math.max(1.0f, activeTarget.getMaxHealth()) : 20.0f;
            float absorb = activeTarget != null ? activeTarget.getAbsorptionAmount() : 2.0f;
            float dist = (activeTarget != null && mc.player != null) ? mc.player.distanceTo(activeTarget) : 2.9f;
            float myHp = mc.player != null ? (mc.player.getHealth() + mc.player.getAbsorptionAmount()) : 20.0f;
            float hpDiff = myHp - (hp + absorb);
            int hurtTime = activeTarget != null ? activeTarget.hurtTime : 0;
            boolean isFriend = activeTarget instanceof PlayerEntity && FriendManager.isFriend(targetName);

            float targetFrac = Anim.clamp(hp / maxHp, 0.0f, 1.0f);
            smoothHealthFrac = Anim.damp(smoothHealthFrac, targetFrac, 11.0f, dt);

            float a = Anim.easeOutCubic(visibilityAnim);
            float rad = Math.min(12.0f * s, style.cornerRadius * s);

            r.drawStyledPanel(x, y, cardW, cardH, headerH, rad, theme, style, style.wavesOnHud, 0.72f * a, 2.4f);

            FontAtlas med = r.fonts().medium();
            FontAtlas mono = r.fonts().mono();

            // Header: Target label + distance
            String headLabel = isFriend ? I18nClient.tr("Друг", "Friend") : I18nClient.tr("Цель", "Target");
            r.drawIcon(SpriteAtlas.Icon.HEART, x + 9.0f * s, y + 5.5f * s, 11.0f * s,
                    hurtTime > 0 ? ColorUtil.rgb(245, 95, 95) : theme.accent1());
            r.drawText(med, headLabel, x + 24.0f * s, y + 4.5f * s, 11.0f * s, ColorUtil.mulAlpha(theme.textSecondary(), a));
            r.drawRightText(mono, String.format(Locale.US, "%.1fm", dist), x + cardW - 9.0f * s, y + 5.0f * s, 10.5f * s,
                    ColorUtil.mulAlpha(theme.textMuted(), a));

            // Body: Name + HP delta status
            r.drawTruncatedText(med, targetName, x + 10.0f * s, y + headerH + 6.0f * s, 13.0f * s, cardW * 0.58f,
                    ColorUtil.mulAlpha(theme.textPrimary(), a));

            String deltaStr = Math.abs(hpDiff) < 0.25f
                    ? I18nClient.tr("Равно", "Even")
                    : String.format(Locale.US, "%+.1f HP", hpDiff);
            int deltaCol = hpDiff >= -0.25f ? theme.accent1() : ColorUtil.rgb(238, 108, 98);
            r.drawRightText(mono, deltaStr, x + cardW - 10.0f * s, y + headerH + 7.5f * s, 10.5f * s,
                    ColorUtil.mulAlpha(deltaCol, a));

            // Health bar + numeric HP
            float barX = x + 10.0f * s;
            float barY = y + cardH - 15.0f * s;
            float barW = cardW - 64.0f * s;
            float barH = 6.5f * s;

            r.drawRoundedRect(barX, barY, barW, barH, barH * 0.5f,
                    ColorUtil.withAlphaF(theme.isLight() ? 0xFF0F1720 : 0xFFFFFFFF, 0.10f * a));
            if (smoothHealthFrac > 0.01f) {
                int hpCol = ColorUtil.lerp(theme.accent1(), theme.accent2(), 0.35f);
                if (hurtTime > 0) {
                    hpCol = ColorUtil.lerp(hpCol, ColorUtil.rgb(255, 115, 115), hurtTime / 10.0f);
                }
                r.drawRoundedRect(barX, barY, Math.max(barH, barW * smoothHealthFrac), barH, barH * 0.5f,
                        ColorUtil.mulAlpha(hpCol, a));
            }
            if (absorb > 0.1f) {
                float absFrac = Anim.clamp(absorb / 16.0f, 0.05f, 1.0f);
                r.drawRoundedRect(barX, barY - 2.5f * s, barW * absFrac, 1.5f * s, 0.75f * s,
                        ColorUtil.withAlphaF(0xFFF6C453, 0.85f * a));
            }

            String hpText = String.format(Locale.US, "%.1f", hp + absorb);
            r.drawRightText(mono, hpText, x + cardW - 10.0f * s, barY - 3.5f * s, 11.5f * s,
                    ColorUtil.mulAlpha(theme.textPrimary(), a));
        }
    }

    // ==================== 4. KEYSTROKES ====================
    public static final class KeystrokesWidget extends HudWidget {
        public final BooleanSetting showMouse = addSetting(new BooleanSetting("mouse", "Кнопки мыши и CPS", "Mouse & CPS", true));
        public final BooleanSetting showSpace = addSetting(new BooleanSetting("space", "Клавиша Space", "Space Bar", true));

        private final float[] keyAnim = new float[7]; // W, A, S, D, LMB, RMB, SPACE

        public KeystrokesWidget() {
            super("keystrokes", "Нажатия клавиш", "Keystrokes",
                    "Визуализация WASD, кликов мыши с CPS и прыжка",
                    "Visualizes WASD, mouse buttons with CPS, and jump bar",
                    SpriteAtlas.Icon.KEYBOARD, 0.012f, 0.12f, true);
        }

        @Override
        public void render(RenderEngine r, float x, float y, ClientTheme theme, VisualStyleSettings style, float dt, boolean editorPreview) {
            float s = scale();
            float keySize = 28.0f * s;
            float gap = 3.5f * s;
            float totalW = keySize * 3.0f + gap * 2.0f;

            boolean wDown = mc.options != null && mc.options.forwardKey.isPressed();
            boolean aDown = mc.options != null && mc.options.leftKey.isPressed();
            boolean sDown = mc.options != null && mc.options.backKey.isPressed();
            boolean dDown = mc.options != null && mc.options.rightKey.isPressed();
            boolean lmb = mc.options != null && mc.options.attackKey.isPressed();
            boolean rmb = mc.options != null && mc.options.useKey.isPressed();
            boolean spc = mc.options != null && mc.options.jumpKey.isPressed();

            boolean[] states = {wDown, aDown, sDown, dDown, lmb, rmb, spc};
            for (int i = 0; i < states.length; i++) {
                keyAnim[i] = Anim.damp(keyAnim[i], states[i] ? 1.0f : 0.0f, 18.0f, dt);
            }

            float curY = y;
            drawKeyCap(r, x + keySize + gap, curY, keySize, keySize, "W", null, keyAnim[0], theme, style, s);
            curY += keySize + gap;

            drawKeyCap(r, x, curY, keySize, keySize, "A", null, keyAnim[1], theme, style, s);
            drawKeyCap(r, x + keySize + gap, curY, keySize, keySize, "S", null, keyAnim[2], theme, style, s);
            drawKeyCap(r, x + (keySize + gap) * 2.0f, curY, keySize, keySize, "D", null, keyAnim[3], theme, style, s);
            curY += keySize + gap;

            if (showMouse.get()) {
                float halfW = (totalW - gap) * 0.5f;
                float mH = 24.0f * s;
                drawKeyCap(r, x, curY, halfW, mH, "LMB", CpsTracker.getLeftCps() + " cps", keyAnim[4], theme, style, s);
                drawKeyCap(r, x + halfW + gap, curY, halfW, mH, "RMB", CpsTracker.getRightCps() + " cps", keyAnim[5], theme, style, s);
                curY += mH + gap;
            }

            if (showSpace.get()) {
                float spH = 14.0f * s;
                drawKeyCap(r, x, curY, totalW, spH, "", null, keyAnim[6], theme, style, s);
                float lineW = totalW * (0.34f + 0.16f * keyAnim[6]);
                int lineCol = ColorUtil.lerp(theme.textMuted(), theme.isLight() ? 0xFFFFFFFF : 0xFF091014, keyAnim[6]);
                r.drawRoundedRect(x + (totalW - lineW) * 0.5f, curY + (spH - 2.0f * s) * 0.5f, lineW, 2.0f * s, 1.0f * s, lineCol);
                curY += spH;
            } else {
                curY -= gap;
            }

            this.width = totalW / s;
            this.height = (curY - y) / s;
        }

        private void drawKeyCap(
                RenderEngine r, float kx, float ky, float kw, float kh,
                String label, String subLabel, float press,
                ClientTheme theme, VisualStyleSettings style, float s
        ) {
            float rad = Math.min(7.0f * s, style.cornerRadius * 0.55f * s);
            int baseSurf = ColorUtil.withAlphaF(theme.surfaceBase(), style.glassOpacity);
            int activeSurf = ColorUtil.withAlphaF(theme.accent1(), 0.86f);
            int fill = ColorUtil.lerp(baseSurf, activeSurf, press);
            int border = ColorUtil.withAlphaF(theme.isLight() ? 0xFF0F1720 : 0xFFFFFFFF, style.borderOpacity);

            if (style.shadowEnabled) {
                r.drawSoftShadow(kx, ky, kw, kh, rad, rad, rad, rad,
                        style.shadowBlur * 0.45f, 0.0f, 2.0f * s,
                        ColorUtil.mulAlpha(style.resolveShadowColor(theme), 0.65f), true);
            }
            r.drawFrostedRect(kx, ky, kw, kh, rad, rad, rad, rad, fill, border, 1.0f, style.blurEnabled && press < 0.8f, 0.0f);

            if (label != null && !label.isEmpty()) {
                int txtCol = ColorUtil.lerp(theme.textPrimary(), theme.isLight() ? 0xFFFFFFFF : 0xFF081014, press);
                FontAtlas med = r.fonts().medium();
                if (subLabel == null) {
                    float fSize = 12.0f * s;
                    float fh = r.fontHeight(med, fSize);
                    r.drawCenteredText(med, label, kx + kw * 0.5f, ky + (kh - fh) * 0.5f, fSize, txtCol);
                } else {
                    r.drawCenteredText(med, label, kx + kw * 0.5f, ky + 3.0f * s, 10.5f * s, txtCol);
                    int subCol = ColorUtil.lerp(theme.textMuted(), ColorUtil.withAlphaF(txtCol, 0.82f), press);
                    r.drawCenteredText(r.fonts().mono(), subLabel, kx + kw * 0.5f, ky + 13.0f * s, 8.8f * s, subCol);
                }
            }
        }
    }

    // ==================== 5. COORDINATES & NAVIGATION ====================
    public static final class CoordinatesWidget extends HudWidget {
        public final BooleanSetting netherCoords = addSetting(new BooleanSetting("nether", "Координаты Незера", "Dimension Coords", true));
        public final BooleanSetting showBiome = addSetting(new BooleanSetting("biome", "Показывать биом", "Show Biome", true));
        public final BooleanSetting showDirection = addSetting(new BooleanSetting("direction", "Направление", "Show Cardinal", true));

        public CoordinatesWidget() {
            super("coordinates", "Координаты", "Coordinates",
                    "Точные координаты XYZ, пересчёт Незера и текущий биом",
                    "Tabular XYZ coordinates, Nether translation, and current biome",
                    SpriteAtlas.Icon.COMPASS, 0.012f, 0.965f, true);
        }

        @Override
        public void render(RenderEngine r, float x, float y, ClientTheme theme, VisualStyleSettings style, float dt, boolean editorPreview) {
            float s = scale();
            FontAtlas med = r.fonts().medium();
            FontAtlas mono = r.fonts().mono();

            double px = mc.player != null ? mc.player.getX() : 142.4;
            double py = mc.player != null ? mc.player.getY() : 68.0;
            double pz = mc.player != null ? mc.player.getZ() : -318.7;
            boolean inNether = mc.world != null && mc.world.getRegistryKey() == World.NETHER;

            String xyz = String.format(Locale.US, "%.1f  %.1f  %.1f", px, py, pz);
            String altXyz = null;
            if (netherCoords.get()) {
                double factor = inNether ? 8.0 : 0.125;
                String tag = inNether ? "OW " : "Nether ";
                altXyz = tag + String.format(Locale.US, "%.0f  %.0f", px * factor, pz * factor);
            }

            String biomeName = "plains";
            if (showBiome.get() && mc.world != null && mc.player != null) {
                BlockPos bp = mc.player.getBlockPos();
                biomeName = mc.world.getBiome(bp).getKey()
                        .map(k -> k.getValue().getPath().replace('_', ' '))
                        .orElse("unknown");
            }

            String dirLabel = "";
            if (showDirection.get()) {
                float yaw = mc.player != null ? MathHelper.wrapDegrees(mc.player.getYaw()) : 0.0f;
                String[] dirs = {"S", "SW", "W", "NW", "N", "NE", "E", "SE"};
                int idx = Math.floorMod(Math.round(yaw / 45.0f), 8);
                dirLabel = dirs[idx];
            }

            int lines = 1 + (altXyz != null ? 1 : 0) + (showBiome.get() ? 1 : 0);
            float headerH = 20.0f * s;
            float bodyH = lines * 15.0f * s + 8.0f * s;
            float cardH = headerH + bodyH;

            float contentW = Math.max(146.0f * s, r.measureText(mono, xyz, 11.5f * s) + 22.0f * s);
            if (altXyz != null) contentW = Math.max(contentW, r.measureText(mono, altXyz, 10.5f * s) + 22.0f * s);
            this.width = contentW / s;
            this.height = cardH / s;

            float rad = Math.min(11.0f * s, style.cornerRadius * s);
            r.drawStyledPanel(x, y, contentW, cardH, headerH, rad, theme, style, style.wavesOnHud, 0.65f, 3.7f);

            r.drawIcon(SpriteAtlas.Icon.COMPASS, x + 8.5f * s, y + 4.5f * s, 11.0f * s, theme.accent1());
            r.drawText(med, I18nClient.tr("Позиция", "Position"), x + 23.0f * s, y + 3.5f * s, 11.0f * s, theme.textSecondary());
            if (!dirLabel.isEmpty()) {
                r.drawRightText(mono, dirLabel, x + contentW - 9.0f * s, y + 4.0f * s, 10.5f * s, theme.accent1());
            }

            float ry = y + headerH + 4.5f * s;
            r.drawText(mono, xyz, x + 10.0f * s, ry, 11.5f * s, theme.textPrimary());
            ry += 15.0f * s;
            if (altXyz != null) {
                r.drawText(mono, altXyz, x + 10.0f * s, ry, 10.5f * s, theme.textSecondary());
                ry += 15.0f * s;
            }
            if (showBiome.get()) {
                r.drawTruncatedText(med, biomeName, x + 10.0f * s, ry, 10.5f * s, contentW - 18.0f * s, theme.textMuted());
            }
        }
    }

    // ==================== 6. TELEMETRY (FPS / BPS / PING / TPS) ====================
    public static final class TelemetryWidget extends HudWidget {
        public final BooleanSetting showBps = addSetting(new BooleanSetting("bps", "Скорость BPS", "Speed BPS", true));
        public final BooleanSetting showTps = addSetting(new BooleanSetting("tps", "Тикрейт сервера TPS", "Server TPS", true));
        public final BooleanSetting showPing = addSetting(new BooleanSetting("ping", "Задержка Ping", "Latency", true));

        public TelemetryWidget() {
            super("telemetry", "Телеметрия", "Telemetry",
                    "Сводная панель скорости движения, TPS сервера и задержки",
                    "Compact readout of movement speed, server TPS, and latency",
                    SpriteAtlas.Icon.ZAP, 0.012f, 0.84f, true);
        }

        @Override
        public void render(RenderEngine r, float x, float y, ClientTheme theme, VisualStyleSettings style, float dt, boolean editorPreview) {
            float s = scale();
            FontAtlas mono = r.fonts().mono();
            FontAtlas med = r.fonts().medium();

            List<String[]> pairs = new ArrayList<>();
            if (showBps.get()) {
                pairs.add(new String[]{"BPS", String.format(Locale.US, "%.2f", getPlayerSpeedBps())});
            }
            if (showTps.get()) {
                pairs.add(new String[]{"TPS", String.format(Locale.US, "%.1f", TpsTracker.getTps())});
            }
            if (showPing.get()) {
                pairs.add(new String[]{"PING", getPlayerPing() + "ms"});
            }
            if (pairs.isEmpty()) {
                pairs.add(new String[]{"FPS", String.valueOf(mc.getCurrentFps())});
            }

            float fSize = 11.0f * s;
            float totalW = 12.0f * s;
            for (int i = 0; i < pairs.size(); i++) {
                totalW += r.measureText(med, pairs.get(i)[0], 10.0f * s) + 4.5f * s
                        + r.measureText(mono, pairs.get(i)[1], fSize);
                if (i < pairs.size() - 1) totalW += 14.0f * s;
            }
            totalW += 12.0f * s;
            float totalH = 24.0f * s;

            this.width = totalW / s;
            this.height = totalH / s;

            float rad = Math.min(totalH * 0.5f, style.cornerRadius * s);
            r.drawStyledPanel(x, y, totalW, totalH, 0.0f, rad, theme, style, false, 0.0f, 0.0f);

            float cx = x + 12.0f * s;
            float ty = y + (totalH - r.fontHeight(mono, fSize)) * 0.5f;
            for (int i = 0; i < pairs.size(); i++) {
                String k = pairs.get(i)[0];
                String v = pairs.get(i)[1];
                r.drawText(med, k, cx, y + (totalH - r.fontHeight(med, 10.0f * s)) * 0.5f, 10.0f * s, theme.textMuted());
                cx += r.measureText(med, k, 10.0f * s) + 4.5f * s;

                int valCol = theme.textPrimary();
                if ("TPS".equals(k) && TpsTracker.getTps() < 17.5f) {
                    valCol = ColorUtil.rgb(245, 166, 65);
                }
                r.drawText(mono, v, cx, ty, fSize, valCol);
                cx += r.measureText(mono, v, fSize);
                if (i < pairs.size() - 1) {
                    r.drawRoundedRect(cx + 6.5f * s, y + 6.0f * s, 1.0f, totalH - 12.0f * s, 0.0f,
                            ColorUtil.withAlphaF(theme.textMuted(), 0.25f));
                    cx += 14.0f * s;
                }
            }
        }
    }

    // ==================== 7. CPS COUNTER ====================
    public static final class CpsWidget extends HudWidget {
        public CpsWidget() {
            super("cps_counter", "Счётчик CPS", "CPS Counter",
                    "Отдельная компактная капсула частоты кликов ЛКМ и ПКМ",
                    "Standalone compact pill displaying live LMB and RMB CPS",
                    SpriteAtlas.Icon.ZAP, 0.14f, 0.018f, false);
        }

        @Override
        public void render(RenderEngine r, float x, float y, ClientTheme theme, VisualStyleSettings style, float dt, boolean editorPreview) {
            float s = scale();
            FontAtlas mono = r.fonts().mono();
            String txt = CpsTracker.getLeftCps() + " | " + CpsTracker.getRightCps() + " CPS";
            float fSize = 11.5f * s;
            float w = r.measureText(mono, txt, fSize) + 22.0f * s;
            float h = 24.0f * s;
            this.width = w / s;
            this.height = h / s;

            r.drawStyledPanel(x, y, w, h, 0.0f, h * 0.5f, theme, style, false, 0.0f, 0.0f);
            r.drawCenteredText(mono, txt, x + w * 0.5f, y + (h - r.fontHeight(mono, fSize)) * 0.5f, fSize, theme.textPrimary());
        }
    }

    // ==================== 8. ARMOR & DURABILITY ====================
    public static final class ArmorWidget extends HudWidget {
        public final BooleanSetting showPercent = addSetting(new BooleanSetting("percent", "В процентах", "Percentage", false));

        private static final EquipmentSlot[] SLOTS = {
                EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET
        };
        private static final String[] LABELS_RU = {"Шлем", "Нагрудник", "Поножи", "Ботинки"};
        private static final String[] LABELS_EN = {"Helmet", "Chestplate", "Leggings", "Boots"};

        public ArmorWidget() {
            super("armor_hud", "Броня и прочность", "Armor Status",
                    "Состояние экипированной брони с индикацией износа",
                    "Displays equipped armor durability bars and wear warnings",
                    SpriteAtlas.Icon.SHIELD, 0.988f, 0.78f, true);
        }

        @Override
        public void render(RenderEngine r, float x, float y, ClientTheme theme, VisualStyleSettings style, float dt, boolean editorPreview) {
            float s = scale();
            List<Integer> activeIndices = new ArrayList<>();
            if (mc.player != null) {
                for (int i = 0; i < SLOTS.length; i++) {
                    if (!mc.player.getEquippedStack(SLOTS[i]).isEmpty()) {
                        activeIndices.add(i);
                    }
                }
            }
            if (activeIndices.isEmpty() && !editorPreview) {
                this.width = 148.0f;
                this.height = 84.0f;
                return;
            }
            if (activeIndices.isEmpty()) {
                activeIndices.add(0);
                activeIndices.add(1);
                activeIndices.add(2);
                activeIndices.add(3);
            }

            float headerH = 20.0f * s;
            float rowH = 16.0f * s;
            float cardW = 152.0f * s;
            float cardH = headerH + activeIndices.size() * rowH + 7.0f * s;
            this.width = cardW / s;
            this.height = cardH / s;

            float rad = Math.min(11.0f * s, style.cornerRadius * s);
            r.drawStyledPanel(x, y, cardW, cardH, headerH, rad, theme, style, style.wavesOnHud, 0.65f, 4.9f);

            FontAtlas med = r.fonts().medium();
            FontAtlas mono = r.fonts().mono();
            r.drawIcon(SpriteAtlas.Icon.SHIELD, x + 8.5f * s, y + 4.5f * s, 11.0f * s, theme.accent1());
            r.drawText(med, I18nClient.tr("Экипировка", "Armor"), x + 23.0f * s, y + 3.5f * s, 11.0f * s, theme.textSecondary());

            float ry = y + headerH + 4.0f * s;
            for (int slotIdx : activeIndices) {
                String slotName = I18nClient.tr(LABELS_RU[slotIdx], LABELS_EN[slotIdx]);
                float frac = 0.86f - slotIdx * 0.12f;
                String valStr = "364";

                if (mc.player != null && !mc.player.getEquippedStack(SLOTS[slotIdx]).isEmpty()) {
                    ItemStack st = mc.player.getEquippedStack(SLOTS[slotIdx]);
                    if (st.isDamageable() && st.getMaxDamage() > 0) {
                        int rem = st.getMaxDamage() - st.getDamage();
                        frac = Anim.clamp((float) rem / st.getMaxDamage(), 0.0f, 1.0f);
                        valStr = showPercent.get() ? (Math.round(frac * 100.0f) + "%") : String.valueOf(rem);
                    } else {
                        frac = 1.0f;
                        valStr = "∞";
                    }
                } else if (showPercent.get()) {
                    valStr = Math.round(frac * 100.0f) + "%";
                }

                int barCol = frac < 0.22f ? ColorUtil.rgb(240, 92, 92)
                        : (frac < 0.45f ? ColorUtil.rgb(245, 178, 72) : theme.accent1());

                r.drawText(med, slotName, x + 9.0f * s, ry, 10.5f * s, theme.textSecondary());
                r.drawRightText(mono, valStr, x + cardW - 9.0f * s, ry + 0.5f * s, 10.0f * s,
                        frac < 0.22f ? barCol : theme.textPrimary());

                float barY = ry + 11.5f * s;
                float barW = cardW - 18.0f * s;
                r.drawRoundedRect(x + 9.0f * s, barY, barW, 2.2f * s, 1.1f * s,
                        ColorUtil.withAlphaF(theme.textMuted(), 0.18f));
                r.drawRoundedRect(x + 9.0f * s, barY, Math.max(3.0f * s, barW * frac), 2.2f * s, 1.1f * s, barCol);

                ry += rowH;
            }
        }
    }

    // ==================== 9. POTION EFFECTS ====================
    public static final class PotionsWidget extends HudWidget {
        public PotionsWidget() {
            super("potions_hud", "Эффекты зелий", "Potion Effects",
                    "Активные эффекты со счётчиком времени и полосой длительности",
                    "Active status effects with MM:SS timer and duration bar",
                    SpriteAtlas.Icon.DROPLET, 0.988f, 0.46f, true);
        }

        @Override
        public void render(RenderEngine r, float x, float y, ClientTheme theme, VisualStyleSettings style, float dt, boolean editorPreview) {
            float s = scale();
            List<StatusEffectInstance> effects = new ArrayList<>();
            if (mc.player != null) {
                effects.addAll(mc.player.getStatusEffects());
            }
            if (effects.isEmpty() && !editorPreview) {
                this.width = 156.0f;
                this.height = 58.0f;
                return;
            }

            int count = effects.isEmpty() ? 2 : Math.min(8, effects.size());
            float headerH = 20.0f * s;
            float rowH = 18.0f * s;
            float cardW = 162.0f * s;
            float cardH = headerH + count * rowH + 6.0f * s;
            this.width = cardW / s;
            this.height = cardH / s;

            float rad = Math.min(11.0f * s, style.cornerRadius * s);
            r.drawStyledPanel(x, y, cardW, cardH, headerH, rad, theme, style, style.wavesOnHud, 0.65f, 6.2f);

            FontAtlas med = r.fonts().medium();
            FontAtlas mono = r.fonts().mono();
            r.drawIcon(SpriteAtlas.Icon.DROPLET, x + 8.5f * s, y + 4.5f * s, 11.0f * s, theme.accent1());
            r.drawText(med, I18nClient.tr("Эффекты", "Effects"), x + 23.0f * s, y + 3.5f * s, 11.0f * s, theme.textSecondary());

            float ry = y + headerH + 4.0f * s;
            if (effects.isEmpty()) {
                drawEffectRow(r, x, ry, cardW, s, I18nClient.tr("Скорость II", "Speed II"), "01:24", 0.72f, theme.accent1(), theme, med, mono);
                drawEffectRow(r, x, ry + rowH, cardW, s, I18nClient.tr("Огнестойкость", "Fire Resistance"), "03:10", 0.90f, theme.accent2(), theme, med, mono);
            } else {
                for (int i = 0; i < count; i++) {
                    StatusEffectInstance eff = effects.get(i);
                    String baseName = eff.getEffectType().value().getName().getString();
                    int amp = eff.getAmplifier();
                    if (amp > 0 && amp < 10) {
                        baseName += " " + toRoman(amp + 1);
                    }
                    String durStr;
                    float frac;
                    if (eff.isInfinite()) {
                        durStr = "∞";
                        frac = 1.0f;
                    } else {
                        int totalSec = Math.max(0, eff.getDuration() / 20);
                        durStr = String.format(Locale.US, "%02d:%02d", totalSec / 60, totalSec % 60);
                        frac = Anim.clamp(eff.getDuration() / 3600.0f, 0.08f, 1.0f);
                    }
                    int effCol = 0xFF000000 | (eff.getEffectType().value().getColor() & 0xFFFFFF);
                    drawEffectRow(r, x, ry + i * rowH, cardW, s, baseName, durStr, frac, effCol, theme, med, mono);
                }
            }
        }

        private void drawEffectRow(
                RenderEngine r, float x, float ry, float cardW, float s,
                String name, String timer, float frac, int color,
                ClientTheme theme, FontAtlas med, FontAtlas mono
        ) {
            r.drawCircle(x + 12.0f * s, ry + 6.0f * s, 2.5f * s, color);
            r.drawTruncatedText(med, name, x + 19.0f * s, ry, 10.5f * s, cardW - 62.0f * s, theme.textPrimary());
            r.drawRightText(mono, timer, x + cardW - 9.0f * s, ry + 0.5f * s, 10.0f * s, theme.textSecondary());
            float barW = cardW - 18.0f * s;
            r.drawRoundedRect(x + 9.0f * s, ry + 13.0f * s, barW, 1.8f * s, 0.9f * s,
                    ColorUtil.withAlphaF(theme.textMuted(), 0.16f));
            r.drawRoundedRect(x + 9.0f * s, ry + 13.0f * s, barW * frac, 1.8f * s, 0.9f * s,
                    ColorUtil.withAlphaF(color, 0.85f));
        }

        private static String toRoman(int n) {
            return switch (n) {
                case 2 -> "II";
                case 3 -> "III";
                case 4 -> "IV";
                case 5 -> "V";
                default -> String.valueOf(n);
            };
        }
    }

    // ==================== 10. INVENTORY VIEWER ====================
    public static final class InventoryWidget extends HudWidget {
        public InventoryWidget() {
            super("inventory_hud", "Инвентарь", "Inventory Grid",
                    "Компактная сетка 9×3 заполненности слотов инвентаря",
                    "Compact 9x3 frosted grid displaying inventory slot occupancy",
                    SpriteAtlas.Icon.HUD, 0.82f, 0.020f, false);
        }

        @Override
        public void render(RenderEngine r, float x, float y, ClientTheme theme, VisualStyleSettings style, float dt, boolean editorPreview) {
            float s = scale();
            float cell = 15.0f * s;
            float gap = 2.0f * s;
            float pad = 7.0f * s;
            float headerH = 20.0f * s;
            float cardW = pad * 2.0f + 9 * cell + 8 * gap;
            float cardH = headerH + pad * 1.6f + 3 * cell + 2 * gap;
            this.width = cardW / s;
            this.height = cardH / s;

            float rad = Math.min(11.0f * s, style.cornerRadius * s);
            r.drawStyledPanel(x, y, cardW, cardH, headerH, rad, theme, style, style.wavesOnHud, 0.68f, 7.3f);

            int used = 0;
            if (mc.player != null) {
                for (int i = 9; i < 36; i++) {
                    if (!mc.player.getInventory().getStack(i).isEmpty()) used++;
                }
            } else {
                used = 11;
            }

            FontAtlas med = r.fonts().medium();
            FontAtlas mono = r.fonts().mono();
            r.drawText(med, I18nClient.tr("Инвентарь", "Inventory"), x + 9.0f * s, y + 3.5f * s, 11.0f * s, theme.textSecondary());
            r.drawRightText(mono, used + "/27", x + cardW - 9.0f * s, y + 4.0f * s, 10.0f * s, theme.textMuted());

            float startY = y + headerH + pad * 0.8f;
            for (int row = 0; row < 3; row++) {
                for (int col = 0; col < 9; col++) {
                    float cx = x + pad + col * (cell + gap);
                    float cy = startY + row * (cell + gap);
                    int slotIdx = 9 + row * 9 + col;

                    ItemStack st = mc.player != null ? mc.player.getInventory().getStack(slotIdx) : ItemStack.EMPTY;
                    boolean occupied = !st.isEmpty() || (mc.player == null && ((row * 9 + col) % 3 == 0));

                    int cellBg = ColorUtil.withAlphaF(theme.isLight() ? 0xFF0F1720 : 0xFFFFFFFF, occupied ? 0.11f : 0.045f);
                    r.drawRoundedRect(cx, cy, cell, cell, 3.5f * s, cellBg);

                    if (occupied) {
                        int dotCol = theme.accent1();
                        if (!st.isEmpty()) {
                            if (st.isOf(Items.TOTEM_OF_UNDYING) || st.isOf(Items.GOLDEN_APPLE) || st.isOf(Items.ENCHANTED_GOLDEN_APPLE)) {
                                dotCol = ColorUtil.rgb(245, 190, 68);
                            } else if (st.isOf(Items.ENDER_PEARL)) {
                                dotCol = theme.accent2();
                            }
                        }
                        int count = !st.isEmpty() ? st.getCount() : ((col % 2 == 0) ? 16 : 1);
                        if (count > 1) {
                            r.drawCenteredText(mono, String.valueOf(count), cx + cell * 0.5f, cy + 3.0f * s, 8.5f * s, theme.textPrimary());
                        } else {
                            r.drawCircle(cx + cell * 0.5f, cy + cell * 0.5f, 2.6f * s, dotCol);
                        }
                    }
                }
            }
        }
    }

    // ==================== 11. COMBAT RESOURCE COUNTERS ====================
    public static final class CombatCountersWidget extends HudWidget {
        public CombatCountersWidget() {
            super("combat_counters", "Ресурсы боя", "Combat Items",
                    "Количество тотемов, золотых яблок, перлов и пузырьков опыта",
                    "Live count of Totems, Golden Apples, Ender Pearls, and XP Bottles",
                    SpriteAtlas.Icon.STAR_OUTLINE, 0.50f, 0.88f, false);
        }

        @Override
        public void render(RenderEngine r, float x, float y, ClientTheme theme, VisualStyleSettings style, float dt, boolean editorPreview) {
            float s = scale();
            int totems = 0, gapples = 0, pearls = 0, xp = 0;
            if (mc.player != null) {
                for (int i = 0; i < 36; i++) {
                    ItemStack st = mc.player.getInventory().getStack(i);
                    if (st.isOf(Items.TOTEM_OF_UNDYING)) totems += st.getCount();
                    else if (st.isOf(Items.GOLDEN_APPLE) || st.isOf(Items.ENCHANTED_GOLDEN_APPLE)) gapples += st.getCount();
                    else if (st.isOf(Items.ENDER_PEARL)) pearls += st.getCount();
                    else if (st.isOf(Items.EXPERIENCE_BOTTLE)) xp += st.getCount();
                }
                ItemStack off = mc.player.getOffHandStack();
                if (off.isOf(Items.TOTEM_OF_UNDYING)) totems += off.getCount();
                else if (off.isOf(Items.GOLDEN_APPLE) || off.isOf(Items.ENCHANTED_GOLDEN_APPLE)) gapples += off.getCount();
                else if (off.isOf(Items.ENDER_PEARL)) pearls += off.getCount();
            } else {
                totems = 3; gapples = 24; pearls = 12; xp = 64;
            }

            String[][] items = {
                    {I18nClient.tr("Тотемы", "Totem"), String.valueOf(totems)},
                    {I18nClient.tr("Геплы", "Gapple"), String.valueOf(gapples)},
                    {I18nClient.tr("Перлы", "Pearl"), String.valueOf(pearls)},
                    {"XP", String.valueOf(xp)}
            };

            FontAtlas med = r.fonts().medium();
            FontAtlas mono = r.fonts().mono();
            float totalW = 12.0f * s;
            for (int i = 0; i < items.length; i++) {
                totalW += r.measureText(med, items[i][0], 10.0f * s) + 4.0f * s + r.measureText(mono, items[i][1], 11.0f * s);
                if (i < items.length - 1) totalW += 12.0f * s;
            }
            totalW += 12.0f * s;
            float totalH = 24.0f * s;
            this.width = totalW / s;
            this.height = totalH / s;

            r.drawStyledPanel(x, y, totalW, totalH, 0.0f, totalH * 0.5f, theme, style, false, 0.0f, 0.0f);
            float cx = x + 12.0f * s;
            for (int i = 0; i < items.length; i++) {
                r.drawText(med, items[i][0], cx, y + 6.5f * s, 10.0f * s, theme.textMuted());
                cx += r.measureText(med, items[i][0], 10.0f * s) + 4.0f * s;
                r.drawText(mono, items[i][1], cx, y + 6.0f * s, 11.0f * s, theme.accent1());
                cx += r.measureText(mono, items[i][1], 11.0f * s) + 12.0f * s;
            }
        }
    }

    // ==================== 12. SESSION INFO ====================
    public static final class SessionWidget extends HudWidget {
        public SessionWidget() {
            super("session_info", "Сессия", "Session Info",
                    "Время игровой сессии, адрес сервера и статистика ударов",
                    "Session timer, server address, and landed combat hits",
                    SpriteAtlas.Icon.CLOCK, 0.012f, 0.34f, false);
        }

        @Override
        public void render(RenderEngine r, float x, float y, ClientTheme theme, VisualStyleSettings style, float dt, boolean editorPreview) {
            float s = scale();
            float headerH = 21.0f * s;
            float cardW = 158.0f * s;
            float cardH = 74.0f * s;
            this.width = cardW / s;
            this.height = cardH / s;

            float rad = Math.min(11.0f * s, style.cornerRadius * s);
            r.drawStyledPanel(x, y, cardW, cardH, headerH, rad, theme, style, style.wavesOnHud, 0.68f, 8.5f);

            FontAtlas med = r.fonts().medium();
            FontAtlas mono = r.fonts().mono();
            r.drawIcon(SpriteAtlas.Icon.CLOCK, x + 8.5f * s, y + 5.0f * s, 11.0f * s, theme.accent1());
            r.drawText(med, I18nClient.tr("Сессия", "Session"), x + 23.0f * s, y + 4.0f * s, 11.0f * s, theme.textSecondary());

            long secs = TpsTracker.getSessionDurationSeconds();
            String dur = String.format(Locale.US, "%02d:%02d:%02d", secs / 3600, (secs % 3600) / 60, secs % 60);
            String server = (mc.getCurrentServerEntry() != null) ? mc.getCurrentServerEntry().address
                    : (mc.isInSingleplayer() ? I18nClient.tr("Одиночная игра", "Singleplayer") : "Lobby");

            float ry = y + headerH + 5.0f * s;
            r.drawText(med, I18nClient.tr("Время", "Playtime"), x + 10.0f * s, ry, 10.5f * s, theme.textMuted());
            r.drawRightText(mono, dur, x + cardW - 10.0f * s, ry + 0.5f * s, 10.5f * s, theme.textPrimary());

            ry += 15.0f * s;
            r.drawText(med, I18nClient.tr("Сервер", "Server"), x + 10.0f * s, ry, 10.5f * s, theme.textMuted());
            String shortSrv = r.fonts().mono().ellipsize(server, 10.0f * s, cardW * 0.55f);
            r.drawRightText(mono, shortSrv, x + cardW - 10.0f * s, ry + 0.5f * s, 10.0f * s, theme.textSecondary());

            ry += 15.0f * s;
            r.drawText(med, I18nClient.tr("Удары", "Hits"), x + 10.0f * s, ry, 10.5f * s, theme.textMuted());
            r.drawRightText(mono, String.valueOf(TpsTracker.getSessionHits()), x + cardW - 10.0f * s, ry + 0.5f * s, 10.5f * s, theme.accent1());
        }
    }

    // ==================== 13. COMPASS TAPE ====================
    public static final class CompassTapeWidget extends HudWidget {
        public CompassTapeWidget() {
            super("compass_tape", "Лента компаса", "Compass Tape",
                    "Горизонтальная шкала азимута и сторон света сверху экрана",
                    "Horizontal azimuth degree tape with cardinal markers",
                    SpriteAtlas.Icon.COMPASS, 0.50f, 0.018f, false);
        }

        @Override
        public void render(RenderEngine r, float x, float y, ClientTheme theme, VisualStyleSettings style, float dt, boolean editorPreview) {
            float s = scale();
            float w = 210.0f * s;
            float h = 24.0f * s;
            this.width = w / s;
            this.height = h / s;

            float rad = Math.min(10.0f * s, style.cornerRadius * s);
            r.drawStyledPanel(x, y, w, h, 0.0f, rad, theme, style, false, 0.0f, 0.0f);

            float yaw = mc.player != null ? MathHelper.wrapDegrees(mc.player.getYaw() + 180.0f) : 0.0f;
            if (yaw < 0.0f) yaw += 360.0f; // 0 = N, 90 = E, 180 = S, 270 = W

            FontAtlas med = r.fonts().medium();
            float centerX = x + w * 0.5f;
            float pxPerDeg = 1.65f * s;

            r.pushScissor(x + 4.0f * s, y, w - 8.0f * s, h);
            for (int deg = -90; deg <= 450; deg += 15) {
                float delta = deg - yaw;
                if (delta < -180.0f) delta += 360.0f;
                if (delta > 180.0f) delta -= 360.0f;
                if (Math.abs(delta) > 68.0f) continue;

                float tx = centerX + delta * pxPerDeg;
                float edgeFade = 1.0f - Math.min(1.0f, Math.abs(delta) / 68.0f);
                int normDeg = Math.floorMod(deg, 360);

                String label = switch (normDeg) {
                    case 0 -> "N";
                    case 45 -> "NE";
                    case 90 -> "E";
                    case 135 -> "SE";
                    case 180 -> "S";
                    case 225 -> "SW";
                    case 270 -> "W";
                    case 315 -> "NW";
                    default -> null;
                };

                if (label != null) {
                    int col = (normDeg % 90 == 0) ? theme.accent1() : theme.textPrimary();
                    r.drawCenteredText(med, label, tx, y + 5.5f * s, 10.5f * s, ColorUtil.mulAlpha(col, edgeFade));
                } else {
                    r.drawRoundedRect(tx - 0.5f * s, y + 9.0f * s, 1.0f * s, 5.0f * s, 0.0f,
                            ColorUtil.withAlphaF(theme.textMuted(), 0.38f * edgeFade));
                }
            }
            r.popScissor();

            // Center marker tick
            r.drawRoundedRect(centerX - 1.0f * s, y + 1.5f * s, 2.0f * s, 3.5f * s, 1.0f * s, theme.accent1());
        }
    }
}
