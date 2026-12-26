#version 330 core

// ---------------------------------------------------------------------------
// Procedural realistic sky dome (fully replaces the vanilla sky).
// Analytic gradient sky + sun disc/halo + moon with phase shading + twinkling
// stars & Milky Way + two-layer plane clouds (cumulus with sun silver-lining,
// stretched cirrus). All colours come from per-mode palettes computed in Java;
// the shader only shades. No raymarching: clouds are ray-plane intersections,
// so there are no marching terraces.
// ---------------------------------------------------------------------------

uniform vec3 uSunDir;
uniform vec3 uMoonDir;
uniform vec3 uLightDir;
uniform vec3 uCamPos;
uniform mat4 uInvProj;
uniform mat4 uInvView;
uniform float uTime;
uniform vec2 uWind;

uniform vec3 uZenith;
uniform vec3 uMid;
uniform vec3 uHorizon;
uniform vec3 uSunColor;
uniform float uSunI;
uniform float uGlowI;
uniform vec3 uCloudBase;
uniform vec3 uCloudTop;
uniform float uCover;
uniform float uCirrus;
uniform float uStarI;
uniform float uMoonI;
uniform vec3 uHazeColor;
uniform float uHazeI;
uniform float uExposure;

in vec2 vUv;
out vec4 fragColor;

// ---- noise -----------------------------------------------------------------

float hash12(vec2 p) {
    vec3 p3 = fract(vec3(p.xyx) * 0.1031);
    p3 += dot(p3, p3.yzx + 33.33);
    return fract((p3.x + p3.y) * p3.z);
}

float hash31(vec3 p) {
    p = fract(p * 0.3183099 + vec3(0.1, 0.17, 0.13));
    p *= 17.0;
    return fract(p.x * p.y * p.z * (p.x + p.y + p.z));
}

float vnoise(vec2 p) {
    vec2 i = floor(p);
    vec2 f = fract(p);
    vec2 u = f * f * (3.0 - 2.0 * f);
    float a = hash12(i);
    float b = hash12(i + vec2(1.0, 0.0));
    float c = hash12(i + vec2(0.0, 1.0));
    float d = hash12(i + vec2(1.0, 1.0));
    return mix(mix(a, b, u.x), mix(c, d, u.x), u.y);
}

float fbm(vec2 p) {
    float v = 0.0;
    float a = 0.55;
    mat2 r = mat2(1.6, 1.2, -1.2, 1.6);
    for (int i = 0; i < 5; i++) {
        v += a * vnoise(p);
        p = r * p;
        a *= 0.52;
    }
    return v;
}

float fbm3(vec2 p) {
    float v = 0.0;
    float a = 0.55;
    mat2 r = mat2(1.6, 1.2, -1.2, 1.6);
    for (int i = 0; i < 3; i++) {
        v += a * vnoise(p);
        p = r * p;
        a *= 0.52;
    }
    return v;
}

// ---- clouds ----------------------------------------------------------------

// Density of the cumulus plane at world XZ (also used for light-warp sampling).
float cumulusDensity(vec2 xz, float cover) {
    vec2 p = xz * 0.0072;
    float f = fbm(p);
    // billow detail: a finer octave layer warped by the base shape
    f = f * 0.72 + fbm3(p * 3.1 + vec2(f * 1.6, -f * 1.2)) * 0.38;
    f = clamp((f - 0.14) * 1.45, 0.0, 1.0);
    float th = 1.03 - cover * 0.95;
    return smoothstep(th, th + 0.22, f);
}

vec3 applyCumulus(vec3 dir, vec3 sky) {
    if (dir.y <= 0.004) return sky;
    float H = uCamPos.y + 205.0;
    float dist = (H - uCamPos.y) / dir.y;
    vec2 base = uCamPos.xz + dir.xz * dist + uWind * uTime;
    float cover = clamp(uCover * (0.92 + 0.08 * sin(uTime * 0.021 + 1.7)), 0.0, 1.0);
    float d = cumulusDensity(base, cover);
    float horizFade = smoothstep(0.004, 0.075, dir.y);
    float fogFade = exp(-dist * 0.00030);
    float a = clamp(d * 1.25, 0.0, 1.0) * horizFade * fogFade;
    if (a <= 0.003) return sky;

    // Silver lining: march a little toward the light source; where the cloud
    // thins toward the light it glows, where it thickens it falls in shadow.
    vec2 la = uLightDir.xz;
    float ll = length(la);
    vec2 toward = ll > 1e-4 ? la / ll : vec2(1.0, 0.0);
    float dSun = cumulusDensity(base + toward * (10.0 + 26.0 * d), cover);
    float shade = clamp(0.46 + (d - dSun) * 2.8, 0.0, 1.0);
    vec3 ccol = mix(uCloudBase, uCloudTop, pow(shade, 0.72));
    // self-shadow: thick cores darken toward their base colour
    ccol = mix(ccol, uCloudBase * 0.82, smoothstep(0.35, 0.95, d) * 0.22);
    // forward scattering: clouds near the sun glow through
    float fw = pow(max(dot(dir, uSunDir), 0.0), 5.0);
    ccol += uSunColor * fw * clamp(1.0 - dSun, 0.0, 1.0) * 0.38 * uGlowI;
    return mix(sky, ccol, a);
}

vec3 applyCirrus(vec3 dir, vec3 sky) {
    if (dir.y <= 0.01 || uCirrus <= 0.003) return sky;
    float H = uCamPos.y + 620.0;
    float dist = (H - uCamPos.y) / dir.y;
    vec2 base = uCamPos.xz + dir.xz * dist + uWind * uTime * 0.6;
    // stretched along the wind: sample in wind-aligned coordinates
    vec2 w = uWind;
    float wl = length(w);
    vec2 along = wl > 1e-4 ? w / wl : vec2(1.0, 0.0);
    vec2 perp = vec2(-along.y, along.x);
    vec2 p = vec2(dot(base, perp) * 0.0031, dot(base, along) * 0.0017);
    float f = fbm3(p + vec2(0.0, uTime * 0.004));
    float d = smoothstep(0.56, 0.82, f);
    float a = d * uCirrus * smoothstep(0.01, 0.09, dir.y) * exp(-dist * 0.00016);
    vec3 ccol = mix(uCloudBase, uCloudTop, 0.55) * 1.06;
    float fw = pow(max(dot(dir, uSunDir), 0.0), 3.0);
    ccol += uSunColor * fw * 0.22 * uGlowI;
    return mix(sky, ccol, clamp(a, 0.0, 1.0) * 0.50);
}

// ---- stars & milky way ------------------------------------------------------

float starLayer(vec3 dir) {
    vec3 g = dir * 150.0;
    vec3 id = floor(g);
    vec3 f = fract(g) - 0.5;
    float h = hash31(id);
    if (h < 0.90) return 0.0;
    vec3 off = (vec3(hash31(id + 1.7), hash31(id + 9.2), hash31(id + 4.3)) - 0.5) * 0.62;
    float d = length(f - off);
    float tw = 0.78 + 0.22 * sin(uTime * (1.2 + h * 3.0) + h * 43.0);
    return smoothstep(0.30, 0.02, d) * tw * (0.30 + 0.70 * fract(h * 7.31));
}

vec3 applyStars(vec3 dir, vec3 sky) {
    if (uStarI <= 0.003) return sky;
    float hemi = smoothstep(-0.01, 0.10, dir.y);
    // Milky Way band: a tilted great-circle streak of faint structured glow.
    vec3 bn = normalize(vec3(0.62, 0.34, 0.55));
    float band = pow(clamp(1.0 - abs(dot(dir, bn)), 0.0, 1.0), 5.0);
    float mw = band * fbm3(dir.xz * 3.1 + vec2(dir.y * 5.3) + 7.0);
    vec3 col = sky;
    col += vec3(0.62, 0.70, 0.92) * mw * 0.16 * uStarI * hemi;
    col += vec3(1.05, 1.05, 1.0) * starLayer(dir) * uStarI * hemi;
    return col;
}

// ---- sun & moon -------------------------------------------------------------

vec3 applySun(vec3 dir, vec3 col) {
    float sd = dot(dir, uSunDir);
    float dia = smoothstep(0.99980, 0.99993, sd);
    float halo = pow(clamp(sd, 0.0, 1.0), 420.0) * 0.40
               + pow(clamp(sd, 0.0, 1.0), 48.0) * 0.16
               + pow(clamp(sd, 0.0, 1.0), 6.0) * 0.05;
    col += uSunColor * (dia * uSunI * 2.2 + halo * uGlowI);
    return col;
}

vec3 applyMoon(vec3 dir, vec3 col) {
    if (uMoonI <= 0.003) return col;
    float md = dot(dir, uMoonDir);
    float disc = smoothstep(0.99935, 0.99980, md);
    if (disc <= 0.001 && md < 0.99) return col;
    vec3 tang = dir - uMoonDir * md;
    float tl = max(length(tang), 1e-5);
    vec3 sunSide = uSunDir - uMoonDir * dot(uSunDir, uMoonDir);
    float sl = length(sunSide);
    vec3 tsun = sl > 1e-4 ? sunSide / sl : vec3(1.0, 0.0, 0.0);
    float term = dot(tang / tl, tsun) * 0.5 + 0.5;
    float shade = smoothstep(0.16, 0.84, term + (0.99986 - md) * 42.0);
    float crater = 0.88 + 0.12 * vnoise(dir.xy * 900.0 + dir.z * 700.0);
    col += vec3(0.90, 0.96, 1.08) * disc * (0.25 + 0.75 * shade) * crater * uMoonI * 1.65;
    col += vec3(0.50, 0.62, 0.92) * pow(clamp(md, 0.0, 1.0), 640.0) * 0.12 * uMoonI;
    return col;
}

// ---- main -------------------------------------------------------------------

void main() {
    vec2 ndc = vUv * 2.0 - 1.0;
    vec4 farP = uInvProj * vec4(ndc, 1.0, 1.0);
    vec3 viewDir = farP.xyz / max(farP.w, 1e-6);
    vec3 dir = normalize((uInvView * vec4(viewDir, 0.0)).xyz);

    float h = dir.y;
    float hgt = clamp(h, 0.0, 1.0);
    vec3 col = mix(uHorizon, uMid, smoothstep(0.0, 0.26, hgt));
    col = mix(col, uZenith, smoothstep(0.20, 0.72, hgt));

    // warm bias of the horizon toward the sun azimuth
    vec2 d2 = dir.xz;
    vec2 s2 = uSunDir.xz;
    float dl = length(d2);
    float sl2 = length(s2);
    if (dl > 1e-4 && sl2 > 1e-4) {
        float az = max(dot(d2 / dl, s2 / sl2), 0.0);
        col += uSunColor * pow(az, 3.0) * pow(1.0 - abs(h), 4.0) * 0.10 * uGlowI;
    }

    // below-horizon falloff (seen only through voids / over the void edge)
    col = mix(col, uHazeColor * 0.8, smoothstep(0.0, -0.10, h));

    col = applySun(dir, col);
    col = applyStars(dir, col);
    col = applyMoon(dir, col);
    col = applyCirrus(dir, col);
    col = applyCumulus(dir, col);

    // aerial perspective: distant sky melts into the fog colour at the horizon
    float hz = pow(1.0 - clamp(abs(h), 0.0, 1.0), 5.0) * uHazeI;
    col = mix(col, uHazeColor, clamp(hz, 0.0, 1.0) * smoothstep(-0.03, 0.05, h) * 0.88);

    fragColor = vec4(col * uExposure, 1.0);
}
