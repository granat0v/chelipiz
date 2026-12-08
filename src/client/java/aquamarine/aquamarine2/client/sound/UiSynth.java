package aquamarine.aquamarine2.client.sound;

/**
 * The interface sounds are synthesised here at start-up instead of being shipped as files: short plucks, bells,
 * filtered-noise clicks and air sweeps, mixed into 16-bit mono PCM. Three packs share the same events:
 * <ul>
 *     <li>Soft - rounded sine plucks, quiet and warm;</li>
 *     <li>Glass - bell partials, bright and airy;</li>
 *     <li>Tactile - keyboard-like thocks and clicks with a short body.</li>
 * </ul>
 * Nothing here comes from Minecraft's sound assets.
 */
public final class UiSynth {
    public static final int RATE = 44100;

    private UiSynth() {
    }

    /** One event of the given pack as PCM. */
    public static short[] render(String pack, UiSounds.Sfx sfx) {
        float[] b;
        switch (pack) {
            case "Glass" -> b = glass(sfx);
            case "Tactile" -> b = tactile(sfx);
            default -> b = soft(sfx);
        }
        return finish(b, peak(sfx));
    }

    private static float peak(UiSounds.Sfx sfx) {
        return switch (sfx) {
            case TICK -> 0.26f;
            case CLICK, PAGE -> 0.36f;
            case SWITCH_ON, SWITCH_OFF, UNDO -> 0.42f;
            case OPEN, CLOSE -> 0.4f;
            default -> 0.48f;
        };
    }

    // ------------------------------------------------------------------ packs

    private static float[] soft(UiSounds.Sfx sfx) {
        switch (sfx) {
            case CLICK -> {
                float[] b = buf(0.07);
                tone(b, 0, 2093, 2093, 0.55, 0.0006, 0.010);
                tone(b, 0, 1046, 1046, 0.35, 0.0008, 0.020);
                noise(b, 0, 0.004, 0.12, 9000, 2500, 11);
                return b;
            }
            case TICK -> {
                float[] b = buf(0.035);
                tone(b, 0, 2960, 2960, 0.5, 0.0004, 0.006);
                tone(b, 0, 1480, 1480, 0.3, 0.0005, 0.009);
                return b;
            }
            case SWITCH_ON -> {
                float[] b = buf(0.18);
                tone(b, 0, 1046, 1046, 0.5, 0.0015, 0.045);
                tone(b, 0.038, 1568, 1568, 0.55, 0.0015, 0.07);
                tone(b, 0.038, 3136, 3136, 0.08, 0.0015, 0.03);
                return b;
            }
            case SWITCH_OFF -> {
                float[] b = buf(0.17);
                tone(b, 0, 1568, 1568, 0.45, 0.0015, 0.04);
                tone(b, 0.036, 1046, 1046, 0.5, 0.0015, 0.065);
                return b;
            }
            case MODULE_ON -> {
                float[] b = buf(0.42);
                double[] notes = {659.25, 987.77, 1318.5};
                for (int i = 0; i < notes.length; i++) {
                    tone(b, i * 0.045, notes[i], notes[i], 0.42, 0.002, 0.11 + i * 0.03);
                    tone(b, i * 0.045, notes[i] * 2, notes[i] * 2, 0.07, 0.002, 0.05);
                }
                return b;
            }
            case MODULE_OFF -> {
                float[] b = buf(0.36);
                double[] notes = {1318.5, 987.77, 659.25};
                for (int i = 0; i < notes.length; i++) {
                    tone(b, i * 0.04, notes[i], notes[i], 0.36, 0.002, 0.08 + i * 0.02);
                }
                return b;
            }
            case OPEN -> {
                float[] b = buf(0.5);
                sweep(b, 0, 0.26, 380, 3200, 0.5, 21);
                tone(b, 0.13, 1760, 1760, 0.22, 0.004, 0.22);
                tone(b, 0.13, 2637, 2637, 0.08, 0.004, 0.14);
                return b;
            }
            case CLOSE -> {
                float[] b = buf(0.36);
                sweep(b, 0, 0.22, 2800, 360, 0.45, 23);
                tone(b, 0.07, 784, 523, 0.25, 0.003, 0.1);
                return b;
            }
            case PAGE -> {
                float[] b = buf(0.08);
                tone(b, 0, 1760, 1760, 0.4, 0.0008, 0.018);
                tone(b, 0, 880, 880, 0.35, 0.0008, 0.03);
                return b;
            }
            case NOTIFY -> {
                float[] b = buf(0.8);
                bell(b, 0, 1318.5, 0.5, 0.32);
                bell(b, 0.11, 1760, 0.45, 0.42);
                return b;
            }
            case UNDO -> {
                float[] b = buf(0.14);
                tone(b, 0, 1250, 700, 0.5, 0.002, 0.07);
                return b;
            }
        }
        return buf(0.01);
    }

    private static float[] glass(UiSounds.Sfx sfx) {
        switch (sfx) {
            case CLICK -> {
                float[] b = buf(0.12);
                bell(b, 0, 2637, 0.4, 0.045);
                return b;
            }
            case TICK -> {
                float[] b = buf(0.05);
                bell(b, 0, 3520, 0.35, 0.014);
                return b;
            }
            case SWITCH_ON -> {
                float[] b = buf(0.3);
                bell(b, 0, 1760, 0.4, 0.07);
                bell(b, 0.045, 2637, 0.45, 0.12);
                return b;
            }
            case SWITCH_OFF -> {
                float[] b = buf(0.28);
                bell(b, 0, 2637, 0.38, 0.06);
                bell(b, 0.042, 1760, 0.42, 0.11);
                return b;
            }
            case MODULE_ON -> {
                float[] b = buf(0.7);
                double[] notes = {1046.5, 1568, 2093, 3136};
                for (int i = 0; i < notes.length; i++) {
                    bell(b, i * 0.04, notes[i], 0.32, 0.18 + i * 0.05);
                }
                return b;
            }
            case MODULE_OFF -> {
                float[] b = buf(0.55);
                double[] notes = {2093, 1568, 1046.5};
                for (int i = 0; i < notes.length; i++) {
                    bell(b, i * 0.04, notes[i], 0.3, 0.14 + i * 0.04);
                }
                return b;
            }
            case OPEN -> {
                float[] b = buf(0.8);
                sweep(b, 0, 0.3, 900, 6000, 0.32, 31);
                bell(b, 0.12, 2093, 0.3, 0.3);
                bell(b, 0.18, 3136, 0.22, 0.32);
                return b;
            }
            case CLOSE -> {
                float[] b = buf(0.55);
                sweep(b, 0, 0.25, 5000, 800, 0.3, 33);
                bell(b, 0.06, 1568, 0.26, 0.2);
                return b;
            }
            case PAGE -> {
                float[] b = buf(0.16);
                bell(b, 0, 2349, 0.35, 0.05);
                return b;
            }
            case NOTIFY -> {
                float[] b = buf(1.1);
                bell(b, 0, 1568, 0.42, 0.45);
                bell(b, 0.09, 2349, 0.36, 0.55);
                bell(b, 0.18, 3136, 0.25, 0.5);
                return b;
            }
            case UNDO -> {
                float[] b = buf(0.25);
                bell(b, 0, 2093, 0.35, 0.06);
                bell(b, 0.05, 1397, 0.38, 0.1);
                return b;
            }
        }
        return buf(0.01);
    }

    private static float[] tactile(UiSounds.Sfx sfx) {
        switch (sfx) {
            case CLICK -> {
                float[] b = buf(0.06);
                thock(b, 0, 1.0, 1.0, 41);
                return b;
            }
            case TICK -> {
                float[] b = buf(0.03);
                noise(b, 0, 0.003, 0.45, 7000, 1800, 43);
                return b;
            }
            case SWITCH_ON -> {
                float[] b = buf(0.12);
                thock(b, 0, 1.0, 1.15, 45);
                thock(b, 0.03, 0.55, 1.5, 46);
                return b;
            }
            case SWITCH_OFF -> {
                float[] b = buf(0.12);
                thock(b, 0, 1.0, 0.9, 47);
                thock(b, 0.03, 0.5, 0.75, 48);
                return b;
            }
            case MODULE_ON -> {
                float[] b = buf(0.3);
                thock(b, 0, 1.0, 1.1, 51);
                tone(b, 0.02, 880, 1320, 0.25, 0.003, 0.08);
                return b;
            }
            case MODULE_OFF -> {
                float[] b = buf(0.26);
                thock(b, 0, 1.0, 0.85, 53);
                tone(b, 0.02, 1100, 660, 0.2, 0.003, 0.06);
                return b;
            }
            case OPEN -> {
                float[] b = buf(0.35);
                sweep(b, 0, 0.18, 300, 2400, 0.35, 55);
                thock(b, 0.14, 0.8, 1.2, 56);
                return b;
            }
            case CLOSE -> {
                float[] b = buf(0.3);
                sweep(b, 0, 0.16, 2400, 300, 0.32, 57);
                thock(b, 0.1, 0.8, 0.8, 58);
                return b;
            }
            case PAGE -> {
                float[] b = buf(0.06);
                thock(b, 0, 0.7, 1.3, 59);
                return b;
            }
            case NOTIFY -> {
                float[] b = buf(0.5);
                thock(b, 0, 0.7, 1.2, 61);
                tone(b, 0.015, 1318.5, 1318.5, 0.3, 0.003, 0.12);
                tone(b, 0.1, 1760, 1760, 0.3, 0.003, 0.16);
                return b;
            }
            case UNDO -> {
                float[] b = buf(0.1);
                thock(b, 0, 0.9, 0.8, 63);
                thock(b, 0.04, 0.6, 1.1, 64);
                return b;
            }
        }
        return buf(0.01);
    }

    // ------------------------------------------------------------------ building blocks

    private static float[] buf(double seconds) {
        return new float[(int) Math.ceil(seconds * RATE)];
    }

    /** A sine with an exponential glide from f0 to f1 and an attack/decay envelope. */
    private static void tone(float[] b, double start, double f0, double f1, double amp, double attack, double decay) {
        int s = (int) (start * RATE);
        double phase = 0;
        double glide = Math.max(decay * 2.0, 1.0e-3);
        for (int i = s; i < b.length; i++) {
            double t = (i - s) / (double) RATE;
            double env = (1 - Math.exp(-t / attack)) * Math.exp(-t / decay);
            if (env < 1.0e-4 && t > attack * 4) {
                break;
            }
            double k = Math.min(1.0, t / glide);
            double f = f0 * Math.pow(f1 / f0, k);
            phase += 2 * Math.PI * f / RATE;
            b[i] += (float) (Math.sin(phase) * env * amp);
        }
    }

    /** An inharmonic bell: four partials, the high ones dying first. */
    private static void bell(float[] b, double start, double f, double amp, double decay) {
        double[] ratio = {1.0, 2.76, 5.4, 8.93};
        double[] gain = {1.0, 0.42, 0.22, 0.1};
        double[] life = {1.0, 0.6, 0.35, 0.2};
        for (int p = 0; p < ratio.length; p++) {
            if (f * ratio[p] > RATE * 0.45) {
                continue;
            }
            tone(b, start, f * ratio[p], f * ratio[p], amp * gain[p], 0.0015, decay * life[p]);
        }
    }

    /** A burst of noise through a one-pole high-pass and low-pass, decaying over {@code dur}. */
    private static void noise(float[] b, double start, double dur, double amp, double lowPass, double highPass, long seed) {
        int s = (int) (start * RATE);
        long r = seed * 0x9E3779B97F4A7C15L + 1;
        double lp = 0;
        double hpPrev = 0;
        double hpOut = 0;
        double aL = 1 - Math.exp(-2 * Math.PI * lowPass / RATE);
        double aH = Math.exp(-2 * Math.PI * highPass / RATE);
        int n = (int) (dur * RATE * 6);
        for (int i = 0; i < n && s + i < b.length; i++) {
            r ^= r << 13;
            r ^= r >>> 7;
            r ^= r << 17;
            double w = ((r >>> 11) * 0x1.0p-53) * 2 - 1;
            lp += (w - lp) * aL;
            hpOut = aH * (hpOut + lp - hpPrev);
            hpPrev = lp;
            double t = i / (double) RATE;
            double env = Math.min(1.0, t / 0.0004) * Math.exp(-t / dur);
            b[s + i] += (float) (hpOut * env * amp * 2.2);
        }
    }

    /** Noise through a band-pass whose centre glides from f0 to f1: an air swoosh. */
    private static void sweep(float[] b, double start, double dur, double f0, double f1, double amp, long seed) {
        int s = (int) (start * RATE);
        int n = (int) (dur * RATE);
        long r = seed * 0x9E3779B97F4A7C15L + 7;
        double low = 0;
        double band = 0;
        double q = 0.35;
        for (int i = 0; i < n && s + i < b.length; i++) {
            double t = i / (double) n;
            double fc = f0 * Math.pow(f1 / f0, t);
            double f = 2 * Math.sin(Math.PI * Math.min(fc, RATE * 0.2) / RATE);
            r ^= r << 13;
            r ^= r >>> 7;
            r ^= r << 17;
            double w = ((r >>> 11) * 0x1.0p-53) * 2 - 1;
            low += f * band;
            double high = w - low - q * band;
            band += f * high;
            double env = Math.sin(Math.PI * Math.pow(t, 0.7));
            b[s + i] += (float) (band * env * amp);
        }
    }

    /** A keyboard-like thock: a low body thump plus a bright tick, {@code pitch} scales both. */
    private static void thock(float[] b, double start, double amp, double pitch, long seed) {
        tone(b, start, 210 * pitch, 150 * pitch, 0.55 * amp, 0.0008, 0.018);
        noise(b, start, 0.0035, 0.5 * amp, 6500 * pitch, 900 * pitch, seed);
        tone(b, start, 2400 * pitch, 2400 * pitch, 0.12 * amp, 0.0004, 0.006);
    }

    /** Peak-normalised, faded at the end, as 16-bit samples. */
    private static short[] finish(float[] b, float peak) {
        float max = 1.0e-6f;
        for (float v : b) {
            max = Math.max(max, Math.abs(v));
        }
        float k = peak / max;
        int fade = Math.min(b.length, (int) (0.006 * RATE));
        short[] out = new short[b.length];
        for (int i = 0; i < b.length; i++) {
            float v = b[i] * k;
            int fromEnd = b.length - 1 - i;
            if (fromEnd < fade) {
                v *= fromEnd / (float) fade;
            }
            out[i] = (short) Math.max(-32767, Math.min(32767, Math.round(v * 32767f)));
        }
        return out;
    }
}
