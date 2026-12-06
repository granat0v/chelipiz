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
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Anim;
import aquamarine.aquamarine2.client.ui.anim.Easing;
import aquamarine.aquamarine2.client.ui.anim.Spring;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Arm;

/**
 * The hotbar, always at the bottom center. Nine slots in one panel or as separate tiles; the
 * selection slides between slots on a spring whose speed and softness are settings, and can wrap
 * around the edge when the wheel goes past the last slot. The off-hand slot slides out beside the
 * bar while that hand holds something. Items are drawn by the game on top of the panel.
 */
public final class HotbarElement extends HudElement {
    public static final String BARS_ABOVE = "Над хотбаром";
    public static final String BARS_FIT = "Над хотбаром, по ширине";
    public static final String BARS_VANILLA = "Как в игре";

    private static final float SLOT = 24f;
    private static final float PAD = 3f;
    private static final float GAP = 3f;
    private static final float ITEM = 17f;
    private static final float OFF_GAP = 6f;

    private final ModeSetting selection = add(new ModeSetting("Выделение", "Подсветка", "Подсветка", "Рамка", "Полоска"));
    private final NumberSetting speed = add(new NumberSetting("Скорость прокрутки", 6, 1, 10, 1));
    private final NumberSetting smooth = add(new NumberSetting("Плавность", 60, 0, 100, 5, "%"));
    private final BoolSetting wrap = add(new BoolSetting("Прокрутка по кругу", true));
    private final BoolSetting enlarge = add(new BoolSetting("Увеличивать выбранный", true));
    private final BoolSetting numbers = add(new BoolSetting("Номера слотов", false));
    private final BoolSetting offhand = add(new BoolSetting("Слот второй руки", true));
    private final BoolSetting attack = add(new BoolSetting("Индикатор удара", true));
    private final ModeSetting bars = add(new ModeSetting("Здоровье и опыт", BARS_ABOVE, BARS_ABOVE, BARS_FIT, BARS_VANILLA));

    /** Unwrapped selection position: may leave 0..8 while it wraps around, renormalized at rest. */
    private final Spring pos = new Spring(Float.NaN, 300f, 30f);
    private float target;
    private int lastSlot = -1;
    private final Anim split = new Anim(0f, 12f);
    private final Anim off = new Anim(0f, 11f);
    private final Anim attackShown = new Anim(0f, 10f);
    private final Anim[] grow = new Anim[9];
    private ItemStack offStack = ItemStack.EMPTY;
    private boolean offLeft = true;
    private float attackProgress = 1f;

    public HotbarElement() {
        super("hotbar", "Хотбар", Icons.HOTBAR, 0.5f, 1f);
        views(false, VIEW_FULL);
        for (int i = 0; i < 9; i++) {
            grow[i] = new Anim(0f, 14f);
        }
    }

    @Override
    protected boolean fixedPosition() {
        return true;
    }

    public String barsMode() {
        return bars.get();
    }

    @Override
    protected boolean hasContent(HudFrame frame) {
        return frame.player != null && !frame.player.isSpectator();
    }

    private float gap() {
        return GAP * split.get();
    }

    private float pad() {
        return PAD * (1f - split.get());
    }

    private float slotX(float x, int i) {
        return x + pad() + i * (SLOT + gap());
    }

    @Override
    protected void layout(HudFrame frame) {
        boolean apart = view() == View.SPLIT;
        split.update(frame.dt, apart ? 1f : 0f);
        float s = speed.get().floatValue();
        float k = (40f + s * 34f) * (40f + s * 34f) / 60f;
        // softness: 0 % = snappy with a little overshoot, 100 % = fully damped glide
        float zeta = 0.55f + 0.45f * (float) (smooth.get() / 100.0);
        float stiffness = k * (1.2f - 0.5f * (float) (smooth.get() / 100.0));
        pos.tune(stiffness, 2f * zeta * (float) Math.sqrt(stiffness));

        ClientPlayerEntity player = frame.player;
        int slot = player == null ? 0 : player.getInventory().getSelectedSlot();
        if (Float.isNaN(pos.get()) || lastSlot < 0) {
            pos.snap(slot);
            target = slot;
        } else if (slot != lastSlot) {
            int d = slot - lastSlot;
            if (wrap.enabled() && Math.abs(d) == 8) {
                d = d > 0 ? -1 : 1;
            }
            target += d;
            pos.target(target);
        }
        lastSlot = slot;
        pos.update(frame.dt);
        if (Math.abs(pos.get() - target) < 0.002f && Math.abs(pos.velocity()) < 0.01f) {
            // renormalize the unwrapped position at rest
            float wrapped = ((target % 9f) + 9f) % 9f;
            pos.snap(wrapped);
            target = wrapped;
        }
        for (int i = 0; i < 9; i++) {
            grow[i].update(frame.dt, enlarge.enabled() && i == slot ? 1f : 0f);
        }

        offStack = player == null ? ItemStack.EMPTY : player.getOffHandStack();
        if (frame.editing && offStack.isEmpty()) {
            offStack = new ItemStack(Items.SHIELD);
        }
        offLeft = player == null || player.getMainArm() == Arm.RIGHT;
        off.update(frame.dt, offhand.enabled() && !offStack.isEmpty() ? 1f : 0f);

        attackProgress = player == null ? 1f : player.getAttackCooldownProgress(0f);
        attackShown.update(frame.dt, attack.enabled() && attackProgress < 0.995f ? 1f : 0f);

        width = pad() * 2f + 9f * SLOT + 8f * gap();
        height = pad() * 2f + SLOT;
    }

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        float sp = split.get();
        float pd = pad();
        if (sp < 0.5f) {
            c.pushAlpha(1f - sp * 2f);
            frame.panel(c, Shape.rect(x, y, width, height, 10f));
            c.popAlpha();
        }
        if (sp > 0.01f) {
            c.pushAlpha(Easing.clamp01(sp * 1.6f));
            for (int i = 0; i < 9; i++) {
                Shape tile = Shape.rect(slotX(x, i), y + pd, SLOT, SLOT, 7f);
                c.shadow(tile, 12f, Colors.alpha(Theme.SHADOW, 0.55f), true);
                frame.surface(c, tile);
                c.stroke(tile, 1f, Theme.HAIRLINE);
            }
            c.popAlpha();
        }

        // the selection, wrapped: drawn twice while it crosses an edge, clipped to the bar
        float p = pos.get();
        float q = ((p % 9f) + 9f) % 9f;
        float step = SLOT + gap();
        c.pushClip(x, y - 4f, width, height + 8f);
        drawSelection(c, x + pd + q * step, y + pd);
        if (q > 8f) {
            drawSelection(c, x + pd + (q - 9f) * step, y + pd);
        }
        c.popClip();

        if (numbers.enabled()) {
            for (int i = 0; i < 9; i++) {
                c.text(Fonts.TEXT_BOLD, String.valueOf(i + 1), slotX(x, i) + 3f, y + pd + 5f, 6.5f, Theme.TEXT_FAINT);
            }
        }

        // off-hand tile slides out from under the bar
        float o = Easing.outCubic(off.get());
        if (o > 0.01f) {
            float ox = offLeft ? x - OFF_GAP - SLOT : x + width + OFF_GAP;
            float slide = (1f - o) * (SLOT * 0.6f) * (offLeft ? 1f : -1f);
            Shape tile = Shape.rect(ox + slide, y + pd, SLOT, SLOT, 7f);
            c.pushAlpha(o);
            frame.panel(c, tile);
            c.popAlpha();
        }

        float a = attackShown.get();
        if (a > 0.01f) {
            int sel = Math.max(0, lastSlot);
            float sx = slotX(x, sel) + 4f;
            float bw = SLOT - 8f;
            float by = y + height + 3f;
            c.pushAlpha(a);
            c.rect(sx, by, bw, 2f, 1f, Theme.HAIRLINE);
            c.rect(sx, by, bw * Easing.clamp01(attackProgress), 2f, 1f, Theme.accent);
            c.popAlpha();
        }
    }

    private void drawSelection(Canvas c, float sx, float sy) {
        switch (selection.get()) {
            case "Рамка" -> {
                Shape s = Shape.rect(sx + 0.5f, sy + 0.5f, SLOT - 1f, SLOT - 1f, 7f);
                c.rect(sx, sy, SLOT, SLOT, 7f, Colors.alpha(Theme.accent, 0.10f));
                c.stroke(s, 1.5f, Colors.alpha(Theme.accent, 0.9f));
            }
            case "Полоска" -> {
                c.rect(sx, sy, SLOT, SLOT, 7f, Colors.alpha(Theme.TEXT, 0.06f));
                c.rect(sx + 6f, sy + SLOT - 3f, SLOT - 12f, 2f, 1f, Theme.accent);
            }
            default -> c.rect(sx, sy, SLOT, SLOT, 7f, Colors.alpha(Theme.accent, 0.24f));
        }
    }

    @Override
    protected void drawVanilla(DrawContext context, HudFrame frame) {
        ClientPlayerEntity player = frame.player;
        if (player == null) {
            return;
        }
        float tick = frame.client.getRenderTickCounter().getTickProgress(false);
        float y = pad() + SLOT * 0.5f;
        for (int i = 0; i < 9; i++) {
            ItemStack stack = player.getInventory().getStack(i);
            if (!stack.isEmpty()) {
                float k = 1f + 0.12f * Easing.outCubic(grow[i].get());
                item(context, frame, player, stack, slotX(0f, i) + SLOT * 0.5f, y, k, tick, i + 1);
            }
        }
        float o = Easing.outCubic(off.get());
        if (o > 0.6f && !offStack.isEmpty()) {
            float ox = offLeft ? -OFF_GAP - SLOT : width + OFF_GAP;
            float slide = (1f - o) * (SLOT * 0.6f) * (offLeft ? 1f : -1f);
            item(context, frame, player, offStack, ox + slide + SLOT * 0.5f, y, 1f, tick, 10);
        }
    }

    private static void item(DrawContext context, HudFrame frame, ClientPlayerEntity player, ItemStack stack,
                             float cx, float cy, float k, float tick, int seed) {
        var m = context.getMatrices();
        m.pushMatrix();
        m.translate(cx, cy);
        m.scale(k * ITEM / 16f, k * ITEM / 16f);
        float pop = stack.getBobbingAnimationTime() - tick;
        if (pop > 0f) {
            float squeeze = 1f + pop / 5f;
            m.pushMatrix();
            m.translate(0f, 4f);
            m.scale(1f / squeeze, (squeeze + 1f) / 2f);
            m.translate(0f, -4f);
            context.drawItem(player, stack, -8, -8, seed);
            m.popMatrix();
        } else {
            context.drawItem(player, stack, -8, -8, seed);
        }
        context.drawStackOverlay(frame.client.textRenderer, stack, -8, -8);
        m.popMatrix();
    }
}
