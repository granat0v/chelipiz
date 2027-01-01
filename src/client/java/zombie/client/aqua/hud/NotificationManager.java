package zombie.client.aqua.hud;

import zombie.client.module.Module;
import zombie.client.module.impl.Hud;
import zombie.client.aqua.GuiSettings;
import zombie.client.aqua.render.ColorUtil;
import zombie.client.aqua.render.FontManager;
import zombie.client.aqua.render.IconManager;
import zombie.client.aqua.render.MathUtil;
import zombie.client.aqua.render.OdometerRenderer;
import zombie.client.aqua.render.Render2DEngine;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundEvents;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/**
 * Minimalist single-line frosted-glass Notifications HUD element.
 * Supports coalesced module/keybind feedback, totem pop tracking, low-armor alerts, and expiring potion warnings.
 */
public final class NotificationManager {
    public static final NotificationManager INSTANCE = new NotificationManager();

    public enum Kind {
        ENABLE("check"),
        DISABLE("x"),
        INFO("bell"),
        WARNING("alert_triangle");

        public final String icon;

        Kind(String icon) {
            this.icon = icon;
        }
    }

    private static final int MAX_VISIBLE = 5;
    private static final EquipmentSlot[] ARMOR_SLOTS = {
            EquipmentSlot.HEAD,
            EquipmentSlot.CHEST,
            EquipmentSlot.LEGS,
            EquipmentSlot.FEET
    };
    private static final String[] ARMOR_NAMES = {
            "Шлем",
            "Нагрудник",
            "Поножи",
            "Ботинки"
    };

    private static final class Toast {
        final String coalesceKey;
        String subject;
        String detail;
        Kind kind;
        long createdMs;
        float durationSec;

        float presenceAnim = 0.0f;
        float smoothOffsetY = Float.NaN;

        Toast(String coalesceKey, String subject, String detail, Kind kind, float durationSec) {
            this.coalesceKey = coalesceKey;
            this.subject = subject;
            this.detail = detail;
            this.kind = kind;
            this.createdMs = System.currentTimeMillis();
            this.durationSec = durationSec;
        }
    }

    private final List<Toast> toasts = new ArrayList<>();
    private final Map<UUID, Integer> totemPops = new HashMap<>();
    private final boolean[] lowArmorWarned = new boolean[4];
    private final Set<RegistryEntry<StatusEffect>> potionWarned = new HashSet<>();

    private NotificationManager() {
    }

    private boolean isActive() {
        return Hud.INSTANCE.isEnabled() && Hud.INSTANCE.showNotifications.getValue();
    }

    public void push(String coalesceKey, String subject, String detail, Kind kind) {
        if (!isActive()) {
            return;
        }
        float dur = Hud.INSTANCE.notifDuration.getValue();

        // Coalesce rapid updates for the same key (e.g. toggling same module or repeated totem pops) to keep UI clean
        if (coalesceKey != null && !coalesceKey.isEmpty()) {
            for (Toast existing : toasts) {
                if (coalesceKey.equals(existing.coalesceKey)) {
                    existing.subject = subject;
                    existing.detail = detail;
                    existing.kind = kind;
                    existing.createdMs = System.currentTimeMillis();
                    existing.durationSec = dur;
                    playSubtleFeedback(kind);
                    return;
                }
            }
        }

        while (toasts.size() >= MAX_VISIBLE) {
            toasts.removeFirst();
        }
        toasts.add(new Toast(coalesceKey, subject, detail, kind, dur));
        playSubtleFeedback(kind);
    }

    private void playSubtleFeedback(Kind kind) {
        if (!Hud.INSTANCE.notifSound.getValue()) {
            return;
        }
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc != null && mc.getSoundManager() != null) {
            float pitch = switch (kind) {
                case ENABLE -> 1.28f;
                case DISABLE -> 0.92f;
                case WARNING -> 0.78f;
                case INFO -> 1.12f;
            };
            mc.getSoundManager().play(PositionedSoundInstance.ui(SoundEvents.UI_BUTTON_CLICK.value(), pitch, 0.18f));
        }
    }

    public void onModuleToggled(Module module) {
        if (module == null || module.isAlwaysSettingsPanel()) {
            return;
        }
        if (!Hud.INSTANCE.notifModules.getValue()) {
            return;
        }
        // Even if HUD itself was just toggled on, allow the notification
        boolean on = module.isEnabled();
        push(
                "mod." + module.getId(),
                module.getName(),
                on ? "включён" : "выключен",
                on ? Kind.ENABLE : Kind.DISABLE
        );
    }

    public void onModuleKeybindChanged(Module module, String formattedKey, boolean cleared) {
        if (module == null || module.isAlwaysSettingsPanel()) {
            return;
        }
        if (!Hud.INSTANCE.notifModules.getValue()) {
            return;
        }
        push(
                "bind." + module.getId(),
                module.getName(),
                cleared ? "бинд удалён" : "бинд [" + formattedKey + "]",
                cleared ? Kind.DISABLE : Kind.INFO
        );
    }

    public void onTotemPop(MinecraftClient client, Entity entity) {
        if (!isActive() || !Hud.INSTANCE.notifTotems.getValue() || client.player == null || entity == null) {
            return;
        }
        if (entity == client.player) {
            int count = totemPops.merge(entity.getUuid(), 1, Integer::sum);
            push("totem.self", "Тотем", "сработал (-" + count + ")", Kind.WARNING);
        } else if (entity instanceof PlayerEntity player && client.player.squaredDistanceTo(player) <= 48.0 * 48.0) {
            int count = totemPops.merge(player.getUuid(), 1, Integer::sum);
            push("totem." + player.getUuid(), player.getName().getString(), "-" + count + " тотем", Kind.WARNING);
        }
    }

    public void onClientTick(MinecraftClient client) {
        if (client.player == null || client.world == null) {
            totemPops.clear();
            potionWarned.clear();
            for (int i = 0; i < 4; i++) {
                lowArmorWarned[i] = false;
            }
            return;
        }

        // Clean dead players' totem pop counts
        totemPops.keySet().removeIf(uuid -> {
            PlayerEntity p = client.world.getPlayerByUuid(uuid);
            return p != null && p.isDead();
        });

        if (!isActive()) {
            return;
        }

        // 1. Low Armor Durability (< 15%, reset hysteresis > 25% or unequipped)
        if (Hud.INSTANCE.notifLowArmor.getValue()) {
            for (int i = 0; i < 4; i++) {
                ItemStack st = client.player.getEquippedStack(ARMOR_SLOTS[i]);
                if (st.isEmpty() || !st.isDamageable()) {
                    lowArmorWarned[i] = false;
                    continue;
                }
                float frac = 1.0f - (float) st.getDamage() / (float) st.getMaxDamage();
                if (frac <= 0.15f && !lowArmorWarned[i]) {
                    lowArmorWarned[i] = true;
                    int pct = Math.max(1, Math.round(frac * 100.0f));
                    push("armor." + i, ARMOR_NAMES[i], pct + "% прочности", Kind.WARNING);
                } else if (frac >= 0.25f) {
                    lowArmorWarned[i] = false;
                }
            }
        }

        // 2. Expiring Beneficial Potions (5s warning)
        if (Hud.INSTANCE.notifPotions.getValue()) {
            Set<RegistryEntry<StatusEffect>> currentlyActive = new HashSet<>();
            for (StatusEffectInstance inst : client.player.getStatusEffects()) {
                RegistryEntry<StatusEffect> type = inst.getEffectType();
                currentlyActive.add(type);
                StatusEffect eff = type.value();
                if (eff.getCategory() == StatusEffectCategory.HARMFUL || inst.isInfinite()) {
                    continue;
                }
                int dur = inst.getDuration();
                if (dur <= 100 && dur >= 85 && potionWarned.add(type)) {
                    push("pot.exp." + type.getIdAsString(), eff.getName().getString(), "5 сек", Kind.INFO);
                } else if (dur > 140) {
                    potionWarned.remove(type);
                }
            }
            potionWarned.retainAll(currentlyActive);
        }
    }

    public void render(
            DrawContext context,
            MinecraftClient client,
            HudPanelBox notificationsBox,
            float islandMidX,
            float underIslandTopY,
            float sw, float sh,
            float dt, boolean smooth, float speedMul, float animSpeed,
            GpuTextureView blurredView,
            boolean editorMode, boolean activelyDragged, float mouseX, float mouseY
    ) {
        Hud hud = Hud.INSTANCE;
        if (!hud.showNotifications.getValue()) {
            toasts.clear();
            notificationsBox.recordBounds(0f, 0f, 0f, 0f);
            return;
        }

        long nowMs = System.currentTimeMillis();
        Iterator<Toast> it = toasts.iterator();
        while (it.hasNext()) {
            Toast t = it.next();
            float ageSec = (nowMs - t.createdMs) / 1000.0f;
            boolean expiring = ageSec >= t.durationSec;
            float targetAnim = expiring ? 0.0f : 1.0f;
            t.presenceAnim = smooth
                    ? MathUtil.approach(t.presenceAnim, targetAnim, expiring ? animSpeed * 1.15f : animSpeed, dt)
                    : targetAnim;
            if (expiring && t.presenceAnim <= 0.015f) {
                it.remove();
            }
        }

        boolean freeMode = hud.notifPlacement.is("Свободно");
        boolean preview = toasts.isEmpty() && editorMode && freeMode;

        if (toasts.isEmpty() && !preview) {
            notificationsBox.recordBounds(0f, 0f, 0f, 0f);
            return;
        }

        GuiSettings ui = GuiSettings.INSTANCE;
        boolean showBar = hud.notifProgressBar.getValue();
        float pillH = 24.0f;
        float gap = 4.0f;
        float pillR = ui.cornerRadius.getValue() <= 0.5f
                ? 0.0f
                : Math.min(8.5f, Math.max(4.5f, ui.cornerRadius.getValue() * 0.56f));

        List<Toast> renderList = preview
                ? List.of(createPreviewToast())
                : toasts;

        float maxW = 128.0f;
        float[] widths = new float[renderList.size()];
        for (int i = 0; i < renderList.size(); i++) {
            Toast t = renderList.get(i);
            float w = measureToastWidth(t);
            widths[i] = w;
            maxW = Math.max(maxW, w);
        }
        float stackH = renderList.size() * pillH + Math.max(0, renderList.size() - 1) * gap;

        String mode = hud.notifPlacement.getValue();
        boolean stackUpward = "Справа внизу".equalsIgnoreCase(mode);
        boolean alignCenter = "Под островком".equalsIgnoreCase(mode);
        boolean alignRight = "Справа внизу".equalsIgnoreCase(mode)
                || "Сверху справа".equalsIgnoreCase(mode)
                || (freeMode && notificationsBox.getNormX() >= 0.5f);

        float baseX;
        float baseY;

        if ("Справа внизу".equalsIgnoreCase(mode)) {
            boolean chatOpen = client.currentScreen instanceof ChatScreen;
            boolean bottomRightBusy = hud.showBottomInfo.getValue() && hud.bottomCorner.is("Справа");
            float bottomClearance = 8.0f + (bottomRightBusy ? 26.0f : 0.0f) + (chatOpen ? 16.0f : 0.0f);
            baseX = sw - maxW - 8.0f;
            baseY = sh - bottomClearance - pillH;
            notificationsBox.recordBounds(0f, 0f, 0f, 0f);
        } else if ("Сверху справа".equalsIgnoreCase(mode)) {
            baseX = sw - maxW - 8.0f;
            baseY = 8.0f;
            notificationsBox.recordBounds(0f, 0f, 0f, 0f);
        } else if ("Под островком".equalsIgnoreCase(mode)) {
            baseX = MathUtil.clamp(islandMidX - maxW * 0.5f, 6.0f, Math.max(6.0f, sw - maxW - 6.0f));
            baseY = underIslandTopY;
            notificationsBox.recordBounds(0f, 0f, 0f, 0f);
        } else {
            // Free draggable mode
            float tx = notificationsBox.resolveX(sw, maxW * notificationsBox.getScale());
            float ty = notificationsBox.resolveY(sh, stackH * notificationsBox.getScale());
            notificationsBox.stepPhysics(tx, ty, activelyDragged, smooth, dt);
            baseX = notificationsBox.getPhysicsX();
            baseY = notificationsBox.getPhysicsY();
            notificationsBox.recordBounds(baseX, baseY, maxW, stackH);
        }

        boolean hoveredBox = freeMode && editorMode && (activelyDragged || notificationsBox.contains(mouseX, mouseY));

        if (freeMode) {
            float tilt = notificationsBox.getTiltRadians();
            float lift = 1.0f + 0.024f * notificationsBox.getDragScaleAnim();
            float elemScale = notificationsBox.getScale();
            context.getMatrices().pushMatrix();
            if (Math.abs(elemScale - 1.0f) > 0.0005f) {
                context.getMatrices().translate(baseX, baseY);
                context.getMatrices().scale(elemScale, elemScale);
                context.getMatrices().translate(-baseX, -baseY);
            }
            if (Math.abs(tilt) > 0.0005f || Math.abs(lift - 1.0f) > 0.0005f) {
                float inv = elemScale > 0.0005f ? 1.0f / elemScale : 1.0f;
                float cx = notificationsBox.getLastX() + notificationsBox.getLastW() * inv * 0.5f;
                float cy = notificationsBox.getLastY() + notificationsBox.getLastH() * inv * 0.5f;
                context.getMatrices().translate(cx, cy);
                if (Math.abs(tilt) > 0.0005f) context.getMatrices().rotate(tilt);
                if (Math.abs(lift - 1.0f) > 0.0005f) context.getMatrices().scale(lift, lift);
                context.getMatrices().translate(-cx, -cy);
            }
        }

        float slotCursor = 0.0f;
        // Iterate newest-at-bottom for bottom-right, or newest-at-top for top/under-island
        int count = renderList.size();
        for (int idx = 0; idx < count; idx++) {
            int listIdx = stackUpward ? (count - 1 - idx) : idx;
            Toast t = renderList.get(listIdx);
            float w = widths[listIdx];
            float pAnim = MathUtil.clamp(t.presenceAnim, 0.0f, 1.0f);
            float eased = MathUtil.easeOutQuint(pAnim);

            float targetRelY = stackUpward ? -slotCursor : slotCursor;
            if (Float.isNaN(t.smoothOffsetY) || !smooth || activelyDragged) {
                t.smoothOffsetY = targetRelY;
            } else {
                t.smoothOffsetY = MathUtil.approach(t.smoothOffsetY, targetRelY, animSpeed * 1.35f, dt);
            }

            float slideX = alignCenter ? 0.0f : (1.0f - eased) * 14.0f * (alignRight ? 1.0f : -1.0f);
            float slideY = alignCenter ? -(1.0f - eased) * 8.0f : 0.0f;

            float px;
            if (alignCenter) {
                px = baseX + (maxW - w) * 0.5f;
            } else if (alignRight) {
                px = baseX + (maxW - w) + slideX;
            } else {
                px = baseX + slideX;
            }
            float py = baseY + t.smoothOffsetY + slideY;

            drawSingleToast(context, t, px, py, w, pillH, pillR, pAnim, nowMs, showBar, hoveredBox, blurredView, ui, dt, smooth, speedMul);

            slotCursor += (pillH + gap) * eased;
        }

        if (freeMode) {
            context.getMatrices().popMatrix();
        }
    }

    private float measureToastWidth(Toast t) {
        float subjW = FontManager.MEDIUM.getWidth(t.subject, 11.5f);
        float detW = (t.detail != null && !t.detail.isEmpty())
                ? (6.0f + OdometerRenderer.getWidth(FontManager.REGULAR, t.detail, 10.5f))
                : 0.0f;
        return Math.min(230.0f, 8.5f + 12.0f + 6.5f + subjW + detW + 10.0f);
    }

    private void drawSingleToast(
            DrawContext context,
            Toast t,
            float x, float y, float w, float h, float r,
            float alpha,
            long nowMs,
            boolean showBar,
            boolean hovered,
            GpuTextureView blurredView,
            GuiSettings ui,
            float dt, boolean smooth, float speedMul
    ) {
        if (alpha <= 0.01f) {
            return;
        }

        if (ui.ambientShadow.getValue()) {
            Render2DEngine.drawSoftShadow(context, x, y, w, h, r, 6.5f,
                    ColorUtil.withAlphaFloat(0xFF000000, 0.36f * alpha));
        }

        float glassDensity = (ui.windowOpacity.getValue() / 100.0f) * ColorUtil.alphaFloat(ui.windowColor.getArgb());
        if (blurredView != null && alpha > 0.94f) {
            Render2DEngine.drawRoundedBlur(context, blurredView, x, y, w, h, r,
                    ColorUtil.withAlphaFloat(ui.windowColor.getArgb(), glassDensity));
        } else {
            Render2DEngine.drawRoundedRect(context, x, y, w, h, r,
                    ColorUtil.withAlphaFloat(ui.windowColor.getArgb(), glassDensity * alpha));
        }

        int kindTint = switch (t.kind) {
            case ENABLE, INFO -> ui.accentColor.getArgb();
            case DISABLE -> ui.secondaryTextColor.getArgb();
            case WARNING -> ColorUtil.SCARLET_NEGATIVE;
        };

        if (ui.surfaceOutline.getValue() || hovered) {
            int rimBase = hovered ? ui.accentColor.getArgb()
                    : (t.kind == Kind.WARNING ? ColorUtil.lerp(ui.borderColor.getArgb(), ColorUtil.SCARLET_NEGATIVE, 0.45f) : ui.borderColor.getArgb());
            float rimA = hovered ? 0.78f * alpha
                    : (ui.outlineOpacity.getValue() / 100.0f) * ColorUtil.alphaFloat(ui.borderColor.getArgb()) * alpha;
            Render2DEngine.drawRoundedOutline(context, x, y, w, h, r, 1.0f, ColorUtil.withAlphaFloat(rimBase, rimA));
        }

        // Crisp 12px SDF status icon
        IconManager.drawIcon(context, t.kind.icon, x + 8.5f, y + (h - 12.0f) * 0.5f, 12.0f,
                ColorUtil.multiplyAlpha(kindTint, alpha));

        float textX = x + 27.0f;
        float availW = Math.max(24.0f, w - 36.5f);
        float detW = (t.detail != null && !t.detail.isEmpty())
                ? OdometerRenderer.getWidth(FontManager.REGULAR, t.detail, 10.5f)
                : 0.0f;

        String subjTrim = FontManager.MEDIUM.trimToWidth(t.subject, Math.max(20.0f, availW - (detW > 0f ? detW + 6.0f : 0f)), 11.5f);
        FontManager.MEDIUM.drawVCentered(context, subjTrim, textX, y, h, 11.5f,
                ColorUtil.multiplyAlpha(ui.primaryTextColor.getArgb(), alpha));

        if (detW > 0.0f) {
            int detColor = t.kind == Kind.WARNING
                    ? ColorUtil.SCARLET_NEGATIVE
                    : (t.kind == Kind.ENABLE ? ColorUtil.lerp(ui.secondaryTextColor.getArgb(), ui.accentColor.getArgb(), 0.55f) : ui.secondaryTextColor.getArgb());
            String odoKey = "ntf." + (t.coalesceKey != null ? t.coalesceKey : t.subject);
            OdometerRenderer.drawVCentered(context, odoKey, FontManager.REGULAR, t.detail,
                    x + w - 9.5f - detW, y, h, 10.5f,
                    ColorUtil.multiplyAlpha(detColor, alpha), dt, smooth, speedMul, false);
        }

        // Minimalist 1.5px bottom progress hairline
        if (showBar && t.durationSec > 0.05f) {
            float elapsed = Math.max(0.0f, (nowMs - t.createdMs) / 1000.0f);
            float rem = MathUtil.clamp(1.0f - elapsed / t.durationSec, 0.0f, 1.0f);
            float inset = Math.max(4.0f, r * 0.65f);
            float maxBarW = Math.max(4.0f, w - inset * 2.0f);
            float fillW = maxBarW * rem;
            if (fillW > 1.0f) {
                Render2DEngine.drawRoundedRect(
                        context, x + inset, y + h - 2.2f, fillW, 1.5f, 0.75f,
                        ColorUtil.withAlphaFloat(kindTint, 0.58f * alpha)
                );
            }
        }
    }

    private static Toast createPreviewToast() {
        Toast p = new Toast("_preview", "Notifications", "включён", Kind.ENABLE, 10.0f);
        p.presenceAnim = 1.0f;
        p.createdMs = System.currentTimeMillis() - 3500L;
        return p;
    }
}
