package aquamarine.aquamarine2.client.hud.element;

import aquamarine.aquamarine2.client.hud.HudElement;
import aquamarine.aquamarine2.client.hud.HudFrame;
import aquamarine.aquamarine2.client.hud.HudStyle;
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
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.Screen;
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
    private final BoolSetting numbers = add(new BoolSetting("Показывать номера слотов", true));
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
        super("hotbar", "Hotbar", Icons.HOTBAR, 0.5f, 1f);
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
        return HudStyle.GAP_SEMI + (GAP - HudStyle.GAP_SEMI) * split.get();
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
            HudStyle.card(c, Shape.rect(x, y, width, height, HudStyle.R_CARD));
            // every slot is a lighter inner tile of the bar, like the pieces of the other blocks
            for (int i = 0; i < 9; i++) {
                HudStyle.inner(c, Shape.rect(slotX(x, i), y + pd, SLOT, SLOT, HudStyle.R_INNER));
            }
            c.popAlpha();
        }
        if (sp > 0.01f) {
            c.pushAlpha(Easing.clamp01(sp * 1.6f));
            for (int i = 0; i < 9; i++) {
                HudStyle.card(c, Shape.rect(slotX(x, i), y + pd, SLOT, SLOT, HudStyle.R_PIECE));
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


        // off-hand tile slides out from under the bar
        float o = Easing.outCubic(off.get());
        if (o > 0.01f) {
            float ox = offLeft ? x - OFF_GAP - SLOT : x + width + OFF_GAP;
            float slide = (1f - o) * (SLOT * 0.6f) * (offLeft ? 1f : -1f);
            float rim = PAD * (1f - split.get());
            Shape tile = Shape.rect(ox + slide - rim, y + pd - rim, SLOT + rim * 2f, SLOT + rim * 2f,
                    HudStyle.R_PIECE + (HudStyle.R_CARD - HudStyle.R_PIECE) * (1f - split.get()));
            c.pushAlpha(o);
            HudStyle.card(c, tile);
            if (rim > 0.3f) {
                c.pushAlpha(rim / PAD);
                HudStyle.inner(c, Shape.rect(ox + slide, y + pd, SLOT, SLOT, HudStyle.R_INNER));
                c.popAlpha();
            }
            c.popAlpha();
        }

        float a = attackShown.get();
        if (a > 0.01f) {
            int sel = Math.max(0, lastSlot);
            float sx = slotX(x, sel) + 4f;
            float bw = SLOT - 8f;
            float by = y + height + 3f;
            c.pushAlpha(a);
            HudStyle.meter(c, sx, by, bw, 2f, Easing.clamp01(attackProgress), 0f, Theme.accent, false);
            c.popAlpha();
        }
    }

    /**
     * Over the game's items: slot numbers, stack counts in the client font and a slim durability
     * bar in the theme's shape (the game's own overlays are not drawn), and the item cooldown.
     */
    @Override
    protected void renderOver(Canvas c, HudFrame frame, float x, float y) {
        ClientPlayerEntity player = frame.player;
        if (player == null) {
            return;
        }
        float tick = frame.client.getRenderTickCounter().getTickProgress(false);
        float pd = pad();
        int selected = player.getInventory().getSelectedSlot();
        for (int i = 0; i < 9; i++) {
            float sx = slotX(x, i);
            if (numbers.enabled()) {
                int color = i == selected ? Colors.alpha(Theme.accent, 0.95f) : Colors.alpha(Theme.TEXT, 0.42f);
                c.text(Fonts.TEXT_BOLD, String.valueOf(i + 1), sx + 2.5f, y + pd + 4.5f, 6f, color);
            }
            ItemStack stack = player.getInventory().getStack(i);
            if (!stack.isEmpty()) {
                overlay(c, player, stack, sx, y + pd, tick);
            }
        }
        float o = Easing.outCubic(off.get());
        if (o > 0.6f && !offStack.isEmpty()) {
            float ox = offLeft ? x - OFF_GAP - SLOT : x + width + OFF_GAP;
            float slide = (1f - o) * (SLOT * 0.6f) * (offLeft ? 1f : -1f);
            overlay(c, player, offStack, ox + slide, y + pd, tick);
        }
    }

    private static void overlay(Canvas c, ClientPlayerEntity player, ItemStack stack, float sx, float sy, float tick) {
        float cool = player.getItemCooldownManager().getCooldownProgress(stack, tick);
        if (cool > 0f) {
            // the cooldown drains from the top like the vanilla sweep, in a rounded veil
            float vh = (SLOT - 4f) * cool;
            c.rect(sx + 2f, sy + 2f + (SLOT - 4f) - vh, SLOT - 4f, vh, 5f, Colors.alpha(Theme.TEXT, 0.22f));
        }
        if (stack.isItemBarVisible()) {
            float bw = SLOT - 10f;
            float bx = sx + 5f;
            float by = sy + SLOT - 4.5f;
            float share = Easing.clamp01(stack.getItemBarStep() / 13f);
            int color = 0xFF000000 | stack.getItemBarColor();
            c.rect(bx, by, bw, 2f, 1f, Colors.alpha(Theme.SHADOW, 0.7f));
            c.rect(bx, by, Math.max(2f, bw * share), 2f, 1f, Colors.lerp(color, Theme.TEXT, 0.15f));
        }
        int count = stack.getCount();
        if (count > 1) {
            String text = String.valueOf(count);
            float tx = sx + SLOT - 2.5f;
            float ty = sy + SLOT - (stack.isItemBarVisible() ? 9f : 6f);
            c.textRight(Fonts.TEXT_BOLD, text, tx + 0.6f, ty + 0.6f, 7.5f, Colors.alpha(0xFF000000, 0.55f));
            c.textRight(Fonts.TEXT_BOLD, text, tx, ty, 7.5f, Theme.TEXT);
        }
    }

    private void drawSelection(Canvas c, float sx, float sy) {
        float R = HudStyle.R_INNER + (HudStyle.R_PIECE - HudStyle.R_INNER) * split.get();
        switch (selection.get()) {
            case "Рамка" -> {
                Shape s = Shape.rect(sx + 0.5f, sy + 0.5f, SLOT - 1f, SLOT - 1f, R);
                c.rect(sx, sy, SLOT, SLOT, R, Colors.alpha(Theme.accent, 0.10f));
                c.stroke(s, 1.5f, Colors.alpha(Theme.accent, 0.9f));
            }
            case "Полоска" -> {
                c.rect(sx, sy, SLOT, SLOT, R, Colors.alpha(Theme.TEXT, 0.06f));
                c.rect(sx + 6f, sy + SLOT - 3f, SLOT - 12f, 2f, 1f, Theme.accent);
            }
            default -> c.rect(sx, sy, SLOT, SLOT, R, Colors.alpha(Theme.accent, 0.24f));
        }
    }

    @Override
    protected void drawVanilla(DrawContext context, HudFrame frame) {
        ClientPlayerEntity player = frame.player;
        if (player == null) {
            return;
        }
        float tick = frame.client.getRenderTickCounter().getTickProgress(false);
        // The themed counts/durability are drawn in the post-GUI pass, which is skipped while a
        // screen (not the chat) is open, so they would not end up on top of it. Fall back to the
        // vanilla overlay then: it is drawn in this pass and stays under the screen.
        Screen screen = frame.client.currentScreen;
        boolean vanilla = screen != null && !(screen instanceof ChatScreen);
        float y = pad() + SLOT * 0.5f;
        if (vanilla && numbers.enabled()) {
            int selected = player.getInventory().getSelectedSlot();
            var m = context.getMatrices();
            for (int i = 0; i < 9; i++) {
                int color = i == selected ? Colors.alpha(Theme.accent, 0.95f) : Colors.alpha(Theme.TEXT, 0.42f);
                m.pushMatrix();
                m.translate(slotX(0f, i) + 2.5f, pad() + 1.6f);
                m.scale(0.75f, 0.75f);
                context.drawText(frame.client.textRenderer,
                        net.minecraft.text.Text.literal(String.valueOf(i + 1)).setStyle(DIGITS), 0, 0, color, false);
                m.popMatrix();
            }
        }
        for (int i = 0; i < 9; i++) {
            ItemStack stack = player.getInventory().getStack(i);
            if (!stack.isEmpty()) {
                float k = 1f + 0.12f * Easing.outCubic(grow[i].get());
                item(context, frame, player, stack, slotX(0f, i) + SLOT * 0.5f, y, k, tick, i + 1, vanilla);
            }
        }
        float o = Easing.outCubic(off.get());
        if (o > 0.6f && !offStack.isEmpty()) {
            float ox = offLeft ? -OFF_GAP - SLOT : width + OFF_GAP;
            float slide = (1f - o) * (SLOT * 0.6f) * (offLeft ? 1f : -1f);
            item(context, frame, player, offStack, ox + slide + SLOT * 0.5f, y, 1f, tick, 10, vanilla);
        }
    }

    private static void item(DrawContext context, HudFrame frame, ClientPlayerEntity player, ItemStack stack,
                             float cx, float cy, float k, float tick, int seed, boolean vanilla) {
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
        if (vanilla) {
            stackOverlay(context, frame, player, stack, tick);
        }
        m.popMatrix();
    }

    private static final net.minecraft.text.Style DIGITS = net.minecraft.text.Style.EMPTY.withFont(
            new net.minecraft.text.StyleSpriteSource.Font(net.minecraft.util.Identifier.of("aquamarine2", "hud")));

    /**
     * The overlay of an item while a screen is open: drawn in the game's own pass (so it stays under the screen), but
     * with the client's typeface (a vanilla font made of our digits) and the same shapes as the themed overlay.
     */
    private static void stackOverlay(DrawContext context, HudFrame frame, ClientPlayerEntity player, ItemStack stack,
                                     float tick) {
        float cool = player.getItemCooldownManager().getCooldownProgress(stack, tick);
        if (cool > 0f) {
            int top = -8 + Math.round(16f * (1f - cool));
            context.fill(-8, top, 8, 8, Colors.alpha(Theme.TEXT, 0.22f));
        }
        if (stack.isItemBarVisible()) {
            int w = Math.max(1, Math.round(13f * Easing.clamp01(stack.getItemBarStep() / 13f)));
            int color = Colors.lerp(0xFF000000 | stack.getItemBarColor(), Theme.TEXT, 0.15f);
            context.fill(-6, 5, 7, 6, Colors.alpha(Theme.SHADOW, 0.7f));
            context.fill(-6, 5, -6 + w, 6, color);
        }
        int count = stack.getCount();
        if (count > 1) {
            net.minecraft.text.Text text = net.minecraft.text.Text.literal(String.valueOf(count)).setStyle(DIGITS);
            int w = frame.client.textRenderer.getWidth(text);
            int ty = stack.isItemBarVisible() ? -1 : 1;
            context.drawText(frame.client.textRenderer, text, 8 - w + 1, ty + 1, Colors.alpha(0xFF000000, 0.55f), false);
            context.drawText(frame.client.textRenderer, text, 8 - w, ty, Theme.TEXT, false);
        }
    }
}
