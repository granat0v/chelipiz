package zombie.client.util;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.screen.slot.SlotActionType;

/**
 * Item switching the way a real hand does it, tuned per anticheat profile.
 *
 * <p>Hotbar slots are selected like a real keypress (client slot + UpdateSelectedSlotC2SPacket);
 * inventory stacks move with a SINGLE Swap click (the number-key hover swap vanilla itself uses) —
 * no pickup dances, no inventory screen ever opened. Under GrimNew the click only goes out while
 * the player is nearly still, because Grim's InventoryMove check flags any inventory click made
 * on the move; the other profiles only humanize the timing. Profiles: «Выкл», «GrimNew»,
 * «PolarAC», «ShardAC».
 */
public final class ItemSwap {

    private ItemSwap() {
    }

    /** Hotbar index (0..8) holding the item, or -1. */
    public static int findHotbar(ClientPlayerEntity player, Item item) {
        for (int slot = 0; slot < 9; slot++) {
            if (player.getInventory().getStack(slot).isOf(item)) {
                return slot;
            }
        }
        return -1;
    }

    /** Main-inventory index (9..35) holding the item, or -1. */
    public static int findInventory(ClientPlayerEntity player, Item item) {
        for (int slot = 9; slot < 36; slot++) {
            if (player.getInventory().getStack(slot).isOf(item)) {
                return slot;
            }
        }
        return -1;
    }

    public static boolean inOffhand(ClientPlayerEntity player, Item item) {
        return player.getOffHandStack().isOf(item);
    }

    /** Select a hotbar slot the honest way: the client slot plus the packet the server needs. */
    public static void selectSlot(ClientPlayerEntity player, int slot) {
        if (slot >= 0 && slot < 9 && player.getInventory().getSelectedSlot() != slot) {
            player.getInventory().setSelectedSlot(slot);
            player.networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(slot));
        }
    }

    /** First empty hotbar slot, else the selected one, else 8 — where a swapped-in item lands. */
    public static int targetHotbarSlot(ClientPlayerEntity player) {
        for (int slot = 0; slot < 9; slot++) {
            if (player.getInventory().getStack(slot).isEmpty()) {
                return slot;
            }
        }
        int selected = player.getInventory().getSelectedSlot();
        return selected >= 0 ? selected : 8;
    }

    /**
     * Whether an inventory click may go out this tick. GrimNew: only while nearly still — Grim's
     * InventoryMove check flags clicks made on the move, so a real hand stops first.
     */
    public static boolean canClickNow(ClientPlayerEntity player, String bypass) {
        return switch (CombatAssist.normalizeBypass(bypass)) {
            // Grim/Vulcan/Matrix all flag inventory clicks made while moving the same way.
            case "GrimNew", "DonutSMP", "Vulcan", "Matrix" ->
                    player.getVelocity().horizontalLengthSquared() <= 0.04;
            default -> true;
        };
    }

    /**
     * Moves a main-inventory stack into a hotbar slot with one Swap click (vanilla number-key
     * swap). The caller decides the moment via {@link #canClickNow}.
     */
    public static boolean moveToHotbar(MinecraftClient client, ClientPlayerEntity player, int invSlot, int hotbarSlot) {
        if (client.interactionManager == null || invSlot < 9 || invSlot > 35 || hotbarSlot < 0 || hotbarSlot > 8) {
            return false;
        }
        int syncId = player.playerScreenHandler.syncId;
        client.interactionManager.clickSlot(syncId, invSlot, hotbarSlot, SlotActionType.SWAP, player);
        return true;
    }

    /** Humanized pause between actions, per profile — machines are metronomes, hands are not. */
    public static long delayMs(String bypass, int baseMs) {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        return switch (CombatAssist.normalizeBypass(bypass)) {
            case "Выкл" -> 0L;
            case "GrimNew", "DonutSMP" -> (long) (baseMs * (0.85 + random.nextDouble() * 0.4));
            case "PolarAC" -> (long) (baseMs * (0.6 + random.nextDouble() * 0.7));
            case "ShardAC" -> (long) (baseMs * (0.5 + random.nextDouble() * 1.2));
            case "Vulcan", "Matrix" -> (long) (baseMs * (0.7 + random.nextDouble() * 0.8));
            default -> baseMs;
        };
    }

    /** Random human pause in [min, max] milliseconds. */
    public static long randomMs(long min, long max) {
        return min + (long) (ThreadLocalRandom.current().nextDouble() * (max - min + 1));
    }
}
