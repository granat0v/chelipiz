package aquamarine.aquamarine2.client.dev;

import aquamarine.aquamarine2.client.combat.TotemPops;
import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.ModuleManager;
import aquamarine.aquamarine2.client.module.impl.combat.FakePlayer;
import aquamarine.aquamarine2.client.module.impl.combat.fake.FakePlayerEntity;
import aquamarine.aquamarine2.client.module.impl.visual.KillEffect;
import aquamarine.aquamarine2.client.module.setting.Setting;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Items;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Developer benchmark of the visual modules (only with {@code -Daquamarine2.bench=true}).
 *
 * <p>Once in a world it builds a fixed scene (a FakePlayer in front, the player circling it, hits, jumps, kills and
 * totem pops on a timer), then turns the visual modules on one at a time, mode by mode, and records the frame time and
 * the time of every render pass ({@link FxProfiler}). A plain baseline is measured between the cases so drift can be
 * subtracted. Results go to {@code config/aquamarine2/bench.tsv}; the saved module state is restored and the game
 * closes. {@code -Daquamarine2.bench.only=TargetESP,ESP} limits the run to some modules.
 */
public final class FxBench {
    private static final Logger LOG = LoggerFactory.getLogger("aquamarine2/bench");
    private static final int WARM = Integer.getInteger("aquamarine2.bench.warm", 6);
    private static final int FRAMES = Integer.getInteger("aquamarine2.bench.frames", 12);

    private record Case(String label, String module, Map<String, JsonElement> settings) {
    }

    private static final List<Case> CASES = new ArrayList<>();
    private static final List<String> RESULTS = new ArrayList<>();
    private static int stage = -1; // -1 waiting, 0 running, 1 done
    private static int waitTicks;
    private static int ticks;
    private static int index;
    private static int frame;
    private static long lastFrame;
    private static long[] samples;
    private static JsonObject saved;
    private static double centerX;
    private static double centerY;
    private static double centerZ;
    private static int savedSlot;

    private FxBench() {
    }

    // ------------------------------------------------------------------ cases

    private static void add(String module, Object... kv) {
        Map<String, JsonElement> settings = new LinkedHashMap<>();
        StringBuilder label = new StringBuilder(module);
        for (int i = 0; i + 1 < kv.length; i += 2) {
            String key = (String) kv[i];
            Object value = kv[i + 1];
            JsonElement element;
            if (value instanceof String[] multi) {
                JsonArray array = new JsonArray();
                for (String s : multi) {
                    array.add(s);
                }
                element = array;
                label.append(' ').append(key).append('=').append(String.join("+", multi));
            } else {
                element = JsonParser.parseString(value instanceof String s ? "\"" + s + "\"" : String.valueOf(value));
                label.append(' ').append(key).append('=').append(value);
            }
            settings.put(key, element);
        }
        CASES.add(new Case(label.toString(), module, settings));
    }

    private static void buildCases() {
        for (String m : new String[]{"Ring", "Ghosts", "Spirits", "Scan", "Lightning", "Swords", "Fireflies", "Crystals", "Chains"}) {
            add("TargetESP", "Mode", m);
        }
        for (String s : new String[]{"Plain", "Hologram", "Aurora", "Space"}) {
            add("ESP", "Types", new String[]{"Box"}, "Box style", s);
        }
        add("ESP", "Types", new String[]{"Model"});
        for (String m : new String[]{"Glass", "Glow", "Crystals", "Galaxy", "Chrome", "Circuit", "Thermal"}) {
            add("Chams", "Mode", m);
        }
        for (String m : new String[]{"Gradient", "Glow", "Flame", "Glass", "Crystals", "Hologram", "Smoke"}) {
            add("HandChams", "Mode", m);
        }
        add("HandChams", "Mode", "Glow", "Quality", "High");
        add("Crosshair");
        add("DamageNumbers");
        for (String m : new String[]{"Lightning", "Souls", "Shockwave", "Sakura", "Cubes", "Harakiri", "Hologram", "Crucify"}) {
            add("KillEffect", "Effect", m, "Targets", "Everything");
        }
        add("TotemPops");
        add("Trajectories");
        for (String t : new String[]{"Stars", "Hearts", "Sparks", "Orbs", "Snowflakes", "Embers", "Petals", "Shards",
                "Bubbles", "Lightning", "Crosses"}) {
            add("Particles", "Types", new String[]{t}, "Triggers", new String[]{"Hits", "Walking", "Jumps"});
        }
        add("Particles", "Triggers", new String[]{"In world"}, "World amount", 100);
        add("Particles", "Triggers", new String[]{"Hits"}, "3D rain", true);
        for (String t : new String[]{"Footprints", "Beam", "Bubbles", "Wind", "Path"}) {
            add("Trails", "Types", new String[]{t});
        }
        for (String t : new String[]{"Wave", "Aquarium", "Glow", "Spikes", "Fire", "Light", "Glitch", "Notes", "Pulse"}) {
            add("JumpCircles", "Types", new String[]{t});
        }
        for (String t : new String[]{"Halo", "Nimbus", "Crown", "Jesus", "China hat"}) {
            add("Halo", "Types", new String[]{t}, "Targets", new String[]{"Self", "Players"});
        }
        for (String m : new String[]{"Both", "Outline", "Fill", "Space", "Aurora", "Hologram"}) {
            add("BlockOutline", "Mode", m);
        }
        add("CustomFog");
        add("FullBright");
        for (String q : new String[]{"Low", "Medium", "High", "Ultra"}) {
            add("WetGround", "Quality", q);
        }
        for (String q : new String[]{"Fast", "Normal", "High"}) {
            add("MotionBlur", "Quality", q);
        }
        add("AspectRatio");
        add("FuckTrash");

        String only = System.getProperty("aquamarine2.bench.only", "");
        if (!only.isBlank()) {
            List<String> keep = Arrays.asList(only.split(","));
            CASES.removeIf(c -> !keep.contains(c.module()));
        }
        // a baseline before the first case and after every few cases
        List<Case> withBase = new ArrayList<>();
        for (int i = 0; i < CASES.size(); i++) {
            if (i % 5 == 0) {
                withBase.add(new Case("baseline", null, Map.of()));
            }
            withBase.add(CASES.get(i));
        }
        withBase.add(new Case("baseline", null, Map.of()));
        CASES.clear();
        CASES.addAll(withBase);
    }

    // ------------------------------------------------------------------ hooks

    /** End of every client tick. */
    public static void tick() {
        if (!FxProfiler.ON || stage == 1) {
            return;
        }
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.world == null || mc.player == null) {
            return;
        }
        if (stage == -1) {
            if (++waitTicks == 200) {
                setUp(mc);
            } else if (waitTicks == 260) {
                FakePlayer fake = ModuleManager.get(FakePlayer.class);
                fake.setEnabled(false);
                fake.setEnabled(true);
                stage = 0;
                index = -1;
                next(mc);
            }
            return;
        }
        drive(mc);
    }

    /** Start of every rendered frame. */
    public static void frame() {
        if (!FxProfiler.ON || stage != 0 || samples == null) {
            return;
        }
        long now = System.nanoTime();
        long dt = now - lastFrame;
        lastFrame = now;
        if (frame == WARM) {
            FxProfiler.reset();
        } else if (frame > WARM) {
            samples[frame - WARM - 1] = dt;
        }
        frame++;
        if (frame > WARM + FRAMES) {
            record();
            next(MinecraftClient.getInstance());
        }
    }

    // ------------------------------------------------------------------ scene

    private static void setUp(MinecraftClient mc) {
        buildCases();
        saved = ModuleManager.toJson();
        savedSlot = mc.player.getInventory().getSelectedSlot();
        String[] commands = {"gamemode creative", "time set 6000", "weather clear", "gamerule doDaylightCycle false",
                "gamerule doWeatherCycle false", "kill @e[type=!player]", "tp @s 60 -60 60 0 20"};
        for (String command : commands) {
            mc.player.networkHandler.sendChatCommand(command);
        }
        // only the dummy stays from the non-visual modules
        for (Module module : ModuleManager.all()) {
            if (module.category() == Category.VISUALS || module.category() == Category.COMBAT
                    || module.category() == Category.MOVEMENT || module.category() == Category.PLAYER) {
                module.setEnabled(false);
            }
        }
        JsonObject fake = new JsonObject();
        JsonObject settings = new JsonObject();
        settings.addProperty("Movement", "Stand");
        settings.addProperty("Hit info", false);
        settings.addProperty("Auto heal", true);
        fake.add("settings", settings);
        JsonObject root = new JsonObject();
        root.add("FakePlayer", fake);
        ModuleManager.apply(root);
        LOG.info("Benchmark: {} cases", CASES.size());
    }

    private static void drive(MinecraftClient mc) {
        ticks++;
        FakePlayerEntity dummy = FakePlayer.dummy();
        if (dummy == null) {
            return;
        }
        if (centerX == 0 && centerZ == 0) {
            centerX = dummy.getX();
            centerY = dummy.getY();
            centerZ = dummy.getZ();
        }
        // hits knock the dummy back: keep it in the middle of the circle, in view
        dummy.setVelocity(0, dummy.getVelocity().y, 0);
        dummy.setPosition(centerX, dummy.getY(), centerZ);
        // circle the dummy at 3.2 blocks, looking at it slightly downwards (a block under the crosshair)
        double angle = ticks * 0.035;
        double px = centerX + Math.sin(angle) * 3.2;
        double pz = centerZ - Math.cos(angle) * 3.2;
        mc.player.setPosition(px, mc.player.getY(), pz);
        float yaw = (float) Math.toDegrees(Math.atan2(centerZ - pz, centerX - px)) - 90f;
        mc.player.setYaw(yaw);
        mc.player.setHeadYaw(yaw);
        mc.player.setPitch(22f);
        if (ticks % 30 == 0 && mc.player.isOnGround()) {
            mc.player.jump();
        }
        if (ticks % 12 == 0 && mc.interactionManager != null) {
            mc.interactionManager.attackEntity(mc.player, dummy);
        }
        if (ticks % 100 == 0) {
            dummy.heal();
        }
        Case current = index >= 0 && index < CASES.size() ? CASES.get(index) : null;
        if (current != null && current.module() != null && ticks % 40 == 0) {
            if (current.module().equals("KillEffect")) {
                ModuleManager.get(KillEffect.class).onDeath(dummy, true);
            } else if (current.module().equals("TotemPops")) {
                TotemPops.onPop(dummy);
            }
        }
    }

    private static void next(MinecraftClient mc) {
        Case previous = index >= 0 && index < CASES.size() ? CASES.get(index) : null;
        if (previous != null && previous.module() != null) {
            moduleByName(previous.module()).setEnabled(false);
        }
        index++;
        if (index >= CASES.size()) {
            finish(mc);
            return;
        }
        Case current = CASES.get(index);
        if (current.module() != null) {
            Module module = moduleByName(current.module());
            // defaults first, then the case's settings
            for (Setting<?> setting : module.settings()) {
                if (!(setting instanceof aquamarine.aquamarine2.client.module.setting.BindSetting)) {
                    setting.reset();
                }
            }
            for (Map.Entry<String, JsonElement> e : current.settings().entrySet()) {
                for (Setting<?> setting : module.settings()) {
                    if (setting.name().equals(e.getKey())) {
                        ModuleManager.read(setting, e.getValue());
                    }
                }
            }
            module.setEnabled(true);
            int slot = current.module().equals("Trajectories") ? hotbarSlotOf(mc) : savedSlot;
            mc.player.getInventory().setSelectedSlot(slot);
        }
        samples = new long[FRAMES];
        frame = 0;
        lastFrame = System.nanoTime();
    }

    private static int hotbarSlotOf(MinecraftClient mc) {
        for (int i = 0; i < 9; i++) {
            var stack = mc.player.getInventory().getStack(i);
            if (stack.isOf(Items.ENDER_PEARL) || stack.isOf(Items.BOW) || stack.isOf(Items.SPLASH_POTION)) {
                return i;
            }
        }
        return savedSlot;
    }

    private static Module moduleByName(String name) {
        for (Module module : ModuleManager.all()) {
            if (module.name().equals(name)) {
                return module;
            }
        }
        throw new IllegalArgumentException(name);
    }

    private static void record() {
        Case current = CASES.get(index);
        long[] sorted = samples.clone();
        Arrays.sort(sorted);
        double avg = Arrays.stream(samples).average().orElse(0) / 1e6;
        double median = sorted[sorted.length / 2] / 1e6;
        StringBuilder line = new StringBuilder();
        line.append(current.label()).append('\t').append(String.format(Locale.ROOT, "%.1f\t%.1f", avg, median));
        for (int s = 0; s < FxProfiler.COUNT; s++) {
            line.append('\t').append(String.format(Locale.ROOT, "%.2f", FxProfiler.total(s) / 1e6 / FRAMES));
        }
        for (Map.Entry<String, long[]> lap : FxProfiler.laps().entrySet()) {
            line.append('\t').append(lap.getKey()).append('=')
                    .append(String.format(Locale.ROOT, "%.2f", lap.getValue()[0] / 1e6 / FRAMES));
        }
        for (Map.Entry<String, long[]> c : FxProfiler.counts().entrySet()) {
            line.append('\t').append(c.getKey()).append('#').append(c.getValue()[0] / FRAMES);
        }
        RESULTS.add(line.toString());
        LOG.info("Benchmark {}", line);
    }

    private static void finish(MinecraftClient mc) {
        stage = 1;
        StringBuilder out = new StringBuilder("case\tavg\tmedian");
        for (String name : FxProfiler.NAMES) {
            out.append('\t').append(name);
        }
        out.append('\n');
        for (String line : RESULTS) {
            out.append(line).append('\n');
        }
        Path path = FabricLoader.getInstance().getConfigDir().resolve("aquamarine2").resolve("bench.tsv");
        try {
            Files.writeString(path, out.toString(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            LOG.error("Could not write {}", path, e);
        }
        if (saved != null) {
            ModuleManager.apply(saved);
            ModuleManager.save();
        }
        mc.player.getInventory().setSelectedSlot(savedSlot);
        LOG.info("Benchmark done: {}", path);
        if (!Boolean.getBoolean("aquamarine2.bench.stay")) {
            mc.scheduleStop();
        }
    }
}
