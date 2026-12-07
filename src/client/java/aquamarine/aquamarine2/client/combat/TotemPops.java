package aquamarine.aquamarine2.client.combat;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Consumer;

/**
 * One place that hears every totem pop (entity status 35, and the FakePlayer dummy) and keeps the count per player
 * until they die or the world changes. Notifications, NameTags, the TotemPops visual and the totem particles listen.
 */
public final class TotemPops {
    private static final Map<UUID, Integer> COUNTS = new HashMap<>();
    private static final List<Consumer<Entity>> LISTENERS = new ArrayList<>();
    private static Object world;

    private TotemPops() {
    }

    public static void listen(Consumer<Entity> listener) {
        LISTENERS.add(listener);
    }

    public static void onPop(Entity entity) {
        checkWorld();
        if (entity instanceof PlayerEntity) {
            COUNTS.merge(entity.getUuid(), 1, Integer::sum);
        }
        for (Consumer<Entity> l : LISTENERS) {
            try {
                l.accept(entity);
            } catch (Throwable ignored) {
                // a broken listener must not break the packet handler
            }
        }
    }

    public static void onDeath(Entity entity) {
        COUNTS.remove(entity.getUuid());
    }

    /** Totems this player has used since their last death (0 if none). */
    public static int count(Entity entity) {
        checkWorld();
        Integer c = COUNTS.get(entity.getUuid());
        return c == null ? 0 : c;
    }

    private static void checkWorld() {
        Object w = MinecraftClient.getInstance().world;
        if (w != world) {
            world = w;
            COUNTS.clear();
        }
    }
}
