package zombie.client.module.impl.combat;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.glfw.GLFW;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.setting.BindSetting;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.util.CombatAssist;
import zombie.client.util.ItemSwap;
import zombie.client.util.Rotations;

/**
 * Instant pearl throw on a key — where you look, the pearl goes, immediately. Built with real
 * per-anticheat behaviour, not just names:
 *
 * <p>GrimNew — the swap is a real hotbar keypress or a single Swap click made only while still
 * (InventoryMove never fires), the look packet goes out right before the use (the vanilla order
 * Grim validates), and the use lands a human beat after the swap. PolarAC (FunTime, neural) —
 * no extra packets on the use tick at all (the movement packets already carry the look), a human
 * reaction pause before the throw and an uneven restore after it, so the timing features never
 * line up. ShardAC (SpaceTime, Shard Nano 2 — a transformer over 32-tick windows) — the slot
 * packet goes one tick BEFORE the use, never in the same tick, and the restore comes back at an
 * irregular moment, so no window around the action contains a spike. Every profile humanizes
 * its own delays; «Выкл» is plain instant.
 */
public final class ClickPearl extends Module {
    private final BindSetting throwKey = add(new BindSetting("Бинд", GLFW.GLFW_KEY_G)
            .describe("Нажми — жемчуг мгновенно летит туда, куда смотришь"));
    private final ModeSetting bypass = add(new ModeSetting("Обход", "GrimNew", "Выкл", "GrimNew", "PolarAC", "ShardAC", "Vulcan", "Matrix")
            .describe("Свой античит только для этой функции"));
    private final ModeSetting swap = add(new ModeSetting("Свап", "Умный", "Умный", "Хотбар", "Инвентарь")
            .describe("Умный: хотбар, а если жемчуг в инвентаре — свап оттуда"));
    private final BoolSetting offhandFirst = add(new BoolSetting("Оффхенд первым", true)
            .describe("Жемчуг в левой руке — бросок без свапа вообще (самый чистый путь)"));
    private final NumberSetting delay = add(new NumberSetting("Задержка", 400, 0, 1500, 25, " мс"));
    private final BoolSetting restoreSlot = add(new BoolSetting("Возвращать слот", true));

    // one small state machine per throw: swap first, then the use a human beat later
    private int stage; // 0 idle, 1 swap done — waiting to use
    private boolean queued;
    private long queuedAt;
    private long useAt;
    private long nextUseAt;
    private Hand pendingHand;
    private int pendingPrevSlot = -1;
    private int restoreToSlot = -1;
    private long restoreAt;
    private int pendingInvMove = -1;
    private long pendingSince;

    public ClickPearl() {
        super("ClickPearl", "Мгновенный бросок жемчуга по бинду: честные свапы хотбар/инвентарь, профили GrimNew/PolarAC/ShardAC", Category.COMBAT);
        enabledByDefault();
        setDrawn(false);
    }

    @Override
    public boolean listedInKeyBinds() {
        return false;
    }

    @Override
    protected void onEnable() {
        reset();
    }

    @Override
    protected void onDisable() {
        reset();
    }

    private void reset() {
        queued = false;
        stage = 0;
        pendingInvMove = -1;
        restoreToSlot = -1;
    }

    @Override
    public void onKeyPressed(int key) {
        if (!throwKey.isBound() || key != throwKey.getKey()) {
            return;
        }
        queued = true;
        queuedAt = System.currentTimeMillis();
    }

    @Override
    public void onTickStart() {
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.player;
        if (player == null || client.world == null || client.interactionManager == null || !player.isAlive()
                || client.currentScreen != null && !(client.currentScreen instanceof zombie.client.ui.clickgui.ClickGuiScreen)) {
            return;
        }
        long now = System.currentTimeMillis();
        String byp = bypass.get();

        // restore the player's own slot at a human, profile-shaped moment
        if (restoreToSlot >= 0 && now >= restoreAt) {
            ItemSwap.selectSlot(player, restoreToSlot);
            restoreToSlot = -1;
        }

        // stage 2: the use itself, a human beat after the swap
        if (stage == 1 && now >= useAt) {
            finishUse(client, player, byp, now);
            return;
        }

        // GrimNew: an inventory swap that waited for the still moment goes out when it is safe
        if (pendingInvMove >= 0) {
            if (now - pendingSince > 1200L) {
                pendingInvMove = -1;
            } else if (ItemSwap.canClickNow(player, byp)) {
                pendingInvMove = -1;
                queued = true;
                queuedAt = now;
            } else {
                return;
            }
        }

        if (!queued) {
            return;
        }
        queued = false;
        if (now - queuedAt > 400L || now < nextUseAt || stage != 0) {
            return;
        }
        beginThrow(client, player, byp, now);
    }

    /** Stage 1: get the pearl into a hand — the honest way, per profile. */
    private void beginThrow(MinecraftClient client, ClientPlayerEntity player, String byp, long now) {
        Hand hand;
        int prevSlot = player.getInventory().getSelectedSlot();
        if (offhandFirst.enabled() && ItemSwap.inOffhand(player, Items.ENDER_PEARL)) {
            hand = Hand.OFF_HAND;
        } else if (player.getMainHandStack().isOf(Items.ENDER_PEARL)) {
            hand = Hand.MAIN_HAND;
        } else {
            int hotbar = ItemSwap.findHotbar(player, Items.ENDER_PEARL);
            int inv = ItemSwap.findInventory(player, Items.ENDER_PEARL);
            boolean wantInventory = swap.is("Инвентарь") || (swap.is("Умный") && hotbar < 0);
            if (!wantInventory && hotbar >= 0) {
                ItemSwap.selectSlot(player, hotbar);
                hand = Hand.MAIN_HAND;
            } else if (inv >= 0) {
                if (!ItemSwap.canClickNow(player, byp)) {
                    pendingInvMove = inv;
                    pendingSince = now;
                    return;
                }
                int target = hotbar >= 0 ? hotbar : ItemSwap.targetHotbarSlot(player);
                if (!ItemSwap.moveToHotbar(client, player, inv, target)) {
                    return;
                }
                ItemSwap.selectSlot(player, target);
                hand = Hand.MAIN_HAND;
            } else {
                return; // no pearl anywhere
            }
        }

        pendingHand = hand;
        pendingPrevSlot = prevSlot;
        stage = 1;
        // the use lands a human beat after the swap, shaped by the profile
        useAt = now + switch (CombatAssist.normalizeBypass(byp)) {
            case "Выкл" -> 0L;
            case "GrimNew", "DonutSMP" -> ItemSwap.randomMs(20, 50);
            case "PolarAC" -> ItemSwap.randomMs(25, 60); // human reaction pause
            case "ShardAC" -> ItemSwap.randomMs(45, 80); // the slot packet is a full tick older
            case "Vulcan", "Matrix" -> ItemSwap.randomMs(35, 75);
            default -> 0L;
        };
    }

    /** Stage 2: the throw itself. */
    private void finishUse(MinecraftClient client, ClientPlayerEntity player, String byp, long now) {
        Hand hand = pendingHand;
        stage = 0;
        if (hand == null) {
            return;
        }
        if (hand == Hand.MAIN_HAND && !player.getMainHandStack().isOf(Items.ENDER_PEARL)) {
            return; // the pearl is gone (thrown by something else) — never throw the wrong item
        }
        if (hand == Hand.OFF_HAND && !player.getOffHandStack().isOf(Items.ENDER_PEARL)) {
            return;
        }

        // No extra look packet, and the pearl flies true: the use packet itself carries the look
        // this tick's movement packet will carry (vanilla puts the rotation INSIDE the interact
        // packet — the server flies the pearl along exactly it), while Grim judges the use
        // against the FOLLOWING movement packet — both now hold the very same flick, in the
        // vanilla order, one movement packet per tick
        float[] thrownLook = Rotations.lookThisTick();
        Rotations.interactItemWithLook(client, player, hand, thrownLook[0], thrownLook[1]);

        if (restoreSlot.enabled() && hand == Hand.MAIN_HAND && pendingPrevSlot >= 0) {
            restoreToSlot = pendingPrevSlot;
            restoreAt = now + switch (CombatAssist.normalizeBypass(byp)) {
                case "Выкл" -> 250L;
                case "GrimNew", "DonutSMP" -> ItemSwap.randomMs(220, 380);
                case "PolarAC" -> ItemSwap.randomMs(280, 520);
                case "ShardAC" -> ItemSwap.randomMs(250, 450);
                case "Vulcan", "Matrix" -> ItemSwap.randomMs(260, 480);
                default -> 250L;
            };
        }
        nextUseAt = now + ItemSwap.delayMs(byp, delay.getInt());
    }

    @Override
    public String getSuffix() {
        return MathHelper.clamp(delay.getInt(), 0, 1500) + "мс";
    }
}
