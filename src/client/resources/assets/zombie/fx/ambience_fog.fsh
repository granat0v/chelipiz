#version 330 core

// Dynamic, physically grounded volumetric fog (BSL / Complementary / Silent Hill / Morning Mist):
// - Fog styles (uFogStyle):
//     0 = Morning mist  (thick milky-silver ground mist rolling smoothly across grass & valleys, warm sun glow)
//     1 = Dense valley  (heavy cinematic fog wall with swirling low banks & deep aerial perspective)
//     2 = Atmospheric   (light clear-day aerial scatter)
//     3 = Storm bank    (ragged dark billowing storm fronts rushing along wind direction, flashes in lightning)
// - Adaptive 8 / 12 / 16 step raymarch with Interleaved Gradient Noise jitter (smooth, zero banding)
// - Two moving 3D noise octaves (slow drifting body + fast curling wisps along wind direction uWindDir)
// - Directional sun self-shadowing (warm sunlit crests vs cool blue-silver troughs)
// - Seamless chunk-edge melt keeping dark space/black-hole zeniths pure black

in vec2 vUv;
out vec4 fragColor;

uniform sampler2D uDepth;
uniform mat4 uInvProj;
uniform mat4 uInvView;
uniform vec3 uCamPos;       // absolute world camera position
uniform float uTime;
uniform float uStrength;    // 0..1 overall fog blend
uniform float uFogStart;    // distance (blocks) where fog begins
uniform float uFogEnd;      // distance (blocks) where horizon reaches full density
uniform float uFogHeight;   // base world Y of dense ground mist (auto-tracks player ground!)
uniform float uFogFalloff;  // vertical height scale (blocks)
uniform float uDensity;     // density multiplier
uniform float uDrift;       // 0..1 wind-blown 3D mist bank modulation
uniform float uRays;        // 0..1 sun/moon scattering strength
uniform float uFlash;       // 0..1 lightning flash illumination
uniform float uKeepSpace;   // 1 on Black Hole / Deep Space so upper sky stays pure dark cosmos
uniform float uViewDist;    // chunk render distance in blocks (for seamless chunk-edge melt)
uniform float uDaylight;    // 0..1 ambient daylight level
uniform int uFogStyle;      // 0 morning mist, 1 dense valley, 2 atmospheric, 3 storm bank
uniform int uQuality;       // 0 fast (8 steps), 1 balanced (12 steps), 2 ultra (16 steps)
uniform vec2 uWindDir;      // unit horizontal wind vector
uniform vec3 uSunDir;       // normalized light direction in world space
uniform vec3 uFogColor;     // base fog tint
uniform vec3 uScatterColor; // sun/moon scatter tint

float hash12(vec2 p) {
    vec3 p3 = fract(vec3(p.xyx) * 0.1031);
    p3 += dot(p3, p3.yzx + 33.33);
    return fract((p3.x + p3.y) * p3.z);
}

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

float mistNoise(vec3 p, vec3 windVecFast) {
    float n1 = vnoise3(p);
    if (uQuality <= 0) {
        return n1;
    }
    // Second faster curling octave makes fog breathe & roll visibly over grass & between trees
    float n2 = vnoise3(p * 2.25 + windVecFast + vec3(3.7, 1.9, 5.1));
    if (uQuality == 1) {
        return n1 * 0.62 + n2 * 0.38;
    }
    float n3 = vnoise3(p * 4.5 + windVecFast * 1.4 + vec3(7.3, 4.1, 2.7));
    return n1 * 0.52 + n2 * 0.30 + n3 * 0.18;
}

float hgPhase(float cosT, float g) {
    float g2 = g * g;
    float d = max(0.08, 1.0 + g2 - 2.0 * g * cosT);
    return (1.0 - g2) / (4.0 * 3.14159265 * d * sqrt(d));
}

// Style-tuned density profile anchored dynamically to terrain height
float fogSampleDensity(vec3 pos, vec3 windSlow, vec3 windFast) {
    float relY = pos.y - uFogHeight;
    float hScale = max(4.5, uFogFalloff);

    float groundH = (uFogStyle == 0) ? max(3.2, hScale * 0.34)   // Morning mist: hugs ground lushly
                  : (uFogStyle == 1) ? max(6.0, hScale * 0.68)   // Dense valley: tall thick wall
                  : (uFogStyle == 3) ? max(5.0, hScale * 0.58)   // Storm bank: rolling wall
                                     : max(3.0, hScale * 0.30);  // Atmospheric

    float groundBand = exp(-max(0.0, relY + 1.2) / groundH);
    float atmosH = (uFogStyle == 1) ? hScale * 2.2 : hScale * 1.35;
    float atmosBand = exp(-max(0.0, relY + 2.0) / atmosH);

    float baseWeight = (uFogStyle == 0) ? (groundBand * 1.18 + atmosBand * 0.36)
                     : (uFogStyle == 1) ? (groundBand * 1.45 + atmosBand * 0.72)
                     : (uFogStyle == 3) ? (groundBand * 1.05 + atmosBand * 0.52)
                                        : (groundBand * 0.55 + atmosBand * 0.24);
    if (baseWeight < 0.015) {
        return 0.0;
    }

    float wisp = 1.0;
    if (uDrift > 0.01) {
        // Two-scale sculpted plumes (big billowing banks + soft moving ground tongues)
        float freqXZ = (uFogStyle == 3) ? 0.052 : (uFogStyle == 0 ? 0.068 : 0.048);
        vec3 q = (pos + windSlow) * vec3(freqXZ, 0.145, freqXZ);
        float n = mistNoise(q, windFast);
        // Stronger contrast in Morning Mist / Storm Bank so drifting patches read unmistakably
        float lo = (uFogStyle == 0 || uFogStyle == 3) ? 0.28 : 0.22;
        float hi = (uFogStyle == 0 || uFogStyle == 3) ? 0.74 : 0.80;
        float sculpted = smoothstep(lo, hi, n);
        float minP = (uFogStyle == 1) ? 0.45 : 0.14;
        float maxP = (uFogStyle == 0) ? 2.25 : (uFogStyle == 1 ? 2.35 : 2.10);
        wisp = mix(1.0, mix(minP, maxP, sculpted), uDrift * (0.68 + 0.32 * groundBand));

        // Extra dynamic breathing wave pulsing density over time so fog feels genuinely alive
        float swell = 0.86 + 0.22 * sin(uTime * 0.28 + dot(pos.xz, uWindDir) * 0.045);
        wisp *= swell;
    }
    return baseWeight * wisp;
}

void main() {
    if (uStrength <= 0.002) {
        discard;
    }
    float depth = texture(uDepth, vUv).r;
    bool isSky = depth >= 0.99995;

    vec4 clip = vec4(vUv * 2.0 - 1.0, isSky ? 1.0 : depth * 2.0 - 1.0, 1.0);
    vec4 viewP = uInvProj * clip;
    if (abs(viewP.w) < 1e-6) {
        discard;
    }
    vec3 viewPos = viewP.xyz / viewP.w;
    vec3 relPos = (uInvView * vec4(viewPos, 0.0)).xyz;
    float dist = isSky ? min(max(uViewDist * 1.15, uFogEnd), 160.0) : length(viewPos);
    vec3 rayDir = relPos / max(1e-5, length(relPos));

    // Preserve pure dark space/black hole/stars above the low horizon
    if (isSky && uKeepSpace > 0.5 && rayDir.y > 0.045) {
        discard;
    }

    float cosTheta = dot(rayDir, uSunDir);
    float mieCore = hgPhase(cosTheta, 0.78) * 0.28;
    float mieWide = hgPhase(cosTheta, 0.34) * 0.34;
    float sunHeight = smoothstep(-0.14, 0.24, uSunDir.y);
    float scatter = clamp((mieCore + mieWide) * uRays * (0.35 + 0.65 * sunHeight), 0.0, 1.25);

    // Rich style-dependent color palette: milky-amber morning mist, moody cobalt storm banks, cool valley haze
    float dayK = clamp(0.26 + 0.74 * uDaylight, 0.22, 1.0);
    // Avoid brightening dark storm / night fog into flat milky grey
    vec3 styleTint = (uFogStyle == 0) ? mix(uFogColor, vec3(0.88, 0.92, 0.98), 0.30 * uDaylight * uDaylight)
                   : (uFogStyle == 1) ? mix(uFogColor, vec3(0.76, 0.83, 0.92), 0.26 * uDaylight)
                   : (uFogStyle == 3) ? mix(uFogColor, vec3(0.18, 0.24, 0.36), 0.48)
                                      : uFogColor;
    vec3 baseCool = styleTint * vec3(0.85, 0.93, 1.08) * (uKeepSpace > 0.5 ? 0.30 : (0.52 + 0.48 * dayK));
    vec3 baseWarm = (uFogStyle == 0)
            ? mix(styleTint, mix(uScatterColor, vec3(1.0, 0.90, 0.74), 0.45), 0.82) * (1.0 + 0.20 * uDaylight)
            : mix(styleTint, uScatterColor, 0.78) * (1.0 + 0.14 * uDaylight);
    vec3 flashCol = vec3(0.74, 0.86, 1.0) * uFlash;

    // Sky horizon mist band (melts sky seamlessly with rolling drifting wave crest!)
    if (isSky) {
        float hSpan = (uFogStyle == 1) ? 4.2
                    : (uFogStyle == 0) ? 5.2
                    : (uFogStyle == 3) ? 4.5 : 6.4;
        if (uKeepSpace > 0.5) hSpan = 18.0;
        float band = exp(-max(0.0, rayDir.y + 0.015) * hSpan);
        vec3 hPos = uCamPos + rayDir * 60.0 + vec3(uWindDir.x, 0.0, uWindDir.y) * (uTime * 2.8);
        float hWave = uDrift > 0.01 ? mix(0.78, 1.28, mistNoise(hPos * vec3(0.036, 0.07, 0.036), vec3(0.0))) : 1.0;
        float skyBoost = (uFogStyle == 1) ? 1.15 : (uFogStyle == 0 ? 1.06 : 1.0);
        float skyA = clamp(band * hWave * uStrength * min(0.98, (0.48 + uDensity * 0.54) * skyBoost)
                * (uKeepSpace > 0.5 ? 0.22 : 1.0), 0.0, 0.97);
        if (skyA <= 0.004) {
            discard;
        }
        vec3 col = mix(baseCool, baseWarm, pow(max(0.0, cosTheta), 2.3) * 0.78 * uRays);
        col += uScatterColor * mieCore * 0.62 * uRays * sunHeight + flashCol * 0.72;
        col += (hash12(gl_FragCoord.xy) - 0.5) * (1.1 / 255.0);
        fragColor = vec4(clamp(col, 0.0, 1.0), skyA);
        return;
    }

    float marchMax = min(dist, max(uViewDist * 1.05, 110.0));
    float startDist = min(marchMax, 1.6);
    if (marchMax <= startDist + 0.25) {
        discard;
    }

    int steps = (uQuality >= 2) ? 16 : (uQuality == 1 ? 12 : 8);
    float span = marchMax - startDist;
    float jitter = ign(gl_FragCoord.xy + fract(uTime * 0.41) * 23.0);
    float windSpeed = (uFogStyle == 3) ? 4.8 : (uFogStyle == 0 ? 2.6 : 2.1);
    vec3 windSlow = vec3(uWindDir.x, 0.0, uWindDir.y) * (uTime * windSpeed);
    vec3 windFast = vec3(uWindDir.x, 0.0, uWindDir.y) * (uTime * windSpeed * 0.22);
    vec3 sunStep = uSunDir * 3.4;

    // Style optical thickness multiplier (Dense valley & Morning mist feel genuinely thick & tangible!)
    float styleK = (uFogStyle == 1) ? 1.85
                 : (uFogStyle == 0) ? 1.48
                 : (uFogStyle == 3) ? 1.38
                                    : 0.68;

    float transmittance = 1.0;
    vec3 inScatter = vec3(0.0);
    float sigmaScale = (0.022 + 0.036 * uDensity) * styleK * clamp(uStrength, 0.0, 1.30);
    float invSteps = 1.0 / float(steps);
    float nearStart = (uFogStyle == 1) ? 2.5 : (uFogStyle == 0 ? 3.5 : 5.5);

    for (int i = 0; i < 16; i++) {
        if (i >= steps) break;
        float t0 = (float(i) + jitter) * invSteps;
        float t1 = (float(i) + 1.0 + jitter) * invSteps;
        // Dense resolution right around player, trees and mid-ground rolling mist tongues
        float d0 = startDist + span * (t0 * t0 * 0.58 + t0 * 0.42);
        float d1 = startDist + span * (t1 * t1 * 0.58 + t1 * 0.42);
        float ds = max(0.25, d1 - d0);
        float dm = 0.5 * (d0 + d1);
        vec3 p = uCamPos + rayDir * dm;

        float dens = fogSampleDensity(p, windSlow, windFast);
        if (dens <= 0.004) {
            continue;
        }

        float nearFade = smoothstep(nearStart * 0.4, nearStart * 2.2, dm);
        float sigma = dens * sigmaScale * nearFade;
        float stepT = exp(-sigma * ds);

        // Directional self-shadowing gives every mist bank true sunlit warm tops & cool shaded bases
        float sunLit = 0.55;
        if (uQuality >= 1 && sunHeight > 0.02) {
            float dSun = fogSampleDensity(p + sunStep, windSlow, windFast);
            sunLit = clamp(exp(-dSun * 1.10) * 1.25, 0.16, 1.05);
        } else {
            sunLit = clamp(0.45 + (p.y - uFogHeight) * 0.04, 0.22, 0.96);
        }

        vec3 ambientFog = mix(baseCool * 0.74, baseCool * 1.12, clamp(sunLit * 0.7 + 0.2, 0.0, 1.0));
        vec3 sunGlow = baseWarm * (sunLit * (0.30 + 1.05 * scatter)) + uScatterColor * (mieCore * sunLit * 0.72);
        vec3 stepLight = ambientFog + sunGlow * sunHeight + flashCol * (0.38 + 0.92 * dens);

        inScatter += transmittance * stepLight * (1.0 - stepT);
        transmittance *= stepT;
        if (transmittance < 0.025) {
            break;
        }
    }

    float fogAlpha = clamp(1.0 - transmittance, 0.0, 0.97);

    // Seamless aerial horizon fade hides the vanilla chunk cutoff edge completely
    float edgeStart = max(uFogStart * 0.55, uViewDist * (uFogStyle == 1 ? 0.30 : 0.42));
    float edgeEnd = max(edgeStart + 10.0, min(uViewDist * 0.95, uFogEnd * 1.12));
    float chunkMelt = smoothstep(edgeStart, edgeEnd, dist);
    if (chunkMelt > 0.005) {
        vec3 meltCol = mix(baseCool, baseWarm, pow(max(0.0, cosTheta), 2.3) * 0.68 * uRays) + flashCol * 0.60;
        float meltStrength = chunkMelt * clamp(uStrength * (uKeepSpace > 0.5 ? 0.30 : 0.99), 0.0, 0.97);
        vec3 curCol = fogAlpha > 0.001 ? inScatter / fogAlpha : meltCol;
        float outA = max(fogAlpha, meltStrength);
        vec3 blended = mix(curCol, meltCol, smoothstep(0.0, 1.0, chunkMelt * 0.78));
        inScatter = blended * outA;
        fogAlpha = outA;
    }

    if (fogAlpha <= 0.004) {
        discard;
    }

    vec3 finalCol = inScatter / max(0.004, fogAlpha);
    finalCol = finalCol / (1.0 + max(vec3(0.0), finalCol - 0.88) * 0.62);
    finalCol += (hash12(gl_FragCoord.xy + fract(uTime) * 41.0) - 0.5) * (1.2 / 255.0);
    if (any(isnan(finalCol)) || any(isinf(finalCol))) {
        discard;
    }
    fragColor = vec4(clamp(finalCol, 0.0, 1.0), fogAlpha);
}
