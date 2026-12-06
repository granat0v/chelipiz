package aquamarine.aquamarine2.client.module.impl;

import aquamarine.aquamarine2.client.module.Module;

import java.util.List;

/** Module registry, in the order the cards appear. */
public final class Modules {
    private Modules() {
    }

    public static List<Module> create() {
        return List.of(
                new KillAura(), new Velocity(), new Criticals(), new AutoTotem(),
                new Sprint(), new Speed(), new NoSlow(),
                new Esp(), new Fullbright(), new Crosshair(),
                new AutoTool(), new FastPlace(), new NoFall(),
                new Timer(), new Weather(),
                new ClickGuiModule(), new HudModule(), new InterfaceModule());
    }
}
