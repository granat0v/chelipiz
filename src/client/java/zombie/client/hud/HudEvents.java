package zombie.client.hud;

import zombie.client.module.Module;
import zombie.client.module.ModuleManager;
import zombie.client.module.impl.ClickGuiModule;
import zombie.client.module.impl.HudModule;
import zombie.client.render.font.Icons;
import zombie.client.ui.Theme;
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
        boolean forceIsland = HudManager.NOTIFICATIONS.inIsland();
        boolean island = HudManager.ISLAND.visible() && (forceIsland || !hud.toggles.is("Уведомления"));
        boolean notify = !forceIsland && (!HudManager.ISLAND.visible() || !hud.toggles.is("Остров"));
        if (island) {
            HudManager.ISLAND.showToggle(module, enabled);
        }
        if (notify) {
            HudManager.NOTIFICATIONS.pushToggle(module.category().icon(), module.name(), enabled);
        }
    }

    /**
     * A short event (friend joined, target popped a totem, a pearl flies at you) on the island or as a notification,
     * the way module toggles are routed. {@code kind} is the option of the HUD "События" setting that allows it.
     */
    public static void event(String kind, int icon, String title, String detail, int color) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) {
            return;
        }
        HudModule hud = ModuleManager.get(HudModule.class);
        if (!hud.isEnabled() || !hud.events.has(kind)) {
            return;
        }
        boolean forceIsland = HudManager.NOTIFICATIONS.inIsland();
        boolean island = HudManager.ISLAND.visible() && (forceIsland || !hud.toggles.is("Уведомления"));
        boolean notify = !forceIsland && (!HudManager.ISLAND.visible() || !hud.toggles.is("Остров"));
        if (island) {
            HudManager.ISLAND.showEvent(icon, title, detail, color);
        }
        if (notify) {
            HudManager.NOTIFICATIONS.push(icon, title, detail, color);
        }
    }

    /** Totem pop of the entity we fight (the last one hit in the past 15 s, or AttackAura's target). */
    public static void onPop(Entity entity) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || entity == client.player) {
            return;
        }
        Entity target = zombie.client.render.fx.FxEvents.target(15_000L);
        Entity aura = zombie.client.module.impl.AttackAura.currentTarget();
        if (entity != target && entity != aura) {
            return;
        }
        int pops = zombie.client.combat.TotemPops.count(entity);
        String detail = pops == 1 ? "1 тотем-поп" : pops + " " + popsWord(pops);
        event("Тотемы цели", zombie.client.render.font.Icons.SHIELD,
                entity.getName().getString() + " сломал тотем", detail, 0xFFFFC94A);
    }

    private static String popsWord(int n) {
        int m10 = n % 10;
        int m100 = n % 100;
        if (m10 == 1 && m100 != 11) {
            return "тотем-поп";
        }
        if (m10 >= 2 && m10 <= 4 && (m100 < 12 || m100 > 14)) {
            return "тотем-попа";
        }
        return "тотем-попов";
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
