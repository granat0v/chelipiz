package zombie.client.module.impl.combat;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import org.lwjgl.glfw.GLFW;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.setting.BindSetting;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.util.ItemSwap;

/**
 * ElytraSwap — two keys that just work. The first swaps the worn chestplate for the elytra and
 * back, always picking the BEST chestplate in the inventory (netherite above diamond above iron,
 * and so on); the second takes fireworks into the hand — and pressing it again puts the previous
 * slot back, so the swap is a clean toggle instead of a mess.
 *
 * <p>The equip itself is the most honest swap there is: a vanilla use-item — the server does the
 * swap, every anticheat accepts it. Getting the item into the hand is the part that needs care,
 * and it goes through the hotbar (a real keypress) or a single Swap click from the inventory,
 * timed per anticheat: GrimNew clicks only while nearly still (InventoryMove never fires),
 * PolarAC and ShardAC humanize their own pauses.
 */
public final class ElytraSwap extends Module {
    private final BindSetting chestKey = add(new BindSetting("Элитра / нагрудник", GLFW.GLFW_KEY_H)
            .describe("Нажми: надеть элитру. Ещё раз: вернуть лучший нагрудник"));
    private final BindSetting fireworkKey = add(new BindSetting("Фейерверки", GLFW.GLFW_KEY_J)
            .describe("Нажми: фейерверки в руку. Ещё раз: вернуть прежний слот"));
    private final ModeSetting bypass = add(new ModeSetting("Обход", "GrimNew", "Выкл", "GrimNew", "PolarAC", "ShardAC", "Vulcan", "Matrix"));
    private final ModeSetting swap = add(new ModeSetting("Свап", "Умный", "Умный", "Хотбар", "Инвентарь"));
    private final ModeSetting fireworksMode = add(new ModeSetting("Фейерверки: режим", "В руку", "В руку", "Использовать")
            .describe("В руку — просто держать. Использовать — сразу юзать (ускорение в полёте)"));
    private final BoolSetting restoreSlot = add(new BoolSetting("Возвращать слот", true));

    private int action; // 0 none, 1 chest swap, 2 fireworks
    private long actionAt;
    private long nextAt;
    private int restoreToSlot = -1;
    private long restoreAt;
    private int fireworkPrevSlot = -1;
    private int pendingInvMove = -1;
    private long pendingSince;

    public ElytraSwap() {
        super("ElytraSwap", "Элитра ↔ лучший нагрудник по бинду и фейерверки по бинду, честные свапы под все античиты", Category.COMBAT);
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
        action = 0;
        pendingInvMove = -1;
        restoreToSlot = -1;
        fireworkPrevSlot = -1;
    }

    @Override
    public void onKeyPressed(int key) {
        long now = System.currentTimeMillis();
        if (chestKey.isBound() && key == chestKey.getKey()) {
            action = 1;
            actionAt = now;
        } else if (fireworkKey.isBound() && key == fireworkKey.getKey()) {
            action = 2;
            actionAt = now;
        }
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

        if (restoreToSlot >= 0 && now >= restoreAt) {
            ItemSwap.selectSlot(player, restoreToSlot);
            restoreToSlot = -1;
        }

        // GrimNew: a click that waited for the still moment fires when it is safe
        if (pendingInvMove >= 0) {
            if (now - pendingSince > 1200L) {
                pendingInvMove = -1;
            } else if (ItemSwap.canClickNow(player, byp)) {
                pendingInvMove = -1;
            } else {
                return;
            }
        }

        if (action == 0 || now < nextAt) {
            return;
        }
        int todo = action;
        action = 0;
        if (now - actionAt > 400L) {
            return; // a stale press — the hand already moved on
        }
        if (todo == 1) {
            swapChest(client, player, byp, now);
        } else {
            swapFireworks(client, player, byp, now);
        }
    }

    /** Elytra ↔ the best chestplate, through the most honest equip there is: a vanilla use. */
    private void swapChest(MinecraftClient client, ClientPlayerEntity player, String byp, long now) {
        ItemStack worn = player.playerScreenHandler.slots.get(6).getStack(); // 6 = chest armor slot
        boolean wearingElytra = worn.isOf(Items.ELYTRA);
        Item want = wearingElytra ? bestChestplate(player) : Items.ELYTRA;
        if (want == null) {
            return;
        }

        int prevSlot = player.getInventory().getSelectedSlot();
        Hand hand;
        int hotbar = ItemSwap.findHotbar(player, want);
        int inv = ItemSwap.findInventory(player, want);
        boolean wantInventory = swap.is("Инвентарь") || (swap.is("Умный") && hotbar < 0);
        if (!wantInventory && hotbar >= 0) {
            ItemSwap.selectSlot(player, hotbar);
            hand = Hand.MAIN_HAND;
        } else if (inv >= 0) {
            if (!ItemSwap.canClickNow(player, byp)) {
                pendingInvMove = inv;
                pendingSince = now;
                action = 1; // try again the still moment comes
                actionAt = now;
                return;
            }
            int target = hotbar >= 0 ? hotbar : ItemSwap.targetHotbarSlot(player);
            if (!ItemSwap.moveToHotbar(client, player, inv, target)) {
                return;
            }
            ItemSwap.selectSlot(player, target);
            hand = Hand.MAIN_HAND;
        } else {
            return; // nothing to swap with
        }

        client.interactionManager.interactItem(player, hand); // vanilla equip — the server swaps it
        if (restoreSlot.enabled() && prevSlot >= 0) {
            restoreToSlot = prevSlot;
            restoreAt = now + ItemSwap.randomMs(200, 340);
        }
        nextAt = now + ItemSwap.delayMs(byp, 400);
    }

    /**
     * Fireworks into the hand — and the second press is the way back: the previous slot returns,
     * so the key is a clean toggle instead of a one-way trip.
     */
    private void swapFireworks(MinecraftClient client, ClientPlayerEntity player, String byp, long now) {
        // toggle back: already holding a rocket we took — give the player their slot back
        if (fireworkPrevSlot >= 0 && player.getMainHandStack().isOf(Items.FIREWORK_ROCKET)) {
            ItemSwap.selectSlot(player, fireworkPrevSlot);
            fireworkPrevSlot = -1;
            nextAt = now + ItemSwap.delayMs(byp, 250);
            return;
        }

        int prevSlot = player.getInventory().getSelectedSlot();
        int hotbar = ItemSwap.findHotbar(player, Items.FIREWORK_ROCKET);
        int inv = ItemSwap.findInventory(player, Items.FIREWORK_ROCKET);
        boolean wantInventory = swap.is("Инвентарь") || (swap.is("Умный") && hotbar < 0);
        if (!wantInventory && hotbar >= 0) {
            ItemSwap.selectSlot(player, hotbar);
            fireworkPrevSlot = prevSlot;
        } else if (inv >= 0) {
            if (!ItemSwap.canClickNow(player, byp)) {
                pendingInvMove = inv;
                pendingSince = now;
                action = 2;
                actionAt = now;
                return;
            }
            int target = hotbar >= 0 ? hotbar : ItemSwap.targetHotbarSlot(player);
            if (!ItemSwap.moveToHotbar(client, player, inv, target)) {
                return;
            }
            ItemSwap.selectSlot(player, target);
            fireworkPrevSlot = prevSlot;
        } else {
            return; // no rockets anywhere
        }

        if (fireworksMode.is("Использовать")) {
            client.interactionManager.interactItem(player, Hand.MAIN_HAND);
        }
        nextAt = now + ItemSwap.delayMs(byp, 300);
    }

    /** The best chestplate in the inventory + hotbar: netherite > diamond > iron > chain > gold > leather. */
    private static Item bestChestplate(ClientPlayerEntity player) {
        Item best = null;
        int bestTier = -1;
        for (int slot = 0; slot < 36; slot++) {
            ItemStack stack = player.getInventory().getStack(slot);
            if (stack.isEmpty()) {
                continue;
            }
            String id = String.valueOf(net.minecraft.registry.Registries.ITEM.getId(stack.getItem()).getPath());
            if (!id.contains("chestplate") || id.contains("elytra")) {
                continue;
            }
            int tier = id.contains("netherite") ? 5 : id.contains("diamond") ? 4 : id.contains("iron") ? 3
                    : id.contains("chain") ? 2 : id.contains("gold") ? 1 : id.contains("leather") ? 0 : -1;
            if (tier > bestTier) {
                bestTier = tier;
                best = stack.getItem();
            }
        }
        return best;
    }
}
