// Shared by the menu scene, the plain menu backdrop and the loading splash: noise, the abstract backdrop of light
// and the final grade. Prepended to every menu shader by MenuShaders (after the #version line).

uniform vec2 uRes;
uniform float uTime;
uniform vec3 uAccent;      // sRGB
uniform vec3 uAccent2;     // sRGB
uniform vec2 uLight;       // centre of the glow, ndc (x scaled by the aspect)
uniform float uGlow;       // strength of the glow
uniform float uFade;       // 0 black .. 1 the room fully lit
uniform vec2 uDrift;       // parallax offset of the room (ndc)
uniform float uSmoke;      // smoke amount (1 = default)
uniform float uShafts;     // light shaft strength (1 = default)

const float FAR = 1.0e5;

float saturate1(float v) { return clamp(v, 0.0, 1.0); }

vec3 lin(vec3 c) { return pow(max(c, vec3(0.0)), vec3(2.2)); }

float hash12(vec2 p) {
    vec3 p3 = fract(vec3(p.x, p.y, p.x) * 0.1031);
    p3 += vec3(dot(p3, vec3(p3.y, p3.z, p3.x) + 33.33));
    return fract((p3.x + p3.y) * p3.z);
}

float hash13(vec3 p) {
    vec3 p3 = fract(p * 0.1031);
    p3 += vec3(dot(p3, vec3(p3.z, p3.y, p3.x) + 31.32));
    return fract((p3.x + p3.y) * p3.z);
}

float vnoise2(vec2 p) {
    vec2 i = floor(p);
    vec2 f = fract(p);
    vec2 u = f * f * (vec2(3.0) - 2.0 * f);
    float a = hash12(i);
    float b = hash12(i + vec2(1.0, 0.0));
    float c = hash12(i + vec2(0.0, 1.0));
    float d = hash12(i + vec2(1.0, 1.0));
    return mix(mix(a, b, u.x), mix(c, d, u.x), u.y);
}

float vnoise3(vec3 p) {
    vec3 i = floor(p);
    vec3 f = fract(p);
    vec3 u = f * f * (vec3(3.0) - 2.0 * f);
    float a = mix(hash13(i), hash13(i + vec3(1.0, 0.0, 0.0)), u.x);
    float b = mix(hash13(i + vec3(0.0, 1.0, 0.0)), hash13(i + vec3(1.0, 1.0, 0.0)), u.x);
    float c = mix(hash13(i + vec3(0.0, 0.0, 1.0)), hash13(i + vec3(1.0, 0.0, 1.0)), u.x);
    float d = mix(hash13(i + vec3(0.0, 1.0, 1.0)), hash13(i + vec3(1.0, 1.0, 1.0)), u.x);
    return mix(mix(a, b, u.y), mix(c, d, u.y), u.z);
}

float fbm4(vec2 p) {
    float s = 0.0;
    float a = 0.5;
    for (int i = 0; i < 4; i++) {
        s += a * vnoise2(p);
        p = vec2(p.x * 1.62 - p.y * 1.18, p.x * 1.18 + p.y * 1.62) + vec2(3.1, 1.7);
        a *= 0.5;
    }
    return s;
}

// the backdrop: no place, only light. A deep ink ground under a soft haze: slow, smooth clouds of light in the
// colours of the theme (domain warped noise, never lines), a few large glows that breathe, faint beams from the upper
// right and a handful of out-of-focus motes. Everything moves slowly. The side of the buttons sinks into a soft shade.
// uSmoke scales the haze and the glows, uShafts the beams.

// smooth density of the haze, 0..1
float haze2(vec2 p, float t) {
    vec2 w = vec2(fbm4(p * 0.7 + vec2(t * 0.018, -t * 0.011)), fbm4(p * 0.7 + vec2(5.2 - t * 0.014, 1.3 + t * 0.009)));
    float f = fbm4(p * 0.45 + w * 1.25 + vec2(t * 0.006, 0.0));
    return smoothstep(0.28, 0.82, f);
}

vec3 room(vec2 ndc, float aspect, float t, vec3 acc, vec3 acc2) {
    vec2 uv = vec2(ndc.x / aspect, ndc.y);
    vec2 p = ndc + uDrift * 0.6;
    float amount = clamp(uSmoke, 0.0, 2.0);
    vec3 ink = vec3(0.0055, 0.006, 0.009);
    vec3 col = ink;
    vec3 a = mix(acc, vec3(0.62, 0.66, 0.74), 0.35);
    vec3 b = mix(acc2, vec3(0.62, 0.66, 0.74), 0.35);

    // big glows that breathe, slowly wandering
    for (int i = 0; i < 3; i++) {
        float fi = float(i);
        vec2 c = vec2(sin(t * (0.031 + fi * 0.011) + fi * 2.1) * 0.9 * aspect, cos(t * (0.027 + fi * 0.009) + fi * 1.7) * 0.6);
        c += vec2(0.35 * aspect, 0.0);
        vec2 d = (p - c) * vec2(0.7, 1.0);
        float g = exp(-dot(d, d) * (1.2 + fi * 0.5));
        col += mix(a, b, fi * 0.5) * g * (0.026 + 0.008 * sin(t * 0.21 + fi)) * amount;
    }

    // the haze: a near layer and a far, larger and dimmer one, lit more on the right
    float h1 = haze2(p * vec2(0.8, 1.0) + vec2(1.7, 0.0), t);
    float h2 = haze2(p * vec2(0.45, 0.55) + vec2(-3.1, 2.4), t * 0.7 + 40.0);
    float side = smoothstep(-1.2, 0.6, p.x / aspect * 1.1 - p.y * 0.25);
    vec3 tone = mix(a, b, smoothstep(-0.8, 0.8, p.y + 0.3 * sin(t * 0.04 + p.x * 0.7)));
    col += tone * (h1 * h1 * 0.085 + h2 * 0.04) * (0.35 + 0.65 * side) * amount;

    // faint beams from the upper right, slowly sweeping, softened by the haze
    vec2 o = vec2(1.15 * aspect, 1.25);
    vec2 d = ndc - o;
    float ang = atan(d.y, d.x);
    float r = length(d);
    float rays = vnoise2(vec2(ang * 5.0, t * 0.03)) * 0.6 + vnoise2(vec2(ang * 11.0 + 3.0, t * 0.05)) * 0.4;
    rays = smoothstep(0.4, 1.0, rays);
    float fan = smoothstep(-1.2, -2.3, ang) * smoothstep(-3.0, -2.35, ang);
    col += mix(vec3(0.9, 0.93, 1.0), a, 0.4) * rays * fan * exp(-r * 0.8) * (0.012 + 0.02 * h1) * uShafts;

    // motes: few, large, out of focus, drifting up
    float motes = 0.0;
    for (int layer = 0; layer < 2; layer++) {
        float fl = float(layer);
        float cell = layer == 0 ? 0.22 : 0.13;
        vec2 gp = vec2(uv.x * aspect + fl * 3.7 + sin(t * 0.05 + fl) * 0.05, uv.y - t * (0.012 + 0.008 * fl)) / cell;
        vec2 id = floor(gp);
        vec2 f = fract(gp);
        float h = hash12(id + vec2(fl * 17.0, 3.0));
        if (h > 0.84) {
            vec2 c = vec2(hash12(id + vec2(3.1, 9.2)), hash12(id + vec2(7.7, 1.3))) * 0.6 + vec2(0.2);
            c += 0.1 * vec2(sin(t * 0.2 + h * 20.0), cos(t * 0.17 + h * 13.0));
            float size = (layer == 0 ? 0.11 : 0.06) * (0.6 + 0.4 * hash12(id + vec2(1.7, 4.4)));
            float l = length(f - c) / (size / cell);
            float disc = exp(-l * l * 2.2);
            float tw = 0.5 + 0.5 * sin(t * (0.4 + h) + h * 40.0);
            motes += disc * tw * (layer == 0 ? 1.0 : 0.6);
        }
    }
    col += mix(a, vec3(1.0), 0.5) * motes * 0.006 * amount;

    // a soft glow of the accent where the subject stands
    vec2 g = (ndc - uLight) * vec2(0.8, 1.0);
    float gl = exp(-dot(g, g) * 0.9) * uGlow;
    col += mix(acc, acc2, 0.35) * gl * 0.045;

    // the side of the buttons sinks into a deep, soft shade; a gentle vignette all round
    float left = smoothstep(0.3, -0.95, uv.x);
    col *= 1.0 - 0.72 * left * left * (3.0 - 2.0 * left);
    col *= 1.0 - 0.45 * saturate1(dot(uv, uv) * 0.5);
    return col * uFade;
}

// filmic curve, display gamma and a whisper of grain against banding
vec3 grade(vec3 col, vec2 uv) {
    col = max(col, vec3(0.0));
    col = (col * (2.51 * col + vec3(0.03))) / (col * (2.43 * col + vec3(0.59)) + vec3(0.14));
    col = pow(clamp(col, 0.0, 1.0), vec3(1.0 / 2.2));
    vec2 gp = floor(uv * uRes * 0.5);
    float seed = floor(uTime * 12.0);
    float grain = (hash12(gp + vec2(seed * 13.1, 0.0)) + hash12(gp * 1.37 + vec2(0.0, seed * 7.7))) * 0.5 - 0.5;
    // the grain lives in the shadows and mids, where it hides banding; bright parts stay clean
    float lum = dot(col, vec3(0.299, 0.587, 0.114));
    return clamp(col + vec3(grain * 0.022 * (1.0 - lum * 0.8)), 0.0, 1.0);
}
