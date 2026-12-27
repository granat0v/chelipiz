#version 330 core

// KillEffect, the acted-out deaths drawn with the real model (from our mask: colour + depth).
//   uMode 0, burning away: the model burns from the head down to the feet with a ragged, glowing edge and
//            charred skin just behind it;
//   uMode 1, hologram: the model turned into light (its own shading drives the colour), scan lines moving up,
//            a bright rim, glitching bands, wiped away from the top with a glowing cut, and a soft blurred halo.
// Output is premultiplied (blend ONE, ONE_MINUS_SRC_ALPHA).
in vec2 vUv;
out vec4 fragColor;

uniform sampler2D uDepth;
uniform sampler2D uMask;
uniform sampler2D uMaskDepth;
uniform sampler2D uGlow;       // g = visible coverage, blurred
uniform int uHasGlow;
#ifdef MODE
const int uMode = MODE;   // compiled per mode
#else
uniform int uMode;
#endif
uniform float uProgress;       // burn: 0..1 burnt; hologram: shown up to this part of its height
uniform float uAlpha;
uniform float uTime;
uniform float uHeight;
uniform vec2 uTexel;
uniform vec2 uForward;         // the way the body faces (and fell), world xz
uniform vec3 uColor;
uniform vec3 uColor2;
uniform vec3 uBase;            // the body's feet, relative to the camera
uniform mat4 uInvProj;
uniform mat4 uInvView;

const float NONE = 0.99999;

const vec2 RING8[8] = vec2[8](
    vec2(1.0, 0.0), vec2(0.70710678, 0.70710678), vec2(0.0, 1.0), vec2(-0.70710678, 0.70710678),
    vec2(-1.0, 0.0), vec2(-0.70710678, -0.70710678), vec2(0.0, -1.0), vec2(0.70710678, -0.70710678)
);

float hash31(vec3 p) {
    p = fract(p * 0.3183099 + 0.1);
    p *= 17.0;
    return fract(p.x * p.y * p.z * (p.x + p.y + p.z));
}

float vnoise(vec3 x) {
    vec3 i = floor(x);
    vec3 f = fract(x);
    f = f * f * (3.0 - 2.0 * f);
    return mix(mix(mix(hash31(i), hash31(i + vec3(1, 0, 0)), f.x),
                   mix(hash31(i + vec3(0, 1, 0)), hash31(i + vec3(1, 1, 0)), f.x), f.y),
               mix(mix(hash31(i + vec3(0, 0, 1)), hash31(i + vec3(1, 0, 1)), f.x),
                   mix(hash31(i + vec3(0, 1, 1)), hash31(i + vec3(1, 1, 1)), f.x), f.y), f.z);
}

float fbm(vec3 p) {
    return vnoise(p) * 0.55 + vnoise(p * 2.1 + 7.3) * 0.3 + vnoise(p * 4.3 + 1.7) * 0.15;
}

vec3 viewPos(vec2 uv, float d) {
    vec4 v = uInvProj * vec4(uv * 2.0 - 1.0, d * 2.0 - 1.0, 1.0);
    return v.xyz / v.w;
}

float viewDistance(float d) {
    float z = d * 2.0 - 1.0;
    return -(uInvProj[2].z * z + uInvProj[3].z) / (uInvProj[2].w * z + uInvProj[3].w);
}

/** The model at this pixel, in front of the world. */
bool covered(vec2 uv, out float depth) {
    depth = texture(uMaskDepth, uv).r;
    if (depth >= NONE) {
        return false;
    }
    float d = texture(uDepth, uv).r;
    return viewDistance(depth) <= viewDistance(d) * 1.003 + 0.03;
}

/** World position relative to the body's feet. */
vec3 local(vec2 uv, float depth) {
    vec3 world = (uInvView * vec4(viewPos(uv, depth), 1.0)).xyz;
    return world - uBase;
}

float luma(vec3 c) {
    return dot(c, vec3(0.2126, 0.7152, 0.0722));
}

vec4 burn(vec2 uv) {
    float depth;
    if (!covered(uv, depth)) {
        return vec4(0.0);
    }
    vec3 p = local(uv, depth);
    vec3 model = texture(uMask, uv).rgb;
    // lying forward: the head is ~1.45 blocks ahead of the hips; it burns from there back to the feet
    float along = clamp(dot(p.xz, uForward) / 1.5, -0.3, 1.0);
    float n = fbm(p * 7.0 + vec3(0.0, uTime * 0.25, 0.0));
    float key = 0.72 * (1.0 - (along + 0.3) / 1.3) + 0.28 * n;
    float front = uProgress * 1.12 - 0.06;
    float e = key - front;
    if (e < 0.0) {
        return vec4(0.0);
    }
    // charred just behind the edge, then the glowing rim itself
    float char = 1.0 - smoothstep(0.0, 0.16, e);
    vec3 col = mix(model, model * vec3(0.18, 0.12, 0.1), char * 0.85);
    float rim = 1.0 - smoothstep(0.0, 0.035, e);
    float flick = 0.8 + 0.2 * vnoise(p * 30.0 + uTime * 6.0);
    vec3 hot = mix(uColor, uColor2, rim) * (1.4 + 1.6 * rim) * flick;
    col = mix(col, hot, clamp(rim * 1.1, 0.0, 1.0));
    return vec4(col, 1.0);
}

vec4 hologram(vec2 uv) {
    // glitch: now and then a band of rows slides sideways
    float row = floor(uv.y / uTexel.y / 6.0);
    float slot = floor(uTime * 11.0);
    float g = hash31(vec3(row, slot, 3.1));
    vec2 suv = uv + vec2(g > 0.94 ? (hash31(vec3(row, slot, 9.2)) - 0.5) * 0.02 : 0.0, 0.0);

    vec4 outCol = vec4(0.0);
    float depth;
    if (covered(suv, depth)) {
        vec3 p = local(suv, depth);
        float h = p.y / uHeight;
        float cut = uProgress * 1.02;
        if (h < cut) {
            vec3 model = texture(uMask, suv).rgb;
            float l = luma(model);
            vec3 tint = mix(uColor, uColor2, clamp(h, 0.0, 1.0));
            vec3 col = tint * (0.3 + 1.1 * l);
            // scan lines moving up, and one brighter sweep
            float lines = 0.75 + 0.25 * sin(p.y * 140.0 - uTime * 9.0);
            float sweep = exp(-pow((fract(h * 0.5 - uTime * 0.45) - 0.5) * 14.0, 2.0));
            col *= lines;
            col += tint * sweep * 0.7;
            // rim: pixels near the silhouette edge glow
            float edge = 0.0;
            for (int i = 0; i < 8; i++) {
                float dd;
                edge += covered(suv + RING8[i] * uTexel * 2.0, dd) ? 0.0 : 1.0;
            }
            edge = clamp(edge / 3.0, 0.0, 1.0);
            col += mix(tint, vec3(1.0), 0.4) * edge * 0.9;
            // the cut where it is being wiped away burns white
            float cutGlow = 1.0 - smoothstep(0.0, 0.04, cut - h);
            col = mix(col, mix(tint, vec3(1.0), 0.6) * 2.2, cutGlow * step(uProgress, 0.999));
            float a = (0.55 + 0.25 * edge + 0.2 * cutGlow) * uAlpha;
            outCol = vec4(col * a, a);
        }
    }
    if (uHasGlow == 1) {
        float halo = texture(uGlow, uv).g * (1.0 - outCol.a);
        vec3 light = mix(uColor, uColor2, 0.5) * halo * 0.9 * uAlpha * smoothstep(0.0, 0.25, uProgress);
        outCol.rgb += light;
    }
    return outCol;
}

void main() {
    fragColor = uMode == 0 ? burn(vUv) : hologram(vUv);
}
