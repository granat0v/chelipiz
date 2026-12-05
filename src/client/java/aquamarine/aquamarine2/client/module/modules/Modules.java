package aquamarine.aquamarine2.client.module.modules;

import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.Module.Category;
import aquamarine.aquamarine2.client.settings.BooleanSetting;
import aquamarine.aquamarine2.client.settings.DoubleSetting;
import aquamarine.aquamarine2.client.settings.ModeSetting;

import java.util.List;

/** Concrete module definitions grouped by feature area. */
public final class Modules {
    private Modules() {
    }

    // ------------------------------------------------------------------ combat

    public static final class KillAura extends Module {
        public final DoubleSetting range = register(new DoubleSetting("Range", "Attack range", 3.2, 1.0, 6.0, 0.1));
        public final DoubleSetting cps = register(new DoubleSetting("CPS", "Clicks per second", 9, 1, 20, 1));
        public final ModeSetting priority = register(new ModeSetting("Priority", "Target selection",
            "Distance", List.of("Distance", "Health", "Angle")));
        public final BooleanSetting players = register(new BooleanSetting("Players", "Target players", true));
        public final BooleanSetting mobs = register(new BooleanSetting("Mobs", "Target mobs", false));
        public final BooleanSetting rotate = register(new BooleanSetting("Rotate", "Silent rotations", true));

        public KillAura() {
            super("killaura", "Kill Aura", "Attacks nearby targets automatically", Category.COMBAT);
        }
    }

    public static final class Velocity extends Module {
        public final DoubleSetting horizontal = register(new DoubleSetting("Horizontal", "Horizontal velocity", 0, 0, 100, 1));
        public final DoubleSetting vertical = register(new DoubleSetting("Vertical", "Vertical velocity", 0, 0, 100, 1));
        public final BooleanSetting onlyCombat = register(new BooleanSetting("Only in combat", "Reduce only after hits", false));

        public Velocity() {
            super("velocity", "Velocity", "Reduces incoming knockback", Category.COMBAT);
        }
    }

    public static final class AutoClicker extends Module {
        public final DoubleSetting minCps = register(new DoubleSetting("Min CPS", "Minimum clicks", 8, 1, 20, 1));
        public final DoubleSetting maxCps = register(new DoubleSetting("Max CPS", "Maximum clicks", 12, 1, 20, 1));
        public final BooleanSetting weaponsOnly = register(new BooleanSetting("Weapons only", "Only with a weapon", true));

        public AutoClicker() {
            super("autoclicker", "Auto Clicker", "Clicks for you while holding attack", Category.COMBAT);
        }
    }

    public static final class Criticals extends Module {
        public final ModeSetting mode = register(new ModeSetting("Mode", "How to trigger crits",
            "Packet", List.of("Packet", "Jump", "Mini jump")));

        public Criticals() {
            super("criticals", "Criticals", "Makes every hit a critical hit", Category.COMBAT);
        }
    }

    public static final class Reach extends Module {
        public final DoubleSetting distance = register(new DoubleSetting("Distance", "Extra reach", 3.0, 3.0, 6.0, 0.1));

        public Reach() {
            super("reach", "Reach", "Increases attack distance", Category.COMBAT);
        }
    }

    // ------------------------------------------------------------------ movement

    public static final class Sprint extends Module {
        public final BooleanSetting omni = register(new BooleanSetting("Omni", "Sprint in every direction", true));
        public final BooleanSetting hunger = register(new BooleanSetting("Hunger check", "Respect hunger level", true));

        public Sprint() {
            super("sprint", "Sprint", "Keeps you sprinting automatically", Category.MOVEMENT);
        }
    }

    public static final class Speed extends Module {
        public final ModeSetting mode = register(new ModeSetting("Mode", "Movement profile",
            "Strafe", List.of("Strafe", "BHop", "Vanilla")));
        public final DoubleSetting multiplier = register(new DoubleSetting("Multiplier", "Speed multiplier", 1.3, 1.0, 3.0, 0.05));

        public Speed() {
            super("speed", "Speed", "Increases movement speed", Category.MOVEMENT);
        }
    }

    public static final class Flight extends Module {
        public final ModeSetting mode = register(new ModeSetting("Mode", "Flight style",
            "Vanilla", List.of("Vanilla", "Glide", "Creative")));
        public final DoubleSetting speed = register(new DoubleSetting("Speed", "Fly speed", 1.0, 0.2, 5.0, 0.1));

        public Flight() {
            super("flight", "Flight", "Lets you fly", Category.MOVEMENT);
        }
    }

    public static final class NoSlow extends Module {
        public final BooleanSetting sprint = register(new BooleanSetting("Sprint", "Ignore sprint slowdown", true));
        public final BooleanSetting items = register(new BooleanSetting("Items", "Ignore item slowdown", true));

        public NoSlow() {
            super("noslow", "No Slow", "Removes item and sneak slowdown", Category.MOVEMENT);
        }
    }

    public static final class Step extends Module {
        public final DoubleSetting height = register(new DoubleSetting("Height", "Auto-step height", 1.0, 0.6, 2.5, 0.1));

        public Step() {
            super("step", "Step", "Walk up blocks without jumping", Category.MOVEMENT);
        }
    }

    // ------------------------------------------------------------------ render

    public static final class Fullbright extends Module {
        public final ModeSetting mode = register(new ModeSetting("Mode", "Brightness source",
            "Gamma", List.of("Gamma", "Night vision")));

        public Fullbright() {
            super("fullbright", "Fullbright", "See in the dark", Category.RENDER);
        }
    }

    public static final class NoRender extends Module {
        public final BooleanSetting hurtCamera = register(new BooleanSetting("Hurt camera", "Hide damage shake", true));
        public final BooleanSetting explosion = register(new BooleanSetting("Explosions", "Hide explosion particles", false));
        public final BooleanSetting fog = register(new BooleanSetting("Fog", "Disable fog", false));
        public final BooleanSetting pumpkin = register(new BooleanSetting("Pumpkins", "Hide pumpkin overlay", true));

        public NoRender() {
            super("norender", "No Render", "Hides distracting visual effects", Category.RENDER);
        }
    }

    public static final class ESP extends Module {
        public final ModeSetting mode = register(new ModeSetting("Style", "Box style",
            "Outline", List.of("Outline", "Filled", "Corners")));
        public final BooleanSetting players = register(new BooleanSetting("Players", "Show players", true));
        public final BooleanSetting mobs = register(new BooleanSetting("Mobs", "Show mobs", false));
        public final DoubleSetting width = register(new DoubleSetting("Width", "Line width", 1.5, 0.5, 4.0, 0.5));

        public ESP() {
            super("esp", "ESP", "Highlights entities through walls", Category.RENDER);
        }
    }

    public static final class Tracers extends Module {
        public final DoubleSetting width = register(new DoubleSetting("Width", "Line width", 1.0, 0.5, 3.0, 0.5));
        public final BooleanSetting distance = register(new BooleanSetting("Distance", "Show distance", true));

        public Tracers() {
            super("tracers", "Tracers", "Lines pointing at entities", Category.RENDER);
        }
    }

    public static final class Chams extends Module {
        public final BooleanSetting players = register(new BooleanSetting("Players", "Players through walls", true));
        public final BooleanSetting mobs = register(new BooleanSetting("Mobs", "Mobs through walls", false));

        public Chams() {
            super("chams", "Chams", "See entities through walls", Category.RENDER);
        }
    }

    // ------------------------------------------------------------------ player

    public static final class AutoTool extends Module {
        public final BooleanSetting swapBack = register(new BooleanSetting("Swap back", "Return to previous tool", true));

        public AutoTool() {
            super("autotool", "Auto Tool", "Picks the best tool for the block", Category.PLAYER);
        }
    }

    public static final class FastPlace extends Module {
        public final DoubleSetting delay = register(new DoubleSetting("Delay", "Ticks between placements", 0, 0, 4, 1));

        public FastPlace() {
            super("fastplace", "Fast Place", "Removes placement delay", Category.PLAYER);
        }
    }

    public static final class NoFall extends Module {
        public final ModeSetting mode = register(new ModeSetting("Mode", "Fall handling",
            "Packet", List.of("Packet", "Bucket", "Clutch")));

        public NoFall() {
            super("nofall", "No Fall", "Prevents fall damage", Category.PLAYER);
        }
    }

    public static final class AutoEat extends Module {
        public final DoubleSetting hunger = register(new DoubleSetting("Hunger", "Eat below", 14, 1, 19, 1));
        public final BooleanSetting golden = register(new BooleanSetting("Golden food", "Prefer golden food", false));

        public AutoEat() {
            super("autoeat", "Auto Eat", "Eats automatically when hungry", Category.PLAYER);
        }
    }

    // ------------------------------------------------------------------ world

    public static final class XRay extends Module {
        public final BooleanSetting ores = register(new BooleanSetting("Ores", "Show ores", true));
        public final BooleanSetting chests = register(new BooleanSetting("Chests", "Show chests", true));

        public XRay() {
            super("xray", "X-Ray", "Only valuable blocks are visible", Category.WORLD);
        }
    }

    public static final class Nuker extends Module {
        public final DoubleSetting radius = register(new DoubleSetting("Radius", "Break radius", 3.0, 1.0, 6.0, 0.5));

        public Nuker() {
            super("nuker", "Nuker", "Breaks blocks around you", Category.WORLD);
        }
    }

    public static final class Scaffold extends Module {
        public final BooleanSetting tower = register(new BooleanSetting("Tower", "Jump tower", true));
        public final ModeSetting rotation = register(new ModeSetting("Rotations", "Look behavior",
            "Silent", List.of("Silent", "Visible", "Off")));

        public Scaffold() {
            super("scaffold", "Scaffold", "Places blocks under your feet", Category.WORLD);
        }
    }

    // ------------------------------------------------------------------ misc

    public static final class Timer extends Module {
        public final DoubleSetting speed = register(new DoubleSetting("Speed", "Game speed", 1.0, 0.5, 3.0, 0.1));

        public Timer() {
            super("timer", "Timer", "Changes the game tick speed", Category.MISC);
        }
    }

    public static final class MiddleClick extends Module {
        public final BooleanSetting friend = register(new BooleanSetting("Friend", "Middle-click friends", true));

        public MiddleClick() {
            super("middleclick", "Middle Click", "Friend or pearl with middle mouse", Category.MISC);
        }
    }

    public static final class AutoRespawn extends Module {
        public final BooleanSetting delay = register(new BooleanSetting("Instant", "Skip death screen", true));

        public AutoRespawn() {
            super("autorespawn", "Auto Respawn", "Respawns immediately", Category.MISC);
        }
    }

    public static final class ChatSuffix extends Module {
        public final ModeSetting style = register(new ModeSetting("Style", "Suffix style",
            "Minimal", List.of("Minimal", "Full")));

        public ChatSuffix() {
            super("chatsuffix", "Chat Suffix", "Adds a client tag to chat", Category.MISC);
        }
    }

    // ------------------------------------------------------------------ client

    public static final class HUDModule extends Module {
        public final BooleanSetting watermark = register(new BooleanSetting("Watermark", "Show client name", true));
        public final BooleanSetting fps = register(new BooleanSetting("FPS", "Show animated FPS counter", true));
        public final BooleanSetting info = register(new BooleanSetting("Info corner", "Server, ping and coordinates", true));
        public final BooleanSetting scoreboard = register(new BooleanSetting("Scoreboard", "Custom sidebar", true));
        public final BooleanSetting notifications = register(new BooleanSetting("Notifications", "Show notifications", true));
        public final BooleanSetting blurBehindHud = register(new BooleanSetting("Glass HUD", "Soft shadow islands", true));

        public HUDModule() {
            super("hud", "HUD", "Toggle heads-up display elements", Category.CLIENT);
        }
    }

    public static final class ClickGuiModule extends Module {
        public final BooleanSetting blur = register(new BooleanSetting("Blur", "Blur the world behind the GUI", true));
        public final BooleanSetting waves = register(new BooleanSetting("Neon waves", "Animated border waves", true));
        public final BooleanSetting sounds = register(new BooleanSetting("Sounds", "Interface click sounds", true));

        public ClickGuiModule() {
            super("clickgui", "Click GUI", "Interface behavior", Category.CLIENT);
        }
    }

}
