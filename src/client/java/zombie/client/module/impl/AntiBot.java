package zombie.client.module.impl;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.ModuleManager;
import zombie.client.module.setting.ModeSetting;

/** Filters fake players (antibot/NPCs) out of combat targeting. */
public final class AntiBot extends Module {
    private final ModeSetting mode = add(new ModeSetting("Режим", "Умный", "Таб", "Умный", "Строгий"));

    public AntiBot() {
        super("AntiBot", "Отсеивает фейковых игроков из целей", Category.COMBAT);
    }

    @Override
    public String suffix() {
        return mode.get();
    }

    /** True when the entity looks like a bot and the module is on. */
    public static boolean isBot(LivingEntity entity) {
        AntiBot module = ModuleManager.get(AntiBot.class);
        if (module == null || !module.isEnabled() || !(entity instanceof PlayerEntity)
                || entity == MinecraftClient.getInstance().player) {
            return false;
        }
        return module.check(entity);
    }

    private boolean check(LivingEntity entity) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.getNetworkHandler() == null) {
            return false;
        }
        PlayerListEntry entry = client.getNetworkHandler().getPlayerListEntry(entity.getUuid());
        boolean inTab = entry != null;
        String name = entity.getName().getString();
        boolean badName = name.isEmpty() || name.length() > 16;
        return switch (mode.get()) {
            case "Таб" -> !inTab;
            case "Строгий" -> !inTab || badName || (entry != null && entry.getLatency() == 0);
            default -> !inTab || badName;
        };
    }
}
