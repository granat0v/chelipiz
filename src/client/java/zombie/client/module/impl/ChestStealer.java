package zombie.client.module.impl;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.screen.slot.SlotActionType;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.NumberSetting;

/** Moves container items into your inventory with human-like delays. */
public final class ChestStealer extends Module {
    private final NumberSetting delay = add(new NumberSetting("Delay", 80, 20, 500, 5, " ms"));
    private final NumberSetting skip = add(new NumberSetting("Skip", 8, 0, 50, 1, "%"));
    private final BoolSetting closeWhenDone = add(new BoolSetting("Close when done", true));

    private long nextAt;

    public ChestStealer() {
        super("ChestStealer", "Moves container items into your inventory with human-like delays", Category.PLAYER);
    }

    @Override
    public void onTick() {
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.player;
        if (player == null || client.interactionManager == null) {
            return;
        }
        if (!(client.currentScreen instanceof GenericContainerScreen screen)) {
            return;
        }
        long now = System.currentTimeMillis();
        if (now < nextAt) {
            return;
        }
        var handler = screen.getScreenHandler();
        boolean anythingLeft = false;
        for (int slot = 0; slot < handler.slots.size(); slot++) {
            if (handler.slots.get(slot).getStack().isEmpty()) {
                continue;
            }
            anythingLeft = true;
            if (ThreadLocalRandom.current().nextDouble() * 100.0 < skip.getInt()) {
                continue; // humans overlook items
            }
            client.interactionManager.clickSlot(handler.syncId, slot, 0, SlotActionType.QUICK_MOVE, player);
            nextAt = now + (long) (delay.getInt() * (0.75 + ThreadLocalRandom.current().nextDouble() * 0.55));
            return;
        }
        if (!anythingLeft && closeWhenDone.enabled()) {
            player.closeHandledScreen();
        }
    }
}
