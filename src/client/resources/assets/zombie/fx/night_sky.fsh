#version 330 core

// Night sky: stars that twinkle, a faint nebula band and an occasional meteor, added on top of the sky pixels only
// (depth at the far plane), so terrain, clouds and fog stay as they are.
in vec2 vUv;
out vec4 fragColor;

uniform sampler2D uDepth;
uniform mat4 uInvProj;
uniform mat4 uInvView;
uniform float uTime;
uniform float uNight;       // 0 day .. 1 full night, rain and fog already applied
uniform float uStars;       // brightness of the stars
uniform float uDensity;     // 0..1
uniform float uNebula;      // brightness of the nebula, 0 = off
uniform float uMeteors;     // meteors per minute, 0 = off
uniform float uTwinkle;
uniform vec3 uColA;
uniform vec3 uColB;
uniform float uRotation;    // the sky turns with the time of day (radians)

#ifndef LOOP_MAX
#define LOOP_MAX 3
#endif

float hash13(vec3 p) {
    p = fract(p * 0.1031);
    p += dot(p, p.zyx + 31.32);
    return fract((p.x + p.y) * p.z);
}

vec3 hash33(vec3 p) {
    p = vec3(dot(p, vec3(127.1, 311.7, 74.7)), dot(p, vec3(269.5, 183.3, 246.1)), dot(p, vec3(113.5, 271.9, 124.6)));
    return fract(sin(p) * 43758.5453123);
}

float vnoise3(vec3 p) {
    vec3 i = floor(p);
    vec3 f = fract(p);
    f = f * f * (3.0 - 2.0 * f);
    float n000 = hash13(i);
    float n100 = hash13(i + vec3(1, 0, 0));
    float n010 = hash13(i + vec3(0, 1, 0));
    float n110 = hash13(i + vec3(1, 1, 0));
    float n001 = hash13(i + vec3(0, 0, 1));
    float n101 = hash13(i + vec3(1, 0, 1));
    float n011 = hash13(i + vec3(0, 1, 1));
    float n111 = hash13(i + vec3(1, 1, 1));
    return mix(mix(mix(n000, n100, f.x), mix(n010, n110, f.x), f.y),
               mix(mix(n001, n101, f.x), mix(n011, n111, f.x), f.y), f.z);
}

float fbm3(vec3 p, int octaves) {
    float v = 0.0;
    float a = 0.5;
    for (int i = 0; i < 4; i++) {
        if (i >= octaves) break;
        v += a * vnoise3(p);
        p = p * 2.07 + vec3(3.1, 1.7, 5.3);
        a *= 0.5;
    }
    return v;
}

/** One layer of stars: the nearest star of the 3D cell the direction falls into. */
vec3 starLayer(vec3 dir, float scale, float threshold, float sizePx) {
    vec3 p = dir * scale;
    vec3 cell = floor(p);
    float h = hash13(cell);
    if (h < threshold) {
        return vec3(0.0);
    }
    vec3 centre = cell + 0.25 + 0.5 * hash33(cell);
    vec3 sd = normalize(centre);
    float d = length(dir - sd) * scale;
    float k = (h - threshold) / (1.0 - threshold);
    float size = sizePx * (0.6 + 0.8 * k);
    float core = exp(-d * d / (size * size));
    float tw = 1.0 - uTwinkle * 0.6 * (0.5 + 0.5 * sin(uTime * (1.5 + 3.0 * fract(h * 37.0)) + h * 80.0));
    // a few colour temperatures: blue-white, white, warm
    float t = fract(h * 13.7);
    vec3 tint = t < 0.3 ? vec3(0.75, 0.85, 1.0) : t < 0.8 ? vec3(1.0) : vec3(1.0, 0.86, 0.7);
    return tint * core * (0.35 + 0.65 * k) * tw;
}

vec3 meteor(vec3 dir, float slot) {
    float period = 60.0 / max(uMeteors, 0.01);
    float t = uTime / period + slot * 0.37;
    float id = floor(t);
    float f = fract(t) * period;   // seconds into this slot
    float life = 0.9;
    if (f > life) {
        return vec3(0.0);
    }
    vec3 r = hash33(vec3(id, slot, 7.0));
    vec3 start = normalize(vec3(r.x * 2.0 - 1.0, 0.35 + 0.6 * r.y, r.z * 2.0 - 1.0));
    vec3 side = normalize(cross(start, vec3(0.0, 1.0, 0.0)) + vec3(0.0, -0.4, 0.0));
    float prog = f / life;
    vec3 head = normalize(start + side * 0.45 * prog);
    vec3 tail = normalize(start + side * 0.45 * max(0.0, prog - 0.22));
    vec3 seg = head - tail;
    float q = clamp(dot(dir - tail, seg) / max(dot(seg, seg), 1e-6), 0.0, 1.0);
    float d = length(dir - (tail + seg * q));
    float width = 0.0018 + 0.0012 * q;
    float a = smoothstep(width, 0.0, d) * q * q * sin(prog * 3.14159);
    return mix(vec3(0.8, 0.9, 1.0), uColA, 0.35) * a * 2.2;
}

void main() {
    float depth = texture(uDepth, vUv).r;
    if (depth < 0.99999 || uNight <= 0.001) {
        discard;
    }
    vec4 v = uInvProj * vec4(vUv * 2.0 - 1.0, 1.0, 1.0);
    vec3 dir = normalize((uInvView * vec4(normalize(v.xyz / v.w), 0.0)).xyz);
    float horizon = smoothstep(-0.02, 0.18, dir.y);
    if (horizon <= 0.0) {
        discard;
    }
    // the sky turns slowly around the east-west axis, like the vanilla stars
    float c = cos(uRotation);
    float s = sin(uRotation);
    vec3 sky = vec3(dir.x, dir.y * c - dir.z * s, dir.y * s + dir.z * c);

    vec3 col = vec3(0.0);
    float density = clamp(uDensity, 0.0, 1.0);
    col += starLayer(sky, 140.0, 1.0 - 0.10 * density, 0.11) * 1.4;
    col += starLayer(sky, 260.0, 1.0 - 0.16 * density, 0.10) * 0.8;
    col += starLayer(sky, 60.0, 1.0 - 0.035 * density, 0.12) * 2.2;
    col *= uStars;

    if (uNebula > 0.0) {
        // a band along a tilted great circle, broken up by noise, in the accent pair
        const vec3 n = vec3(0.3511234, 0.2508024, 0.9028888);
        float band = exp(-pow(dot(sky, n) * 3.2, 2.0));
        if (band > 0.005) {
            float cloud = fbm3(sky * 3.5 + vec3(0.0, 0.0, uTime * 0.003), 4);
            float shape = smoothstep(0.3, 0.8, cloud);
            if (shape > 0.002) {
                float detail = fbm3(sky * 9.0 + 4.0, 3);
                float neb = band * shape * (0.6 + 0.4 * detail);
                vec3 tint = mix(uColA, uColB, smoothstep(0.3, 0.7, detail));
                col += tint * neb * uNebula * 0.5;
                // dust lanes darken the stars inside the band a little
                col *= 1.0 - 0.35 * band * smoothstep(0.55, 0.75, detail);
            }
            col += vec3(0.9, 0.95, 1.0) * starLayer(sky, 420.0, 1.0 - 0.5 * band * density, 0.12) * 0.5 * uStars;
        }
    }

    if (uMeteors > 0.0) {
        for (int i = 0; i < LOOP_MAX; i++) {
            col += meteor(dir, float(i));
        }
    }

    col *= uNight * horizon;
    fragColor = vec4(col, 1.0);
}
