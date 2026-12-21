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

    private static final String STYLE_COMPACT = "Компактный";
    private static final String STYLE_RING = "Кольцо HP";
    private static final String STYLE_MINI = "Мини";

    private static final float PAD = 6f;
    private static final float NAME = 10f;
    private static final float BAR_H = 5f;
    private static final float GEAR = 10.5f;
    private static final float GEAR_BOX = 13.5f;
    private static final EquipmentSlot[] GEAR_SLOTS = {EquipmentSlot.MAINHAND, EquipmentSlot.HEAD, EquipmentSlot.CHEST,
            EquipmentSlot.LEGS, EquipmentSlot.FEET, EquipmentSlot.OFFHAND};

    private static final float SPLIT_GAP = 5f;
    private static final float PORTRAIT_PANEL = 46f;

    private final ModeSetting view = add(new ModeSetting("Стиль", STYLE_COMPACT, STYLE_COMPACT, STYLE_RING, STYLE_MINI));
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

        boolean ring = view.is(STYLE_RING);
        boolean mini = view.is(STYLE_MINI);
        float nameW = Math.min(Fonts.TEXT_BOLD.width(name, mini ? 7.6f : 8.8f), 106f);
        float tw;
        if (mini) {
            tw = (hasPortrait() ? 24f : 8f) + nameW + 34f;
        } else {
            // Split silhouette: generous squircle portrait + air gap + balanced editorial card
            float infoW = Math.max(128f, Math.min(154f, nameW + 56f));
            tw = hasPortrait() ? PORTRAIT_PANEL + SPLIT_GAP + infoW : infoW;
        }
        if (panelW.get() < 0f) {
            panelW.snap(tw);
        }
        width = panelW.update(dt, mini ? Math.max(92f, Math.min(148f, tw))
                : Math.max(hasPortrait() ? 179f : 128f, Math.min(205f, tw)));
        height = mini ? 24f : PORTRAIT_PANEL;
    }

    private static final float POP = 0f;

    private float healthWidth() {
        return Fonts.TEXT_BOLD.digitAdvance() * 10f / Fonts.TEXT_BOLD.base() * 3f
                + Fonts.TEXT_BOLD.width(".", 10f) + 10f;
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
        boolean ring = view.is(STYLE_RING);
        boolean mini = view.is(STYLE_MINI);
        float ratio = bar.get();
        int color = ratio < 0.3f ? Theme.WARN : Theme.accent;

        if (mini) {
            Shape pill = Shape.rect(x, y, width, height, height * 0.5f);
            HudChrome.plate(c, pill, true);
            float tx = x + 8f;
            if (hasPortrait()) {
                float cx = x + 12f;
                float cy = y + height * 0.5f;
                HudChrome.gaugeRing(c, cx, cy, 8.2f, 1.5f, ratio, color);
                tx = x + 24f;
            }
            String hpStr = String.format(Locale.ROOT, "%.0f", e.getHealth());
            health.draw(c, Fonts.TEXT_BOLD, hpStr, x + width - 9f, y + height * 0.5f + 0.05f, 7.6f, color, frame.dt);
            float maxNw = Math.max(20f, x + width - 26f - tx);
            c.text(Fonts.TEXT_BOLD, Fonts.TEXT_BOLD.trim(name, 7.6f, maxNw), tx, y + height * 0.5f + 0.05f, 7.6f, Theme.TEXT);
            return;
        }

        if (ring) {
            float infoX = x;
            if (hasPortrait()) {
                float r = height * 0.5f;
                float cx = x + r;
                float cy = y + r;
                HudChrome.plate(c, Shape.circle(cx, cy, r), true);
                HudChrome.gaugeRing(c, cx, cy, r - 3.0f, 2.1f, ratio, color);
                infoX = x + PORTRAIT_PANEL + SPLIT_GAP;
            }
            float infoW = x + width - infoX;
            HudChrome.frame(c, infoX, y, infoW, height, 0, false);
            float textLeft = infoX + 10f;
            float right = infoX + infoW - 10f;
            boolean hasSub = (bottom.is(DISTANCE) && frame.player != null)
                    || (bottom.is(EQUIPMENT) && !gear.isEmpty());
            float topCy = y + (hasSub ? 13.5f : height * 0.5f);
            String hpStr = String.format(Locale.ROOT, "%.1f", e.getHealth());
            health.draw(c, Fonts.TEXT_BOLD, hpStr, right, topCy + 0.05f, 8.8f, color, frame.dt);
            float hpW = Fonts.TEXT_BOLD.width(hpStr, 8.8f);
            String shownName = Fonts.TEXT_BOLD.trim(name, 8.8f, Math.max(24f, right - hpW - 6f - textLeft));
            c.text(Fonts.TEXT_BOLD, shownName, textLeft, topCy + 0.05f, 8.8f, Theme.TEXT);
            float lw = lower.get();
            if (lw > 0.05f && bottom.is(DISTANCE) && frame.player != null) {
                c.pushAlpha(lw);
                float dist = frame.player == e ? 0f : frame.player.distanceTo(e);
                float adv = frame.player.getHealth() + frame.player.getAbsorptionAmount() - e.getHealth() - e.getAbsorptionAmount();
                c.text(Fonts.TEXT, String.format(Locale.ROOT, "%.1f m", dist), textLeft, y + 27.5f, 6.6f, Theme.TEXT_DIM);
                String diff = (adv >= 0f ? "+" : "\u2212") + String.format(Locale.ROOT, "%.1f", Math.abs(adv));
                c.textRight(Fonts.TEXT_BOLD, diff, right, y + 27.5f, 6.6f, adv >= 0f ? Theme.TEXT_DIM : Theme.WARN);
                c.popAlpha();
            }
            return;
        }

        // Split silhouette: studio-lit squircle portrait tile + air gap + luminous editorial card
        float infoX = x;
        float rCard = Math.max(11f, HudChrome.radius() + 3f);
        float hurtFlash = e.hurtTime > 0 ? Math.min(1f, e.hurtTime / 10f) : 0f;
        if (hasPortrait()) {
            Shape tile = Shape.rect(x, y, PORTRAIT_PANEL, height, rCard);
            HudChrome.plate(c, tile, true);
            // Soft studio backlight behind the player tinted by health (warns subtly on low HP)
            float pcx = x + PORTRAIT_PANEL * 0.5f;
            float pcy = y + height * 0.52f;
            c.shadow(Shape.circle(pcx, pcy, 9f), 14f, Colors.alpha(color, 0.24f), false);
            c.gradientV(tile, Theme.DARK ? 0x16FFFFFF : 0x24FFFFFF, 0x00000000);
            if (hurtFlash > 0.05f) {
                c.fill(tile, Colors.alpha(0xFFFF4D5A, 0.20f * hurtFlash));
            }
            if (ratio < 0.3f) {
                c.stroke(tile, 0.9f, Colors.alpha(Theme.WARN, 0.55f));
            }
            infoX = x + PORTRAIT_PANEL + SPLIT_GAP;
        }
        float infoW = x + width - infoX;
        Shape card = Shape.rect(infoX, y, infoW, height, rCard);
        HudChrome.plate(c, card, true);

        float textLeft = infoX + 11f;
        float right = infoX + infoW - 11f;

        // Line 1: Bold target name + compact status chip on the right (no hollow top-right void)
        float nameCy = y + 12.6f;
        float nameRightLimit = right;
        float abVal = e.getAbsorptionAmount();
        if (abVal > 0.05f) {
            String abTxt = "+" + String.format(Locale.ROOT, "%.0f", abVal);
            float abw = Fonts.TEXT_BOLD.width(abTxt, 6.2f) + 6f;
            c.rect(nameRightLimit - abw, nameCy - 4.4f, abw, 8.8f, 4.4f, Colors.alpha(Theme.ACCENT_2, 0.22f));
            c.textCentered(Fonts.TEXT_BOLD, abTxt, nameRightLimit - abw * 0.5f, nameCy + 0.05f, 6.2f, Theme.ACCENT_2);
            nameRightLimit -= abw + 4f;
        } else if (lower.get() > 0.05f && bottom.is(DISTANCE) && frame.player != null) {
            float dist = frame.player == e ? 0f : frame.player.distanceTo(e);
            String dTxt = String.format(Locale.ROOT, "%.1f m", dist);
            c.textRight(Fonts.TEXT, dTxt, nameRightLimit, nameCy + 0.05f, 6.6f, Colors.alpha(Theme.TEXT_DIM, 0.92f));
            nameRightLimit -= Fonts.TEXT.width(dTxt, 6.6f) + 6f;
        } else {
            // Subtle living status beacon on the right instead of a noisy "20/20" stamp
            int dotCol = ratio < 0.3f ? Theme.WARN : color;
            float dx = nameRightLimit - 2.6f;
            c.shadow(Shape.circle(dx, nameCy, 2.2f), 5.5f, Colors.alpha(dotCol, 0.55f), false);
            c.circle(dx, nameCy, 1.9f, dotCol);
            nameRightLimit -= 9f;
        }
        String shownName = Fonts.TEXT_BOLD.trim(name, 9.2f, Math.max(24f, nameRightLimit - textLeft));
        c.text(Fonts.TEXT_BOLD, shownName, textLeft, nameCy + 0.05f, 9.2f, Theme.TEXT);

        // Line 2: Editorial health readout — tiny heart + big crisp tabular HP + subtle unit
        float hpCy = y + 25.8f;
        int colEnd = ratio < 0.3f ? Theme.WARN : Theme.ACCENT_2;
        c.icon(Icons.HEART, textLeft + 3.6f, hpCy, 7.6f, color);
        String hpStr = String.format(Locale.ROOT, "%.1f", e.getHealth());
        float hpStart = textLeft + 11.0f;
        float hpNumW = Fonts.TEXT_BOLD.width(hpStr, 11.2f);
        health.draw(c, Fonts.TEXT_BOLD, hpStr, hpStart + hpNumW, hpCy + 0.05f, 11.2f,
                Theme.DARK ? 0xFFFFFFFF : Theme.TEXT, frame.dt);
        c.text(Fonts.TEXT, "hp", hpStart + hpNumW + 3.0f, hpCy + 1.2f, 6.6f, Colors.alpha(Theme.TEXT_DIM, 0.85f));
        if (lower.get() > 0.05f && bottom.is(DISTANCE) && frame.player != null) {
            float adv = frame.player.getHealth() + frame.player.getAbsorptionAmount() - e.getHealth() - e.getAbsorptionAmount();
            String diff = (adv >= 0f ? "+" : "\u2212") + String.format(Locale.ROOT, "%.1f", Math.abs(adv));
            c.textRight(Fonts.TEXT_BOLD, diff, right, hpCy + 0.6f, 6.9f, adv >= 0f ? Theme.accent : Theme.WARN);
        }

        // Line 3: Luminous 5.4px glass HP tube with soft glow underneath, ghost trail & top catchlight
        float barX = textLeft;
        float barW = right - barX;
        float barY = y + height - 9.8f;
        float barH = 5.4f;
        float barR = barH * 0.5f;
        c.rect(barX, barY, barW, barH, barR, Theme.DARK ? 0x1EFFFFFF : 0x14000000);
        float v = Math.max(0f, Math.min(1f, ratio));
        float tr = Math.max(v, Math.min(1f, trail.get()));
        if (tr > v + 0.002f) {
            c.rect(barX, barY, Math.max(barH, barW * tr), barH, barR, Colors.alpha(0xFFFFFFFF, 0.34f));
        }
        if (v > 0.002f) {
            float fw = Math.max(barH, barW * v);
            Shape filled = Shape.rect(barX, barY, fw, barH, barR);
            c.shadow(filled, 7.5f, Colors.alpha(color, 0.42f), false);
            c.gradientH(filled, color, colEnd);
            // Delicate specular glass catchlight along the top half of the bar
            if (fw > 8f) {
                c.rect(barX + 2.5f, barY + 0.9f, fw - 5f, 1.0f, 0.5f, Colors.alpha(0xFFFFFFFF, 0.32f));
            }
        }
    }

    @Override
    protected void drawVanilla(DrawContext context, HudFrame frame) {
        LivingEntity e = subject(frame);
        if (e == null) {
            return;
        }
        float jx = jolt.get();
        boolean ring = view.is(STYLE_RING);
        boolean mini = view.is(STYLE_MINI);
        if (hasPortrait()) {
            float ps = mini ? 14f : (ring ? 26f : 42f);
            float px = jx + (mini ? 5f : (PORTRAIT_PANEL - ps) * 0.5f);
            float py = (height - ps) * 0.5f;
            boolean face = portrait.is(FACE) && e instanceof PlayerEntity;
            if (face) {
                drawFace(context, (PlayerEntity) e, px, py, ps);
            } else {
                drawModel(context, frame, e, px, py, ps);
            }
        }
        if (!mini && lower.get() > 0.6f && bottom.is(EQUIPMENT) && !gear.isEmpty()) {
            float right = width - 11f;
            float gy = 25.8f;
            int maxShow = Math.min(gear.size(), 4);
            float gx = right - maxShow * (GEAR_BOX - 0.5f);
            for (int i = 0; i < maxShow; i++) {
                ItemIcons.draw(context, gear.get(i), gx + GEAR_BOX * 0.5f, gy, GEAR - 1f);
                gx += GEAR_BOX - 0.5f;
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
        // Positive offset shifts the entity downward so the head and shoulders stay centred instead of clipped above y0
        float fit = (y1 - y0) * (half ? 1.45f : 0.90f) / Math.max(0.3f, tall);
        float offset = half ? e.getHeight() * 0.26f : 0.0625f;
        float cx = (x0 + x1) * 0.5f;
        float cy = (y0 + y1) * 0.5f;
        float deg = turn.get().floatValue();
        float mouseX = cx - 40f * (float) Math.tan(deg / 20.0);
        float mouseY = cy + 4f;
        InventoryScreen.drawEntity(context, x0, y0, x1, y1, Math.max(1, Math.round(fit)), offset, mouseX, mouseY, e);
    }
}
