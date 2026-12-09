package aquamarine.aquamarine2.client.sound;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.sound.SoundInstance;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.random.Random;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.EnumMap;
import java.util.Locale;

/**
 * Plays our interface sounds: short .ogg files of our own ({@code assets/aquamarine2/sounds/ui}, rendered by
 * {@code art/sounds/make_ui_sounds.py}: wooden bars and drops of water), through the game's sound engine. Only
 * switching things on and off and notifications have a sound; the other events are silent on purpose. The engine streams on its own thread, owns the audio sources
 * and survives device changes, so a sound can never hang or loop. On top of that every event has a minimum gap and
 * there is a global cap of sounds per second, so code that changes settings in a loop cannot flood the mixer.
 */
public final class UiSounds {
    private static final Logger LOG = LoggerFactory.getLogger("aquamarine2/sounds");

    public enum Sfx { CLICK, TICK, SWITCH_ON, SWITCH_OFF, MODULE_ON, MODULE_OFF, OPEN, CLOSE, PAGE, NOTIFY, UNDO }

    private static final EnumMap<Sfx, Long> LAST = new EnumMap<>(Sfx.class);
    private static final Random RANDOM = Random.create();
    private static final long WINDOW_MS = 1000L;
    private static final int MAX_PER_WINDOW = 14;
    private static final long[] RECENT = new long[MAX_PER_WINDOW];
    private static int recentIndex;
    private static boolean broken;

    private UiSounds() {
    }

    /** Minimum time between two plays of the same event. */
    private static long gap(Sfx sfx) {
        return switch (sfx) {
            case TICK -> 40L;
            case CLICK, SWITCH_ON, SWITCH_OFF -> 45L;
            case MODULE_ON, MODULE_OFF -> 70L;
            default -> 120L;
        };
    }

    /** Whether {@code sfx} has a sound at all. */
    public static boolean audible(Sfx sfx) {
        return switch (sfx) {
            case SWITCH_ON, SWITCH_OFF, MODULE_ON, MODULE_OFF, NOTIFY -> true;
            default -> false;
        };
    }

    /** Plays {@code sfx}; {@code volume} 0..1, {@code pitch} around 1. */
    public static void play(Sfx sfx, float volume, float pitch) {
        if (broken || volume <= 0.001f || !audible(sfx)) {
            return;
        }
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc == null || mc.getSoundManager() == null) {
            return;
        }
        long now = System.currentTimeMillis();
        Long last = LAST.get(sfx);
        if (last != null && now - last < gap(sfx)) {
            return;
        }
        // the oldest of the last MAX sounds must be at least a second old
        if (now - RECENT[recentIndex] < WINDOW_MS) {
            return;
        }
        LAST.put(sfx, now);
        RECENT[recentIndex] = now;
        recentIndex = (recentIndex + 1) % MAX_PER_WINDOW;
        try {
            Identifier id = Identifier.of("aquamarine2", "ui." + sfx.name().toLowerCase(Locale.ROOT));
            mc.getSoundManager().play(new PositionedSoundInstance(id, SoundCategory.MASTER, Math.min(1f, volume),
                    Math.max(0.5f, Math.min(2f, pitch)), RANDOM, false, 0, SoundInstance.AttenuationType.NONE,
                    0.0, 0.0, 0.0, true));
        } catch (Throwable t) {
            broken = true;
            LOG.warn("Interface sounds are not available", t);
        }
    }
}
