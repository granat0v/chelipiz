package aquamarine.aquamarine2.client.hud.element;

import aquamarine.aquamarine2.client.hud.HudElement;
import aquamarine.aquamarine2.client.hud.HudFrame;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.render.font.Icons;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Odometer;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Anim;
import aquamarine.aquamarine2.client.ui.anim.Easing;
import aquamarine.aquamarine2.client.ui.anim.Spring;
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

    private static final float PAD = 5f;
    private static final float GAP = 4f;
    private static final float NAME = 10f;
    private static final float BAR_H = 4f;
    private static final float GEAR = 11f;
    /** Corner radius of the panels: rounded, but no longer a full pill. */
    private static final float RADIUS = 13f;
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
    private final Anim split = new Anim(0f, 12f);
    private final Anim lower = new Anim(1f, 12f);
    private final Anim panelW = new Anim(-1f, 12f);
    private final Spring jolt = new Spring(0f, 520f, 16f);
    private final Odometer health = new Odometer();
    private final List<ItemStack> gear = new ArrayList<>();
    private int lastHurt;
    private boolean active;

    public TargetHudElement() {
        super("target", "Target", Icons.TARGET, 0.5f, 0.66f);
        views(false, VIEW_FULL);
        framing.visibleWhen(() -> !portrait.is(NONE));
        turn.visibleWhen(() -> portrait.is(MODEL));
    }

    /** The settings that matter while the block shows in the island, for the island's panel in the editor. */
    public List<aquamarine.aquamarine2.client.module.setting.Setting<?>> islandSettings() {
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

    private float portraitCard() {
        return hasPortrait() ? portraitSize() + PAD * 2f * split.get() : 0f;
    }

    /** Left edge of the info column. */
    private float infoX() {
        if (!hasPortrait()) {
            return PAD + 2f;
        }
        float sp = split.get();
        float full = PAD + portraitSize() + 8f;
        float apart = portraitCard() + GAP + PAD + 3f;
        return full + (apart - full) * sp;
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
        split.update(dt, view() == View.SPLIT ? 1f : 0f);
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

        float nameW = Math.min(Fonts.TEXT_BOLD.width(name, NAME), 120f);
        float info = Math.max(112f, nameW + 14f + healthWidth());
        float tw = infoX() + info + PAD + 4f;
        if (panelW.get() < 0f) {
            panelW.snap(tw);
        }
        width = panelW.update(dt, tw);
        height = PAD * 2f + portraitSize();
    }

    private float healthWidth() {
        return Fonts.TEXT_BOLD.digitAdvance() * NAME / Fonts.TEXT_BOLD.base() * 3f
                + Fonts.TEXT_BOLD.width(".", NAME) + 4f + 10f;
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
        float sp = split.get();
        float ps = portraitSize();
        float card = portraitCard();
        if (sp < 0.5f) {
            c.pushAlpha(1f - sp * 2f);
            frame.panel(c, Shape.rect(x, y, width, height, RADIUS));
            c.popAlpha();
        }
        if (sp > 0.01f) {
            c.pushAlpha(Easing.clamp01(sp * 1.6f));
            if (hasPortrait()) {
                frame.panel(c, Shape.rect(x, y, card, height, RADIUS));
            }
            float ix = hasPortrait() ? x + card + GAP : x;
            frame.panel(c, Shape.rect(ix, y, x + width - ix, height, RADIUS));
            c.popAlpha();
        }
        if (hasPortrait()) {
            float px = x + PAD * (1f - sp) + (card - ps) * 0.5f * sp;
            c.rect(px, y + PAD, ps, ps, RADIUS - PAD, Theme.WELL);
        }

        float ix = x + infoX();
        float right = x + width - PAD - 4f;
        float top = y + PAD;
        float cy = top + 7f;
        String shownName = Fonts.TEXT_BOLD.trim(name, NAME, right - ix - healthWidth() - 8f);
        c.text(Fonts.TEXT_BOLD, shownName, ix, cy, NAME, Theme.TEXT);
        float ratio = bar.get();
        int color = ratio < 0.3f ? Theme.WARN : Theme.accent;
        c.icon(Icons.HEART, right - 4.5f, cy, 9.5f, color);
        health.draw(c, Fonts.TEXT_BOLD, String.format(Locale.ROOT, "%.1f", e.getHealth()), right - 12f, cy, NAME, Theme.TEXT, frame.dt);

        float by = top + 16f;
        float bw = right - ix;
        c.rect(ix, by, bw, BAR_H, BAR_H * 0.5f, Theme.CONTROL);
        c.rect(ix, by, Math.max(BAR_H, bw * trail.get()), BAR_H, BAR_H * 0.5f, Colors.alpha(Theme.TEXT, 0.3f));
        c.rect(ix, by, Math.max(BAR_H, bw * ratio), BAR_H, BAR_H * 0.5f, color);
        float ab = absorb.get();
        if (ab > 0.005f) {
            c.rect(ix, by, Math.max(BAR_H, bw * Math.min(1f, ab)), BAR_H, BAR_H * 0.5f, Colors.alpha(Theme.ACCENT_2, 0.85f));
        }

        float lw = lower.get();
        if (lw > 0.01f) {
            float ly = top + 29f;
            c.pushAlpha(lw);
            if (bottom.is(DISTANCE) && frame.player != null) {
                float dist = frame.player == e ? 0f : frame.player.distanceTo(e);
                float adv = frame.player.getHealth() + frame.player.getAbsorptionAmount() - e.getHealth() - e.getAbsorptionAmount();
                c.text(Fonts.TEXT, String.format(Locale.ROOT, "%.1f м", dist), ix, ly, 8.5f, Theme.TEXT_DIM);
                String diff = (adv >= 0f ? "+" : "\u2212") + String.format(Locale.ROOT, "%.1f", Math.abs(adv));
                c.textRight(Fonts.TEXT_BOLD, diff, right, ly, 8.5f, adv >= 0f ? Theme.accent : Theme.WARN);
            }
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
        float sp = split.get();
        if (hasPortrait()) {
            float ps = portraitSize();
            float px = jx + PAD * (1f - sp) + (portraitCard() - ps) * 0.5f * sp;
            float py = PAD;
            boolean face = portrait.is(FACE) && e instanceof PlayerEntity;
            if (face) {
                drawFace(context, (PlayerEntity) e, px, py, ps);
            } else {
                drawModel(context, frame, e, px, py, ps);
            }
        }
        if (lower.get() > 0.6f && bottom.is(EQUIPMENT)) {
            float gx = jx + infoX() + GEAR * 0.5f;
            float gy = PAD + 29f;
            for (ItemStack stack : gear) {
                ItemIcons.draw(context, stack, gx, gy, GEAR);
                gx += GEAR + 3f;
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
