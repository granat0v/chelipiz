#version 330 core

// Ultra-fast, flexible volumetric height fog (rendered at HALF resolution with linear upsampling -> 4x faster!):
// - Adaptive 8 / 11 / 14 step raymarch with Interleaved Gradient Noise jitter (smooth & zero banding)
// - Dynamics v3: travelling gust waves roll banks + ceiling, patchy horizon melt, counter-scrolling sky patches
// - Realism v6 (R30): cloud shadows projected onto the fog sea, stronger bank relief +
//   sun anisotropy, deeper vertical ambient gradient, patchier horizon lobes
// - Realism v5 (R27): deeper extinction + far boost (no see-through overlay), mid-scale billow ceiling,
//   extended lace range, slow in-place morph, crest/hollow sun contrast, cool/warm colour mottling
// - Realism v4 (R25): eroded wisp ceiling + laminar strata, wind shear by height, close-range lace detail,
//   sky-lit fog top over occluded interior (vertical ambient gradient), multiple-scattering fill in sun
//   shadows, powder forward-scatter on thin edges, aerial-perspective depth haze, capped gentle sun aureole
// - Rich fog styles (uFogStyle):
//     0 = Morning mist   (milky-amber ground waves hugging grass & valleys)
//     1 = Dense valley   (heavy tall cinematic valley fog wall)
//     2 = Atmospheric    (clear-day airy horizon scatter)
//     3 = Storm bank     (dark billowing wind-rushed storm fronts)
//     4 = Autumn haze    (warm golden-amber dusty autumn mist)
//     5 = Swamp fog      (low clinging mossy-green bog vapor)
//     6 = Silent Hill    (thick claustrophobic grey-white horror wall)
//     7 = Golden hour    (rich sunlit amber-peach haze)
//     8 = Night shroud   (cool deep midnight-indigo veil)

in vec2 vUv;
out vec4 fragColor;

uniform sampler2D uDepth;
uniform mat4 uInvProj;
uniform mat4 uInvView;
uniform vec3 uCamPos;
uniform float uTime;
uniform float uStrength;
uniform float uFogStart;
uniform float uFogEnd;
uniform float uFogHeight;
uniform float uFogFalloff;
uniform float uDensity;
uniform float uContrast;    // 0.1..1.5 sculpting contrast of rolling banks
uniform float uDrift;       // 0..1 wave modulation strength
uniform float uWindSpeed;   // 0..2.5 speed multiplier
uniform float uRays;        // 0..1 sun/moon Mie scatter
uniform float uSunWarmth;   // 0..1.5 warmth boost on sunlit crests
uniform float uFlash;       // 0..1 lightning flash illumination
uniform float uCloudCover;  // 0 clear .. 1 storm: drives projected cloud shadows on the fog sea
uniform float uSkyYaw;      // R31: sky yaw rotation (un-rotates the sun for world cloud shadows)
uniform float uGlare;       // 0..2 sun-glare forward-scatter boost
uniform float uKeepSpace;   // 1 on Black Hole (space skies keep their own clear air)
uniform float uViewDist;
uniform float uDaylight;
uniform int uFogStyle;
uniform int uQuality;       // 0 fast (5 steps), 1 balanced (7 steps), 2 ultra (10 steps)
uniform vec2 uWindDir;
uniform vec3 uSunDir;
uniform vec3 uFogColor;
uniform vec3 uScatterColor;
uniform vec4 uPlayerMin;    // xyz = F5 player world AABB min, w = active (0/1)
uniform vec4 uPlayerMax;    // xyz = F5 player world AABB max

float ign(vec2 px) {
    return fract(52.9829189 * fract(dot(px, vec2(0.06711056, 0.00583715))));
}

float hash13(vec3 p) {
    p = fract(p * 0.1031);
    p += dot(p, p.zyx + 31.32);
    return fract((p.x + p.y) * p.z);
}

float vnoise3(vec3 p) {
    vec3 i = floor(p);
    vec3 f = fract(p);
    f = f * f * (3.0 - 2.0 * f);
    return mix(mix(mix(hash13(i), hash13(i + vec3(1, 0, 0)), f.x),
                   mix(hash13(i + vec3(0, 1, 0)), hash13(i + vec3(1, 1, 0)), f.x), f.y),
               mix(mix(hash13(i + vec3(0, 0, 1)), hash13(i + vec3(1, 0, 1)), f.x),
                   mix(hash13(i + vec3(0, 1, 1)), hash13(i + vec3(1, 1, 1)), f.x), f.y), f.z);
}

// Fast 1-or-2 octave mist noise (3x cheaper than old 3-octave version while staying silky smooth)
float mistNoise(vec3 p, vec3 windVecFast) {
    float n1 = vnoise3(p);
    if (uQuality <= 0) {
        return n1;
    }
    float n2 = vnoise3(p * 2.18 + windVecFast + vec3(3.7, 1.9, 5.1));
    float n3 = vnoise3(p * 4.35 - windVecFast * 0.6 + vec3(8.4, 2.6, 1.3));
    return n1 * 0.56 + n2 * 0.28 + n3 * 0.16;
}

// R31: identical field helpers to ambience_sky.fsh so fog cloud shadows
// sample the very same world-space billow field the dome clouds render with.
float fbm3lightW(vec3 p) {
    float v = 0.0;
    float a = 0.5;
    for (int i = 0; i < 3; i++) {
        v += a * vnoise3(p);
        p = p * 2.07 + vec3(3.7, 9.1, 1.3);
        a *= 0.5;
    }
    return v * 1.1428;
}

float fbm3warpW(vec3 p) {
    float v = 0.0;
    float a = 0.55;
    for (int i = 0; i < 2; i++) {
        v += a * vnoise3(p);
        p = p * 2.13 + vec3(6.1, 2.9, 4.3);
        a *= 0.5;
    }
    return v * 1.2121;
}

vec3 rotY3(vec3 v, float a) {
    float c = cos(a), s = sin(a);
    return vec3(v.x * c + v.z * s, v.y, -v.x * s + v.z * c);
}

float hgPhase(float cosT, float g) {
    float g2 = g * g;
    float d = max(0.09, 1.0 + g2 - 2.0 * g * cosT);
    return (1.0 - g2) / (4.0 * 3.14159265 * d * sqrt(d));
}

float fogSampleDensity(vec3 pos, vec3 windSlow, vec3 windFast, bool fastShadow) {
    float relY = pos.y - uFogHeight;
    float hScale = max(4.0, uFogFalloff);

    float groundMul = (uFogStyle == 5) ? 0.24   // Swamp hugs floor tightly
                    : (uFogStyle == 0) ? 0.34   // Morning mist
                    : (uFogStyle == 6) ? 0.90   // Silent Hill tall wall
                    : (uFogStyle == 1) ? 0.70   // Dense valley
                    : (uFogStyle == 3) ? 0.58   // Storm bank
                    : (uFogStyle == 4 || uFogStyle == 7) ? 0.44
                    : (uFogStyle == 8) ? 0.40 : 0.30;

    float groundH = max(2.8, hScale * groundMul);
    // Billowing fog top surface: the layer's ceiling undulates with the same drifting noise field,
    // so the mist rolls in waves instead of ending at one dead-flat virtual plane.
    float topN = fastShadow ? 0.5 : vnoise3(vec3(pos.xz * 0.030 + windSlow.xz * 0.35, 7.31));
    float topWave = fastShadow ? 0.0 : (topN - 0.5) * hScale * 0.55;
    if (!fastShadow) {
        // Second travelling wave so the fog ceiling rolls downwind instead of sitting on one noise octave
        float perp = dot(pos.xz, vec2(-uWindDir.y, uWindDir.x));
        topWave += sin(dot(pos.xz, uWindDir) * 0.045 - uTime * (0.25 + 0.55 * max(0.0, uWindSpeed))
                     + sin(perp * 0.030 + uTime * 0.17) * 1.3) * hScale * 0.16;
    }
    float relYT = relY - topWave;
    float groundBand = exp(-max(0.0, relYT + 1.2) / groundH);
    float atmosH = (uFogStyle == 6) ? hScale * 3.0 : (uFogStyle == 1 ? hScale * 2.2 : hScale * 1.35);
    float atmosBand = exp(-max(0.0, relYT + 2.0) / atmosH);

    float baseWeight = (uFogStyle == 6) ? (groundBand * 1.65 + atmosBand * 1.15)
                     : (uFogStyle == 1) ? (groundBand * 1.45 + atmosBand * 0.72)
                     : (uFogStyle == 5) ? (groundBand * 1.55 + atmosBand * 0.22)
                     : (uFogStyle == 0) ? (groundBand * 1.18 + atmosBand * 0.36)
                     : (uFogStyle == 3) ? (groundBand * 1.05 + atmosBand * 0.52)
                     : (uFogStyle == 4) ? (groundBand * 0.96 + atmosBand * 0.48)
                     : (uFogStyle == 7) ? (groundBand * 0.85 + atmosBand * 0.45)
                     : (uFogStyle == 8) ? (groundBand * 1.00 + atmosBand * 0.55)
                                        : (groundBand * 0.55 + atmosBand * 0.24);
    if (baseWeight < 0.03) {
        return 0.0;
    }
    // Soft eroded ceiling: the layer top breaks into wisps instead of ending on one
    // plane. topN is the same field that waves the ceiling, so bumps and erosion line up.
    float nearTop = smoothstep(hScale * 0.05, hScale * 1.15, relYT);
    float ceilK = mix(0.40, 1.20, topN);
    baseWeight *= mix(1.0, ceilK, nearTop * 0.62);
    if (!fastShadow) {
        // Laminar strata in the upper layer (thin stratus sheets): subtle horizontal banding aloft
        baseWeight *= 1.0 + 0.09 * sin(relY * 0.45 - uTime * 0.05 + (topN - 0.5) * 4.0) * nearTop;
        // Mid-scale billow detail on the ceiling (R27): ~8 m lumps so the layer top reads
        // as a textured fog sea from above instead of one flat sheet.
        float topDetail = vnoise3(vec3(pos.xz * 0.13 + windSlow.xz * 0.45, pos.y * 0.06 + uTime * 0.010));
        baseWeight *= mix(1.0, 0.68 + 0.64 * topDetail, nearTop * 0.38);
    }
    if (uDrift <= 0.01) {
        return baseWeight;
    }
    float freqXZ = (uFogStyle == 3) ? 0.052 : (uFogStyle == 5 ? 0.082 : (uFogStyle == 0 ? 0.068 : 0.048));
    // Domain warp: bends the noise field so banks curl and break like real mist, never uniform gradient soup
    float shearK = 1.0 + clamp(relY, 0.0, 45.0) * 0.010 * (0.4 + 0.6 * max(0.0, uWindSpeed));
    vec3 wp3 = pos + windSlow * shearK;
    if (!fastShadow) {
        wp3.xz += vec2(vnoise3(vec3(pos.xz * 0.018 + windSlow.xz * 0.20, 3.7)) - 0.5,
                       vnoise3(vec3(pos.xz * 0.018 + windSlow.xz * 0.20, 9.2)) - 0.5) * (7.0 * uDrift);
    }
    vec3 q = wp3 * vec3(freqXZ, 0.14, freqXZ);
    q += vec3(uTime * 0.006, uTime * 0.0025, -uTime * 0.005) * (0.4 + 0.6 * max(0.0, uWindSpeed));
    float n = fastShadow ? vnoise3(q) : mistNoise(q, windFast);
    float halfW = mix(0.32, 0.10, clamp(uContrast, 0.0, 1.5) / 1.5);
    float sculpted = smoothstep(0.5 - halfW, 0.5 + halfW, n);
    // Wider bank/gap contrast: clear lanes between rolling banks become visible 3D structure
    float minP = (uFogStyle == 6) ? 0.36 : (uFogStyle == 1 ? 0.24 : (uFogStyle == 0 || uFogStyle == 5) ? 0.12 : 0.15);
    float maxP = (uFogStyle == 0 || uFogStyle == 5) ? 2.55 : (uFogStyle == 1 || uFogStyle == 6 ? 2.55 : 2.15);
    float wisp = mix(1.0, mix(minP, maxP, sculpted), uDrift * (0.68 + 0.32 * groundBand));
    float swell = 0.86 + 0.20 * sin(uTime * 0.28 * max(0.2, uWindSpeed) + dot(pos.xz, uWindDir) * 0.045)
                       + 0.11 * sin(dot(pos.xz, vec2(-uWindDir.y, uWindDir.x)) * 0.081 - uTime * 0.19 * max(0.2, uWindSpeed));
    // Close-range lace: the fine octave already inside n carves lacy holes in near
    // banks; faded with distance so far fog stays smooth aerial haze.
    float camD = length(pos - uCamPos);
    float nearK = fastShadow ? 0.0 : exp(-camD * 0.025);
    float lace = mix(1.0, 0.66 + 0.62 * smoothstep(0.25, 0.75, n), nearK * 0.65);
    // Guaranteed mist floor near the camera (R27 iter2): lanes between banks thin
    // the fog but never open a transparent tunnel -- real ground fog is always
    // present around you, it only thickens and thins as it drifts.
    float nearFloor = fastShadow ? 0.0 : exp(-camD * 0.030);
    return baseWeight * (wisp * swell * lace + 0.22 * nearFloor);
}

void main() {
    if (uStrength <= 0.002) {
        fragColor = vec4(0.0);
        return;
    }
    float depth = texture(uDepth, vUv).r;
    bool isSky = depth >= 0.99995;

    vec4 clip = vec4(vUv * 2.0 - 1.0, isSky ? 1.0 : depth * 2.0 - 1.0, 1.0);
    vec4 viewP = uInvProj * clip;
    if (abs(viewP.w) < 1e-6) {
        fragColor = vec4(0.0);
        return;
    }
    vec3 viewPos = viewP.xyz / viewP.w;
    vec3 relPos = (uInvView * vec4(viewPos, 0.0)).xyz;
    float dist = isSky ? min(max(uViewDist * 1.15, uFogEnd), 160.0) : length(viewPos);
    vec3 rayDir = relPos / max(1e-5, length(relPos));

    if (isSky && uKeepSpace > 0.5 && rayDir.y > 0.045) {
        fragColor = vec4(0.0);
        return;
    }
    if (!isSky && uPlayerMin.w > 0.5) {
        vec3 wp = uCamPos + relPos;
        if (wp.x >= uPlayerMin.x && wp.x <= uPlayerMax.x
                && wp.y >= uPlayerMin.y && wp.y <= uPlayerMax.y
                && wp.z >= uPlayerMin.z && wp.z <= uPlayerMax.z) {
            fragColor = vec4(0.0);
            return;
        }
    }

    float cosTheta = dot(rayDir, uSunDir);
    float mieCore = hgPhase(cosTheta, 0.78) * 0.28;
    float mieWide = hgPhase(cosTheta, 0.34) * 0.34;
    float sunHeight = smoothstep(-0.14, 0.24, uSunDir.y);
    float scatter = clamp((mieCore + mieWide) * uRays * (0.35 + 0.65 * sunHeight), 0.0, 1.45);

    float dayK = clamp(0.26 + 0.74 * uDaylight, 0.22, 1.0);
    vec3 styleTint = (uFogStyle == 0) ? mix(uFogColor, vec3(0.88, 0.92, 0.98), 0.30 * uDaylight * uDaylight)
                   : (uFogStyle == 1) ? mix(uFogColor, vec3(0.76, 0.83, 0.92), 0.26 * uDaylight)
                   : (uFogStyle == 3) ? mix(uFogColor, vec3(0.18, 0.24, 0.36), 0.48)
                   : (uFogStyle == 4) ? mix(uFogColor, vec3(0.92, 0.74, 0.50), 0.42 * dayK)
                   : (uFogStyle == 5) ? mix(uFogColor, vec3(0.42, 0.54, 0.40), 0.52)
                   : (uFogStyle == 6) ? mix(uFogColor, vec3(0.78, 0.80, 0.82), 0.68)
                   : (uFogStyle == 7) ? mix(uFogColor, vec3(0.98, 0.76, 0.52), 0.50)
                   : (uFogStyle == 8) ? mix(uFogColor, vec3(0.10, 0.14, 0.28), 0.62)
                                      : uFogColor;
    vec3 baseCool = styleTint * vec3(0.85, 0.93, 1.08) * (uKeepSpace > 0.5 ? 0.30 : (0.52 + 0.48 * dayK));
    vec3 warmRef = mix(uScatterColor, vec3(1.0, 0.86, 0.64), 0.45 * clamp(uSunWarmth, 0.0, 1.5));
    vec3 baseWarm = mix(styleTint, warmRef, 0.78 * min(1.0, uSunWarmth)) * (1.0 + 0.18 * uDaylight);
    vec3 flashCol = vec3(0.74, 0.86, 1.0) * uFlash;

    if (isSky) {
        float hSpan = (uFogStyle == 6) ? 3.2
                    : (uFogStyle == 1) ? 4.2
                    : (uFogStyle == 0) ? 5.2
                    : (uFogStyle == 3) ? 4.5 : 6.2;
        if (uKeepSpace > 0.5) hSpan = 18.0;
        float band = exp(-max(0.0, rayDir.y + 0.015) * hSpan);
        float wSpd = 2.6 * max(0.0, uWindSpeed);
        vec3 hPos = uCamPos + rayDir * 60.0 + vec3(uWindDir.x, 0.0, uWindDir.y) * (uTime * wSpd);
        float hWave = uDrift > 0.01 ? mix(0.55, 1.52, vnoise3(hPos * vec3(0.036, 0.07, 0.036))) : 1.0;
        if (uDrift > 0.01) {
            // Counter-scrolling patch layer: horizon fog breaks into moving lobes, never one flat slab
            float hPatch = vnoise3(hPos * vec3(0.105, 0.16, 0.105) - vec3(uWindDir.x, 0.0, uWindDir.y) * (uTime * 0.9 * max(0.0, uWindSpeed)));
            hWave *= mix(0.62, 1.38, hPatch);
        }
        float skyBoost = (uFogStyle == 6) ? 1.25 : (uFogStyle == 1 ? 1.15 : (uFogStyle == 0 ? 1.06 : 1.0));
        float skyA = clamp(band * hWave * uStrength * min(0.98, (0.52 + uDensity * 0.60) * skyBoost)
                * (uKeepSpace > 0.5 ? 0.22 : 1.0), 0.0, 0.97);
        if (skyA <= 0.004) {
            fragColor = vec4(0.0);
            return;
        }
        vec3 col = mix(baseCool, baseWarm, pow(max(0.0, cosTheta), 2.3) * 0.78 * uRays);
        col += uScatterColor * mieCore * 0.62 * uRays * sunHeight + flashCol * 0.72;
        // Sun glare shining through the fog bank: tight disc sparkle + wide warm halo toward the sun
        col += (vec3(1.0, 0.92, 0.78) * pow(max(cosTheta, 0.0), 180.0) * 0.42
              + vec3(1.0, 0.88, 0.70) * pow(max(cosTheta, 0.0), 24.0) * 0.10
              + uScatterColor * pow(max(cosTheta, 0.0), 10.0) * 0.14) * uGlare * uRays * sunHeight;
        fragColor = vec4(clamp(col, 0.0, 1.0), skyA);
        return;
    }

    // Fog starts almost at the camera (no clear vanilla bubble around the player)
    float startDist = max(0.8, min(uFogStart * 0.14, 7.0));
    float marchMax = min(dist, max(uViewDist * 1.05, 100.0));
    if (marchMax <= startDist + 0.25) {
        fragColor = vec4(0.0);
        return;
    }

    int steps = (uQuality >= 2) ? 14 : (uQuality == 1 ? 11 : 8);
    float span = marchMax - startDist;
    float jitter = ign(gl_FragCoord.xy + fract(uTime * 0.37) * 19.0);
    float baseSpd = (uFogStyle == 3) ? 4.8 : (uFogStyle == 0 ? 2.6 : 2.1);
    float windSpd = baseSpd * max(0.0, uWindSpeed);
    vec3 windSlow = vec3(uWindDir.x, 0.0, uWindDir.y) * (uTime * windSpd);
    vec3 windFast = vec3(uWindDir.x, 0.0, uWindDir.y) * (uTime * windSpd * 0.22);
    vec3 sunStep = uSunDir * 3.8;

    float styleK = (uFogStyle == 6) ? 2.35
                 : (uFogStyle == 1) ? 1.85
                 : (uFogStyle == 0) ? 1.78
                 : (uFogStyle == 3) ? 1.38
                 : (uFogStyle == 5) ? 1.65
                 : (uFogStyle == 4 || uFogStyle == 7) ? 1.15
                 : (uFogStyle == 8) ? 1.25 : 0.98;

    float transmittance = 1.0;
    vec3 inScatter = vec3(0.0);
    vec3 fogCentroid = vec3(0.0);
    float fogWsum = 0.0;
    float sigmaScale = (0.030 + 0.046 * uDensity) * styleK * clamp(uStrength, 0.0, 1.35);
    // Standing inside the layer thickens the air around the camera (dense world fog, not a distant backdrop)
    float camRelY = uCamPos.y - uFogHeight;
    sigmaScale *= 1.0 + 0.45 * exp(-max(camRelY, 0.0) / max(4.0, uFogFalloff));
    float invSteps = 1.0 / float(steps);
    float nearFadeSpan = max(1.4, uFogStart * 0.38 + 1.5);

    for (int i = 0; i < 16; i++) {
        if (i >= steps) break;
        float t0 = (float(i) + jitter) * invSteps;
        float t1 = (float(i) + 1.0 + jitter) * invSteps;
        float d0 = startDist + span * (t0 * t0 * 0.56 + t0 * 0.44);
        float d1 = startDist + span * (t1 * t1 * 0.56 + t1 * 0.44);
        float ds = max(0.3, d1 - d0);
        float dm = 0.5 * (d0 + d1);
        vec3 p = uCamPos + rayDir * dm;

        float dens = fogSampleDensity(p, windSlow, windFast, false);
        if (dens <= 0.005) {
            continue;
        }
        float nearFade = smoothstep(startDist, startDist + nearFadeSpan, dm);
        float farBoost = 1.0 + 0.50 * smoothstep(15.0, 90.0, dm);
        float sigma = dens * sigmaScale * nearFade * farBoost;
        float stepT = exp(-sigma * ds);

        float sunLit = 0.55;
        if (uQuality >= 1 && sunHeight > 0.04 && dens > 0.08) {
            // Fast 1-octave shadow tap only inside visible mist pockets
            float dSun = fogSampleDensity(p + sunStep, windSlow, windFast, true);
            if (uQuality >= 2) {
                // Ultra only: second nearer tap averages the shadow so sunlit crests shade smoothly
                dSun = 0.5 * (dSun + fogSampleDensity(p + sunStep * 0.45, windSlow, windFast, true));
            }
            float sunRaw = clamp(exp(-dSun * 1.05) * 1.22, 0.10, 1.04);
            sunLit = mix(0.34, sunRaw, 0.78); // multiple scattering fills shadowed cores, pockets stay readable
        } else {
            sunLit = clamp(0.45 + (p.y - uFogHeight) * 0.04, 0.22, 0.96);
        }

        float hK = clamp((p.y - uFogHeight) / max(6.0, uFogFalloff * 1.6), 0.0, 1.0);
        // Sky-lit top over a dimmer interior: the vertical gradient is what makes
        // the layer read as real air instead of uniform soup.
        float ambMix = clamp(hK * 0.55 + sunLit * 0.45, 0.0, 1.0);
        vec3 ambientFog = baseCool * mix(0.55, 1.35, ambMix);
        // Powder effect: thin sunward edges catch forward scatter, dense cores stay soft
        float powder = 0.78 + 0.42 * exp(-dens * 1.6);
        vec3 sunGlow = baseWarm * (sunLit * (0.32 + 1.65 * scatter)) * powder * (0.70 + 0.45 * sunLit) + uScatterColor * (mieCore * sunLit * 0.68) * (0.70 + 0.30 * powder);
        vec3 stepLight = ambientFog + sunGlow * sunHeight + flashCol * (0.38 + 0.90 * dens)
                         + vec3(1.0, 0.92, 0.78) * (pow(max(cosTheta, 0.0), 180.0) * 0.30 + pow(max(cosTheta, 0.0), 24.0) * 0.08) * uGlare * uRays * sunHeight;
        // Aerial perspective: deeper steps melt toward cool sky ambient (distance haze layering)
        float depthHaze = 1.0 - exp(-dm * 0.006);
        stepLight = mix(stepLight, baseCool * 1.12 + uScatterColor * mieWide * 0.35 * sunHeight, depthHaze * 0.30);
        if (uQuality >= 1 && dens > 0.08) {
            float mottle = vnoise3(p * vec3(0.045, 0.09, 0.045) + windSlow * 0.25 + vec3(0.0, uTime * 0.004, 0.0));
            stepLight *= mix(vec3(0.80, 0.88, 1.10), vec3(1.14, 1.05, 0.92), mottle);
            float crest = vnoise3(vec3(p.xz * 0.13 + windSlow.xz * 0.45, p.y * 0.06 + uTime * 0.010));
            stepLight *= mix(0.78, 1.26, crest * (0.30 + 0.70 * hK));
        }

        float wStep = transmittance * (1.0 - stepT);
        inScatter += transmittance * stepLight * (1.0 - stepT);
        fogCentroid += p * wStep;
        fogWsum += wStep;
        transmittance *= stepT;
        if (transmittance < 0.03) {
            break;
        }
    }

    float fogAlpha = clamp(1.0 - transmittance, 0.0, 0.97);
    float edgeStart = max(uFogStart * 0.55, uViewDist * (uFogStyle == 1 || uFogStyle == 6 ? 0.28 : 0.42));
    float edgeEnd = max(edgeStart + 10.0, min(uViewDist * 0.95, uFogEnd * 1.12));
    float chunkMelt = smoothstep(edgeStart, edgeEnd, dist);
    if (chunkMelt > 0.005) {
        // Patchy horizon melt: one noise value drives BOTH the melt colour shading and
        // its alpha, so the far edge dissolves into drifting light/dark lobes instead
        // of one uniform slab colour (visible on flat worlds at low view distance).
        float meltNoise = uDrift > 0.01 ? vnoise3(vec3(rayDir.xz * 7.0 + windSlow.xz * 0.02, 4.2)) : 0.5;
        vec3 meltCol = (mix(baseCool, baseWarm, pow(max(0.0, cosTheta), 2.3) * 0.68 * uRays) + flashCol * 0.60
                       + vec3(1.0, 0.90, 0.74) * (pow(max(cosTheta, 0.0), 120.0) * 0.38 + pow(max(cosTheta, 0.0), 20.0) * 0.06) * uGlare * uRays * sunHeight)
                       * mix(0.80, 1.14, meltNoise);
        float meltStrength = clamp(chunkMelt * clamp(uStrength * (uKeepSpace > 0.5 ? 0.30 : 0.99), 0.0, 0.97)
                                   * mix(0.82, 1.22, meltNoise), 0.0, 0.97);
        vec3 curCol = fogAlpha > 0.001 ? inScatter / fogAlpha : meltCol;
        float outA = max(fogAlpha, meltStrength);
        vec3 blended = mix(curCol, meltCol, chunkMelt * 0.78);
        inScatter = blended * outA;
        fogAlpha = outA;
    }

    // R30: cloud shadows. A cheap 2-octave field in world XZ, drifted with the
    // fog wind and offset opposite the sun azimuth (shadows fall away from the
    // sun), darkens whole lobes of the fog sea in sync with the dome clouds.
    // Sampled ONCE per fragment at the fog-mass centroid -- one extra noise
    // pair per pixel total, not per march step.
    if (fogWsum > 0.002 && uCloudCover > 0.30 && sunHeight > 0.03) {
        vec3 cp = fogCentroid / fogWsum;
        float covK = smoothstep(0.25, 0.70, uCloudCover);
        vec3 sunW = rotY3(normalize(uSunDir), uSkyYaw);
        vec2 sOff = -sunW.xz / max(sunW.y, 0.30) * 110.0;
        float sLen = length(sOff);
        if (sLen > 170.0) sOff *= 170.0 / sLen;
        vec2 sp = cp.xz + sOff;
        vec2 drift = vec2(uTime * 3.0, uTime * 1.1);
        float midY = uCamPos.y + 64.0 + 88.0 * 0.45;
        vec3 q = vec3(sp.x * 0.0165 - drift.x * 0.0165,
                      midY * 0.34 * 0.0165,
                      sp.y * 0.0165 - drift.y * 0.0165);
        q += vec3(uTime * 0.010, uTime * 0.013, -uTime * 0.008);
        vec3 warp = vec3(fbm3warpW(q * 0.85 + vec3(4.7, 1.3, 8.2)),
                         fbm3warpW(q * 0.85 + vec3(9.2, 5.5, 2.8)),
                         fbm3warpW(q * 0.85 + vec3(1.9, 7.4, 4.1)));
        vec3 wq = q + (warp - 0.5) * 2.4;
        float billow = fbm3lightW(vec3(wq.x * 0.85, wq.y * 0.66, wq.z * 0.85));
        float shape = clamp((billow * 0.777 - 0.04) * 1.62 - 0.30, 0.0, 1.0);
        float shThresh = mix(0.80, 0.20, pow(clamp(uCloudCover, 0.0, 1.0), 0.8));
        float cloudSh = smoothstep(shThresh, shThresh + 0.16, shape) * covK * sunHeight;
        inScatter *= mix(1.0, 0.44, cloudSh);
    }

    if (fogAlpha <= 0.004) {
        fragColor = vec4(0.0);
        return;
    }
    vec3 finalCol = inScatter / max(0.004, fogAlpha);
    finalCol = finalCol / (1.0 + max(vec3(0.0), finalCol - vec3(0.82)) * 0.55);
    if (any(isnan(finalCol)) || any(isinf(finalCol))) {
        fragColor = vec4(0.0);
        return;
    }
    fragColor = vec4(clamp(finalCol, 0.0, 1.0), fogAlpha);
}
