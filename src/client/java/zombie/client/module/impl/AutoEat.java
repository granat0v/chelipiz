package zombie.client.module.impl;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.NumberSetting;

/** Eats when hungry or low on health, choosing better food when needed. */
public final class AutoEat extends Module {
    private final NumberSetting hunger = add(new NumberSetting("Hunger", 14, 4, 20, 1));
    private final NumberSetting health = add(new NumberSetting("Health", 12, 2, 20, 1));
    private final NumberSetting biteDelay = add(new NumberSetting("Bite delay", 280, 100, 800, 10, " ms"));
    private final BoolSetting preferGolden = add(new BoolSetting("Prefer golden", true));

    private int previousSlot = -1;
    private long nextBiteAt;

    public AutoEat() {
        super("AutoEat", "Eats when hungry or low on health, choosing better food when needed", Category.PLAYER);
    }

    @Override
    protected void onDisable() {
        restore();
    }

    @Override
    public void onTick() {
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.player;
        if (player == null || client.interactionManager == null || !player.isAlive()) {
            return;
        }
        boolean lowHunger = player.getHungerManager().getFoodLevel() <= hunger.getInt();
        boolean lowHealth = player.getHealth() <= health.getFloat();
        if (!lowHunger && !lowHealth) {
            restore();
            return;
        }
        if (player.getHungerManager().getFoodLevel() >= 20 && !lowHealth) {
            restore();
            return;
        }
        int slot = findFood(player, lowHealth);
        if (slot < 0) {
            restore();
            return;
        }
        if (previousSlot < 0) {
            previousSlot = player.getInventory().getSelectedSlot();
        }
        player.getInventory().setSelectedSlot(slot);
        long now = System.currentTimeMillis();
        if (now < nextBiteAt) {
            return;
        }
        client.interactionManager.interactItem(player, Hand.MAIN_HAND);
        nextBiteAt = now + (long) (biteDelay.getInt() * (0.85 + ThreadLocalRandom.current().nextDouble() * 0.35));
    }

    private void restore() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (previousSlot >= 0 && client.player != null) {
            client.player.getInventory().setSelectedSlot(previousSlot);
        }
        previousSlot = -1;
    }

    private int findFood(ClientPlayerEntity player, boolean wantGolden) {
        int fallback = -1;
        for (int slot = 0; slot < 9; slot++) {
            var stack = player.getInventory().getStack(slot);
            if (stack.isEmpty() || stack.get(DataComponentTypes.FOOD) == null) {
                continue;
            }
            boolean golden = stack.isOf(Items.GOLDEN_APPLE) || stack.isOf(Items.ENCHANTED_GOLDEN_APPLE);
            if (wantGolden && preferGolden.enabled() && golden) {
                return slot;
            }
            if (fallback < 0) {
                fallback = slot;
            }
        }
        return fallback;
    }
}
