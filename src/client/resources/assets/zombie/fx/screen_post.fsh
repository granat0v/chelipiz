#version 330 core

// Single fullscreen post-processing pass shared by BetterMinecraft (Saturation) and Ambience
// (cinematic color grading, subtle atmospheric shafts, edge chromatic aberration, vignette,
// film grain and combat impact pulse). All Ambience math is skipped when uAmbStrength <= 0.001,
// keeping the pass free when only BetterMinecraft is active.

in vec2 vUv;
out vec4 outColor;

uniform sampler2D uScene;
uniform float uSaturation;     // BetterMinecraft: 0..2 (1 = unchanged)

uniform float uAmbStrength;    // 0 = Ambience off, 0..1.5
uniform float uTime;           // seconds (wrapped)
uniform float uAmbSat;         // preset saturation multiplier
uniform float uContrast;       // preset contrast multiplier
uniform float uFade;           // lifted black level (film look, 0..0.18)
uniform vec3 uShadowTint;      // color multiplier offset for darks (centered around 0)
uniform vec3 uHighlightTint;   // color multiplier offset for lights (centered around 0)
uniform vec3 uTintColor;       // subtle atmospheric wash color
uniform float uTintAmount;     // 0..0.35
uniform float uShafts;         // 0..1 radial crepuscular sheen centered on real 3D sun
uniform vec3 uShaftColor;      // sunlit/moonlit shaft tint
uniform vec2 uSunUv;           // projected screen UV of active 3D sun/moon
uniform float uSunFacing;      // 0..1 how directly camera faces sun outdoors (0 indoors/cave/away)
uniform float uVignette;       // 0..1.5
uniform vec3 uVignetteColor;   // vignette edge tint
uniform float uGrain;          // 0..1
uniform float uChromatic;      // 0..1 edge-only RGB shift (center stays razor sharp)
uniform float uHaze;           // 0..1 animated blowing storm haze (sandstorm / blizzard)
uniform vec3 uHazeColor;       // storm haze color
uniform float uFlash;          // 0..1 transient lightning illumination flash

const vec3 LUMA = vec3(0.299, 0.587, 0.114);

float vnoise2(vec2 p) {
    vec2 i = floor(p);
    vec2 f = fract(p);
    f = f * f * (3.0 - 2.0 * f);
    float a = fract(sin(dot(i, vec2(127.1, 311.7))) * 43758.5453);
    float b = fract(sin(dot(i + vec2(1.0, 0.0), vec2(127.1, 311.7))) * 43758.5453);
    float c = fract(sin(dot(i + vec2(0.0, 1.0), vec2(127.1, 311.7))) * 43758.5453);
    float d = fract(sin(dot(i + vec2(1.0, 1.0), vec2(127.1, 311.7))) * 43758.5453);
    return mix(mix(a, b, f.x), mix(c, d, f.x), f.y);
}

float hash12(vec2 p) {
    vec3 p3 = fract(vec3(p.xyx) * 0.1031);
    p3 += dot(p3, p3.yzx + 33.33);
    return fract((p3.x + p3.y) * p3.z);
}

void main() {
    vec2 centered = vUv - 0.5;
    float distSq = dot(centered, centered);

    vec3 raw;
    if (uAmbStrength > 0.001 && uChromatic > 0.001) {
        // Edge-only chromatic aberration: 0 offset in the crosshair center, gentle fringe at corners
        float edge = smoothstep(0.06, 0.48, distSq);
        vec2 offset = centered * (edge * uChromatic * 0.0085);
        float r = texture(uScene, clamp(vUv + offset, 0.001, 0.999)).r;
        float g = texture(uScene, vUv).g;
        float b = texture(uScene, clamp(vUv - offset, 0.001, 0.999)).b;
        raw = vec3(r, g, b);
    } else {
        raw = texture(uScene, vUv).rgb;
    }

    // BetterMinecraft saturation
    float l0 = dot(raw, LUMA);
    vec3 c = mix(vec3(l0), raw, uSaturation);

    if (uAmbStrength > 0.001) {
        vec3 graded = c;

        // Preset saturation (0 = B&W cinema)
        float lg = dot(graded, LUMA);
        graded = mix(vec3(lg), graded, uAmbSat);

        // Contrast around mid-grey
        graded = (graded - 0.5) * uContrast + 0.5;

        // Split toning: shadow tint vs highlight tint
        float lum = clamp(dot(graded, LUMA), 0.0, 1.0);
        float wShadow = 1.0 - smoothstep(0.0, 0.55, lum);
        float wHigh = smoothstep(0.45, 1.0, lum);
        graded += uShadowTint * wShadow + uHighlightTint * wHigh;

        // Atmospheric wash
        graded = mix(graded, graded * (0.72 + 0.56 * uTintColor) + uTintColor * 0.04, uTintAmount);

        // Film lifted blacks
        graded = graded * (1.0 - uFade) + uFade * (0.85 + uShadowTint * 1.4);

        // Soft organic atmospheric sun bloom & gentle crepuscular veil (stays in the sky — zero spoke stripes over grass!)
        if (uShafts > 0.001 && uSunFacing > 0.005) {
            vec2 toSun = vUv - uSunUv;
            float rSun = length(toSun);
            float ang = atan(toSun.y, toSun.x);
            float softRay = 0.72 + 0.28 * sin(ang * 5.0 + uTime * 0.06) * cos(ang * 3.0 - uTime * 0.04);
            float skyFade = smoothstep(max(0.18, uSunUv.y - 0.18), max(0.32, uSunUv.y + 0.04), vUv.y);
            float radial = exp(-rSun * 3.2) * (0.55 + 0.45 * smoothstep(0.02, 0.22, rSun));
            graded += uShaftColor * radial * softRay * skyFade * uShafts * uSunFacing * 0.11;
        }

        c = mix(c, clamp(graded, 0.0, 1.0), min(1.0, uAmbStrength));

        // Animated storm haze veil (sandstorm dust walls / blizzard whiteout gusts)
        if (uHaze > 0.001) {
            float gust1 = vnoise2(vec2(vUv.x * 3.6 + uTime * 1.45, vUv.y * 2.2 - uTime * 0.18));
            float gust2 = vnoise2(vec2(vUv.x * 7.2 + uTime * 2.60, vUv.y * 4.8 + 3.7));
            float streaks = vnoise2(vec2(vUv.x * 2.8 + uTime * 3.20, vUv.y * 26.0 - vUv.x * 4.0));
            float veil = (0.38 + 0.62 * (gust1 * 0.55 + gust2 * 0.25 + streaks * 0.20))
                       * (0.68 + 0.32 * smoothstep(0.0, 0.9, 1.0 - vUv.y));
            float hazeA = clamp(uHaze * veil * 0.62, 0.0, 0.66);
            c = mix(c, uHazeColor, hazeA);
        }

        // Soft tinted vignette
        if (uVignette > 0.001) {
            float vig = smoothstep(0.18, 0.72, distSq * 1.42) * min(1.0, uVignette * 0.62);
            c = mix(c, uVignetteColor, vig);
        }

        // Physical lightning sky-exposure flash (cool blue-white, short decay)
        if (uFlash > 0.001) {
            float f = clamp(uFlash, 0.0, 1.0);
            c = mix(c, vec3(0.90, 0.94, 1.0), f * 0.28) + vec3(0.55, 0.68, 1.0) * f * 0.16;
        }

        // Anti-banding organic film grain
        if (uGrain > 0.001) {
            float n = hash12(gl_FragCoord.xy + fract(uTime * 13.7) * 256.0) - 0.5;
            c += n * (uGrain * 0.055);
        }
    }

    if (any(isnan(c)) || any(isinf(c))) {
        c = raw;
    }
    outColor = vec4(clamp(c, 0.0, 1.0), 1.0);
}
