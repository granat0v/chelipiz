package zombie.client.module.impl.combat;

import com.mojang.authlib.GameProfile;
import java.util.UUID;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.OtherClientPlayerEntity;
import zombie.client.module.Module;
import zombie.client.module.ModuleCategory;
import zombie.client.module.setting.NumberSetting;
import zombie.client.module.setting.StringSetting;

/**
 * Спавнит фейкового игрока для тренировки (только на клиенте).
 */
public class FakePlayer extends Module {

    private static FakePlayer instance;

    public final StringSetting name = add(new StringSetting("Name", "FakePlayer"));
    public final NumberSetting health = add(new NumberSetting("Health", 20, 1, 20, 1));

    private OtherClientPlayerEntity fake;

    public FakePlayer() {
        super("FakePlayer", "Спавнит фейкового игрока для тренировки", ModuleCategory.COMBAT);
        instance = this;
    }

    public static FakePlayer get() {
        return instance;
    }

    @Override
    protected void onTick(MinecraftClient client) {
        // Спавним, когда мир и игрок доступны (модуль мог быть включён в меню).
        if (fake == null && client.world != null && client.player != null) {
            GameProfile profile = new GameProfile(UUID.randomUUID(), name.get());
            OtherClientPlayerEntity entity = new OtherClientPlayerEntity(client.world, profile);
            entity.refreshPositionAndAngles(
                    client.player.getX(), client.player.getY(), client.player.getZ(),
                    client.player.getYaw(), client.player.getPitch());
            entity.setHealth(Math.min(health.getFloat(), entity.getMaxHealth()));
            client.world.addEntity(entity);
            fake = entity;
        }
    }

    @Override
    protected void onDisable() {
        if (fake != null) {
            fake.discard();
            fake = null;
        }
    }
}
