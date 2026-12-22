package zombie.client.module.impl.movement;

import net.minecraft.client.MinecraftClient;
import zombie.client.module.Module;
import zombie.client.module.ModuleCategory;

/**
 * Автоматически включает спринт при беге вперёд.
 */
public class AutoSprint extends Module {

    public AutoSprint() {
        super("AutoSprint", "Автоматически включает спринт при беге вперёд", ModuleCategory.MOVEMENT);
    }

    @Override
    protected void onTick(MinecraftClient client) {
        if (client.player == null) {
            return;
        }
        if (client.options.forwardKey.isPressed()
                && !client.player.isSneaking()
                && client.player.getHungerManager().getFoodLevel() > 6) {
            client.player.setSprinting(true);
        }
    }
}
