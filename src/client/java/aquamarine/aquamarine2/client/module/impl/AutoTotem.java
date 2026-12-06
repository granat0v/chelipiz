package aquamarine.aquamarine2.client.module.impl;

import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;

/** Moves a totem of undying into the off hand. */
public final class AutoTotem extends Module {
    private static final int OFFHAND_BUTTON = 40;

    private final BoolSetting always = add(new BoolSetting("Держать всегда", true));
    private final NumberSetting health = add(new NumberSetting("При здоровье ниже", 8, 1, 20, 0.5, " HP").visibleWhen(() -> !always.enabled()));

    private int wait;

    public AutoTotem() {
        super("AutoTotem", "Кладёт тотем бессмертия во вторую руку", Category.COMBAT);
    }

    @Override
    public void onTick() {
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.player;
        if (player == null || client.interactionManager == null || player.isCreative() || player.isSpectator()) {
            return;
        }
        if (wait > 0) {
            wait--;
            return;
        }
        if (player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)) {
            return;
        }
        if (!always.enabled() && player.getHealth() + player.getAbsorptionAmount() > health.get()) {
            return;
        }
        // the inventory handler is only in sync while no container screen is open
        if (client.currentScreen != null && !(client.currentScreen instanceof InventoryScreen)
                && !(client.currentScreen instanceof aquamarine.aquamarine2.client.ui.clickgui.ClickGuiScreen)) {
            return;
        }
        for (int i = 0; i < 36; i++) {
            if (player.getInventory().getStack(i).isOf(Items.TOTEM_OF_UNDYING)) {
                int slot = i < 9 ? 36 + i : i;
                client.interactionManager.clickSlot(player.playerScreenHandler.syncId, slot, OFFHAND_BUTTON, SlotActionType.SWAP, player);
                wait = 2;
                return;
            }
        }
    }
}
