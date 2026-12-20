package zombie.client.hud.element;

import zombie.client.hud.HudChrome;
import zombie.client.hud.HudElement;
import zombie.client.hud.HudFrame;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.Icons;
import zombie.client.ui.Colors;
import zombie.client.ui.Odometer;
import zombie.client.ui.Theme;
import zombie.client.ui.anim.Anim;
import zombie.client.ui.anim.Easing;
import zombie.client.ui.anim.Spring;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.PlayerSkinDrawer;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.client.util.DefaultSkinHelper;
import net.minecraft.item.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * The current opponent: a portrait (the live 3D model, or the face from the skin for players), the
 * name, health with a trailing bar and absorption, and a bottom line with the equipment or the
 * distance and the health difference. Separate by default; it can also live in the island instead.
 * Hits shake the card a little. The portrait is drawn by the game on top of the card. Shaped like the
 * island: a pill with the portrait in a round well at its rounded end.
 */
public final class TargetHudElement extends HudElement {
    public static final String SEPARATE = "Отдельно";
    public static final String ISLAND = "В острове";
    private static final String MODEL = "3D-модель";
    private static final String FACE = "Лицо";
    private static final String NONE = "Нет";
    private static final String EQUIPMENT = "Снаряжение";
    private static final String DISTANCE = "Расстояние и разница";

    private static final float PAD = 6f;
    private static final float NAME = 10f;
    private static final float BAR_H = 5f;
    private static final float GEAR = 10.5f;
    private static final float GEAR_BOX = 13.5f;
    private static final EquipmentSlot[] GEAR_SLOTS = {EquipmentSlot.MAINHAND, EquipmentSlot.HEAD, EquipmentSlot.CHEST,
            EquipmentSlot.LEGS, EquipmentSlot.FEET, EquipmentSlot.OFFHAND};

    private final ModeSetting place = add(new ModeSetting("Расположение", SEPARATE, SEPARATE, ISLAND));
    private final ModeSetting portrait = add(new ModeSetting("Портрет", MODEL, MODEL, FACE, NONE));
    private final ModeSetting framing = add(new ModeSetting("Кадр модели", "Целиком", "Целиком", "По пояс"));
    private final NumberSetting turn = add(new NumberSetting("Поворот модели", 15, -30, 30, 5, "°"));
    private final ModeSetting bottom = add(new ModeSetting("Нижняя строка", EQUIPMENT, EQUIPMENT, DISTANCE, NONE));
    private final BoolSetting aim = add(new BoolSetting("Показывать при наведении", true));
    private final NumberSetting hold = add(new NumberSetting("Время показа", 5, 2, 15, 1, " с"));
    private final BoolSetting shake = add(new BoolSetting("Встряска при ударе", true));

    private LivingEntity target;
    private float until = -1f;
    private float time;
    private String name = "";
    private final Anim bar = new Anim(1f, 12f);
    private final Anim trail = new Anim(1f, 2.6f);
    private final Anim absorb = new Anim(0f, 10f);
    private final Anim lower = new Anim(1f, 12f);
    private final Anim panelW = new Anim(-1f, 12f);
    private final Spring jolt = new Spring(0f, 520f, 16f);
    private final Odometer health = new Odometer();
    private final List<ItemStack> gear = new ArrayList<>();
    private int lastHurt;
    private boolean active;

    public TargetHudElement() {
        super("target", "Target", Icons.TARGET, 0.5f, 0.66f);
        framing.visibleWhen(() -> !portrait.is(NONE));
        turn.visibleWhen(() -> portrait.is(MODEL));
    }

    /** The settings that matter while the block shows in the island, for the island's panel in the editor. */
    public List<zombie.client.module.setting.Setting<?>> islandSettings() {
        return List.of(place, portrait, framing, turn, hold);
    }

    /** How long a target stays on screen, seconds. */
    public float holdSeconds() {
        return hold.get().floatValue();
    }

    public boolean inIsland() {
        return place.is(ISLAND);
    }

    /** A hit or an aimed-at entity: shown (or kept) for the hold time. */
    public void show(LivingEntity entity) {
        if (entity != target) {
            target = entity;
            float r = ratio(entity);
            bar.snap(r);
            trail.snap(r);
            lastHurt = entity.hurtTime;
        }
        until = time + hold.get().floatValue();
    }

    private static float ratio(LivingEntity e) {
        return Easing.clamp01(e.getHealth() / Math.max(1f, e.getMaxHealth()));
    }

    private boolean live(LivingEntity e) {
        return e != null && e.isAlive() && !e.isRemoved();
    }

    @Override
    protected boolean hasContent(HudFrame frame) {
        if (inIsland()) {
            return false;
        }
        return frame.editing || active;
    }

    private float portraitSize() {
        return 30f + 8f * lower.get();
    }

    private boolean hasPortrait() {
        return !portrait.is(NONE);
    }

    /** Left edge of the info column. */
    private float infoX() {
        return hasPortrait() ? PAD + portraitSize() + 8.5f : PAD + 2f;
    }

    @Override
    protected void layout(HudFrame frame) {
        float dt = frame.dt;
        time += dt;
        MinecraftClient client = frame.client;
        if (!inIsland() && aim.enabled() && client.targetedEntity instanceof LivingEntity living && live(living)) {
            show(living);
        }
        LivingEntity shown = target;
        if (frame.editing && !live(shown)) {
            shown = frame.player;
        }
        active = live(target) && time < until;
        if (target != null && !live(target) && time > until + 1f) {
            target = null;
        }
        lower.update(dt, bottom.is(NONE) ? 0f : 1f);

        gear.clear();
        if (shown != null) {
            name = shown.getName().getString();
            float r = ratio(shown);
            bar.update(dt, r);
            if (r > trail.get()) {
                trail.snap(r);
            }
            trail.update(dt, r);
            absorb.update(dt, Easing.clamp01(shown.getAbsorptionAmount() / Math.max(1f, shown.getMaxHealth())));
            if (shown.hurtTime > lastHurt && shake.enabled()) {
                jolt.snap(3.2f);
                jolt.target(0f);
            }
            lastHurt = shown.hurtTime;
            if (bottom.is(EQUIPMENT)) {
                for (EquipmentSlot slot : GEAR_SLOTS) {
                    ItemStack stack = shown.getEquippedStack(slot);
                    if (!stack.isEmpty()) {
                        gear.add(stack);
                    }
                }
            }
        }
        jolt.update(dt);

        float nameW = Math.min(Fonts.TEXT_BOLD.width(name, 10.2f), 110f);
        float info = Math.max(128f, nameW + 52f);
        float tw = (hasPortrait() ? portraitSize() + 14f : 12f) + info + 10f;
        if (panelW.get() < 0f) {
            panelW.snap(tw);
        }
        width = panelW.update(dt, Math.max(176f, tw));
        height = 54f;
    }

    private static final float POP = 8f;

    private float healthWidth() {
        return Fonts.TEXT_BOLD.digitAdvance() * 14f / Fonts.TEXT_BOLD.base() * 3f
                + Fonts.TEXT_BOLD.width(".", 14f) + 16f;
    }

    private LivingEntity subject(HudFrame frame) {
        if (live(target) || target != null) {
            return target;
        }
        return frame.editing ? frame.player : null;
    }

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        LivingEntity e = subject(frame);
        if (e == null) {
            return;
        }
        x += jolt.get();
        float ps = hasPortrait() ? 42f : 0f;
        float ratio = bar.get();
        int color = ratio < 0.3f ? Theme.WARN : Theme.accent;
        int color2 = ratio < 0.3f ? Colors.lerp(Theme.WARN, 0xFFFF8800, 0.6f) : Theme.ACCENT_2;

        // Card starts POP px below the widget top so the portrait breaks out of the silhouette!
        float cardY = y + POP;
        float cardH = height - POP;
        HudChrome.frame(c, x, cardY, width, cardH, color, false);
        // Glowing left neon spine along the card edge
        HudChrome.spine(c, x + 1.5f, cardY + cardH * 0.5f, cardH - 12f, 2.2f, color, color2);

        float textLeft = x + 12f;
        if (hasPortrait()) {
            float px = x + 10f;
            float py = y;
            Shape well = HudChrome.petal(px, py, ps, ps, 11f, 3.5f);
            c.shadow(well, 12f, Colors.alpha(color, 0.48f), false);
            c.fill(well, Theme.DARK ? 0xD80A0E14 : 0xE8EFF3F7);
            c.stroke(well, 1.35f, Colors.lerp(color, 0xFFFFFFFF, 0.25f));
            textLeft = px + ps + 10f;
        }

        float right = x + width - 11f;
        float topRowCy = cardY + 13.5f;

        // Large hero HP readout on the right + heart glyph
        String hpStr = String.format(Locale.ROOT, "%.1f", e.getHealth());
        float hpEnd = right;
        float abVal = e.getAbsorptionAmount();
        if (abVal > 0.05f) {
            String abTxt = "+" + String.format(Locale.ROOT, "%.0f", abVal);
            float abw = Fonts.TEXT_BOLD.width(abTxt, 6.8f) + 6f;
            c.rect(hpEnd - abw, topRowCy - 5.2f, abw, 10.4f, 3.6f, Colors.alpha(Theme.ACCENT_2, 0.30f));
            c.textCentered(Fonts.TEXT_BOLD, abTxt, hpEnd - abw * 0.5f, topRowCy + 0.1f, 6.8f, Theme.ACCENT_2);
            hpEnd -= abw + 5f;
        }
        c.textRight(Fonts.TEXT_BOLD, "HP", hpEnd, topRowCy + 2.2f, 6.5f, Colors.alpha(color, 0.85f));
        float hpNumRight = hpEnd - Fonts.TEXT_BOLD.width("HP", 6.5f) - 2.5f;
        health.draw(c, Fonts.TEXT_BOLD, hpStr, hpNumRight, topRowCy + 0.2f, 13.5f, color, frame.dt);
        float hpNumW = Fonts.TEXT_BOLD.width(hpStr, 13.5f);
        c.icon(Icons.HEART, hpNumRight - hpNumW - 7f, topRowCy + 0.5f, 8.2f, color);

        // Bold target name on the left
        float maxNameW = Math.max(30f, hpNumRight - hpNumW - 16f - textLeft);
        String shownName = Fonts.TEXT_BOLD.trim(name, 10.2f, maxNameW);
        c.text(Fonts.TEXT_BOLD, shownName, textLeft, topRowCy + 0.2f, 10.2f, Theme.TEXT);

        // Thick glowing full-width HP bar across the lower portion of the card
        float barX = x + 10f;
        float barW = right - barX;
        float barY = cardY + cardH - 13f;
        if (hasPortrait()) {
            // Keep bar gracefully aligned to the right of the popped portrait bottom
            barX = textLeft;
            barW = right - barX;
        }
        HudChrome.bar(c, barX, barY, barW, 7.6f, ratio, trail.get(), color, false);

        // Subtle secondary distance/advantage indicator right above the bar on left/right
        float lw = lower.get();
        if (lw > 0.05f && bottom.is(DISTANCE) && frame.player != null) {
            c.pushAlpha(lw);
            float dist = frame.player == e ? 0f : frame.player.distanceTo(e);
            float adv = frame.player.getHealth() + frame.player.getAbsorptionAmount() - e.getHealth() - e.getAbsorptionAmount();
            c.text(Fonts.TEXT, String.format(Locale.ROOT, "%.1f m", dist), textLeft, cardY + 25.5f, 7.1f, Theme.TEXT_DIM);
            String diff = (adv >= 0f ? "WIN +" : "LOSE \u2212") + String.format(Locale.ROOT, "%.1f", Math.abs(adv));
            c.textRight(Fonts.TEXT_BOLD, diff, right, cardY + 25.5f, 6.8f, adv >= 0f ? Theme.accent : Theme.WARN);
            c.popAlpha();
        }
    }

    @Override
    protected void drawVanilla(DrawContext context, HudFrame frame) {
        LivingEntity e = subject(frame);
        if (e == null) {
            return;
        }
        float jx = jolt.get();
        if (hasPortrait()) {
            float ps = 42f;
            float px = jx + 10f;
            float py = 0f;
            boolean face = portrait.is(FACE) && e instanceof PlayerEntity;
            if (face) {
                drawFace(context, (PlayerEntity) e, px, py, ps);
            } else {
                drawModel(context, frame, e, px, py, ps);
            }
        }
        if (lower.get() > 0.6f && bottom.is(EQUIPMENT)) {
            float gx = jx + (hasPortrait() ? 62f : 12f);
            float right = width - 11f;
            float gy = POP + 25.5f;
            for (ItemStack stack : gear) {
                if (gx + GEAR_BOX > right + 2f) {
                    break;
                }
                ItemIcons.draw(context, stack, gx + GEAR_BOX * 0.5f, gy, GEAR);
                gx += GEAR_BOX + 2f;
            }
        }
    }

    /** The portrait as this block is set up (the face for players or the live model), for the island. */
    public void drawPortrait(DrawContext context, HudFrame frame, LivingEntity e, float x, float y, float size) {
        if (portrait.is(FACE) && e instanceof PlayerEntity player) {
            drawFace(context, player, x, y, size);
        } else {
            drawModel(context, frame, e, x, y, size);
        }
    }

    private void drawFace(DrawContext context, PlayerEntity player, float x, float y, float size) {
        SkinTextures skin = skinOf(player);
        float inset = 4f;
        float s = size - inset * 2f;
        var m = context.getMatrices();
        m.pushMatrix();
        m.translate(x + inset, y + inset);
        m.scale(s / 16f, s / 16f);
        PlayerSkinDrawer.draw(context, skin, 0, 0, 16);
        if (player.hurtTime > 0) {
            int a = (int) (110f * player.hurtTime / Math.max(1, player.maxHurtTime));
            context.fill(0, 0, 16, 16, (a << 24) | 0xFF3030);
        }
        m.popMatrix();
    }

    private static SkinTextures skinOf(PlayerEntity player) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.getNetworkHandler() != null) {
            PlayerListEntry entry = client.getNetworkHandler().getPlayerListEntry(player.getUuid());
            if (entry != null) {
                return entry.getSkinTextures();
            }
        }
        return DefaultSkinHelper.getSkinTextures(player.getUuid());
    }

    /** Live model in the portrait well; the game renders it into its own picture-in-picture layer. */
    private void drawModel(DrawContext context, HudFrame frame, LivingEntity e, float x, float y, float size) {
        int x0 = Math.round(frame.gx(x + 1f));
        int y0 = Math.round(frame.gy(y + 1f));
        int x1 = Math.round(frame.gx(x + size - 1f));
        int y1 = Math.round(frame.gy(y + size - 1f));
        if (x1 - x0 < 4 || y1 - y0 < 4) {
            return;
        }
        float tall = Math.max(e.getHeight(), e.getWidth() * 1.1f);
        boolean half = framing.is("По пояс");
        float fit = (y1 - y0) * (half ? 1.55f : 0.86f) / Math.max(0.3f, tall);
        float offset = half ? -e.getHeight() * 0.24f : 0.0625f;
        float cx = (x0 + x1) * 0.5f;
        float cy = (y0 + y1) * 0.5f;
        float deg = turn.get().floatValue();
        float mouseX = cx - 40f * (float) Math.tan(deg / 20.0);
        float mouseY = cy + 4f;
        InventoryScreen.drawEntity(context, x0, y0, x1, y1, Math.max(1, Math.round(fit)), offset, mouseX, mouseY, e);
    }
}
