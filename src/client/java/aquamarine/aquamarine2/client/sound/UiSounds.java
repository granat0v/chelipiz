package aquamarine.aquamarine2.client.sound;

import org.lwjgl.openal.AL10;
import org.lwjgl.openal.ALC10;
import org.lwjgl.system.MemoryUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.ShortBuffer;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

/**
 * Plays the synthesised interface sounds ({@link UiSynth}) straight through OpenAL, on the device and context the
 * game already opened, with a few sources of our own. Minecraft's master volume applies on its own (it is the
 * listener gain). When the game re-opens its audio device the context changes; the buffers are then rebuilt on the
 * next sound. Without an audio device everything here is a no-op.
 */
public final class UiSounds {
    private static final Logger LOG = LoggerFactory.getLogger("aquamarine2/sounds");
    private static final int SOURCES = 6;

    public enum Sfx { CLICK, TICK, SWITCH_ON, SWITCH_OFF, MODULE_ON, MODULE_OFF, OPEN, CLOSE, PAGE, NOTIFY, UNDO }

    private static final Map<String, EnumMap<Sfx, short[]>> PCM = new HashMap<>();
    private static final Map<String, EnumMap<Sfx, Integer>> BUFFERS = new HashMap<>();
    private static final int[] sources = new int[SOURCES];
    private static int nextSource;
    private static long context;
    private static boolean broken;

    private UiSounds() {
    }

    /** Plays {@code sfx} of {@code pack}; {@code volume} 0..1, {@code pitch} around 1. Render thread only. */
    public static void play(String pack, Sfx sfx, float volume, float pitch) {
        if (broken || volume <= 0.001f) {
            return;
        }
        try {
            long current = ALC10.alcGetCurrentContext();
            if (current == 0L) {
                return;
            }
            if (current != context) {
                // a new device/context: everything we made died with the old one
                context = current;
                BUFFERS.clear();
                for (int i = 0; i < SOURCES; i++) {
                    sources[i] = 0;
                }
            }
            int buffer = buffer(pack, sfx);
            int source = source();
            if (buffer == 0 || source == 0) {
                return;
            }
            AL10.alSourceStop(source);
            AL10.alSourcei(source, AL10.AL_BUFFER, buffer);
            AL10.alSourcei(source, AL10.AL_SOURCE_RELATIVE, AL10.AL_TRUE);
            AL10.alSource3f(source, AL10.AL_POSITION, 0f, 0f, 0f);
            AL10.alSourcef(source, AL10.AL_ROLLOFF_FACTOR, 0f);
            AL10.alSourcef(source, AL10.AL_GAIN, Math.min(1f, volume));
            AL10.alSourcef(source, AL10.AL_PITCH, Math.max(0.5f, Math.min(2f, pitch)));
            AL10.alSourcePlay(source);
            AL10.alGetError();
        } catch (Throwable t) {
            broken = true;
            LOG.warn("Interface sounds are not available", t);
        }
    }

    private static int buffer(String pack, Sfx sfx) {
        EnumMap<Sfx, Integer> map = BUFFERS.computeIfAbsent(pack, p -> new EnumMap<>(Sfx.class));
        Integer id = map.get(sfx);
        if (id != null) {
            return id;
        }
        short[] pcm = PCM.computeIfAbsent(pack, p -> new EnumMap<>(Sfx.class))
                .computeIfAbsent(sfx, s -> UiSynth.render(pack, s));
        AL10.alGetError();
        int buffer = AL10.alGenBuffers();
        ShortBuffer data = MemoryUtil.memAllocShort(pcm.length);
        try {
            data.put(pcm).flip();
            AL10.alBufferData(buffer, AL10.AL_FORMAT_MONO16, data, UiSynth.RATE);
        } finally {
            MemoryUtil.memFree(data);
        }
        if (AL10.alGetError() != AL10.AL_NO_ERROR) {
            return 0;
        }
        map.put(sfx, buffer);
        return buffer;
    }

    /** A free source of ours, or the oldest one when all are busy. */
    private static int source() {
        for (int i = 0; i < SOURCES; i++) {
            int index = (nextSource + i) % SOURCES;
            int s = sources[index];
            if (s == 0) {
                AL10.alGetError();
                s = AL10.alGenSources();
                if (AL10.alGetError() != AL10.AL_NO_ERROR) {
                    continue;
                }
                sources[index] = s;
            }
            if (AL10.alGetSourcei(s, AL10.AL_SOURCE_STATE) != AL10.AL_PLAYING) {
                nextSource = (index + 1) % SOURCES;
                return s;
            }
        }
        int s = sources[nextSource];
        nextSource = (nextSource + 1) % SOURCES;
        return s;
    }
}
