package aquamarine.aquamarine2.client.module.impl;

import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.ModuleManager;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;

/** While mining, holds the hotbar tool that breaks the block fastest. */
public final class AutoTool extends Module {
    private final BoolSetting restore = add(new BoolSetting("Возвращать слот", true));
    private final BoolSetting spare = add(new BoolSetting("Беречь почти сломанные", true));

    private int previousSlot = -1;

    public AutoTool() {
        super("AutoTool", "Берёт из хотбара лучший инструмент для блока", Category.PLAYER);
    }

    /** Called when the player starts or continues breaking a block. */
    public static void onMine(BlockPos pos) {
        AutoTool module = ModuleManager.get(AutoTool.class);
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.player;
        if (!module.isEnabled() || player == null || client.world == null || player.isCreative()) {
            return;
        }
        BlockState state = client.world.getBlockState(pos);
        if (state.isAir()) {
            return;
        }
        int current = player.getInventory().getSelectedSlot();
        int best = current;
        float bestSpeed = module.speed(player.getInventory().getStack(current), state);
        for (int i = 0; i < 9; i++) {
            float speed = module.speed(player.getInventory().getStack(i), state);
            if (speed > bestSpeed + 0.01f) {
                best = i;
                bestSpeed = speed;
            }
        }
        if (best != current) {
            if (module.previousSlot < 0) {
                module.previousSlot = current;
            }
            player.getInventory().setSelectedSlot(best);
        }
    }

    private float speed(ItemStack stack, BlockState state) {
        if (stack.isEmpty()) {
            return 1f;
        }
        if (spare.enabled() && stack.isDamageable() && stack.getMaxDamage() - stack.getDamage() <= 2) {
            return 0f;
        }
        return stack.getMiningSpeedMultiplier(state);
    }

    @Override
    public void onTick() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (previousSlot < 0 || client.player == null) {
            return;
        }
        if (!client.options.attackKey.isPressed()) {
            if (restore.enabled()) {
                client.player.getInventory().setSelectedSlot(previousSlot);
            }
            previousSlot = -1;
        }
    }

    @Override
    protected void onDisable() {
        previousSlot = -1;
    }
}
