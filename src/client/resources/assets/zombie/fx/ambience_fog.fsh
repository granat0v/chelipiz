#version 330 core

// Physical volumetric height fog pass for Ambience:
// Beer-Lambert optical depth with exponential height falloff, wind-drifting fBM mist banks,
// Henyey-Greenstein sun/moon scattering, god-ray sheen, lightning illumination and dithering.
// Replaces old flat distance-only CustomFog while staying synced with FxFogRendererMixin.

in vec2 vUv;
out vec4 fragColor;

uniform sampler2D uDepth;
uniform mat4 uInvProj;
uniform mat4 uInvView;
uniform vec3 uCamPos;       // absolute world camera position
uniform float uTime;
uniform float uStrength;    // 0..1 overall fog blend
uniform float uFogStart;    // distance (blocks) where fog begins
uniform float uFogEnd;      // distance (blocks) where fog reaches full density
uniform float uFogHeight;   // base world Y of dense fog deck
uniform float uFogFalloff;  // vertical height thickness (blocks, larger = taller mist)
uniform float uDensity;     // 0..2 exponential multiplier
uniform float uDrift;       // 0..1 animated wind-blown fog banks
uniform float uRays;        // 0..1 volumetric sun/moon scattering
uniform float uFlash;       // 0..1 lightning flash illumination
uniform float uKeepSpace;   // 1 on Black Hole so far sky stays deep cosmic black
uniform int uQuality;       // 0 fast (low), 1 balanced, 2 ultra
uniform vec2 uWindDir;      // unit horizontal wind vector
uniform vec3 uSunDir;       // normalized light direction in world space
uniform vec3 uFogColor;     // fog base rgb (linear-ish game space)
uniform vec3 uScatterColor; // sun/moon scatter rgb

float hash12(vec2 p) {
    vec3 p3 = fract(vec3(p.xyx) * 0.1031);
    p3 += dot(p3, p3.yzx + 33.33);
    return fract((p3.x + p3.y) * p3.z);
}

float hash13(vec3 p) {
    p = fract(p * 0.1031);
    p += dot(p, p.zyx + 31.32);
    return fract((p.x + p.y) * p.z);
}

float vnoise2(vec2 p) {
    vec2 i = floor(p);
    vec2 f = fract(p);
    f = f * f * (3.0 - 2.0 * f);
    return mix(mix(hash12(i), hash12(i + vec2(1.0, 0.0)), f.x),
               mix(hash12(i + vec2(0.0, 1.0)), hash12(i + vec2(1.0, 1.0)), f.x), f.y);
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

float mistFbm(vec3 p) {
    float v = 0.0;
    float a = 0.54;
    int oct = (uQuality >= 2) ? 4 : (uQuality == 1 ? 3 : 2);
    for (int i = 0; i < 4; i++) {
        if (i >= oct) break;
        v += a * vnoise3(p);
        p = p * 2.03 + vec3(4.1, 1.7, 2.9);
        a *= 0.48;
    }
    return v;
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
    float dist = isSky ? uFogEnd * 1.15 : length(viewPos);
    vec3 relPos = (uInvView * vec4(viewPos, 0.0)).xyz;
    vec3 rayDir = normalize(relPos);

    if (isSky && uKeepSpace > 0.5) {
        discard;
    }
    if (isSky) {
        // Soft atmospheric horizon veil only — never erase stars/aurora/dawn zenith
        float horizonBand = exp(-max(0.0, rayDir.y + 0.02) * (6.5 + 8.0 / max(10.0, uFogFalloff)));
        float skyAlpha = horizonBand * uStrength * min(0.85, 0.30 + uDensity * 0.32);
        if (skyAlpha <= 0.004) {
            discard;
        }
        float sunCos = max(0.0, dot(rayDir, uSunDir));
        vec3 col = mix(uFogColor, uScatterColor, pow(sunCos, 4.0) * 0.45 * uRays);
        col += vec3(0.68, 0.78, 1.0) * uFlash * 0.45;
        col += (hash12(gl_FragCoord.xy) - 0.5) * (1.0 / 255.0);
        fragColor = vec4(clamp(col, 0.0, 1.0), clamp(skyAlpha, 0.0, 0.88));
        return;
    }

    float startFactor = smoothstep(uFogStart, max(uFogStart + 4.0, uFogEnd), dist);
    float worldY = uCamPos.y + relPos.y;

    // Analytic vertical optical depth integral between camera Y and fragment Y
    float kH = 1.0 / max(4.0, uFogFalloff);
    float dy = worldY - uCamPos.y;
    float h0 = exp(-clamp((uCamPos.y - uFogHeight) * kH, -8.0, 14.0));
    float h1 = exp(-clamp((worldY - uFogHeight) * kH, -8.0, 14.0));
    float avgHeightDensity;
    if (abs(dy) < 0.25) {
        avgHeightDensity = 0.5 * (h0 + h1);
    } else {
        avgHeightDensity = (h0 - h1) / (dy * kH);
    }
    avgHeightDensity = clamp(avgHeightDensity, 0.0, 2.2);

    // Distance Beer-Lambert term combined with low-lying height mist
    float opticalDist = max(0.0, dist - uFogStart * 0.35);
    float heightMist = 1.0 - exp(-opticalDist * 0.0115 * uDensity * avgHeightDensity);
    float rangeMist = startFactor * clamp(uDensity * 0.78, 0.0, 1.0);
    float fog = max(heightMist, rangeMist * (0.45 + 0.55 * clamp(avgHeightDensity, 0.0, 1.0)));

    // Wind-drifting 3D volumetric mist banks (low-lying rolling fog plumes)
    if (uDrift > 0.01 && fog > 0.01) {
        vec3 sampleMid = uCamPos + rayDir * min(dist * 0.58, 96.0);
        vec3 windShift = vec3(uWindDir.x, 0.0, uWindDir.y) * (uTime * 1.45);
        float n1 = mistFbm((sampleMid + windShift) * vec3(0.036, 0.085, 0.036));
        float bankMask = smoothstep(uFogHeight + uFogFalloff * 1.15, uFogHeight - uFogFalloff * 0.35, sampleMid.y);
        float wisps = mix(0.68, 1.38, smoothstep(0.28, 0.78, n1));
        fog = clamp(fog * mix(1.0, wisps, uDrift * (0.45 + 0.55 * bankMask)), 0.0, 0.96);

        // Extra drifting surface layer when looking close across ground fog
        if (uQuality >= 1 && dist < 85.0) {
            vec2 gUv = (uCamPos.xz + rayDir.xz * min(dist * 0.75, 42.0)) * 0.055 + uWindDir * (uTime * 0.06);
            float groundWisp = smoothstep(0.32, 0.80, vnoise2(gUv) * 0.65 + vnoise2(gUv * 2.1 - uWindDir * uTime * 0.09) * 0.35);
            float nearFloor = smoothstep(uFogHeight + 6.5, uFogHeight - 1.5, worldY);
            fog = clamp(fog + groundWisp * nearFloor * uDrift * smoothstep(2.0, 16.0, dist) * 0.24 * uDensity, 0.0, 0.95);
        }
    }

    float alpha = clamp(fog * uStrength, 0.0, 0.94);
    if (alpha <= 0.004) {
        discard;
    }

    // Henyey-Greenstein forward scattering + gentle god-ray shafts through fog
    float cosTheta = dot(rayDir, uSunDir);
    float g = 0.68;
    float hg = (1.0 - g * g) / (4.0 * 3.14159265 * pow(max(0.08, 1.0 + g * g - 2.0 * g * cosTheta), 1.5));
    float scatter = clamp(hg * 0.22, 0.0, 0.85) * uRays * smoothstep(8.0, 52.0, dist);

    vec3 col = mix(uFogColor, uScatterColor, scatter * 0.75);
    col += uScatterColor * scatter * 0.38;

    if (uRays > 0.01 && uQuality >= 1) {
        float beam = pow(max(0.0, cosTheta), 4.0);
        float streak = 0.55 + 0.45 * sin((rayDir.x * 14.0 + rayDir.z * 9.0) * 1.4 + uTime * 0.25);
        col += uScatterColor * beam * streak * uRays * 0.14 * smoothstep(10.0, 60.0, dist);
    }

    // Subtle lightning scatter inside volumetric fog
    col += vec3(0.72, 0.82, 1.0) * uFlash * (0.28 + 0.55 * alpha);

    // Dither against 8-bit banding
    col += (hash12(gl_FragCoord.xy + fract(uTime) * 37.0) - 0.5) * (1.2 / 255.0);
    if (any(isnan(col)) || any(isinf(col))) {
        discard;
    }
    fragColor = vec4(clamp(col, 0.0, 1.0), alpha);
}
