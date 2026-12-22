package zombie.client.module;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import zombie.client.module.impl.combat.FakePlayer;
import zombie.client.module.impl.combat.PvpStats;
import zombie.client.module.impl.combat.Velocity;
import zombie.client.module.impl.misc.AntiAFK;
import zombie.client.module.impl.misc.Notifications;
import zombie.client.module.impl.movement.AutoSprint;

/**
 * Реестр всех модулей клиента.
 */
public final class Modules {

    private static final Modules INSTANCE = new Modules();

    private final List<Module> modules = new ArrayList<>();

    private Modules() {
    }

    public static Modules get() {
        return INSTANCE;
    }

    /**
     * Создаёт (регистрирует) все модули клиента. Вызывается один раз при инициализации.
     */
    public void create() {
        // movement
        new AutoSprint();

        // combat
        new Velocity();
        new FakePlayer();
        new PvpStats();

        // misc
        new AntiAFK();
        new Notifications();
    }

    void register(Module module) {
        modules.add(module);
    }

    public List<Module> all() {
        return Collections.unmodifiableList(modules);
    }

    public Module byName(String name) {
        if (name == null) {
            return null;
        }
        for (Module module : modules) {
            if (module.getName().equalsIgnoreCase(name)) {
                return module;
            }
        }
        return null;
    }

    public void onTick(MinecraftClient client) {
        for (Module module : modules) {
            if (module.isEnabled()) {
                module.onTick(client);
            }
        }
    }
}
