package zombie.client.module.impl;

import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.setting.NumberSetting;
import zombie.mixin.client.MinecraftClientAccessor;
import net.minecraft.client.MinecraftClient;

/** Shortens the delay between block placements and item uses while the use key is held (vanilla: 4 ticks). */
public final class FastPlace extends Module {
    private final NumberSetting delay = add(new NumberSetting("Linger", 0, 0, 3, 1, " t."));

    public FastPlace() {
        super("FastPlace", "Places blocks without the pause between clicks", Category.PLAYER);
    }

    @Override
    public void onTick() {
        MinecraftClientAccessor client = (MinecraftClientAccessor) MinecraftClient.getInstance();
        int limit = delay.get().intValue();
        if (client.getItemUseCooldown() > limit) {
            client.setItemUseCooldown(limit);
        }
    }
}
