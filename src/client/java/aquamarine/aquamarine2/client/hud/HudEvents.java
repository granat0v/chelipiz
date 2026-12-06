package aquamarine.aquamarine2.client.hud;

import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.ModuleManager;
import aquamarine.aquamarine2.client.module.impl.ClickGuiModule;
import aquamarine.aquamarine2.client.module.impl.HudModule;
import aquamarine.aquamarine2.client.render.font.Icons;
import aquamarine.aquamarine2.client.ui.Theme;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;

import java.util.EnumMap;
import java.util.Locale;
import java.util.Map;

/** Turns game and client events into island states and notifications. */
public final class HudEvents {
    private static final EquipmentSlot[] ARMOR = {EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
    private static final float LOW_HEALTH = 6f;
    private static final float LOW_DURABILITY = 0.1f;

    private static ClientWorld lastWorld;
    private static boolean lowHealth;
    private static final Map<EquipmentSlot, Boolean> worn = new EnumMap<>(EquipmentSlot.class);

    private HudEvents() {
    }

    public static void onToggle(Module module, boolean enabled) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || module instanceof ClickGuiModule) {
            return;
        }
        HudModule hud = ModuleManager.get(HudModule.class);
        boolean island = HudManager.ISLAND.visible() && !hud.toggles.is("Уведомления");
        boolean notify = !HudManager.ISLAND.visible() || !hud.toggles.is("Остров");
        if (island) {
            HudManager.ISLAND.showToggle(module, enabled);
        }
        if (notify) {
            HudManager.NOTIFICATIONS.push(module.category().icon(), module.name(),
                    enabled ? "Модуль включён" : "Модуль выключен", enabled ? Theme.accent : Theme.TEXT_DIM);
        }
    }

    public static void onAttack(Entity target) {
        if (target instanceof LivingEntity living) {
            if (HudManager.TARGET.inIsland() || !HudManager.TARGET.visible()) {
                HudManager.ISLAND.showTarget(living);
            } else {
                HudManager.TARGET.show(living);
            }
        }
    }

    static void tick(MinecraftClient client) {
        ClientPlayerEntity player = client.player;
        if (player == null || client.world == null) {
            lastWorld = null;
            return;
        }
        if (client.world != lastWorld) {
            boolean firstJoin = lastWorld == null;
            lastWorld = client.world;
            lowHealth = false;
            worn.clear();
            if (firstJoin) {
                ServerInfo server = client.getCurrentServerEntry();
                String where = client.isInSingleplayer() || server == null ? "Одиночная игра" : server.address;
                HudManager.NOTIFICATIONS.push(Icons.GLOBE, "Подключено", where, Theme.accent);
            }
        }

        float health = player.getHealth() + player.getAbsorptionAmount();
        if (!player.isCreative() && !player.isSpectator() && player.isAlive()) {
            if (!lowHealth && health <= LOW_HEALTH) {
                lowHealth = true;
                HudManager.ISLAND.showWarning(Icons.HEART, "Мало здоровья",
                        String.format(Locale.ROOT, "осталось %.1f HP", health));
            } else if (lowHealth && health > LOW_HEALTH + 2f) {
                lowHealth = false;
            }
        }

        for (EquipmentSlot slot : ARMOR) {
            ItemStack stack = player.getEquippedStack(slot);
            boolean low = stack.isDamageable() && stack.getMaxDamage() > 0
                    && 1f - stack.getDamage() / (float) stack.getMaxDamage() <= LOW_DURABILITY;
            boolean was = worn.getOrDefault(slot, false);
            if (low && !was) {
                int left = stack.getMaxDamage() - stack.getDamage();
                HudManager.ISLAND.showWarning(Icons.SHIELD, "Броня изнашивается",
                        stack.getName().getString() + " · " + left);
            }
            worn.put(slot, low);
        }
    }
}
