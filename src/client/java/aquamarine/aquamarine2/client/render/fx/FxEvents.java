package aquamarine.aquamarine2.client.render.fx;

import it.unimi.dsi.fastutil.ints.Int2FloatOpenHashMap;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;

import java.util.ArrayList;
import java.util.List;

/**
 * Combat events for the visuals, read on the client only: our own attacks (from the attack call) and, once per
 * tick, health changes of living entities nearby (damage numbers, hit particles, kill effects).
 */
public final class FxEvents {
    public interface Listener {
        /** Whether the listener wants events now (its module is on). */
        boolean wantsEvents();

        default void onAttack(Entity target) {
        }

        /** {@code amount} is the health that was lost; {@code ours} when we hit it within the last second. */
        default void onDamage(LivingEntity entity, float amount, boolean ours) {
        }

        default void onDeath(LivingEntity entity, boolean ours) {
        }
    }

    private static final List<Listener> LISTENERS = new ArrayList<>();
    private static final Int2FloatOpenHashMap HEALTH = new Int2FloatOpenHashMap();
    private static final IntOpenHashSet DEAD = new IntOpenHashSet();
    private static final IntOpenHashSet SEEN = new IntOpenHashSet();
    private static final double RANGE_SQ = 48 * 48;

    private static Entity lastTarget;
    private static long lastAttack;
    private static net.minecraft.client.world.ClientWorld lastWorld;

    private FxEvents() {
    }

    public static void register(Listener listener) {
        if (!LISTENERS.contains(listener)) {
            LISTENERS.add(listener);
        }
    }

    /** The entity we hit most recently, while it still lives and was hit in the last {@code ms}; else null. */
    public static Entity target(long ms) {
        Entity e = lastTarget;
        if (e == null || e.isRemoved() || System.currentTimeMillis() - lastAttack > ms
                || (e instanceof LivingEntity living && living.isDead())) {
            return null;
        }
        return e;
    }

    public static long sinceAttack() {
        return System.currentTimeMillis() - lastAttack;
    }

    /** From the attack call (before it is sent). */
    public static void onAttack(Entity target) {
        lastTarget = target;
        lastAttack = System.currentTimeMillis();
        for (Listener listener : LISTENERS) {
            if (listener.wantsEvents()) {
                listener.onAttack(target);
            }
        }
    }

    private static boolean any() {
        for (Listener listener : LISTENERS) {
            if (listener.wantsEvents()) {
                return true;
            }
        }
        return false;
    }

    /** Once per client tick. */
    public static void tick() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.world == null || mc.player == null) {
            HEALTH.clear();
            DEAD.clear();
            lastTarget = null;
            lastWorld = null;
            return;
        }
        if (mc.world != lastWorld) {
            HEALTH.clear();
            DEAD.clear();
            lastTarget = null;
            lastWorld = mc.world;
        }
        if (!any()) {
            HEALTH.clear();
            DEAD.clear();
            return;
        }
        SEEN.clear();
        for (Entity entity : mc.world.getEntities()) {
            if (!(entity instanceof LivingEntity living) || entity instanceof ArmorStandEntity
                    || entity.squaredDistanceTo(mc.player) > RANGE_SQ) {
                continue;
            }
            int id = entity.getId();
            SEEN.add(id);
            float health = living.getHealth();
            boolean ours = entity == lastTarget && System.currentTimeMillis() - lastAttack < 1000L;
            if (HEALTH.containsKey(id)) {
                float before = HEALTH.get(id);
                if (health < before - 0.01f) {
                    for (Listener listener : LISTENERS) {
                        if (listener.wantsEvents()) {
                            listener.onDamage(living, before - health, ours);
                        }
                    }
                }
            }
            HEALTH.put(id, health);
            if ((living.isDead() || health <= 0f) && DEAD.add(id)) {
                for (Listener listener : LISTENERS) {
                    if (listener.wantsEvents()) {
                        listener.onDeath(living, ours);
                    }
                }
            }
        }
        if (HEALTH.size() > SEEN.size()) {
            for (it.unimi.dsi.fastutil.ints.IntIterator it = HEALTH.keySet().iterator(); it.hasNext(); ) {
                int id = it.nextInt();
                if (!SEEN.contains(id)) {
                    it.remove();
                    DEAD.remove(id);
                }
            }
        }
    }
}
