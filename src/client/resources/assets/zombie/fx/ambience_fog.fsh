#version 330 core

// True raymarched volumetric height fog (BSL / Complementary / SEUS style):
// - Adaptive 6 / 9 / 14 step depth raymarch with Interleaved Gradient Noise jitter (zero banding)
// - Two-tier physical altitude density anchored to terrain height (low rolling valley mist + far aerial haze)
// - Wind-drifting 3D fBM fog banks weaving between blocks, trees, hills and player
// - Directional sun self-shadowing (warm sunlit cloud crests vs cool cobalt shadowed undersides)
// - Dual-lobe Henyey-Greenstein forward scattering + physical lightning illumination
// - Seamless horizon dissolution hiding hard chunk edges while preserving dark space/night zeniths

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
uniform int uQuality;       // 0 fast (6 steps), 1 balanced (9 steps), 2 ultra (14 steps)
uniform vec2 uWindDir;      // unit horizontal wind vector
uniform vec3 uSunDir;       // normalized light direction in world space
uniform vec3 uFogColor;     // base fog tint
uniform vec3 uScatterColor; // sun/moon scatter tint

float hash12(vec2 p) {
    vec3 p3 = fract(vec3(p.xyx) * 0.1031);
    p3 += dot(p3, p3.yzx + 33.33);
    return fract((p3.x + p3.y) * p3.z);
}

// Interleaved Gradient Noise — smoother than white noise, eliminates raymarch slicing completely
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

float mistNoise(vec3 p) {
    float n1 = vnoise3(p);
    if (uQuality <= 0) {
        return n1;
    }
    float n2 = vnoise3(p * 2.13 + vec3(3.7, 1.9, 5.1));
    if (uQuality == 1) {
        return n1 * 0.68 + n2 * 0.32;
    }
    float n3 = vnoise3(p * 4.35 + vec3(7.3, 4.1, 2.7));
    return n1 * 0.56 + n2 * 0.28 + n3 * 0.16;
}

float hgPhase(float cosT, float g) {
    float g2 = g * g;
    float d = max(0.08, 1.0 + g2 - 2.0 * g * cosT);
    return (1.0 - g2) / (4.0 * 3.14159265 * d * sqrt(d));
}

// Local volumetric density at world point pos (combines hugging ground mist, drifting 3D wisps & altitude fade)
float fogSampleDensity(vec3 pos, vec3 windVec) {
    float relY = pos.y - uFogHeight;
    float hScale = max(4.5, uFogFalloff);

    // Tier 1: silky valley/ground mist hugging right over grass, water and hills
    float groundBand = exp(-max(0.0, relY + 1.5) / max(3.5, hScale * 0.36));
    // Tier 2: broad atmospheric column haze fading smoothly upward into the sky
    float atmosBand = exp(-max(0.0, relY + 2.0) / (hScale * 1.45));

    float base = groundBand * 0.85 + atmosBand * 0.30;
    if (base < 0.015) {
        return 0.0;
    }

    // Wind-drifting 3D volumetric wisps & billowing pockets
    float wisp = 1.0;
    if (uDrift > 0.01) {
        vec3 q = (pos + windVec) * vec3(0.042, 0.115, 0.042);
        float n = mistNoise(q);
        // Sculpt crisp readable pockets & drifting ribbons instead of uniform muddy haze
        float sculpted = smoothstep(0.24, 0.80, n);
        wisp = mix(1.0, mix(0.22, 1.85, sculpted), uDrift * (0.62 + 0.38 * groundBand));
    }
    return base * wisp;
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
    float mieCore = hgPhase(cosTheta, 0.76) * 0.24;
    float mieWide = hgPhase(cosTheta, 0.32) * 0.30;
    float sunHeight = smoothstep(-0.12, 0.25, uSunDir.y);
    float scatter = clamp((mieCore + mieWide) * uRays * (0.30 + 0.70 * sunHeight), 0.0, 1.1);

    // Rich cool-shadow vs sunlit-crest atmospheric palette (true aerial perspective)
    float dayK = clamp(0.25 + 0.75 * uDaylight, 0.22, 1.0);
    vec3 baseCool = uFogColor * vec3(0.84, 0.93, 1.08);
    vec3 baseWarm = mix(uFogColor, uScatterColor, 0.80) * (1.0 + 0.16 * dayK);
    vec3 flashCol = vec3(0.72, 0.84, 1.0) * uFlash;

    // Sky horizon mist band (melts sky seamlessly into the ground mist — zero sharp flat horizon line!)
    if (isSky) {
        float hSpan = mix(6.0, 14.0, uKeepSpace) + 6.0 / max(10.0, uFogFalloff);
        float band = exp(-max(0.0, rayDir.y + 0.025) * hSpan);
        // Subtle billowing horizon wave silhouette
        vec3 hPos = uCamPos + rayDir * 68.0 + vec3(uWindDir.x, 0.0, uWindDir.y) * (uTime * 2.1);
        float hWave = uDrift > 0.01 ? mix(0.82, 1.24, mistNoise(hPos * vec3(0.028, 0.06, 0.028))) : 1.0;
        float skyA = clamp(band * hWave * uStrength * min(0.95, 0.38 + uDensity * 0.52)
                * (uKeepSpace > 0.5 ? 0.55 : 1.0), 0.0, 0.92);
        if (skyA <= 0.004) {
            discard;
        }
        vec3 col = mix(baseCool, baseWarm, pow(max(0.0, cosTheta), 2.5) * 0.72 * uRays);
        col += uScatterColor * mieCore * 0.55 * uRays * sunHeight + flashCol * 0.65;
        col += (hash12(gl_FragCoord.xy) - 0.5) * (1.1 / 255.0);
        fragColor = vec4(clamp(col, 0.0, 1.0), skyA);
        return;
    }

    // Distance marching range (capped cleanly for silky FPS while covering foreground + mid + horizon)
    float marchMax = min(dist, max(uViewDist * 1.05, 110.0));
    float startDist = min(marchMax, max(2.2, uFogStart * 0.16));
    if (marchMax <= startDist + 0.25) {
        discard;
    }

    int steps = (uQuality >= 2) ? 14 : (uQuality == 1 ? 9 : 6);
    float span = marchMax - startDist;
    float jitter = ign(gl_FragCoord.xy + fract(uTime * 0.37) * 17.0);
    vec3 windVec = vec3(uWindDir.x, 0.0, uWindDir.y) * (uTime * 2.45);
    vec3 sunStep = uSunDir * 3.8;

    float transmittance = 1.0;
    vec3 inScatter = vec3(0.0);
    float sigmaScale = (0.0175 + 0.026 * uDensity) * clamp(uStrength, 0.0, 1.25);
    // Keep foreground razor readable, thicken softly into real depth
    float invSteps = 1.0 / float(steps);

    for (int i = 0; i < 14; i++) {
        if (i >= steps) break;
        // Quadratic step spacing: denser detail right near the player & trees, long smooth strides far out
        float t0 = (float(i) + jitter) * invSteps;
        float t1 = (float(i) + 1.0 + jitter) * invSteps;
        float d0 = startDist + span * (t0 * t0 * 0.62 + t0 * 0.38);
        float d1 = startDist + span * (t1 * t1 * 0.62 + t1 * 0.38);
        float ds = max(0.3, d1 - d0);
        float dm = 0.5 * (d0 + d1);
        vec3 p = uCamPos + rayDir * dm;

        float dens = fogSampleDensity(p, windVec);
        if (dens <= 0.004) {
            continue;
        }

        // Smooth fade-in past startDist so close blocks right in front of the player stay sharp
        float nearFade = smoothstep(2.0, 11.5, dm);
        float sigma = dens * sigmaScale * nearFade;
        float stepT = exp(-sigma * ds);

        // Cheap 1-tap directional sun self-shadowing: tops/sunward edges glow warm, interiors stay cool blue!
        float sunLit = 0.55;
        if (uQuality >= 1 && sunHeight > 0.02) {
            float dSun = fogSampleDensity(p + sunStep, windVec);
            sunLit = clamp(exp(-dSun * 1.15) * 1.15, 0.18, 1.0);
        } else {
            sunLit = clamp(0.45 + (p.y - uFogHeight) * 0.03, 0.25, 0.95);
        }

        vec3 ambientFog = mix(baseCool * 0.78, baseCool * 1.08, clamp(sunLit * 0.7 + 0.2, 0.0, 1.0));
        vec3 sunGlow = baseWarm * (sunLit * (0.28 + 0.95 * scatter)) + uScatterColor * (mieCore * sunLit * 0.65);
        vec3 stepLight = ambientFog + sunGlow * sunHeight + flashCol * (0.35 + 0.85 * dens);

        // Analytic Beer-Lambert integration over the segment
        inScatter += transmittance * stepLight * (1.0 - stepT);
        transmittance *= stepT;
        if (transmittance < 0.035) {
            break;
        }
    }

    float fogAlpha = clamp(1.0 - transmittance, 0.0, 0.96);

    // Seamless aerial horizon fade hides the hard chunk cutoff edge of vanilla Minecraft completely!
    float edgeStart = max(uFogStart * 0.65, uViewDist * 0.44);
    float edgeEnd = max(edgeStart + 12.0, min(uViewDist * 0.96, uFogEnd * 1.15));
    float chunkMelt = smoothstep(edgeStart, edgeEnd, dist);
    if (chunkMelt > 0.005) {
        vec3 meltCol = mix(baseCool, baseWarm, pow(max(0.0, cosTheta), 2.5) * 0.62 * uRays) + flashCol * 0.55;
        float meltStrength = chunkMelt * clamp(uStrength * (uKeepSpace > 0.5 ? 0.65 : 0.98), 0.0, 0.96);
        vec3 curCol = fogAlpha > 0.001 ? inScatter / fogAlpha : meltCol;
        float outA = max(fogAlpha, meltStrength);
        vec3 blended = mix(curCol, meltCol, smoothstep(0.0, 1.0, chunkMelt * 0.72));
        inScatter = blended * outA;
        fogAlpha = outA;
    }

    if (fogAlpha <= 0.004) {
        discard;
    }

    vec3 finalCol = inScatter / max(0.004, fogAlpha);
    // Gentle atmospheric highlight roll-off + anti-banding dither
    finalCol = finalCol / (1.0 + max(vec3(0.0), finalCol - 0.90) * 0.65);
    finalCol += (hash12(gl_FragCoord.xy + fract(uTime) * 41.0) - 0.5) * (1.2 / 255.0);
    if (any(isnan(finalCol)) || any(isinf(finalCol))) {
        discard;
    }
    fragColor = vec4(clamp(finalCol, 0.0, 1.0), fogAlpha);
}
