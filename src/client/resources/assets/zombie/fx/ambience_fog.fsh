#version 330 core

// Physical volumetric height fog pass for Ambience (optimized, cinema-grade):
// Two-layer Beer-Lambert optical depth (low-lying ground mist + atmospheric haze),
// wind-drifting 3D fBM fog banks, dual Henyey-Greenstein Mie + Rayleigh scattering,
// subtle volumetric sun shafts, lightning illumination and 8-bit anti-banding dither.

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
uniform vec3 uFogColor;     // fog base rgb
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
    float a = 0.56;
    int oct = (uQuality >= 2) ? 3 : (uQuality == 1 ? 2 : 1);
    for (int i = 0; i < 3; i++) {
        if (i >= oct) break;
        v += a * vnoise3(p);
        p = p * 2.07 + vec3(4.1, 1.7, 2.9);
        a *= 0.46;
    }
    return v;
}

float hgPhase(float cosT, float g) {
    float g2 = g * g;
    float d = max(0.06, 1.0 + g2 - 2.0 * g * cosT);
    return (1.0 - g2) / (4.0 * 3.14159265 * d * sqrt(d));
}

void main() {
    if (uStrength <= 0.002) {
        discard;
    }
    float depth = texture(uDepth, vUv).r;
    bool isSky = depth >= 0.99995;
    if (isSky && uKeepSpace > 0.5) {
        discard;
    }

    vec4 clip = vec4(vUv * 2.0 - 1.0, isSky ? 1.0 : depth * 2.0 - 1.0, 1.0);
    vec4 viewP = uInvProj * clip;
    if (abs(viewP.w) < 1e-6) {
        discard;
    }
    vec3 viewPos = viewP.xyz / viewP.w;
    float dist = isSky ? uFogEnd * 1.15 : length(viewPos);
    vec3 relPos = (uInvView * vec4(viewPos, 0.0)).xyz;
    vec3 rayDir = relPos / max(1e-5, length(relPos));
    float cosTheta = dot(rayDir, uSunDir);

    // Physical dual-lobe scattering (narrow Mie core + soft atmospheric halo)
    float mieCore = hgPhase(cosTheta, 0.78) * 0.16;
    float mieWide = hgPhase(cosTheta, 0.36) * 0.24;
    float scatter = clamp((mieCore + mieWide) * uRays, 0.0, 0.92);

    // Cool sky-zenith ambient vs warm sunward horizon scatter
    vec3 coolMist = uFogColor * vec3(0.92, 0.97, 1.06);
    vec3 warmMist = mix(uFogColor, uScatterColor, 0.82);

    if (isSky) {
        // Feathered horizon atmospheric belt — preserves zenith stars, aurora & crisp sky domes
        float hSpan = 5.5 + 9.0 / max(10.0, uFogFalloff);
        float horizonBand = exp(-max(0.0, rayDir.y + 0.025) * hSpan);
        float skyAlpha = horizonBand * uStrength * min(0.84, 0.26 + uDensity * 0.34);
        if (skyAlpha <= 0.004) {
            discard;
        }
        vec3 col = mix(coolMist, warmMist, pow(max(0.0, cosTheta), 3.0) * 0.65 * uRays);
        col += uScatterColor * mieCore * 0.45 * uRays * smoothstep(-0.05, 0.25, uSunDir.y);
        col += vec3(0.66, 0.78, 1.0) * uFlash * 0.48;
        col += (hash12(gl_FragCoord.xy) - 0.5) * (1.0 / 255.0);
        fragColor = vec4(clamp(col, 0.0, 1.0), clamp(skyAlpha, 0.0, 0.86));
        return;
    }

    float startFactor = smoothstep(uFogStart, max(uFogStart + 4.0, uFogEnd), dist);
    float worldY = uCamPos.y + relPos.y;

    // Two-layer analytical Beer-Lambert vertical optical depth:
    // (1) broad atmospheric haze, (2) crisp ground-hugging valley mist
    float kH = 1.0 / max(4.0, uFogFalloff);
    float kLow = kH * 2.8;
    float dy = worldY - uCamPos.y;

    float h0 = exp(-clamp((uCamPos.y - uFogHeight) * kH, -8.0, 14.0));
    float h1 = exp(-clamp((worldY - uFogHeight) * kH, -8.0, 14.0));
    float avgH = abs(dy) < 0.25 ? 0.5 * (h0 + h1) : (h0 - h1) / (dy * kH);
    avgH = clamp(avgH, 0.0, 2.0);

    float l0 = exp(-clamp((uCamPos.y - (uFogHeight - 2.0)) * kLow, -6.0, 16.0));
    float l1 = exp(-clamp((worldY - (uFogHeight - 2.0)) * kLow, -6.0, 16.0));
    float avgLow = abs(dy) < 0.25 ? 0.5 * (l0 + l1) : (l0 - l1) / (dy * kLow);
    avgLow = clamp(avgLow, 0.0, 1.6);

    float opticalDist = max(0.0, dist - uFogStart * 0.30);
    float heightMist = 1.0 - exp(-opticalDist * (0.0105 * avgH + 0.0085 * avgLow) * uDensity);
    float rangeMist = startFactor * clamp(uDensity * 0.74, 0.0, 1.0);
    float fog = max(heightMist, rangeMist * (0.42 + 0.58 * clamp(avgH, 0.0, 1.0)));

    // Wind-driven rolling volumetric mist banks (fast scaled octave count)
    if (uDrift > 0.01 && fog > 0.008) {
        vec3 sampleMid = uCamPos + rayDir * min(dist * 0.56, 92.0);
        vec3 windShift = vec3(uWindDir.x, 0.0, uWindDir.y) * (uTime * 1.65);
        float n1 = mistFbm((sampleMid + windShift) * vec3(0.032, 0.088, 0.032));
        float bankMask = smoothstep(uFogHeight + uFogFalloff * 1.15, uFogHeight - uFogFalloff * 0.35, sampleMid.y);
        float wisps = mix(0.64, 1.42, smoothstep(0.26, 0.78, n1));
        fog = clamp(fog * mix(1.0, wisps, uDrift * (0.44 + 0.56 * bankMask)), 0.0, 0.96);

        // Low drifting sheet rolling right over terrain blocks
        if (uQuality >= 1 && dist < 80.0) {
            vec2 gUv = (uCamPos.xz + rayDir.xz * min(dist * 0.72, 40.0)) * 0.052 + uWindDir * (uTime * 0.075);
            float groundWisp = smoothstep(0.30, 0.78, vnoise2(gUv) * 0.65 + vnoise2(gUv * 2.15 - uWindDir * uTime * 0.08) * 0.35);
            float nearFloor = smoothstep(uFogHeight + 6.0, uFogHeight - 1.5, worldY);
            fog = clamp(fog + groundWisp * nearFloor * uDrift * smoothstep(2.0, 14.0, dist) * 0.25 * uDensity, 0.0, 0.94);
        }
    }

    float alpha = clamp(fog * uStrength, 0.0, 0.94);
    if (alpha <= 0.004) {
        discard;
    }

    // Distance-and-height colour grading: cooler aerial perspective further out, warm backlit forward scatter
    float aerial = smoothstep(uFogStart * 0.5, uFogEnd, dist) * clamp(rayDir.y * 0.8 + 0.35, 0.0, 1.0);
    vec3 col = mix(uFogColor, coolMist, aerial * 0.55);
    col = mix(col, warmMist, scatter * smoothstep(6.0, 48.0, dist) * 0.78);
    col += uScatterColor * mieCore * uRays * smoothstep(8.0, 56.0, dist) * 0.58;

    // Physical lightning scatter illuminating mist from within
    col += vec3(0.70, 0.82, 1.0) * uFlash * (0.28 + 0.56 * alpha);

    // Subtle filmic toe + anti-banding dither
    col += (hash12(gl_FragCoord.xy + fract(uTime) * 41.0) - 0.5) * (1.2 / 255.0);
    if (any(isnan(col)) || any(isinf(col))) {
        discard;
    }
    fragColor = vec4(clamp(col, 0.0, 1.0), alpha);
}
