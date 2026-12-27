"""Renders the interface sounds of Aquamarine into src/client/resources/assets/aquamarine2/sounds/ui/*.ogg.

Small wooden and water sounds: a marimba-like bar (a soft mallet on wood: the fundamental with its 4x partial
damped quickly) and a "bloop" (a drop of water: a sine whose pitch rises as it rings). Everything is kept in the
warm middle of the spectrum, with a gentle attack, a low-pass and a short room, so nothing clicks or hisses.

    pip install numpy soundfile
    python art/sounds/make_ui_sounds.py
"""
import os

import numpy as np
import soundfile as sf

RATE = 48000
OUT = os.path.join(os.path.dirname(__file__), "..", "..", "src", "client", "resources", "assets", "aquamarine2",
                   "sounds", "ui")
rng = np.random.default_rng(7)


def buf(seconds):
    return np.zeros(int(RATE * seconds))


def env(n, attack, decay):
    t = np.arange(n) / RATE
    a = np.clip(t / attack, 0, 1)
    a = a * a * (3 - 2 * a)
    return a * np.exp(-t / decay)


def bar(b, at, freq, gain, decay=0.16):
    """A soft mallet on a wooden bar."""
    start = int(at * RATE)
    n = len(b) - start
    t = np.arange(n) / RATE
    tone = np.sin(2 * np.pi * freq * t) * env(n, 0.004, decay)
    tone += 0.22 * np.sin(2 * np.pi * freq * 3.93 * t) * env(n, 0.002, decay * 0.18)
    tone += 0.06 * np.sin(2 * np.pi * freq * 9.2 * t) * env(n, 0.001, decay * 0.06)
    # the mallet: a tiny dull knock
    knock = rng.standard_normal(n) * env(n, 0.0008, 0.004)
    tone += lowpass(knock, 1800) * 0.25
    b[start:] += gain * tone


def bloop(b, at, f0, f1, gain, glide=0.035, decay=0.07):
    """A drop of water: the pitch slides from f0 to f1 while it rings."""
    start = int(at * RATE)
    n = len(b) - start
    t = np.arange(n) / RATE
    k = 1 - np.exp(-t / glide)
    f = f0 + (f1 - f0) * k
    phase = 2 * np.pi * np.cumsum(f) / RATE
    tone = np.sin(phase) + 0.12 * np.sin(2 * phase)
    b[start:] += gain * tone * env(n, 0.003, decay)


def lowpass(x, cutoff):
    a = np.exp(-2 * np.pi * cutoff / RATE)
    y = np.empty_like(x)
    acc = 0.0
    for i, v in enumerate(x):
        acc = (1 - a) * v + a * acc
        y[i] = acc
    return y


def room(x, amount=0.12, length=0.16):
    n = int(RATE * length)
    t = np.arange(n) / RATE
    ir = rng.standard_normal(n) * np.exp(-t / (length * 0.25))
    ir = lowpass(ir, 3000)
    ir /= np.sqrt(np.sum(ir ** 2))
    wet = np.convolve(x, ir)[: len(x)]
    return x + amount * wet


def finish(x, peak):
    x = lowpass(x, 5200)
    x = room(x)
    # fade the very end
    tail = min(len(x), int(0.02 * RATE))
    x[-tail:] *= np.linspace(1, 0, tail)
    x *= peak / max(1e-9, np.max(np.abs(x)))
    return x


def write(name, x):
    os.makedirs(OUT, exist_ok=True)
    sf.write(os.path.join(OUT, name + ".ogg"), x.astype(np.float32), RATE, format="OGG", subtype="VORBIS")


def main():
    # a module switches on: two bars stepping up a fifth, the second with a little drop of water under it
    b = buf(0.42)
    bar(b, 0.0, 587.33, 0.8)
    bar(b, 0.065, 880.0, 0.7)
    bloop(b, 0.065, 620, 880, 0.18)
    write("module_on", finish(b, 0.42))

    # and off: the same bars stepping down, a touch softer and darker
    b = buf(0.42)
    bar(b, 0.0, 698.46, 0.65, decay=0.13)
    bar(b, 0.07, 466.16, 0.75, decay=0.15)
    write("module_off", finish(b, 0.36))

    # a switch: one drop of water, up for on, down for off
    b = buf(0.22)
    bloop(b, 0.0, 520, 820, 0.9)
    bar(b, 0.0, 820, 0.22, decay=0.06)
    write("switch_on", finish(b, 0.34))

    b = buf(0.22)
    bloop(b, 0.0, 700, 470, 0.9, decay=0.06)
    write("switch_off", finish(b, 0.3))

    # a notification: three soft bars like a little doorbell
    b = buf(0.8)
    bar(b, 0.0, 783.99, 0.6, decay=0.25)
    bar(b, 0.09, 987.77, 0.55, decay=0.25)
    bar(b, 0.18, 1174.66, 0.6, decay=0.35)
    write("notify", finish(b, 0.36))


if __name__ == "__main__":
    main()
