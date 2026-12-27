#version 330 core

// Shared fullscreen post-processing pass for BetterMinecraft (Saturation) and Ambience (R25: softer capped sun glare):
// Depth-occluded crepuscular sun shafts (god rays pouring around trees, cliffs & rooftops),
// subtle ACES-inspired filmic contrast roll-off, split toning, lightning sky exposure,
// edge-only chromatic aberration, vignette and organic anti-banding grain.

in vec2 vUv;
out vec4 outColor;

uniform sampler2D uScene;
uniform sampler2D uDepth;
uniform float uSaturation;     // BetterMinecraft: 0..2 (1 = unchanged)

uniform float uAmbStrength;    // 0 = Ambience off, 0..1.5
uniform float uTime;           // seconds (wrapped)
uniform float uAmbSat;         // preset saturation multiplier
uniform float uContrast;       // preset contrast multiplier
uniform float uFade;           // lifted black level (film look, 0..0.18)
uniform vec3 uShadowTint;      // color offset for darks
uniform vec3 uHighlightTint;   // color offset for lights
uniform vec3 uTintColor;       // subtle atmospheric wash color
uniform float uTintAmount;     // 0..0.35
uniform float uShafts;         // 0..1 depth-occluded crepuscular sun rays
uniform vec3 uShaftColor;      // sunlit/moonlit shaft tint
uniform vec2 uSunUv;           // projected screen UV of active 3D sun/moon
uniform float uSunFacing;      // 0..1 how directly camera faces sun outdoors
uniform float uVignette;       // 0..1.5
uniform vec3 uVignetteColor;   // vignette edge tint
uniform float uGrain;          // 0..1
uniform float uChromatic;      // 0..1 edge-only RGB shift (center stays razor sharp)
uniform float uHaze;           // 0..1 animated blowing storm haze (sandstorm / blizzard)
uniform vec3 uHazeColor;       // storm haze color
uniform float uFlash;          // 0..1 transient lightning illumination flash
uniform float uGlareStrength;  // 0..2 sun glare (halo + streak + ghost)
uniform vec3 uGlareColor;      // warm sun tint for the glare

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

// 16-bit packed depth snapshot (see depth_snapshot.fsh); falls back to plain
// .r depth when the live attachment is bound instead.
float decodeDepth(vec2 uv) {
    vec2 e = texture(uDepth, uv).rg;
    return e.r + e.g / 255.0;
}

// Depth-occluded radial crepuscular shafts ("god rays" through leaves, hills & buildings)
float traceGodRays(vec2 uv, vec2 sunUv) {
    vec2 delta = (uv - sunUv) * (0.90 / 6.0);
    float jitter = hash12(gl_FragCoord.xy + fract(uTime * 1.7) * 19.0);
    vec2 cur = uv - delta * jitter;
    float weight = 1.0;
    float accum = 0.0;
    float wSum = 0.0;

    for (int i = 0; i < 6; i++) {
        if (cur.x >= 0.001 && cur.x <= 0.999 && cur.y >= 0.001 && cur.y <= 0.999) {
            float d = decodeDepth(cur);
            // Sky pixels emit shafts; solid geometry (trees, walls, mountains) blocks rays crisply
            float skyOpen = smoothstep(0.99975, 0.99999, d);
            if (skyOpen > 0.01) {
                float lum = dot(texture(uScene, cur).rgb, LUMA);
                accum += skyOpen * smoothstep(0.28, 0.95, lum) * weight;
            }
        }
        wSum += weight;
        weight *= 0.84;
        cur -= delta;
    }
    return accum / max(0.001, wSum);
}

void main() {
    vec2 centered = vUv - 0.5;
    float distSq = dot(centered, centered);

    vec3 raw;
    if (uAmbStrength > 0.001 && uChromatic > 0.001) {
        // Edge-only chromatic aberration: zero offset in crosshair center
        float edge = smoothstep(0.06, 0.48, distSq);
        vec2 offset = centered * (edge * uChromatic * 0.0078);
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

        // Soft filmic contrast around mid-grey
        graded = (graded - 0.5) * uContrast + 0.5;

        // Split toning: shadow tint vs highlight tint
        float lum = clamp(dot(graded, LUMA), 0.0, 1.0);
        float wShadow = 1.0 - smoothstep(0.0, 0.55, lum);
        float wHigh = smoothstep(0.45, 1.0, lum);
        graded += uShadowTint * wShadow + uHighlightTint * wHigh;

        // Subtle atmospheric wash
        graded = mix(graded, graded * (0.76 + 0.48 * uTintColor) + uTintColor * 0.03, uTintAmount);

        // Film lifted blacks
        graded = graded * (1.0 - uFade) + uFade * (0.85 + uShadowTint * 1.4);

        // Real depth-occluded crepuscular sun shafts ("просветы от солнца")
        if (uShafts > 0.001 && uSunFacing > 0.005) {
            float rSun = length(vUv - uSunUv);
            float radialFalloff = exp(-rSun * 1.75) * smoothstep(1.25, 0.05, rSun);
            if (radialFalloff > 0.01) {
                float ray = traceGodRays(vUv, uSunUv);
                float fragOpenRays = smoothstep(0.99985, 0.999995, decodeDepth(vUv));
                float corona = exp(-rSun * 6.0) * fragOpenRays * smoothstep(0.9997, 0.99999, decodeDepth(clamp(uSunUv, 0.001, 0.999)));
                // Soft warm shafts pouring out from sky breaks — zero ugly pinwheel stripes
                graded += uShaftColor * (ray * radialFalloff * 0.42 + corona * 0.18) * uShafts * uSunFacing;
            }
        }

        // Sun glare: a soft halo hugging the sky around the projected sun. It is gated
        // per-pixel by the depth snapshot, so it lives in the sky and is hidden behind
        // terrain (the old screen-wide streak and mirrored ghost read as flat 2D overlays).
        // R25: gains are capped (soft knee on the strength) so looking at the sun stays pleasant.
        if (uGlareStrength > 0.001 && uSunFacing > 0.005) {
            vec2 toSun = vUv - uSunUv;
            float rSun = length(toSun);
            float sunOpen = smoothstep(0.9997, 0.99999, decodeDepth(clamp(uSunUv, 0.001, 0.999)));
            if (sunOpen > 0.01) {
                float fragOpen = smoothstep(0.99985, 0.999995, decodeDepth(vUv));
                float gSoft = uGlareStrength / (1.0 + 0.30 * uGlareStrength); // 1.0 -> 0.77, 2.0 -> 1.25
                float halo = exp(-rSun * 3.0) * 0.30 + exp(-rSun * 16.0) * 0.48;
                graded += uGlareColor * halo * gSoft * uSunFacing * sunOpen * fragOpen * 0.75;
            }
        }

        // Gentle shoulder highlight roll-off prevents blown-out sky/sun whites
        graded = graded / (1.0 + max(vec3(0.0), graded - 0.85) * 0.65);

        c = mix(c, clamp(graded, 0.0, 1.0), min(1.0, uAmbStrength));

        // Animated blowing storm haze (sandstorm dust walls / blizzard whiteout gusts)
        if (uHaze > 0.001) {
            float gust1 = vnoise2(vec2(vUv.x * 3.6 + uTime * 1.45, vUv.y * 2.2 - uTime * 0.18));
            float gust2 = vnoise2(vec2(vUv.x * 7.2 + uTime * 2.60, vUv.y * 4.8 + 3.7));
            float streaks = vnoise2(vec2(vUv.x * 2.8 + uTime * 3.20, vUv.y * 26.0 - vUv.x * 4.0));
            float veil = (0.38 + 0.62 * (gust1 * 0.55 + gust2 * 0.25 + streaks * 0.20))
                       * (0.68 + 0.32 * smoothstep(0.0, 0.9, 1.0 - vUv.y));
            float hazeA = clamp(uHaze * veil * 0.56, 0.0, 0.60);
            c = mix(c, uHazeColor, hazeA);
        }

        // Soft tinted vignette
        if (uVignette > 0.001) {
            float vig = smoothstep(0.20, 0.74, distSq * 1.40) * min(1.0, uVignette * 0.58);
            c = mix(c, uVignetteColor, vig);
        }

        // Physical lightning sky-exposure flash (cool blue-white ionization)
        if (uFlash > 0.001) {
            float f = clamp(uFlash, 0.0, 1.0);
            c = mix(c, vec3(0.88, 0.93, 1.0), f * 0.26) + vec3(0.52, 0.66, 1.0) * f * 0.14;
        }

        // Anti-banding organic film grain
        if (uGrain > 0.001) {
            float n = hash12(gl_FragCoord.xy + fract(uTime * 13.7) * 256.0) - 0.5;
            c += n * (uGrain * 0.045);
        }
    }

    if (any(isnan(c)) || any(isinf(c))) {
        c = raw;
    }
    outColor = vec4(clamp(c, 0.0, 1.0), 1.0);
}
