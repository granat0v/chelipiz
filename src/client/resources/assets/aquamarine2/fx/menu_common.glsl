// Shared by the menu scene, the plain menu backdrop and the loading splash: noise, the dark smoky room with its
// light shafts and the final grade. Prepended to every menu shader by MenuShaders (after the #version line).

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

// slow, curling smoke: domain-warped value noise rising through the room, thicker low down
float smokeDensity(vec2 q, float t) {
    q = q * 0.9 + vec2(0.0, -t * 0.03);
    vec2 w = vec2(fbm4(q * 0.8 + vec2(0.0, t * 0.02)), fbm4(q * 0.8 + vec2(5.2, 1.3) - vec2(t * 0.017, 0.0)));
    float n = fbm4(q * 1.45 + w * 1.8 + vec2(t * 0.011, 0.0));
    float wisps = smoothstep(0.38, 0.86, n);
    float low = 0.35 + 0.65 * smoothstep(1.2, -1.0, q.y + t * 0.03);
    return wisps * low;
}

// light falling into the room from above on the left, in soft shafts that move very slowly; x = shafts, y = how
// far from the window (for the falloff)
vec2 lightShafts(vec2 ndc, float aspect, float t) {
    vec2 src = vec2(-0.85 * aspect, 1.75);
    vec2 d = ndc - src;
    float dist = length(d);
    float ang = atan(d.x, -d.y);
    float n = vnoise2(vec2(ang * 7.5, t * 0.045)) * 0.6 + vnoise2(vec2(ang * 17.0 + 3.0, t * 0.07)) * 0.4;
    float beams = smoothstep(0.42, 0.9, n);
    // the whole fan breathes a little, like clouds passing the window
    beams *= 0.75 + 0.25 * vnoise2(vec2(t * 0.08, 1.7));
    // the fan is about 70 degrees wide, aimed at the middle of the screen
    float fan = smoothstep(1.05, 0.25, abs(ang - 0.42));
    return vec2(beams * fan, dist);
}

// the room: dark, a soft glow where the subject stands, smoke lit by the glow and the shafts, dust in the light
vec3 room(vec2 ndc, float aspect, float t, vec3 acc, vec3 acc2) {
    vec2 q = ndc + uDrift;
    vec3 col = lin(vec3(0.011, 0.013, 0.019));
    // cold light pooling low at the bottom
    vec2 b = vec2(q.x * 0.6, q.y + 1.25);
    col += lin(vec3(0.16, 0.2, 0.28)) * 0.05 * exp(-dot(b, b) * 1.4);

    vec2 g = (ndc - uLight) * vec2(0.85, 1.0);
    float gd = dot(g, g);
    float glow = (exp(-gd * 0.75) * 0.6 + exp(-gd * 3.2) * 0.4) * uGlow;
    vec3 glowC = mix(acc, acc2, 0.35);
    col += glowC * glow * 0.075;

    float dens = smokeDensity(q, t) * uSmoke;
    vec2 sh = lightShafts(q, aspect, t);
    float shaft = sh.x * exp(-sh.y * 0.36) * uShafts;
    vec3 shaftC = mix(lin(vec3(0.86, 0.9, 1.0)), acc, 0.18);
    // shafts only show where there is something in the air to catch them
    col += shaftC * shaft * (0.012 + dens * 0.16);
    vec3 smokeC = mix(lin(vec3(0.55, 0.6, 0.7)), acc, 0.12);
    float lit = 0.055 + shaft * 0.55 + glow * 0.45;
    col = mix(col, smokeC * lit + glowC * glow * 0.06, saturate1(dens * 0.62));

    // dust motes drifting through the light
    float dust = 0.0;
    for (int layer = 0; layer < 2; layer++) {
        float fl = float(layer);
        float cell = layer == 0 ? 0.12 : 0.07;
        vec2 gp = vec2(q.x + fl * 3.7 + sin(t * 0.13 + fl) * 0.04, q.y + t * (0.012 + 0.008 * fl)) / cell;
        vec2 id = floor(gp);
        vec2 f = fract(gp);
        float h = hash12(id + vec2(fl * 17.0, 3.0));
        if (h > 0.8) {
            vec2 c = vec2(hash12(id + vec2(3.1, 9.2)), hash12(id + vec2(7.7, 1.3))) * 0.7 + vec2(0.15);
            vec2 dv = (f - c) * cell;
            float size = 0.0018 + 0.003 * hash12(id + vec2(1.7, 4.4));
            float tw = 0.5 + 0.5 * sin(t * (0.9 + h * 2.0) + h * 40.0);
            dust += exp(-dot(dv, dv) / (size * size)) * tw * (layer == 0 ? 1.0 : 0.6);
        }
    }
    col += shaftC * dust * (0.02 + shaft * 0.9 + glow * 0.15);

    // vignette
    vec2 v = vec2(ndc.x / aspect, ndc.y);
    col *= 1.0 - 0.5 * saturate1(dot(v, v) * 0.55);
    return col * uFade;
}

// filmic curve, display gamma and a whisper of grain against banding
vec3 grade(vec3 col, vec2 uv) {
    col = max(col, vec3(0.0));
    col = (col * (2.51 * col + vec3(0.03))) / (col * (2.43 * col + vec3(0.59)) + vec3(0.14));
    col = pow(clamp(col, 0.0, 1.0), vec3(1.0 / 2.2));
    float grain = hash12(uv * uRes + vec2(fract(uTime * 7.0) * 100.0, 0.0)) - 0.5;
    return clamp(col + vec3(grain * 0.011), 0.0, 1.0);
}
