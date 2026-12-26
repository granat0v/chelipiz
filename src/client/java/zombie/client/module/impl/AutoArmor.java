package zombie.client.module.impl;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.screen.slot.SlotActionType;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.setting.NumberSetting;

/** Equips the best armor from your inventory with human-like delays. */
public final class AutoArmor extends Module {
    private final NumberSetting delay = add(new NumberSetting("Delay", 150, 40, 800, 10, " ms"));

    private int pendingSource = -1;
    private int pendingArmor = -1;
    private long nextAt;

    public AutoArmor() {
        super("AutoArmor", "Equips the best armor from your inventory with human-like delays", Category.PLAYER);
    }

    @Override
    protected void onDisable() {
        pendingSource = -1;
        pendingArmor = -1;
    }

    @Override
    public void onTick() {
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.player;
        if (player == null || client.interactionManager == null
                || client.currentScreen != null && !(client.currentScreen instanceof zombie.client.ui.clickgui.ClickGuiScreen)) {
            return;
        }
        long now = System.currentTimeMillis();
        if (now < nextAt) {
            return;
        }
        int syncId = player.playerScreenHandler.syncId;

        // Second click of the pair: drop the picked piece into the armor slot.
        if (pendingSource >= 0) {
            client.interactionManager.clickSlot(syncId, pendingArmor, 0, SlotActionType.PICKUP, player);
            pendingSource = -1;
            pendingArmor = -1;
            nextAt = now + jitter();
            return;
        }

        for (int body = 0; body < 4; body++) {
            int armorSlot = 5 + body; // 5 helmet, 6 chest, 7 legs, 8 boots
            int bestSlot = -1;
            int bestTier = tierOf(player.playerScreenHandler.slots.get(armorSlot).getStack());
            // Scan main inventory: screen slots 9..44.
            for (int slot = 9; slot < player.playerScreenHandler.slots.size(); slot++) {
                var stack = player.playerScreenHandler.slots.get(slot).getStack();
                if (bodySlotOf(stack) != body) {
                    continue;
                }
                int tier = tierOf(stack);
                if (tier > bestTier) {
                    bestTier = tier;
                    bestSlot = slot;
                }
            }
            if (bestSlot >= 0) {
                client.interactionManager.clickSlot(syncId, bestSlot, 0, SlotActionType.PICKUP, player);
                pendingSource = bestSlot;
                pendingArmor = armorSlot;
                nextAt = now + jitter();
                return;
            }
        }
    }

    private long jitter() {
        return (long) (delay.getInt() * (0.75 + ThreadLocalRandom.current().nextDouble() * 0.55));
    }

    /** 0 helmet, 1 chest, 2 legs, 3 boots, -1 not armor. */
    private static int bodySlotOf(net.minecraft.item.ItemStack stack) {
        String id = net.minecraft.registry.Registries.ITEM.getId(stack.getItem()).getPath();
        if (id.contains("helmet") || id.contains("skull")) {
            return 0;
        }
        if (id.contains("chestplate") || id.contains("elytra")) {
            return 1;
        }
        if (id.contains("leggings")) {
            return 2;
        }
        if (id.contains("boots")) {
            return 3;
        }
        return -1;
    }

    private static int tierOf(net.minecraft.item.ItemStack stack) {
        if (stack == null || stack.isEmpty()) {
            return 0;
        }
        String id = net.minecraft.registry.Registries.ITEM.getId(stack.getItem()).getPath();
        if (id.contains("netherite")) {
            return 6;
        }
        if (id.contains("diamond")) {
            return 5;
        }
        if (id.contains("turtle")) {
            return 4;
        }
        if (id.contains("iron")) {
            return 4;
        }
        if (id.contains("chain")) {
            return 3;
        }
        if (id.contains("golden") || id.contains("gold")) {
            return 2;
        }
        if (id.contains("leather")) {
            return 1;
        }
        return 0;
    }
}
