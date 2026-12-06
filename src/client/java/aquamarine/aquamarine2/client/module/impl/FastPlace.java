package aquamarine.aquamarine2.client.module.impl;

import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import aquamarine.aquamarine2.mixin.client.MinecraftClientAccessor;
import net.minecraft.client.MinecraftClient;

/** Shortens the delay between block placements and item uses while the use key is held (vanilla: 4 ticks). */
public final class FastPlace extends Module {
    private final NumberSetting delay = add(new NumberSetting("Задержка", 0, 0, 3, 1, " т."));

    public FastPlace() {
        super("FastPlace", "Ставит блоки без паузы между кликами", Category.PLAYER);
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
