package aquamarine.aquamarine2.client.module.impl;

import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;

public final class Sprint extends Module {
    private final BoolSetting omni = add(new BoolSetting("Во все стороны", false));
    private final BoolSetting keepHungry = add(new BoolSetting("Не бежать при голоде", true));

    public Sprint() {
        super("Sprint", "Бег без зажатой клавиши", Category.MOVEMENT);
    }

    @Override
    public void onTick() {
        ClientPlayerEntity player = MinecraftClient.getInstance().player;
        if (player == null) {
            return;
        }
        boolean moving = omni.enabled()
                ? player.input.getMovementInput().lengthSquared() > 1.0e-4f
                : player.input.getMovementInput().y > 1.0e-4f;
        boolean hungry = keepHungry.enabled() && player.getHungerManager().getFoodLevel() <= 6;
        if (moving && !hungry && !player.isSneaking() && !player.horizontalCollision) {
            player.setSprinting(true);
        }
    }
}
