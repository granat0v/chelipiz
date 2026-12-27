#version 330 core

// Wet world after rain, drawn over the finished world (before the hand) from the colour and depth buffers.
//
// Every pixel is rebuilt into a world position from the depth buffer. Its face normal comes from the neighbouring
// depths (Minecraft faces are flat and axis-aligned, so this is exact away from edges). A small texture of column
// heights around the player (the topmost rain-blocking block of every column) tells which surfaces are open to
// the sky: tops of the highest blocks, and walls with open air in front of them. Those get wet: darker and more
// saturated, with a glossy sky reflection. Puddles come from a world-anchored noise field: they reflect the scene
// with screen-space ray marching, carry rain ripples, and ring around the feet of walking and landing entities.

in vec2 vUv;
out vec4 fragColor;

uniform sampler2D uScene;
uniform sampler2D uDepth;
uniform sampler2D uHeights;       // RG32F: r = top surface Y, g = 0 ground, 1 fluid, 2 leaves, 3 unknown

uniform mat4 uProj;
uniform mat4 uInvProj;
uniform mat4 uView;
uniform mat4 uInvView;
uniform vec3 uCamFrac;            // camera position minus uCamBlock
uniform ivec3 uCamBlock;          // floor of the camera position
uniform ivec2 uHeightOrigin;      // world X, Z of texel (0, 0)
uniform int uHeightSize;
uniform vec2 uTexel;

uniform float uTime;
uniform float uWetness;           // 0..1, already includes the weather
uniform float uPuddles;           // puddle coverage 0..1
uniform int uPuddleShift;         // puddle cell = 1 << shift blocks
uniform float uRadius;
// compiled per quality (VARIANT): fixed loop counts and no dead reflection code; uniforms as a fallback
#ifdef VARIANT
const int uReflections = REFLECTIONS; // 0 off, 1 sky, 2 screen space
const int uSteps = STEPS;
const int uGlossySsr = GLOSSY;        // 1: damp surfaces also trace the scene
#define LOOP_MAX STEPS
#else
uniform int uReflections;         // 0 off, 1 sky, 2 screen space
uniform int uSteps;
uniform int uGlossySsr;           // 1: damp surfaces also trace the scene
#define LOOP_MAX 96
#endif
uniform float uRain;              // raindrop ripples 0..1
uniform float uWalls;             // wetness of exposed walls 0..1
uniform vec3 uSky;                // horizon colour (fog)
uniform vec3 uSkyZenith;          // reflection zenith (Ambience palette when on)
uniform vec3 uSkySunColor;        // palette sun colour for the reflected glow
uniform vec3 uSunDirW;            // world sun direction
uniform int uRippleCount;
uniform vec4 uRipples[16];
#ifdef SSR_TEXTURE
uniform sampler2D uSsr;           // the reflections traced at half resolution (premultiplied)
#endif
#ifdef SSR_PASS
#define SCENE_OUT vec4(0.0)
#else
#define SCENE_OUT scene
#endif        // x, z relative to uCamBlock, age in seconds, strength

const uint SEED_PUDDLE = 1u;

// ------------------------------------------------------------------ hashing and noise (mirrored in WetField.java)

uint hash2(ivec2 c, uint seed) {
    uint h = uint(c.x) * 0x8da6b343u ^ uint(c.y) * 0xd8163841u ^ seed * 0xcb1ab31fu;
    h ^= h >> 13;
    h *= 0x5bd1e995u;
    h ^= h >> 15;
    return h;
}

float rnd(ivec2 c, uint seed) {
    return float(hash2(c, seed) & 0xFFFFFFu) / 16777215.0;
}

float vnoise(ivec2 bi, vec2 f, int shift, uint seed) {
    int size = 1 << shift;
    ivec2 cell = bi >> shift;
    vec2 local = (vec2(bi & (size - 1)) + f) / float(size);
    vec2 u = local * local * (3.0 - 2.0 * local);
    float a = rnd(cell, seed);
    float b = rnd(cell + ivec2(1, 0), seed);
    float c = rnd(cell + ivec2(0, 1), seed);
    float d = rnd(cell + ivec2(1, 1), seed);
    return mix(mix(a, b, u.x), mix(c, d, u.x), u.y);
}

float puddleField(ivec2 bi, vec2 f) {
    int s = uPuddleShift;
    return 0.55 * vnoise(bi, f, s, SEED_PUDDLE)
         + 0.30 * vnoise(bi, f, max(s - 1, 0), SEED_PUDDLE + 1u)
         + 0.15 * vnoise(bi, f, max(s - 2, 0), SEED_PUDDLE + 2u);
}

float fadeOut(float a, float b, float x) {
    return 1.0 - smoothstep(a, b, x);
}

// ------------------------------------------------------------------ geometry

vec3 viewPos(vec2 uv, float depth) {
    vec4 v = uInvProj * vec4(uv * 2.0 - 1.0, depth * 2.0 - 1.0, 1.0);
    return v.xyz / v.w;
}

vec3 viewNormal(vec2 uv, vec3 center) {
    vec3 l = viewPos(uv - vec2(uTexel.x, 0.0), texture(uDepth, uv - vec2(uTexel.x, 0.0)).r);
    vec3 r = viewPos(uv + vec2(uTexel.x, 0.0), texture(uDepth, uv + vec2(uTexel.x, 0.0)).r);
    vec3 d = viewPos(uv - vec2(0.0, uTexel.y), texture(uDepth, uv - vec2(0.0, uTexel.y)).r);
    vec3 u = viewPos(uv + vec2(0.0, uTexel.y), texture(uDepth, uv + vec2(0.0, uTexel.y)).r);
    // pick the neighbour on the same face (smaller depth jump) on each axis
    vec3 dx = abs(r.z - center.z) < abs(center.z - l.z) ? r - center : center - l;
    vec3 dy = abs(u.z - center.z) < abs(center.z - d.z) ? u - center : center - d;
    vec3 c = cross(dx, dy);
    float cl = dot(c, c);
    if (cl < 1.0e-12) {
        return vec3(0.0, 1.0, 0.0);
    }
    vec3 n = c * inversesqrt(cl);
    if (dot(n, -center) < 0.0) {
        n = -n;
    }
    return n;
}

vec2 heightAt(ivec2 column) {
    ivec2 t = column - uHeightOrigin;
    if (t.x < 0 || t.y < 0 || t.x >= uHeightSize || t.y >= uHeightSize) {
        return vec2(-10000.0, 3.0);
    }
    return texelFetch(uHeights, t, 0).rg;
}

// ------------------------------------------------------------------ ripples

// Raindrops: three drop cells per block, every cell rings at its own random moment.
vec2 rainRipples(ivec2 bi, vec2 bf) {
    vec2 q = bf * 3.0;
    ivec2 base = bi * 3 + ivec2(floor(q));
    vec2 lq = fract(q);
    vec2 acc = vec2(0.0);
    for (int j = -1; j <= 1; j++) {
        for (int i = -1; i <= 1; i++) {
            ivec2 c = base + ivec2(i, j);
            vec2 center = vec2(i, j) + vec2(rnd(c, 11u), rnd(c, 12u));
            float t = fract(uTime * (0.55 + 0.35 * rnd(c, 14u)) + rnd(c, 13u));
            vec2 v = center - lq;
            float len2 = dot(v, v);
            if (len2 > 1.0e-8) {
                float invLen = inversesqrt(len2);
                float dd = len2 * invLen - 2.0 * t;
                if (dd > -0.6 && dd < 0.0) {
                    float env = smoothstep(-0.6, -0.3, dd) * fadeOut(-0.3, 0.0, dd);
                    float deriv = 15.5 * cos(31.0 * dd) * env * (1.0 - t) * (1.0 - t);
                    acc += (v * invLen) * deriv;
                }
            }
        }
    }
    return acc / 9.0 * 0.44;
}

// Rings around the feet of walking and landing entities.
vec2 entityRipples(vec2 xz) {
    vec2 acc = vec2(0.0);
    for (int i = 0; i < 16; i++) {
        if (i >= uRippleCount) {
            break;
        }
        vec4 r = uRipples[i];
        vec2 v = xz - r.xy;
        float len2 = dot(v, v);
        if (len2 > 16.0 || len2 < 1.0e-8) {
            continue;
        }
        float len = sqrt(len2);
        float radius = 0.08 + r.z * (1.1 + 0.6 * r.w);
        float x = len - radius;
        float envelope = exp(-x * x * 10.0) * fadeOut(0.0, 1.9, r.z) * smoothstep(0.0, 0.08, r.z);
        float wave = sin(x * 26.0);
        acc += (v / len) * wave * envelope * r.w * 0.88;
    }
    return acc;
}

// ------------------------------------------------------------------ reflections

vec3 skyColor(vec3 dir) {
    float up = clamp(dir.y, 0.0, 1.0);
    vec3 c = mix(uSky, uSkyZenith, pow(up, 0.6));
    float s = max(dot(dir, uSunDirW), 0.0);
    c += uSkySunColor * (pow(s, 8.0) * 0.30 + pow(s, 64.0) * 0.70);
    return c;
}

vec4 trace(vec3 origin, vec3 dir) {
    float stepLen = 0.12 + length(origin) * 0.015;
    vec3 pos = origin + dir * 0.04;
    vec3 prev = pos;
    for (int i = 0; i < LOOP_MAX; i++) {
        if (i >= uSteps) {
            break;
        }
        prev = pos;
        pos += dir * stepLen;
        stepLen *= 1.11;
        vec4 clip = uProj * vec4(pos, 1.0);
        if (clip.w <= 0.0) {
            break;
        }
        vec2 suv = clip.xy / clip.w * 0.5 + 0.5;
        if (suv.x < 0.0 || suv.y < 0.0 || suv.x > 1.0 || suv.y > 1.0) {
            break;
        }
        float sd = texture(uDepth, suv).r;
        if (sd >= 0.99999) {
            continue;
        }
        float diff = viewPos(suv, sd).z - pos.z;
        if (diff > 0.0 && diff < stepLen * 2.5 + 0.25) {
            vec3 a = prev;
            vec3 b = pos;
            for (int k = 0; k < 5; k++) {
                vec3 m = (a + b) * 0.5;
                vec4 cm = uProj * vec4(m, 1.0);
                if (cm.w <= 0.0) {
                    b = m;
                    continue;
                }
                vec2 um = clamp(cm.xy / cm.w * 0.5 + 0.5, vec2(0.0), vec2(1.0));
                if (viewPos(um, texture(uDepth, um).r).z - m.z > 0.0) {
                    b = m;
                } else {
                    a = m;
                }
            }
            vec4 cb = uProj * vec4(b, 1.0);
            if (cb.w <= 0.0) {
                return vec4(0.0);
            }
            vec2 ub = cb.xy / cb.w * 0.5 + 0.5;
            vec2 edge = smoothstep(vec2(0.0), vec2(0.07), ub) * (vec2(1.0) - smoothstep(vec2(0.93), vec2(1.0), ub));
            float confidence = edge.x * edge.y * (1.0 - float(i) / float(max(uSteps, 1)));
            return vec4(texture(uScene, ub).rgb, clamp(confidence, 0.0, 1.0));
        }
    }
    return vec4(0.0);
}

// ------------------------------------------------------------------ main

void main() {
#ifndef SSR_PASS
    vec4 scene = texture(uScene, vUv);
#endif
    float depth = texture(uDepth, vUv).r;
    if (depth >= 0.99999 || uWetness <= 0.001) {
        fragColor = SCENE_OUT;
        return;
    }
    vec3 vpos = viewPos(vUv, depth);
    vec3 wrel = (uInvView * vec4(vpos, 1.0)).xyz;
    float dist = length(wrel);
    float fade = fadeOut(uRadius * 0.72, uRadius, length(wrel.xz));
    if (fade <= 0.0) {
        fragColor = SCENE_OUT;
        return;
    }

    vec3 n = normalize(mat3(uInvView) * viewNormal(vUv, vpos));
    vec3 p = wrel + uCamFrac;
    float absY = float(uCamBlock.y) + p.y;
    bool up = n.y > 0.86;
    bool side = abs(n.y) < 0.3;
    float tolerance = 0.03 + dist * 0.004;

    float exposure = 0.0;
    float flag = 0.0;
    if (up) {
        ivec2 column = uCamBlock.xz + ivec2(floor(p.xz - n.xz * 0.01));
        vec2 h = heightAt(column);
        flag = h.g;
        float dy = absY - h.r;
        if (flag < 0.5 || (flag > 1.5 && flag < 2.5)) {
            exposure = (dy > -0.6 - tolerance && dy < tolerance) ? 1.0 : 0.0;
        }
    } else if (side && uWalls > 0.0) {
        ivec2 column = uCamBlock.xz + ivec2(floor(p.xz + n.xz * 0.5));
        vec2 h = heightAt(column);
        flag = h.g;
        if (flag < 2.5 && absY > h.r - 0.02) {
            exposure = uWalls;
        }
    }
    if (exposure <= 0.0) {
        fragColor = SCENE_OUT;
        return;
    }

    ivec2 bi = uCamBlock.xz + ivec2(floor(p.xz));
    vec2 bf = p.xz - floor(p.xz);
    float wet = uWetness * exposure * fade;
    float puddle = 0.0;
    float damp = wet;
    if (up) {
        float field = puddleField(bi, bf);
        float threshold = mix(0.80, 0.36, uPuddles);
        bool leaves = flag > 1.5;
        if (!leaves && uPuddles > 0.0) {
            puddle = smoothstep(threshold, threshold + 0.045, field) * wet;
        }
        // drying patches between the puddles
        damp = wet * (0.55 + 0.45 * smoothstep(threshold - 0.3, threshold, field)) * (leaves ? 0.7 : 1.0);
    } else {
        // walls: wetter towards the bottom of every block, like water running down
        float run = 0.75 + 0.25 * (1.0 - fract(p.y));
        damp = wet * run;
    }

#ifdef SSR_PASS
    if (!(puddle > 0.02 || uGlossySsr == 1)) {
        fragColor = vec4(0.0);
        return;
    }
#endif

    // ripples bend the puddle surface
    vec3 nb = n;
    if (up && puddle + damp > 0.01 && dist < 48.0) {
        vec2 g = vec2(0.0);
        if (uRain > 0.0 && puddle > 0.01 && dist < 24.0) {
            g += rainRipples(bi, bf) * uRain * fadeOut(16.0, 24.0, dist);
        }
        if (uRippleCount > 0) {
            g += entityRipples(p.xz);
        }
        g *= puddle + damp * 0.2;
        nb = normalize(vec3(-g.x, 1.0, -g.y));
    }

#ifndef SSR_PASS
    // wet albedo: darker and a little more saturated; puddles darker still
    vec3 col = scene.rgb;
    float luma = dot(col, vec3(0.299, 0.587, 0.114));
    col = mix(vec3(luma), col, 1.0 + 0.3 * damp);
    col *= 1.0 - (damp * 0.36 + puddle * 0.2);
    col = max(col, vec3(0.0));
#endif

    if (uReflections > 0) {
        vec3 vdir = normalize(wrel);
        vec3 r = reflect(vdir, nb);
        float cosT = clamp(dot(-vdir, nb), 0.0, 1.0);
        float fresnel = 0.02 + 0.98 * pow(1.0 - cosT, 5.0);
        float amount = up ? puddle * mix(0.14, 1.0, fresnel) + damp * fresnel * 0.4
                          : damp * fresnel * 0.25;
        if (amount > 0.004) {
            bool traceIt = uReflections == 2 && (puddle > 0.02 || uGlossySsr == 1);
#if defined(SSR_PASS)
            if (traceIt) {
                // half-resolution pass: only the reflection, premultiplied so bilinear upsampling stays clean
                vec4 traced = trace(vpos, normalize(mat3(uView) * r));
                fragColor = vec4(traced.rgb * traced.a, traced.a);
                return;
            }
#else
            vec3 reflected = skyColor(r);
            if (traceIt) {
#if defined(SSR_TEXTURE)
                vec4 stored = texture(uSsr, vUv);
                vec4 hit = vec4(stored.rgb / max(stored.a, 1.0e-4), stored.a);
                // damp surfaces are rough: their scene reflection stays faint
                float sharp = puddle > 0.02 ? 1.0 : 0.45;
                reflected = mix(reflected, hit.rgb, hit.a * sharp);
#else
                vec4 hit = trace(vpos, normalize(mat3(uView) * r));
                // damp surfaces are rough: their scene reflection stays faint
                float sharp = puddle > 0.02 ? 1.0 : 0.45;
                reflected = mix(reflected, hit.rgb, hit.a * sharp);
#endif
            }
            col = mix(col, reflected, clamp(amount, 0.0, 0.92));
#endif
        }
    }
#ifdef SSR_PASS
    fragColor = vec4(0.0);
#else
    fragColor = vec4(col, scene.a);
#endif
}
