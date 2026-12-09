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

// the room is a photograph of a dusty attic (cover-fitted, drifting a little with the cursor); over it the light of
// the window moves: soft shafts that breathe like clouds passing, a milky haze and a few motes of dust in the beams
uniform sampler2D uRoomTex;   // 1376 x 768, mipmapped, top row first
const vec2 ROOM_SIZE = vec2(1376.0, 768.0);
const vec2 ROOM_WINDOW = vec2(0.835, 0.27);   // top-down uv of the window in the photo

vec2 roomUv(vec2 ndc, float aspect) {
    float ia = ROOM_SIZE.x / ROOM_SIZE.y;
    vec2 sc = aspect > ia ? vec2(1.0, ia / aspect) : vec2(aspect / ia, 1.0);
    vec2 uv = vec2(ndc.x / aspect, -ndc.y) * 0.5 * sc / 1.07 + vec2(0.5);
    return uv + vec2(uDrift.x, -uDrift.y) * 0.35;
}

vec3 room(vec2 ndc, float aspect, float t, vec3 acc, vec3 acc2) {
    vec2 uv = roomUv(ndc, aspect);
    vec3 base = lin(texture(uRoomTex, uv).rgb);
    vec3 soft = lin(textureLod(uRoomTex, uv, 3.0).rgb);
    vec3 wide = lin(textureLod(uRoomTex, uv, 5.0).rgb);
    float hazeAmt = clamp(uSmoke, 0.0, 2.0);
    // a dreamy softness: the picture melts into its own blur, the bright parts bloom
    vec3 col = mix(base, soft, 0.28 * hazeAmt);
    col += wide * wide * 1.6 * hazeAmt + soft * 0.05 * hazeAmt;
    col *= 0.62;

    // shafts from the window, in the space of the photo so they stay on it
    float ia = ROOM_SIZE.x / ROOM_SIZE.y;
    vec2 d = (uv - ROOM_WINDOW) * vec2(ia, 1.0);
    float dist = length(d);
    vec2 dir = normalize(vec2(-0.78, 0.62));
    float along = dot(d, dir);
    float ang = atan(d.y, d.x) - atan(dir.y, dir.x);
    float n = vnoise2(vec2(ang * 9.0, t * 0.05)) * 0.6 + vnoise2(vec2(ang * 23.0 + 4.0, t * 0.085)) * 0.4;
    float beams = smoothstep(0.35, 0.85, n);
    float fan = smoothstep(0.42, 0.06, abs(ang)) * smoothstep(0.0, 0.18, along);
    float breathe = 0.72 + 0.28 * vnoise2(vec2(t * 0.07, 2.3));
    float shaft = beams * fan * exp(-dist * 1.1) * breathe * uShafts;
    vec3 warm = lin(vec3(1.0, 0.9, 0.76));
    // haze drifting through the light
    float drift = fbm4(vec2(uv.x * 3.0 - t * 0.012, uv.y * 4.0 + t * 0.006));
    col += warm * shaft * (0.05 + 0.1 * drift);
    col += warm * fan * exp(-dist * 1.6) * smoothstep(0.35, 0.8, drift) * 0.025 * hazeAmt * breathe;

    // dust: few, small, only really visible in the light
    float dust = 0.0;
    for (int layer = 0; layer < 2; layer++) {
        float fl = float(layer);
        float cell = layer == 0 ? 0.06 : 0.035;
        vec2 gp = vec2(uv.x * ia + fl * 3.7 + sin(t * 0.11 + fl) * 0.02, uv.y - t * (0.006 + 0.004 * fl)) / cell;
        vec2 id = floor(gp);
        vec2 f = fract(gp);
        float h = hash12(id + vec2(fl * 17.0, 3.0));
        if (h > 0.86) {
            vec2 c = vec2(hash12(id + vec2(3.1, 9.2)), hash12(id + vec2(7.7, 1.3))) * 0.7 + vec2(0.15);
            c += 0.12 * vec2(sin(t * 0.3 + h * 20.0), cos(t * 0.23 + h * 13.0));
            vec2 dv = (f - c) * cell;
            float size = 0.0009 + 0.0014 * hash12(id + vec2(1.7, 4.4));
            float tw = 0.5 + 0.5 * sin(t * (0.7 + h * 1.5) + h * 40.0);
            dust += exp(-dot(dv, dv) / (size * size)) * tw * (layer == 0 ? 1.0 : 0.55);
        }
    }
    col += warm * dust * (0.01 + fan * exp(-dist * 1.2) * 0.5);

    // a faint glow of the accent where the subject stands
    vec2 g = (ndc - uLight) * vec2(0.85, 1.0);
    float gl = exp(-dot(g, g) * 1.2) * uGlow;
    col += mix(acc, acc2, 0.35) * gl * 0.02;

    // the left side, where the menu is, sinks into the shade; a soft vignette all round
    float left = smoothstep(0.1, -1.0, ndc.x / aspect);
    col *= 1.0 - 0.38 * left;
    vec2 v = vec2(ndc.x / aspect, ndc.y);
    col *= 1.0 - 0.45 * saturate1(dot(v, v) * 0.5);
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
