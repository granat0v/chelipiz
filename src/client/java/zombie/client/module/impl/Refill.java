package zombie.client.module.impl;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.screen.slot.SlotActionType;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.setting.NumberSetting;

/** Tops up hotbar stacks from the inventory with human-like delays. */
public final class Refill extends Module {
    private final NumberSetting threshold = add(new NumberSetting("Порог", 16, 1, 63, 1));
    private final NumberSetting delay = add(new NumberSetting("Задержка", 120, 30, 600, 10, " ms"));

    private long nextAt;

    public Refill() {
        super("Refill", "Пополняет стаки на панели из инвентаря с человекоподобными задержками", Category.PLAYER);
    }

    @Override
    public void onTick() {
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.player;
        if (player == null || client.interactionManager == null || player.isSpectator()
                || client.currentScreen != null && !(client.currentScreen instanceof zombie.client.ui.clickgui.ClickGuiScreen)) {
            return;
        }
        long now = System.currentTimeMillis();
        if (now < nextAt) {
            return;
        }
        int syncId = player.playerScreenHandler.syncId;
        for (int hotbar = 0; hotbar < 9; hotbar++) {
            var stack = player.getInventory().getStack(hotbar);
            if (stack.isEmpty() || stack.getCount() > threshold.getInt()) {
                continue;
            }
            for (int inv = 9; inv < 36; inv++) {
                var source = player.getInventory().getStack(inv);
                if (!source.isEmpty() && source.isOf(stack.getItem()) && source.getCount() > stack.getCount()) {
                    // SWAP: main-inventory handler slot -> the hotbar index in the button
                    client.interactionManager.clickSlot(syncId, inv, hotbar, SlotActionType.SWAP, player);
                    nextAt = now + (long) (delay.getInt() * (0.75 + ThreadLocalRandom.current().nextDouble() * 0.5));
                    return;
                }
            }
        }
    }
}
