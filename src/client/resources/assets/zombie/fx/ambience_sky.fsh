#version 330 core

// AmbienceSkyPass v3 (Dynamics): photorealistic procedural 3D sky dome strictly on sky pixels (depth >= 0.99995).
// Uses inverse projection/view for exact per-pixel world rays, ACES Filmic tonemapping,
// filamentary ridged fBM for nebulae/plasma, cloud-occluded crepuscular rays, and screen dithering.
//
// Sky modes:
//   0 = None (vanilla sky)
//  1 = Black Hole (Gargantua: high-precision Schwarzschild lensing, n=1/n=2 photon ring, turbulent shear disk)
//  2 = Sandstorm (multi-layer blowing dust fronts, muted amber sun, diagonal sand streaks)
//  3 = Blizzard (dark slate winter storm ceiling, pale veiled sun, high-contrast blowing whiteout bank)
//  4 = Morning Dawn (physical sunrise, deep cobalt->coral->gold horizon, backlit clouds, natural rays)
//  5 = Aurora Borealis (real Norwegian green-bottom vertical curtains over dark arctic starfield)
//  6 = Blood Eclipse (realistic lunar limb relief, magnetic coronal loops, prominences, volumetric ash clouds)
//  7 = Sakura Dawn (rich pastel rose-apricot spring clouds, glowing low sun)
//  8 = Tokyo Rain (dark moody indigo clouds lit from below by cyan/magenta neon city haze)
//  9 = Amber Sunset (crimson-gold horizon, sculpted dark storm decks with blazing gold silver-lining)
// 21 = Bloody Sun (huge limb-darkened blood-red sun low over a crimson horizon, maroon storm decks)
// 19 = Radiant White (bright luminous pearlescent dynamic white sky with silk light waves & 3D white clouds)

in vec2 vUv;
out vec4 fragColor;

uniform sampler2D uDepth;
uniform mat4 uInvProj;
uniform mat4 uInvView;
uniform float uTime;
uniform int uMode;
uniform float uStrength;
uniform float uYaw;
uniform vec3 uFogColor;
uniform vec3 uCamPos;        // R31: world-space cloud deck anchor
uniform float uFlash;
uniform vec3 uSunDir;        // unified-clock sun direction (Realistic Sky)
uniform float uDayPhase;     // 0 dawn, 0.25 noon, 0.5 sunset, 0.75 midnight
uniform float uCloudCover;   // 0 clear .. 1 overcast/thunderstorm
uniform float uGlareStrength;// sun halo/glare strength (0 disables the extra halo)
uniform float uCloudSteps;   // cloud raymarch step budget from Optimazer (4..20, default 18)

// ------------------------------------------------------------------ utilities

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

vec3 hash33(vec3 p) {
    p = vec3(dot(p, vec3(127.1, 311.7, 74.7)),
             dot(p, vec3(269.5, 183.3, 246.1)),
             dot(p, vec3(113.5, 271.9, 124.6)));
    return fract(sin(p) * 43758.5453123);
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

float fbm2(vec2 p) {
    float v = 0.0;
    float a = 0.52;
    mat2 rot = mat2(0.80, 0.60, -0.60, 0.80);
    for (int i = 0; i < 4; i++) {
        v += a * vnoise2(p);
        p = rot * p * 2.04 + vec2(7.3, 4.1);
        a *= 0.5;
    }
    return v;
}

float ridged2(vec2 p) {
    float v = 0.0;
    float a = 0.55;
    mat2 rot = mat2(0.80, 0.60, -0.60, 0.80);
    for (int i = 0; i < 4; i++) {
        float n = 1.0 - abs(vnoise2(p) * 2.0 - 1.0);
        v += a * n * n;
        p = rot * p * 2.15 + vec2(5.1, 2.7);
        a *= 0.5;
    }
    return v;
}

float fbm3(vec3 p) {
    float v = 0.0;
    float a = 0.5;
    for (int i = 0; i < 4; i++) {
        v += a * vnoise3(p);
        p = p * 2.06 + vec3(3.1, 1.7, 5.3);
        a *= 0.5;
    }
    return v;
}

vec3 rotY(vec3 v, float a) {
    float c = cos(a), s = sin(a);
    return vec3(v.x * c + v.z * s, v.y, -v.x * s + v.z * c);
}

vec3 aces(vec3 x) {
    const float a = 2.51, b = 0.03, c = 2.43, d = 0.59, e = 0.14;
    return clamp((x * (a * x + b)) / (x * (c * x + d) + e), 0.0, 1.0);
}

vec3 starField(vec3 dir, float density, float brightness) {
    vec3 col = vec3(0.0);
    for (int layer = 0; layer < 2; layer++) {
        float scale = (layer == 0) ? 145.0 : 270.0;
        float thresh = 1.0 - (layer == 0 ? 0.08 : 0.14) * density;
        vec3 p = dir * scale;
        vec3 cell = floor(p);
        float h = hash13(cell + float(layer) * 19.7);
        if (h > thresh) {
            vec3 sd = normalize(cell + 0.25 + 0.5 * hash33(cell));
            float d = length(dir - sd) * scale;
            float k = (h - thresh) / max(0.0001, 1.0 - thresh);
            float sz = (layer == 0 ? 0.115 : 0.09) * (0.6 + 0.75 * k);
            float core = exp(-d * d / (sz * sz));
            float tw = 0.80 + 0.20 * sin(uTime * (1.2 + 2.5 * fract(h * 31.0)) + h * 90.0);
            float temp = fract(h * 17.3);
            vec3 tint = temp < 0.30 ? vec3(0.70, 0.84, 1.0)
                      : temp < 0.78 ? vec3(1.0, 0.98, 0.96)
                      : vec3(1.0, 0.80, 0.58);
            col += tint * core * (0.35 + 0.65 * k) * tw * (layer == 0 ? 1.4 : 0.75);
        }
    }
    return col * brightness;
}

// ------------------------------------------------------------------ Clouds 3.0
// TRUE 3D volumetric slab raymarch. Density = domain-warped 3D fBM sampled along the
// view ray, so puffs have real parallax, occlusion and towering tops. Motion is twofold:
// wind drift across the deck PLUS a slow morph of the noise domain (puffs grow, shear
// and dissolve instead of merely translating). Lighting: short light march toward the
// sun with Beer-Lambert self-shadowing, powder brightening on thin edges, and a
// Henyey-Greenstein-style forward lobe for silver linings. A two-layer cirrus veil
// drifts above the cumulus deck.
const float CL_BASE = 0.52;
const float CL_TOP = 1.45; // R29: slab thickened again (1.32 -> 1.45) for real cumulus towers

float fbm3light(vec3 p) {
    float v = 0.0;
    float a = 0.5;
    for (int i = 0; i < 3; i++) {
        v += a * vnoise3(p);
        p = p * 2.07 + vec3(3.7, 9.1, 1.3);
        a *= 0.5;
    }
    return v * 1.1428; // normalize into ~0..1
}

float fbm3warp(vec3 p) {
    float v = 0.0;
    float a = 0.55;
    for (int i = 0; i < 2; i++) {
        v += a * vnoise3(p);
        p = p * 2.13 + vec3(6.1, 2.9, 4.3);
        a *= 0.5;
    }
    return v * 1.2121; // normalize into ~0..1
}

float cloudProfile(float shape, float h, float coverage) {
    // Contrast-stretch the field, then map coverage onto a reachable threshold range:
    // 0.30 (clear-day scatter) -> sparse cumulus, 0.6 -> broken deck, 0.85+ -> overcast
    shape = clamp(shape * 1.62 - 0.30, 0.0, 1.0);
    float thresh = mix(0.78, 0.23, pow(clamp(coverage, 0.0, 1.0), 0.75));
    // Taller puffs: density survives higher into the slab, bases stay defined.
    // R26: narrower threshold band (0.20 was 0.33) -> crisp silhouettes, not cotton smear.
    float prof = smoothstep(0.0, 0.10, h) * (1.0 - smoothstep(0.58, 1.0, h) * 0.62);
    return smoothstep(thresh, thresh + 0.23, shape) * prof;
}

// Large weather cells (R25): patches where coverage collapses open real
// clearings (просветы) in the deck, dense cells close over. The mask reads the
// SAME unwarped field coordinates in cloudDensity and cloudDensityLight, so
// holes, silver linings and crepuscular rays all line up with the rendered deck.
float cloudClearing(vec3 q, float coverage) {
    float carve = clamp(1.02 - coverage * 0.97, 0.0, 0.62); // R28: ~0 at coverage 1.0
    if (carve <= 0.01) {
        return coverage;
    }
    vec2 cp = q.xz * 0.42;
    float cell = vnoise2(cp) * 0.72 + vnoise2(cp * 0.37 + vec2(13.1, 7.7)) * 0.28;
    float shaped = smoothstep(0.22, 0.78, cell);
    return clamp(coverage + (shaped - 0.5) * 0.62 * carve, 0.08, 1.0);
}

float cloudDensity(vec3 p, float scale, vec2 wind, float coverage) {
    if (p.y < CL_BASE - 0.04 || p.y > CL_TOP + 0.04) return 0.0;
    float h = clamp((p.y - CL_BASE) / (CL_TOP - CL_BASE), 0.0, 1.0);
    vec3 q = vec3(p.x * scale * 1.55 + wind.x, p.y * 1.45, p.z * scale * 1.55 + wind.y);
    // Evolution: the field itself flows through the noise domain over time (morphing puffs)
    q += vec3(uTime * 0.010, uTime * 0.017, -uTime * 0.008);
    // Domain warp -> cauliflower billows with real 3D structure
    vec3 warp = vec3(fbm3warp(q * 0.85 + vec3(4.7, 1.3, 8.2)),
                     fbm3warp(q * 0.85 + vec3(9.2, 5.5, 2.8)),
                     fbm3warp(q * 0.85 + vec3(1.9, 7.4, 4.1)));
    vec3 wq = q + (warp - 0.5) * 2.55;
    float shape = fbm3light(wq);
    // Fine erosion detail carves lacy edges, stronger toward the tops
    float erode = vnoise3(q * 3.3 + vec3(0.0, -uTime * 0.018, 0.0));
    float erodeFine = vnoise3(q * 4.9 + vec3(3.1, -uTime * 0.030, 1.7));
    shape = shape * (0.80 - 0.10 * h) + (erode * 0.78 + erodeFine * 0.22) * (0.20 + 0.16 * h) - 0.05;
    return cloudProfile(shape, h, cloudClearing(q, coverage));
}

// Lighter density estimate for the sun light-march (no warp/erosion needed for shadows)
float cloudDensityLight(vec3 p, float scale, vec2 wind, float coverage) {
    if (p.y < CL_BASE - 0.04 || p.y > CL_TOP + 0.04) return 0.0;
    float h = clamp((p.y - CL_BASE) / (CL_TOP - CL_BASE), 0.0, 1.0);
    vec3 q = vec3(p.x * scale * 1.55 + wind.x, p.y * 1.45, p.z * scale * 1.55 + wind.y);
    q += vec3(uTime * 0.010, uTime * 0.017, -uTime * 0.008);
    return cloudProfile(fbm3light(q), h, cloudClearing(q, coverage));
}

// Crepuscular-ray gap sampling now reads the SAME 3D field the clouds render with,
// so god rays genuinely pour out of the holes in the deck
float realCloudDensity(vec3 p, float scale, vec2 wind, float coverage); // R29 fwd decl (defined below)

float cloudPlane(vec3 dir, float scale, vec2 drift, float coverage) {
    float elev = max(dir.y, 0.05);
    vec3 p = dir * (0.80 / elev);
    return realCloudDensity(p, scale, drift, coverage);
}

// Fast 3-octave billowing noise (rain curtains / pockets in Tokyo Rain)
float fbmCloud(vec2 p) {
    float v = 0.0;
    float a = 0.54;
    mat2 rot = mat2(0.80, 0.60, -0.60, 0.80);
    for (int i = 0; i < 3; i++) {
        v += a * vnoise2(p);
        p = rot * p * 2.08 + vec2(4.7, 2.3);
        a *= 0.48;
    }
    return v;
}

// ------------------------------------------------------------------ Realistic clouds (R29, full redo)
// The pre-R29 deck read as a flat 2D photo: one slab, huge soft blobs and a
// two-tap light fake. This path rebuilds cumulus properly (Nubis-style):
//  * the billow field is stretched VERTICALLY, so columns tower instead of
//    smearing along the view ray into a backdrop;
//  * every column has its own top (weak columns die mid-slab, strong ones
//    reach the top) over flat level bases -> varied silhouettes;
//  * a five-tap light march integrates real optical depth, so neighbouring
//    puffs visibly shadow each other -- the cue that sells 3D in a still;
//  * height ambient (warm-dark bounce under the deck, cool sky light above)
//    plus deep base AO, so bottoms sit heavy instead of glowing uniformly.
float cloudHgt(vec3 p) { return clamp((p.y - CL_BASE) / (CL_TOP - CL_BASE), 0.0, 1.0); }

float realCloudProfile(float shape, float billow, float h, float localCov) {
    shape = clamp(shape * 1.62 - 0.30, 0.0, 1.0);
    float thresh = mix(0.80, 0.20, pow(clamp(localCov, 0.0, 1.0), 0.8));
    float topLim = mix(0.45, 1.02, smoothstep(0.28, 0.82, billow));
    float topFade = 1.0 - smoothstep(topLim - 0.52, topLim + 0.02, h);
    float prof = smoothstep(0.0, 0.10, h) * topFade * (1.0 - smoothstep(0.82, 1.0, h) * 0.45);
    return smoothstep(thresh, thresh + 0.16, shape) * prof;
}

float realCloudDensity(vec3 p, float scale, vec2 wind, float coverage) {
    if (p.y < CL_BASE - 0.04 || p.y > CL_TOP + 0.04) return 0.0;
    float h = cloudHgt(p);
    vec3 q = vec3(p.x * scale * 1.5 + wind.x, p.y * 0.85, p.z * scale * 1.5 + wind.y);
    q += vec3(uTime * 0.010, uTime * 0.013, -uTime * 0.008);
    vec3 warp = vec3(fbm3warp(q * 0.85 + vec3(4.7, 1.3, 8.2)),
                     fbm3warp(q * 0.85 + vec3(9.2, 5.5, 2.8)),
                     fbm3warp(q * 0.85 + vec3(1.9, 7.4, 4.1)));
    vec3 wq = q + (warp - 0.5) * 2.4;
    float billow = fbm3light(vec3(wq.x * 0.85, wq.y * 0.66, wq.z * 0.85));
    billow += (vnoise3(wq * 2.3 + vec3(7.7)) - 0.5) * 0.20;
    float erode = vnoise3(wq * 3.1 + vec3(0.0, -uTime * 0.020, 0.0));
    float erodeFine = vnoise3(wq * 5.2 + vec3(3.1, -uTime * 0.028, 1.7));
    float shape = billow * (0.84 - 0.14 * h) + (erode * 0.75 + erodeFine * 0.25) * (0.16 + 0.20 * h) - 0.04;
    return realCloudProfile(shape, billow, h, cloudClearing(wq, coverage));
}

float realCloudDensityLight(vec3 p, float scale, vec2 wind, float coverage) {
    if (p.y < CL_BASE - 0.04 || p.y > CL_TOP + 0.04) return 0.0;
    float h = cloudHgt(p);
    vec3 q = vec3(p.x * scale * 1.5 + wind.x, p.y * 0.85, p.z * scale * 1.5 + wind.y);
    q += vec3(uTime * 0.010, uTime * 0.013, -uTime * 0.008);
    float billow = fbm3light(vec3(q.x * 0.85, q.y * 0.66, q.z * 0.85));
    return realCloudProfile(billow * (0.84 - 0.14 * h) - 0.04, billow, h, cloudClearing(q, coverage));
}

// ------------------------------------------------------------------ World-space realistic clouds (R31)
// The R29 deck lived in view-direction space (camera at infinity): clouds
// never parallaxe, never truly move past you and cannot cast registered
// shadows -- the "2D photo" complaint. This deck lives in TRUE world metres
// in a box that follows the camera (base +64 m, top +152 m): flying forward
// genuinely passes under the towers, the fog shadow field samples the SAME
// billow field (cloudQW constants shared with ambience_fog.fsh), and the
// distance haze is measured in metres.
const float CLW_BASE = 320.0;
const float CLW_TOP = 560.0;
const float CLW_SCALE = 0.013;

vec2 cloudDriftW() { return vec2(uTime * 3.0, uTime * 1.1); }

float cloudClearingW(vec3 q, float coverage) {
    float carve = clamp(1.02 - coverage * 0.97, 0.0, 0.62);
    if (carve <= 0.01) {
        return coverage;
    }
    vec2 cp = q.xz * 0.30;
    float cell = vnoise2(cp) * 0.72 + vnoise2(cp * 0.37 + vec2(13.1, 7.7)) * 0.28;
    float shaped = smoothstep(0.22, 0.78, cell);
    return clamp(coverage + (shaped - 0.5) * 0.62 * carve, 0.08, 1.0);
}

float cloudHW(vec3 wp) {
    return clamp((wp.y - (uCamPos.y + CLW_BASE)) / (CLW_TOP - CLW_BASE), 0.0, 1.0);
}

vec3 cloudQW(vec3 wp) {
    vec2 drift = cloudDriftW();
    vec3 q = vec3(wp.x * CLW_SCALE - drift.x * CLW_SCALE,
                  wp.y * 0.34 * CLW_SCALE,
                  wp.z * CLW_SCALE - drift.y * CLW_SCALE);
    q += vec3(uTime * 0.010, uTime * 0.013, -uTime * 0.008);
    return q;
}

float realCloudDensityW(vec3 wp, float coverage) {
    float base = uCamPos.y + CLW_BASE;
    if (wp.y < base - 6.0 || wp.y > uCamPos.y + CLW_TOP + 6.0) return 0.0;
    float h = cloudHW(wp);
    vec3 q = cloudQW(wp);
    vec3 warp = vec3(fbm3warp(q * 0.85 + vec3(4.7, 1.3, 8.2)),
                     fbm3warp(q * 0.85 + vec3(9.2, 5.5, 2.8)),
                     fbm3warp(q * 0.85 + vec3(1.9, 7.4, 4.1)));
    vec3 wq = q + (warp - 0.5) * 3.4;
    float billow = fbm3light(vec3(wq.x * 0.85, wq.y * 0.66, wq.z * 0.85));
    billow += (vnoise3(wq * 2.3 + vec3(7.7)) - 0.5) * 0.26;
    billow += (1.0 - abs(vnoise3(wq * 4.3 + vec3(2.2)) * 2.0 - 1.0) - 0.5) * 0.12;
    float erode = vnoise3(wq * 3.1 + vec3(0.0, -uTime * 0.020, 0.0));
    float erodeFine = vnoise3(wq * 5.2 + vec3(3.1, -uTime * 0.028, 1.7));
    float shape = billow * (0.84 - 0.14 * h) + (erode * 0.70 + erodeFine * 0.30) * (0.30 + 0.24 * h) - 0.04;
    float edgeK = clamp(1.0 - abs(shape * 2.0 - 1.0), 0.0, 1.0);
    shape += (erodeFine - 0.5) * 0.38 * edgeK + (vnoise3(wq * 7.3 + vec3(5.1, -uTime * 0.03, 2.9)) - 0.5) * 0.24 * edgeK;
    return realCloudProfile(shape, billow, h, cloudClearingW(wq, coverage));
}

float realCloudDensityLightW(vec3 wp, float coverage) {
    float base = uCamPos.y + CLW_BASE;
    if (wp.y < base - 6.0 || wp.y > uCamPos.y + CLW_TOP + 6.0) return 0.0;
    float h = cloudHW(wp);
    vec3 q = cloudQW(wp);
    float billow = fbm3light(vec3(q.x * 0.85, q.y * 0.66, q.z * 0.85));
    return realCloudProfile(billow * (0.84 - 0.14 * h) - 0.04, billow, h, cloudClearingW(q, coverage));
}

float cloudPlaneW(vec3 wdir, float coverage) {
    float elev = max(wdir.y, 0.05);
    float t = (CLW_BASE + (CLW_TOP - CLW_BASE) * 0.45) / elev;
    return realCloudDensityW(uCamPos + wdir * t, coverage);
}

vec4 evalRealCloudsW(vec3 wdir, vec3 sunDir, float coverage,
                     vec3 shadowCol, vec3 litCol, vec3 rimCol,
                     float cirrusAmt, float silverGain, float maxAlpha) {
    if (wdir.y <= 0.004) {
        return vec4(0.0);
    }
    float mu = clamp(dot(wdir, sunDir), -1.0, 1.0);
    float t0 = CLW_BASE / wdir.y;
    if (t0 > 4200.0) {
        return vec4(0.0);
    }
    float t1 = min(CLW_TOP / wdir.y, t0 + 2600.0);
    float stepsF = clamp(uCloudSteps, 4.0, 40.0);
    float pathLen = t1 - t0;
    float jitter = hash12(floor(gl_FragCoord.xy) + vec2(17.0, 29.0)) * 0.45 + 0.27;
    float sunLen = length(sunDir);
    vec3 sunN = sunLen > 1e-4 ? sunDir / sunLen : vec3(0.0, 0.4, -1.0);
    float hg = pow(clamp(0.5 + 0.5 * mu, 0.0, 1.0), 6.0);
    float phaseK = 0.55 + 1.15 * hg;
    float azim = atan(wdir.z, wdir.x);
    float gustWave = 0.5 + 0.5 * sin(azim * 2.0 - uTime * 0.077 + sin(uTime * 0.021 + 1.4) * 0.8);
    coverage = clamp(coverage * (0.88 + 0.24 * gustWave) * (0.94 + 0.09 * sin(uTime * 0.046)), 0.0, 1.0);
    float thick = CLW_TOP - CLW_BASE;
    float trans = 1.0;
    float depthAcc = 0.0;
    vec3 accum = vec3(0.0);
    float prevT = t0;
    for (int i = 0; i < 40; i++) {
        if (float(i) >= stepsF) break;
        float fi = (float(i) + jitter) / stepsF;
        float ts = t0 + pathLen * pow(fi, 0.88);
        float stepLen = max(ts - prevT, 0.5);
        prevT = ts;
        vec3 wp = uCamPos + wdir * ts;
        if (coverage < 0.95 && realCloudDensityLightW(wp, coverage) < 0.004) {
            continue;
        }
        float d = realCloudDensityW(wp, coverage);
        if (d > 0.015) {
            float od = 0.0;
            float lstep = thick * 0.13;
            vec3 lp = wp;
            for (int j = 0; j < 5; j++) {
                lp += sunN * lstep;
                od += realCloudDensityLightW(lp, coverage) * lstep;
            }
            float beer = exp(-od * 0.065);
            float hgt = cloudHW(wp);
            float powder = 1.0 - exp(-d * 3.2);
            vec3 sp5 = wp + vec3(sunN.x, 0.0, sunN.z) * 7.0 + vec3(0.0, 4.0, 0.0);
            float slope = clamp(0.5 + (realCloudDensityLightW(sp5, coverage) - d) * 3.5, 0.0, 1.0);
            float baseAO = 0.22 + 0.78 * smoothstep(0.0, 0.55, hgt);
            float light = clamp(beer * (0.08 + 1.10 * hgt) * (0.42 + 0.58 * powder) * phaseK * baseAO
                               + slope * 0.40 * (0.14 + 0.86 * hgt), 0.0, 1.6);
            light = pow(light, 1.15);
            float silver = hg * exp(-d * 1.8) * silverGain * (0.35 + 0.65 * hgt) * (0.62 + 0.62 * slope);
            float thru = hg * exp(-d * 2.6) * silverGain * 0.22;
            vec3 amb = mix(vec3(0.55, 0.52, 0.50), vec3(0.90, 0.96, 1.12), hgt);
            vec3 stepCol = mix(shadowCol, litCol, clamp(light * 1.35, 0.0, 1.0)) * amb * (0.45 + 0.75 * hgt)
                         * (1.0 + 0.32 * smoothstep(0.55, 1.0, hgt))
                         + rimCol * (silver * 0.95 + thru);
            float stepA = 1.0 - exp(-d * stepLen * 0.062);
            accum += trans * stepCol * stepA;
            depthAcc += trans * stepA * ts;
            trans *= (1.0 - stepA);
            if (trans < 0.03) {
                break;
            }
        }
    }

    float horFade = smoothstep(0.004, 0.10, wdir.y);
    float cirrus = 0.0;
    vec3 cirrusCol = litCol;
    if (cirrusAmt > 0.01) {
        vec2 cUv = wdir.xz / (wdir.y + 0.23) * 1.42 + vec2(uTime * 0.014, uTime * 0.005) * 0.32;
        float streak = ridged2(vec2(cUv.x * 1.55, cUv.y * 0.62) + vec2(uTime * 0.004, 0.0));
        float streak2 = ridged2(vec2(cUv.x * 0.85 + 3.7, cUv.y * 2.4) + vec2(uTime * 0.007, uTime * 0.002));
        float wisp = fbmCloud(cUv * 2.1 - vec2(uTime * 0.014, uTime * 0.005) * 0.16);
        cirrus = smoothstep(0.55, 0.85, streak * 0.52 + streak2 * 0.24 + wisp * 0.24) * cirrusAmt * horFade * 0.38;
        cirrusCol = mix(litCol, rimCol, 0.28 + 0.45 * hg);
    }

    float cumA = (1.0 - trans) * horFade;
    float alpha = clamp((cumA + cirrus * trans) * maxAlpha, 0.0, maxAlpha);
    if (alpha <= 0.004) {
        return vec4(0.0);
    }
    vec3 premul = (accum * horFade + cirrusCol * (cirrus * trans)) * maxAlpha;
    vec3 rgb = premul / alpha;
    float avgT = depthAcc / max(1.0 - trans, 1e-4);
    float hazeK = (1.0 - exp(-avgT * 0.0011)) * 0.62;
    rgb = mix(rgb, uFogColor * 1.03, hazeK);
    return vec4(clamp(rgb, 0.0, 4.0), alpha);
}

vec4 evalRealClouds(vec3 dir, vec3 sunDir, vec2 wind, float scale, float coverage,
                    vec3 shadowCol, vec3 litCol, vec3 rimCol,
                    float cirrusAmt, float silverGain, float maxAlpha) {
    if (dir.y <= 0.004) {
        return vec4(0.0);
    }
    float mu = clamp(dot(dir, sunDir), -1.0, 1.0);
    float elev = max(dir.y, 0.02);
    float t0 = CL_BASE / elev;
    float t1 = min(CL_TOP / elev, t0 + 7.0);
    float stepsF = clamp(uCloudSteps, 4.0, 24.0);
    float stepLen = (t1 - t0) / stepsF;
    float jitter = hash12(floor(gl_FragCoord.xy) + vec2(17.0, 29.0)) * 0.45 + 0.27;
    float sunLen = length(sunDir);
    vec3 sunN = sunLen > 1e-4 ? sunDir / sunLen : vec3(0.0, 0.4, -1.0);
    float hg = pow(clamp(0.5 + 0.5 * mu, 0.0, 1.0), 6.0);
    float phaseK = 0.55 + 1.15 * hg;
    float wspd = clamp(length(wind) * 9.0, 0.30, 1.70);
    float azim = atan(dir.z, dir.x);
    float gustWave = 0.5 + 0.5 * sin(azim * 2.0 - uTime * 0.055 * wspd + sin(uTime * 0.021 + wspd) * 0.8);
    coverage = clamp(coverage * (0.88 + 0.24 * gustWave) * (0.94 + 0.09 * sin(uTime * 0.033 * wspd)), 0.0, 1.0);
    float thick = CL_TOP - CL_BASE;
    float depthAcc = 0.0;
    float trans = 1.0;
    vec3 accum = vec3(0.0);
    for (int i = 0; i < 24; i++) {
        if (float(i) >= stepsF) break;
        vec3 p = dir * (t0 + (float(i) + jitter) * stepLen);
        if (coverage < 0.95 && realCloudDensityLight(p, scale, wind, coverage) < 0.012) {
            continue;
        }
        float d = realCloudDensity(p, scale, wind, coverage);
        if (d > 0.015) {
            // Five-tap light march: real optical depth toward the sun, so tall
            // neighbours throw visible shadows across lower puffs.
            float od = 0.0;
            float lstep = thick * 0.13;
            vec3 lp = p;
            for (int j = 0; j < 5; j++) {
                lp += sunN * lstep;
                od += realCloudDensityLight(lp, scale, wind, coverage) * lstep;
            }
            float beer = exp(-od * 2.5);
            float hgt = cloudHgt(p);
            float powder = 1.0 - exp(-d * 3.2);
            vec3 sp5 = p + vec3(sunN.x, 0.0, sunN.z) * 0.05 + vec3(0.0, 0.03, 0.0);
            float slope = clamp(0.5 + (realCloudDensityLight(sp5, scale, wind, coverage) - d) * 3.5, 0.0, 1.0);
            float baseAO = 0.42 + 0.58 * smoothstep(0.0, 0.50, hgt);
            float light = clamp(beer * (0.14 + 0.98 * hgt) * (0.42 + 0.58 * powder) * phaseK * baseAO
                               + slope * 0.55 * (0.18 + 0.82 * hgt), 0.0, 1.5);
            float silver = hg * exp(-d * 1.8) * silverGain * (0.35 + 0.65 * hgt) * (0.62 + 0.62 * slope);
            float thru = hg * exp(-d * 2.6) * silverGain * 0.22;
            vec3 amb = mix(vec3(0.66, 0.62, 0.56), vec3(0.85, 0.93, 1.08), hgt);
            vec3 stepCol = mix(shadowCol, litCol, clamp(light * 1.25, 0.0, 1.0)) * amb * (0.88 + 0.24 * hgt)
                         + rimCol * (silver * 0.95 + thru);
            float stepA = 1.0 - exp(-d * stepLen * 8.0);
            accum += trans * stepCol * stepA;
            depthAcc += trans * stepA * (t0 + (float(i) + jitter) * stepLen);
            trans *= (1.0 - stepA);
            if (trans < 0.03) {
                break;
            }
        }
    }

    float horFade = smoothstep(0.004, 0.10, dir.y);
    float cirrus = 0.0;
    vec3 cirrusCol = litCol;
    if (cirrusAmt > 0.01) {
        vec2 cUv = dir.xz / (dir.y + 0.23) * (scale * 0.92) + wind * 0.32;
        float streak = ridged2(vec2(cUv.x * 1.55, cUv.y * 0.62) + vec2(uTime * 0.004, 0.0));
        float streak2 = ridged2(vec2(cUv.x * 0.85 + 3.7, cUv.y * 2.4) - vec2(uTime * 0.007, uTime * 0.002));
        float wisp = fbmCloud(cUv * 2.1 - wind * 0.16);
        cirrus = smoothstep(0.55, 0.85, streak * 0.52 + streak2 * 0.24 + wisp * 0.24) * cirrusAmt * horFade * 0.38;
        cirrusCol = mix(litCol, rimCol, 0.28 + 0.45 * hg);
    }

    float cumA = (1.0 - trans) * horFade;
    float alpha = clamp((cumA + cirrus * trans) * maxAlpha, 0.0, maxAlpha);
    if (alpha <= 0.004) {
        return vec4(0.0);
    }
    vec3 premul = (accum * horFade + cirrusCol * (cirrus * trans)) * maxAlpha;
    vec3 rgb = premul / alpha;
    // Aerial perspective along the ray: towers 40 slab-units away sit in real
    // air haze instead of printing at full contrast like a backdrop photo.
    float avgT = depthAcc / max(1.0 - trans, 1e-4);
    float hazeK = (1.0 - exp(-avgT * 0.055)) * 0.72;
    rgb = mix(rgb, uFogColor * 1.03, hazeK);
    return vec4(clamp(rgb, 0.0, 4.0), alpha);
}

vec4 evalVolClouds(vec3 dir, vec3 sunDir, vec2 wind, float scale, float coverage,
                   vec3 shadowCol, vec3 litCol, vec3 rimCol,
                   float cirrusAmt, float silverGain, float maxAlpha) {
    if (dir.y <= 0.004) {
        return vec4(0.0);
    }
    float mu = clamp(dot(dir, sunDir), -1.0, 1.0);
    float elev = max(dir.y, 0.02);
    float t0 = CL_BASE / elev;
    float t1 = min(CL_TOP / elev, t0 + 6.5);
    float stepsF = clamp(uCloudSteps, 4.0, 20.0);
    float stepLen = (t1 - t0) / stepsF;
    // Per-pixel march jitter hides stepping banding without temporal shimmer
    float jitter = hash12(floor(gl_FragCoord.xy) + vec2(17.0, 29.0)) * 0.55 + 0.22;

    float sunLen = length(sunDir);
    vec3 sunN = sunLen > 1e-4 ? sunDir / sunLen : vec3(0.0, 0.4, -1.0);
    // Cheap Henyey-Greenstein forward lobe: silver lining when looking sunward
    float hg = pow(clamp(0.5 + 0.5 * mu, 0.0, 1.0), 6.0);
    float phaseK = 0.55 + 1.15 * hg;

    // Dynamics: travelling gust sectors slowly thicken/thin the deck by azimuth,
    // so the cloudscape visibly evolves in place instead of only translating.
    float wspd = clamp(length(wind) * 9.0, 0.30, 1.70);
    float azim = atan(dir.z, dir.x);
    float gustWave = 0.5 + 0.5 * sin(azim * 2.0 - uTime * 0.055 * wspd + sin(uTime * 0.021 + wspd) * 0.8);
    coverage = clamp(coverage * (0.88 + 0.24 * gustWave) * (0.94 + 0.09 * sin(uTime * 0.033 * wspd)), 0.0, 1.0);

    float trans = 1.0;
    vec3 accum = vec3(0.0);
    for (int i = 0; i < 20; i++) {
        if (float(i) >= stepsF) break;
        vec3 p = dir * (t0 + (float(i) + jitter) * stepLen);
        // Optimization: the cheap 3-octave light field first -- truly empty gap samples
        // never pay for the full domain-warped + eroded density (skipped when overcast).
        if (coverage < 0.92 && cloudDensityLight(p, scale, wind, coverage) < 0.012) {
            continue;
        }
        float d = cloudDensity(p, scale, wind, coverage);
        if (d > 0.015) {
            // Light march toward the sun: optical depth -> Beer-Lambert self-shadowing
            // Optimization + contrast: two weighted light taps instead of three uniform ones
            float od = 0.0;
            vec3 lp = p + sunN * (CL_TOP - CL_BASE) * 0.16;
            od += cloudDensityLight(lp, scale, wind, coverage) * 0.30;
            lp += sunN * (CL_TOP - CL_BASE) * 0.34;
            od += cloudDensityLight(lp, scale, wind, coverage) * 0.42;
            float beer = exp(-od * 6.4);
            float hgt = clamp((p.y - CL_BASE) / (CL_TOP - CL_BASE), 0.0, 1.0);
            float powder = 1.0 - exp(-d * 4.5);
            // Sun-slope relief: density rising toward the sun = sun-facing billow slope (bright),
            // falling away = self-shadowed lee side. This is what sells the 3D puff shading.
            vec3 sp5 = p + vec3(sunN.x, 0.0, sunN.z) * 0.055 + vec3(0.0, 0.025, 0.0);
            float slope = clamp(0.55 + (cloudDensityLight(sp5, scale, wind, coverage) - d) * 4.0, 0.0, 1.0);
            float baseAO = 0.40 + 0.60 * smoothstep(0.0, 0.36, hgt);
            float light = clamp(beer * (0.08 + 1.02 * hgt) * (0.38 + 0.62 * powder) * phaseK * baseAO
                               + slope * 0.58 * (0.25 + 0.75 * hgt) + 0.05 * hgt, 0.0, 1.45);
            float silver = hg * exp(-d * 1.8) * silverGain * (0.35 + 0.65 * hgt) * (0.62 + 0.62 * slope);
            float thru = hg * exp(-d * 2.6) * silverGain * 0.22;
            vec3 stepCol = mix(shadowCol, litCol, clamp(light * 1.2, 0.0, 1.0)) * (0.68 + 0.42 * hgt) + rimCol * (silver * 0.95 + thru);
            float stepA = 1.0 - exp(-d * stepLen * 7.5);
            accum += trans * stepCol * stepA;
            trans *= (1.0 - stepA);
            if (trans < 0.03) {
                break;
            }
        }
    }

    float horFade = smoothstep(0.004, 0.10, dir.y);
    float cirrus = 0.0;
    vec3 cirrusCol = litCol;
    if (cirrusAmt > 0.01) {
        vec2 cUv = dir.xz / (dir.y + 0.23) * (scale * 0.92) + wind * 0.32;
        float streak = ridged2(vec2(cUv.x * 1.55, cUv.y * 0.62) + vec2(uTime * 0.004, 0.0));
        float streak2 = ridged2(vec2(cUv.x * 0.85 + 3.7, cUv.y * 2.4) - vec2(uTime * 0.007, uTime * 0.002));
        float wisp = fbmCloud(cUv * 2.1 - wind * 0.16);
        cirrus = smoothstep(0.55, 0.85, streak * 0.52 + streak2 * 0.24 + wisp * 0.24) * cirrusAmt * horFade * 0.38;
        cirrusCol = mix(litCol, rimCol, 0.28 + 0.45 * hg);
    }

    float cumA = (1.0 - trans) * horFade;
    float alpha = clamp((cumA + cirrus * trans) * maxAlpha, 0.0, maxAlpha);
    if (alpha <= 0.004) {
        return vec4(0.0);
    }
    vec3 premul = (accum * horFade + cirrusCol * (cirrus * trans)) * maxAlpha;
    return vec4(clamp(premul / alpha, 0.0, 4.0), alpha);
}

// Pleasant realistic sun (R25): limb-darkened disc with a soft edge plus a warm
// aerosol aureole. Peak luminance stays near ~2.0 before ACES, so the disc reads
// warm-white with a shaded rim instead of a clipped white hole.
vec3 softSun(vec3 dir, vec3 sunDir, vec3 discCol, vec3 glowCol, float discGain, float glowGain) {
    float sd = max(dot(dir, sunDir), 0.0);
    float edge = smoothstep(0.99855, 0.99955, sd);
    float limb = mix(0.78, 1.10, smoothstep(0.99855, 0.99992, sd));
    float aureole = pow(sd, 110.0) * 0.34 + pow(sd, 22.0) * 0.20 + pow(sd, 5.0) * 0.05;
    return discCol * edge * limb * discGain + glowCol * aureole * glowGain;
}

// ------------------------------------------------------------------ hero sky scenes

vec3 renderBlackHole(vec3 dir) {
    // Deep velvety cosmic vacuum + high-precision Schwarzschild null-geodesic raytracer (Gargantua / EHT)
    vec3 bhDir = normalize(vec3(0.0, 0.35, -0.937));
    vec3 right = normalize(cross(bhDir, vec3(0.0, 1.0, 0.0)));
    vec3 up = cross(right, bhDir);
    // Subtle Interstellar cinematic roll (~11.5 deg)
    float tilt = -0.20;
    float ct = cos(tilt), st = sin(tilt);
    vec3 rx = right * ct + up * st;
    vec3 ry = -right * st + up * ct;

    // Camera distance in Schwarzschild radii rs (horizon = 1.0, photon sphere = 1.5)
    float camDist = 20.5;
    float incl = 0.135; // ~7.7 deg above equatorial disk — dramatic dual lensed arches
    float ci = cos(incl), si = sin(incl);

    vec3 bZ = normalize(bhDir * ci + ry * si);
    vec3 bY = normalize(-bhDir * si + ry * ci);
    vec3 bX = rx;

    vec3 pos = vec3(0.0, camDist * si, camDist * ci);
    vec3 vel = normalize(vec3(dot(dir, bX), dot(dir, bY), -dot(dir, bZ)));

    float fwd = dot(dir, bhDir);
    float angularR = length(vec2(dot(dir, rx), dot(dir, ry))) / max(0.28, fwd);

    vec3 accCol = vec3(0.0);
    float transmittance = 1.0;
    bool captured = false;
    float minR = 100.0;
    float impactB = 100.0; // |L| of the incoming ray: perfectly smooth per pixel, feeds the photon ring
    int diskHits = 0;
    vec3 exitDir = dir;

    if (fwd > 0.02 && angularR < 0.88) {
        vec3 L = cross(pos, vel);
        float h2 = dot(L, L);
        impactB = sqrt(h2);
        float rIn = 2.45;
        float rOut = 10.6;

        for (int i = 0; i < 64; i++) {
            float r2 = dot(pos, pos);
            float r = sqrt(r2);
            minR = min(minR, r);
            if (r <= 1.015) {
                captured = true;
                break;
            }
            if (r > 27.5 && i > 3) {
                break;
            }

            // Tighter step near photon sphere & equatorial plane for razor-clean n=1 & n=2 arches
            float dt = clamp(max(r * 0.145, (r - 5.5) * 0.25), 0.070, 1.95);
            if (r < 11.6) {
                dt = min(dt, max(0.068, 0.16 + abs(pos.y) * 0.34));
            }
            if (r < 2.6) {
                dt = min(dt, 0.075);
            }

            float invR5 = 1.0 / (r2 * r2 * r);
            vec3 acc = (-1.5 * h2 * invR5) * pos;
            vec3 prevPos = pos;
            vel = normalize(vel + acc * dt);
            pos = prevPos + vel * dt;

            // Exact equatorial plane crossing (primary front disk + crisp lensed upper/lower & secondary arches)
            if (prevPos.y * pos.y <= 0.0) {
                float tHit = abs(prevPos.y) / max(1e-5, abs(prevPos.y - pos.y));
                vec3 hit = mix(prevPos, pos, tHit);
                float hr = length(hit.xz);
                if (hr > rIn && hr < rOut) {
                    diskHits++;
                    float phi = atan(hit.z, hit.x);
                    // Keplerian differential shear (inner orbits whip rapidly around the ISCO)
                    float omega = 1.95 / pow(hr, 1.38);
                    float uLog = log(hr);
                    float spinPhi = phi + uTime * omega * 0.52 - uLog * 6.4;

                    // Multi-scale turbulent magneto-rotational shear filaments & dark absorption dust lanes
                    float warp = fbm2(vec2(uLog * 3.4, spinPhi * 1.15)) * 1.65;
                    float f1 = fbm2(vec2(uLog * 5.2 + warp * 0.28, spinPhi * 1.7 + warp * 0.35));
                    float f2 = fbm2(vec2(uLog * 12.8 - uTime * 0.045, spinPhi * 3.4 + f1 * 2.2));
                    float f3 = ridged2(vec2(uLog * 8.6 + warp * 0.18, spinPhi * 2.5 + 2.7));
                    float ringMod = 0.72 + 0.28 * sin(uLog * 14.5 + f1 * 2.6 - uTime * 0.18);
                    float dustLane = smoothstep(0.28, 0.72, fbm2(vec2(uLog * 9.5, spinPhi * 2.0 + 4.1)));
                    float gaps = smoothstep(0.14, 0.88, (f1 * 0.44 + f2 * 0.28 + f3 * 0.34) * ringMod);
                    // Deeper lensed images compress whole disk regions into a few pixels: flatten the
                    // turbulent contrast there so they read as smooth swept arcs, not dotted speckle
                    if (diskHits > 1) gaps = mix(0.40, gaps, 0.42);
                    float density = smoothstep(rIn, rIn + 0.65, hr)
                                  * smoothstep(rOut, rOut - 3.9, hr)
                                  * (0.12 + 0.98 * gaps)
                                  * (1.0 - 0.32 * dustLane * smoothstep(rIn + 1.4, rOut - 2.0, hr))
                                  * exp(-(hr - rIn) * 0.24);

                    // Relativistic Doppler beaming + gravitational redshift
                    vec3 tangent = normalize(vec3(hit.z, 0.0, -hit.x));
                    float beta = clamp(sqrt(0.45 / max(1.45, hr)), 0.0, 0.50);
                    float gamma = inversesqrt(1.0 - beta * beta);
                    float doppler = 1.0 / max(0.32, gamma * (1.0 - beta * dot(tangent, -vel)));
                    float gravShift = sqrt(max(0.18, 1.0 - 1.0 / hr));
                    float g = clamp(doppler * gravShift, 0.28, 1.62);

                    // Physical blackbody ramp: smoked crimson dust -> molten amber -> blue-ivory ISCO plasma
                    float tempT = clamp(exp(-(hr - rIn) * 0.33) * (0.56 + 0.58 * f1 + 0.16 * f3) * g, 0.0, 1.42);
                    vec3 outerRed = vec3(0.24, 0.042, 0.015);
                    vec3 midAmber = vec3(0.96, 0.40, 0.095);
                    vec3 hotIvory = vec3(1.00, 0.90, 0.72);
                    vec3 blueIsco = vec3(0.92, 0.96, 1.00);
                    vec3 bCol = mix(outerRed, mix(midAmber, hotIvory, smoothstep(0.55, 1.15, tempT)),
                                    smoothstep(0.05, 0.58, tempT));
                    bCol = mix(bCol, blueIsco, smoothstep(1.16, 1.40, tempT) * smoothstep(1.18, 1.58, g) * 0.55);

                    float alphaD = clamp(density * (diskHits > 1 ? 0.92 : 0.88), 0.0, 0.96);
                    float beamBoost = pow(g, 1.58);
                    // Slight attenuation on deep secondary crossings prevents neon over-brightness
                    float orderGain = diskHits == 1 ? 1.10 : (diskHits == 2 ? 0.92 : 0.74);
                    accCol += transmittance * bCol * alphaD * beamBoost * orderGain;
                    transmittance *= (1.0 - alphaD * 0.86);
                }
            }

            // Volumetric ionized plasma corona hugging the disk + delicate vertical wisps
            float nr = length(pos.xz);
            if (nr > rIn * 0.88 && nr < rOut * 0.96) {
                float hScale = 0.075 + 0.068 * (nr - rIn);
                float vFade = exp(-pos.y * pos.y / (hScale * hScale));
                if (vFade > 0.01) {
                    float radEnv = smoothstep(rIn * 0.88, rIn + 0.82, nr) * smoothstep(rOut * 0.96, rOut - 3.4, nr);
                    float phiV = atan(pos.z, pos.x);
                    float puff = fbm2(vec2(log(nr) * 4.4, phiV * 1.8 + uTime * 0.09 - log(nr) * 5.0));
                    vec3 tV = normalize(vec3(pos.z, 0.0, -pos.x));
                    float gV = clamp(1.0 + 0.36 * dot(tV, -vel), 0.54, 1.40);
                    vec3 hCol = mix(vec3(0.58, 0.14, 0.038), vec3(1.0, 0.74, 0.42), exp(-(nr - rIn) * 0.44) * gV);
                    float w = vFade * radEnv * (0.24 + 0.76 * puff) * dt * 0.36;
                    accCol += transmittance * hCol * w * gV;
                }
            }

            if (transmittance < 0.012) {
                break;
            }
        }

        vec3 geoExit = normalize(vel.x * bX + vel.y * bY - vel.z * bZ);
        vec3 toBh = normalize(bhDir - dir * fwd);
        float farBend = 0.094 / max(0.24, angularR);
        vec3 anaExit = normalize(dir + toBh * farBend);
        float blendOut = smoothstep(0.52, 0.88, angularR);
        exitDir = normalize(mix(geoExit, anaExit, blendOut));
    } else if (fwd > -0.34) {
        vec3 toBh = normalize(bhDir - dir * fwd);
        float bend = 0.094 / max(0.24, angularR);
        exitDir = normalize(dir + toBh * bend * smoothstep(-0.34, 0.32, fwd));
    }

    // Photon ring from the impact parameter b = |pos x vel| of the incoming ray. b is analytic
    // and perfectly smooth across pixels in ALL image regions (primary, lensed secondary arc),
    // so the ring is one continuous golden arc. Centre 3.95 rs is this pseudo-Newtonian
    // integrator's effective critical impact parameter (analytic Schwarzschild would be 2.598,
    // which lands INSIDE the shadow here). Traced minR must NOT drive the ring: in the secondary
    // image it jumps chaotically per pixel and drew a dotted spiral under the shadow.
    if (!captured && impactB > 3.40 && impactB < 4.60) {
        float ring1 = exp(-pow((impactB - 3.95) / 0.085, 2.0));
        accCol += transmittance * vec3(1.0, 0.86, 0.62) * ring1 * 0.5 * (0.90 + 0.18 * sin(uTime * 0.70));
    }

    // Deep pitch-black cosmic backdrop warped into silky Einstein arcs
    vec3 bg = vec3(0.0);
    if (!captured) {
        bg = mix(vec3(0.005, 0.007, 0.014), vec3(0.001, 0.0015, 0.004), smoothstep(-0.05, 0.55, exitDir.y));
        float band = exp(-pow(dot(exitDir, normalize(vec3(0.58, 0.24, 0.78))) * 4.5, 2.0));
        float mw = fbm3(exitDir * 4.0);
        float mwFine = fbm3(exitDir * 10.5 + 3.1);
        float dust = smoothstep(0.45, 0.78, mwFine) * band;
        vec3 mwTint = mix(vec3(0.05, 0.085, 0.20), vec3(0.21, 0.14, 0.28), smoothstep(0.36, 0.76, mwFine));
        bg += mwTint * band * smoothstep(0.38, 0.88, mw) * (1.0 - 0.55 * dust) * 0.36;

        // Crisp sparse stars warping naturally into curved Einstein arcs near the photon ring
        vec3 p0 = exitDir * 82.0;
        vec3 c0 = floor(p0);
        float h0 = hash13(c0 + 3.7);
        if (h0 > 0.985) {
            vec3 sd = normalize(c0 + 0.34 + 0.32 * hash33(c0));
            float d = length(exitDir - sd) * 82.0;
            float k = (h0 - 0.985) / 0.015;
            float sz = 0.085 + 0.072 * k;
            float cellFade = smoothstep(0.48, 0.22, length(fract(p0) - 0.5));
            float core = exp(-d * d / (sz * sz)) * cellFade;
            float tw = 0.88 + 0.12 * sin(uTime * (0.9 + 1.8 * fract(h0 * 29.0)) + h0 * 70.0);
            float temp = fract(h0 * 17.3);
            vec3 tint = temp < 0.32 ? vec3(0.70, 0.84, 1.0)
                      : temp < 0.80 ? vec3(1.0, 0.98, 0.95)
                      : vec3(1.0, 0.78, 0.56);
            bg += tint * core * (0.42 + 0.58 * k) * tw * 1.24;
        }
        vec3 p1 = exitDir * 185.0;
        vec3 c1 = floor(p1);
        float h1 = hash13(c1 + 19.3);
        if (h1 > 0.992) {
            vec3 sd = normalize(c1 + 0.35 + 0.30 * hash33(c1));
            float d = length(exitDir - sd) * 185.0;
            float cellFade = smoothstep(0.48, 0.22, length(fract(p1) - 0.5));
            float core = exp(-d * d / 0.0085) * cellFade;
            bg += vec3(0.84, 0.90, 1.0) * core * 0.44;
        }
    }

    // Subtle cinema lens scatter + horizontal anamorphic streak from the Doppler-bright approaching wing
    vec3 bloom = vec3(0.0);
    if (fwd > 0.08) {
        vec2 bp = vec2(dot(dir, rx), dot(dir, ry)) / max(0.30, fwd);
        float br = length(bp);
        bloom += vec3(1.0, 0.46, 0.16) * exp(-br * 4.5) * 0.21 * (captured ? 0.06 : 1.0);
        // Slightly offset flare peak toward the approaching left side
        vec2 leftPeak = bp - vec2(-0.14, 0.0);
        bloom += vec3(1.0, 0.72, 0.40) * exp(-abs(leftPeak.y) * 38.0) * exp(-abs(leftPeak.x) * 2.8) * 0.12;
        bloom += vec3(0.68, 0.80, 1.0) * exp(-abs(bp.y) * 54.0) * exp(-abs(bp.x) * 3.8) * 0.04;
    }

    vec3 col = bg * transmittance + accCol + bloom;
    col = mix(vec3(0.010, 0.011, 0.019), col, smoothstep(-0.03, 0.14, dir.y));
    return aces(col * 1.06);
}

vec3 renderSandstorm(vec3 dir) {
    vec3 sunDir = normalize(vec3(0.24, 0.24, -0.94));
    float sunDot = max(0.0001, dot(dir, sunDir));
    float elev = clamp(dir.y, -0.1, 1.0);

    vec3 horizonCol = vec3(0.76, 0.42, 0.18);
    vec3 midCol = vec3(0.56, 0.28, 0.12);
    vec3 zenithCol = vec3(0.22, 0.11, 0.06);
    vec3 col = mix(horizonCol, midCol, smoothstep(0.0, 0.30, elev));
    col = mix(col, zenithCol, smoothstep(0.28, 0.86, elev));

    // Shrouded glowing sun behind thick Sahara haze
    col += vec3(1.0, 0.62, 0.26) * pow(sunDot, 5.0) * 0.62;
    col += vec3(1.0, 0.84, 0.52) * pow(sunDot, 48.0) * 0.95;
    col += vec3(1.0, 0.92, 0.72) * smoothstep(0.9968, 0.9990, sunDot) * 1.15;

    // Dramatic diagonal racing dust fronts
    float w1 = fbm2(vec2(dir.x * 3.4 + dir.z * 2.1 + uTime * 0.55, elev * 4.2 - uTime * 0.08));
    float w2 = ridged2(vec2(dir.x * 5.8 - dir.z * 2.8 + uTime * 0.95, elev * 7.5 + 1.7));
    float streaks = fbm2(vec2(dir.x * 2.4 + uTime * 1.35, elev * 16.0));
    float wall = smoothstep(0.52, -0.02, elev);
    vec3 darkDust = vec3(0.32, 0.14, 0.06);
    vec3 brightDust = vec3(0.86, 0.54, 0.26);
    col = mix(col, mix(darkDust, brightDust, w1 * 0.58 + w2 * 0.28 + pow(sunDot, 3.0) * 0.32),
              clamp(wall * (0.62 + 0.55 * w1), 0.0, 0.94));
    col = mix(col, vec3(0.88, 0.58, 0.30), smoothstep(0.45, 0.82, streaks) * wall * 0.48);
    float gustWall = smoothstep(0.55, 0.95, 0.5 + 0.5 * sin(atan(dir.z, dir.x) * 3.0 - uTime * 0.85 + elev * 6.0));
    col = mix(col, vec3(0.26, 0.11, 0.045), gustWall * wall * 0.50);
    // Second counter-scrolling dust sheet overhead so the storm has a ceiling, not just a wall
    float sheet = smoothstep(0.35, 0.80, fbm2(vec2(dir.x * 2.6 - uTime * 0.22, dir.z * 2.2 + elev * 5.0 - uTime * 0.05)));
    col = mix(col, vec3(0.38, 0.20, 0.09), sheet * smoothstep(0.18, 0.65, elev) * 0.42);

    return aces(col * 1.04);
}

vec3 renderBlizzard(vec3 dir) {
    vec3 sunDir = normalize(vec3(-0.20, 0.38, -0.90));
    float sunDot = max(0.0001, dot(dir, sunDir));
    float elev = clamp(dir.y, -0.1, 1.0);

    // Rich high-contrast stormy slate-blue overhead so bright white snow pops dramatically
    vec3 horizonCol = vec3(0.68, 0.76, 0.86);
    vec3 zenithCol = vec3(0.11, 0.17, 0.29);
    vec3 col = mix(horizonCol, zenithCol, smoothstep(0.04, 0.65, elev));

    // Volumetric brooding winter storm clouds (Clouds 2.0) moving fast with wind
    vec4 cl = evalVolClouds(dir, sunDir, vec2(uTime * 0.14, uTime * 0.05), 1.32, 0.80,
                            vec3(0.09, 0.14, 0.24), vec3(0.60, 0.70, 0.82), vec3(0.84, 0.91, 1.0),
                            0.35, 0.45, 0.90);
    col = mix(col, cl.rgb, cl.a);

    // Muted icy glow through storm ceiling
    col += vec3(0.76, 0.88, 1.0) * pow(sunDot, 14.0) * 0.48;
    col += vec3(0.92, 0.96, 1.0) * pow(sunDot, 95.0) * 0.35;

    // Whiteout wind-driven snow bank hugging the horizon
    float bank = smoothstep(0.28, -0.04, elev);
    float gust = fbm2(vec2(dir.x * 4.8 + uTime * 0.85, elev * 6.5));
    float bankPulse = 0.78 + 0.34 * sin(uTime * 0.63 + atan(dir.z, dir.x) * 4.0);
    col = mix(col, vec3(0.78, 0.85, 0.94), clamp(bank * (0.50 + 0.38 * gust) * bankPulse, 0.0, 1.0));

    return aces(col * 1.04);
}

vec3 renderMorningDawn(vec3 dir) {
    vec3 sunDir = normalize(vec3(0.04, 0.175, -0.984));
    float sunDot = max(0.0001, dot(dir, sunDir));
    float elev = clamp(dir.y, -0.1, 1.0);

    // Deep, crisp National-Geographic sunrise gradient (never washed out white)
    vec3 zenithCol = vec3(0.05, 0.17, 0.48);
    vec3 midBlue = vec3(0.22, 0.36, 0.68);
    vec3 coral = vec3(0.92, 0.44, 0.36);
    vec3 gold = vec3(1.0, 0.74, 0.38);

    vec3 col = mix(coral, midBlue, smoothstep(0.05, 0.36, elev));
    col = mix(col, zenithCol, smoothstep(0.32, 0.88, elev));
    float sunAz = pow(max(0.0001, dot(normalize(vec3(dir.x, 0.0, dir.z)),
                                      normalize(vec3(sunDir.x, 0.0, sunDir.z)))), 2.8);
    col = mix(col, gold, exp(-max(0.0, elev) * 7.8) * (0.38 + 0.62 * sunAz));

    // Layered cloud-gap check so crepuscular rays emerge organically from cloud breaks
    float cloudSample = cloudPlane(normalize(mix(dir, sunDir, 0.42)), 1.15, vec2(uTime * 0.008, -uTime * 0.003), 0.56);
    float gap = 1.0 - smoothstep(0.25, 0.85, cloudSample);

    // Soft organic golden light shafts piercing breaks in the clouds
    col += vec3(1.0, 0.76, 0.44) * gap * pow(sunDot, 5.5) * smoothstep(-0.02, 0.16, elev) * 0.48;

    // Warm golden solar glow + crisp sun disc
    col += softSun(dir, sunDir, vec3(1.0, 0.94, 0.80), vec3(1.0, 0.72, 0.42), 1.45, 1.05);

    // Volumetric morning clouds (Clouds 2.0) with deep indigo bases, coral-gold rims & silver lining
    vec4 cl = evalVolClouds(dir, sunDir, vec2(uTime * 0.010, -uTime * 0.004), 1.12, 0.58,
                            vec3(0.20, 0.18, 0.36),
                            mix(vec3(0.95, 0.48, 0.34), vec3(1.0, 0.86, 0.54), pow(sunDot, 2.0)),
                            vec3(1.0, 0.86, 0.56),
                            0.48, 0.78, 0.88);
    col = mix(col, cl.rgb, cl.a);

    col += starField(dir, 0.50, 0.30 * smoothstep(0.42, 0.88, elev));
    return aces(col);
}

vec3 renderAurora(vec3 dir) {
    // Crisp dark arctic night sky so glowing green curtains command the frame
    vec3 horizonCol = vec3(0.020, 0.070, 0.105);
    vec3 zenithCol = vec3(0.006, 0.012, 0.036);
    vec3 col = mix(horizonCol, zenithCol, smoothstep(0.0, 0.55, dir.y));
    col += starField(dir, 1.5, 1.25 * smoothstep(0.0, 0.18, dir.y));

    if (dir.y > 0.02) {
        vec3 aur = vec3(0.0);
        // Three crisp sinuous vertical aurora ribbons framed straight ahead across the sky
        for (int i = 0; i < 3; i++) {
            float fi = float(i);
            vec2 p = dir.xz / (dir.y + 0.24);
            float wave = sin(p.x * (0.95 + fi * 0.22) + uTime * (0.14 + fi * 0.04) + fi * 2.1) * 0.58
                       + cos(p.x * 1.9 - uTime * 0.10 + fi) * 0.26;
            // Center the ribbons along the forward view (-Z) at ~14..32 degrees elevation
            float arcDist = abs((p.y + 2.05 - fi * 0.45) - wave);
            float ribbonMask = exp(-arcDist * (1.85 + fi * 0.35));

            // Sharp vertical magnetic-field ray striations
            float rayCoord = p.x * 14.0 + wave * 3.8 + fi * 7.3;
            float rays = 0.28 + 0.72 * pow(max(0.0, vnoise2(vec2(rayCoord, uTime * 0.14 + fi))), 1.3);
            float fineRays = 0.45 + 0.55 * vnoise2(vec2(rayCoord * 2.8 + uTime * 0.22, dir.y * 1.4));

            float baseY = 0.11 + fi * 0.055 + 0.045 * sin(dir.x * 2.8 + fi * 1.9 + uTime * 0.12);
            float alt = (dir.y - baseY) / (0.30 + fi * 0.05);
            float vertEnv = smoothstep(-0.04, 0.07, alt) * exp(-max(0.0, alt) * 1.85);
            vec3 cBase = vec3(0.10, 1.0, 0.50);    // electric emerald lower edge
            vec3 cMid  = vec3(0.06, 0.84, 0.76);   // crisp arctic cyan
            vec3 cTip  = vec3(0.58, 0.16, 0.78);   // delicate upper nitrogen violet
            vec3 tint = mix(cBase, mix(cMid, cTip, smoothstep(0.45, 1.15, alt)), smoothstep(0.08, 0.56, alt));

            float surge = 0.82 + 0.35 * pow(0.5 + 0.5 * sin(p.x * 2.6 - uTime * (0.55 + fi * 0.17)), 2.0);
            aur += tint * ribbonMask * vertEnv * rays * fineRays * (1.35 - fi * 0.20) * surge;
        }
        col += aur * smoothstep(0.02, 0.13, dir.y) * 1.25;
        col += vec3(0.03, 0.22, 0.16) * exp(-max(0.0, dir.y) * 7.0) * 0.52;
    }

    return aces(col * 1.08);
}

vec3 renderBloodEclipse(vec3 dir) {
    vec3 sunDir = normalize(vec3(0.0, 0.32, -0.947));
    float sunDot = max(0.0001, dot(dir, sunDir));
    float elev = clamp(dir.y, -0.1, 1.0);

    // Photographic totality gradient: smoldering ember horizon -> smoked maroon -> obsidian zenith
    vec3 horizonCol = vec3(0.36, 0.036, 0.028);
    vec3 midCol = vec3(0.085, 0.010, 0.018);
    vec3 zenithCol = vec3(0.011, 0.003, 0.009);
    vec3 col = mix(horizonCol, midCol, smoothstep(0.0, 0.28, elev));
    col = mix(col, zenithCol, smoothstep(0.24, 0.76, elev));
    col += starField(dir, 1.15, 0.68 * smoothstep(0.16, 0.64, elev));

    // Faint warm ember dust band along horizon
    float ashBand = exp(-max(0.0, elev) * 9.0) * (0.45 + 0.55 * fbm2(vec2(dir.x * 3.8 + uTime * 0.035, dir.z * 2.2)));
    col += vec3(0.42, 0.055, 0.025) * ashBand * 0.42;

    vec3 right = normalize(cross(vec3(0.0, 1.0, 0.0), sunDir));
    vec3 up = cross(sunDir, right);
    float fwd = dot(dir, sunDir);
    if (fwd > 0.05) {
        vec2 p = vec2(dot(dir, right), dot(dir, up)) / max(0.28, fwd);
        float r = length(p);
        float ang = atan(p.y, p.x);
        float baseR = 0.130;
        // Subtle real lunar-limb mountain relief for authentic Baily's beads edge
        float limbNoise = (vnoise2(vec2(ang * 14.0, 3.1)) - 0.5) * 0.0022
                        + (vnoise2(vec2(ang * 32.0, 8.7)) - 0.5) * 0.0010;
        float moonR = baseR + limbNoise;
        float dr = max(0.0, r - moonR);

        // Deep atmospheric crimson scattering halo (rich, controlled, zero blowout)
        col += vec3(0.84, 0.075, 0.028) * exp(-r * 5.0) * 0.50;
        col += vec3(0.42, 0.025, 0.018) * exp(-r * 2.3) * 0.24;

        // Asymmetric helmet streamers + curved magnetic polar plumes (real eclipse photography)
        vec2 pTilt = vec2(p.x * 0.94 - p.y * 0.34, p.x * 0.34 + p.y * 0.94);
        float tAng = atan(pTilt.y, pTilt.x);
        float eqBias = pow(abs(cos(tAng)), 1.75);
        float polarBrush = ridged2(vec2(tAng * 10.0 + uTime * 0.03, r * 6.5 - uTime * 0.10)) * (1.0 - eqBias);
        float streamerN = ridged2(vec2(tAng * 4.2 - uTime * 0.04, r * 5.2 - uTime * 0.18));
        float fineFil = fbm2(vec2(tAng * 16.0 + streamerN * 1.4, r * 11.0 - uTime * 0.22));
        float streamerFalloff = exp(-dr * mix(16.0, 6.2, eqBias)) * (0.28 + 0.95 * streamerN * (0.55 + 0.45 * fineFil));
        float brushFalloff = exp(-dr * 15.0) * polarBrush * 0.55;
        vec3 streamerTint = mix(vec3(0.82, 0.07, 0.025), vec3(1.0, 0.46, 0.14), exp(-dr * 26.0));
        col += streamerTint * (streamerFalloff + brushFalloff) * 1.24;

        // Fiery chromospheric prominences / solar loops hugging the lunar limb
        float promMask = pow(max(0.0, vnoise2(vec2(ang * 8.5 + 1.3, uTime * 0.16))), 2.6);
        float prom = exp(-dr * 52.0) * promMask * 1.85;
        col += vec3(1.0, 0.26, 0.08) * prom;

        // Diamond-ring optical burst on upper-left rim + delicate 6-point diffraction flare
        vec2 dPos = p - vec2(-baseR * 0.70, baseR * 0.71);
        float dLen = length(dPos);
        float diamond = exp(-dot(dPos, dPos) * 720.0);
        float spikeA = exp(-abs(dPos.y) * 210.0) * exp(-abs(dPos.x) * 8.5);
        float spikeB = exp(-abs(dPos.x * 0.5 + dPos.y * 0.866) * 220.0) * exp(-dLen * 9.5);
        float spikeC = exp(-abs(dPos.x * 0.5 - dPos.y * 0.866) * 220.0) * exp(-dLen * 9.5);
        col += vec3(1.0, 0.78, 0.46) * diamond * 3.5;
        col += vec3(1.0, 0.46, 0.20) * (spikeA + spikeB * 0.65 + spikeC * 0.65) * 0.52;

        // Razor chromosphere rim + faint crimson earthshine silhouette inside occluded disc
        float rim = exp(-pow((r - moonR) * 115.0, 2.0));
        float occ = smoothstep(moonR * 0.965, moonR * 1.004, r);
        vec3 moonDark = vec3(0.018, 0.0025, 0.004) * smoothstep(0.02, moonR, r) * (0.45 + 0.55 * vnoise2(p * 24.0));
        col = mix(moonDark, col, occ) + vec3(1.0, 0.30, 0.085) * rim * 2.55;
    }

    // Volumetric dark ash storm decks rim-lit molten crimson from below (Clouds 2.0)
    vec4 ashCl = evalVolClouds(dir, sunDir, vec2(uTime * 0.018, uTime * 0.006), 1.38, 0.56,
                               vec3(0.020, 0.004, 0.007),
                               vec3(0.46, 0.065, 0.032),
                               vec3(1.0, 0.32, 0.10),
                               0.40, 0.86, 0.82);
    float eclipseClear = 1.0 - smoothstep(0.968, 0.992, sunDot) * 0.86;
    col = mix(col, ashCl.rgb, ashCl.a * eclipseClear);

    return aces(col * 1.10);
}

vec3 renderSakuraDawn(vec3 dir) {
    vec3 sunDir = normalize(vec3(-0.10, 0.22, -0.97));
    float sunDot = max(0.0001, dot(dir, sunDir));
    float elev = clamp(dir.y, -0.1, 1.0);

    vec3 horizonCol = vec3(1.0, 0.64, 0.70);
    vec3 midCol = vec3(0.84, 0.50, 0.74);
    vec3 zenithCol = vec3(0.20, 0.30, 0.64);
    vec3 col = mix(horizonCol, midCol, smoothstep(0.04, 0.34, elev));
    col = mix(col, zenithCol, smoothstep(0.30, 0.90, elev));

    col += softSun(dir, sunDir, vec3(1.0, 0.96, 0.90), vec3(1.0, 0.82, 0.74), 1.35, 0.90);

    // Volumetric pastel rose-apricot spring cumulus + airy pink cirrus (Clouds 2.0)
    vec4 cl = evalVolClouds(dir, sunDir, vec2(uTime * 0.010, uTime * 0.004), 1.08, 0.62,
                            vec3(0.42, 0.30, 0.56),
                            mix(vec3(1.0, 0.68, 0.76), vec3(1.0, 0.90, 0.82), pow(sunDot, 2.0)),
                            vec3(1.0, 0.92, 0.86),
                            0.44, 0.62, 0.88);
    col = mix(col, cl.rgb, cl.a);

    return aces(col);
}

vec3 renderTokyoRain(vec3 dir) {
    float elev = clamp(dir.y, -0.1, 1.0);
    vec3 zenithCol = vec3(0.016, 0.018, 0.068);
    vec3 midCol = vec3(0.05, 0.038, 0.15);
    vec3 col = mix(midCol, zenithCol, smoothstep(0.05, 0.70, elev));

    float lr = smoothstep(-0.55, 0.55, dir.x);
    vec3 cityGlow = mix(vec3(0.06, 0.80, 1.0), vec3(0.98, 0.18, 0.72), lr);
    col += cityGlow * exp(-max(0.0, elev) * 5.2) * 0.72;

    float c1 = cloudPlane(dir, 1.45, vec2(uTime * 0.055, uTime * 0.022), 0.76);
    float cDetail = fbm2(dir.xz / (max(dir.y, 0.06) + 0.16) * 3.4 + vec2(uTime * 0.08, 0.0));
    vec3 cDark = vec3(0.025, 0.025, 0.08);
    vec3 cLit = mix(cDark, cityGlow * 0.72, (1.0 - smoothstep(0.0, 0.62, elev)) * (0.4 + 0.6 * (1.0 - cDetail)));
    col = mix(col, cLit, c1 * smoothstep(-0.01, 0.12, dir.y) * 0.88);
    col += starField(dir, 0.9, (1.0 - c1) * 0.55 * smoothstep(0.32, 0.75, elev));
    float curtain = fbm2(vec2(atan(dir.z, dir.x) * 6.0 + uTime * 0.35, dir.y * 9.0 - uTime * 0.85));
    float rainVeil = smoothstep(0.42, 0.05, elev) * smoothstep(0.35, 0.75, curtain);
    col = mix(col, mix(vec3(0.03, 0.05, 0.13), cityGlow * 0.35, 0.35), rainVeil * 0.45);
    float buzz = 0.82 + 0.18 * sin(uTime * 23.0) * sin(uTime * 3.7);
    col += cityGlow * exp(-max(0.0, elev) * 4.0) * 0.10 * buzz;

    return aces(col * 1.12);
}

vec3 renderAmberSunset(vec3 dir) {
    vec3 sunDir = normalize(vec3(0.0, 0.115, -0.993));
    float sunDot = max(0.0001, dot(dir, sunDir));
    float elev = clamp(dir.y, -0.1, 1.0);

    vec3 horizonCol = vec3(1.0, 0.36, 0.10);
    vec3 midCol = vec3(0.76, 0.24, 0.22);
    vec3 zenithCol = vec3(0.07, 0.08, 0.26);
    vec3 col = mix(horizonCol, midCol, smoothstep(0.04, 0.30, elev));
    col = mix(col, zenithCol, smoothstep(0.26, 0.84, elev));

    col += softSun(dir, sunDir, vec3(1.0, 0.92, 0.70), vec3(1.0, 0.62, 0.26), 1.50, 1.10);

    // Volumetric sunset storm decks with blazing gold-crimson silver lining (Clouds 2.0)
    vec4 cl = evalVolClouds(dir, sunDir, vec2(uTime * 0.014, uTime * 0.005), 1.24, 0.62,
                            vec3(0.11, 0.04, 0.09),
                            mix(vec3(0.84, 0.34, 0.16), vec3(1.0, 0.62, 0.22), pow(sunDot, 1.8)),
                            vec3(1.0, 0.80, 0.38),
                            0.42, 0.92, 0.90);
    col = mix(col, cl.rgb, cl.a);

    return aces(col * 1.04);
}


// ------------------------------------------------------------------ 11: Thunderstorm
vec3 renderThunderstorm(vec3 dir) {
    float up = clamp(dir.y, 0.0, 1.0);
    // Deep dramatic storm slate with subtle silver-cyan breaks beneath towering rain decks
    vec3 horizonBreak = vec3(0.14, 0.19, 0.28);
    vec3 midStorm = vec3(0.048, 0.064, 0.105);
    vec3 zenithCol = vec3(0.015, 0.022, 0.042);
    vec3 col = mix(horizonBreak, midStorm, smoothstep(0.0, 0.20, up));
    col = mix(col, zenithCol, smoothstep(0.16, 0.72, up));

    if (dir.y > -0.06) {
        vec3 stormSun = normalize(vec3(-0.18, 0.32, -0.93));
        vec4 volStorm = evalVolClouds(dir, stormSun, vec2(uTime * 0.042, -uTime * 0.018), 1.05, 0.78,
                                      vec3(0.018, 0.024, 0.044), vec3(0.11, 0.14, 0.21), vec3(0.30, 0.38, 0.52),
                                      0.18, 0.48, 0.94);
        float pulseCycle = 0.5 + 0.5 * sin(uTime * 1.15 + dir.x * 3.5);
        float sheetGate = smoothstep(0.92, 0.99, pulseCycle) * 0.45 + uFlash * 1.35;
        vec2 uv = dir.xz / (max(0.05, dir.y) + 0.14);
        float pocket = smoothstep(0.36, 0.82, fbmCloud(uv * 0.82 + vec2(floor(uTime * 1.6) * 2.3, 1.9)));
        vec3 stormCol = volStorm.rgb + vec3(0.58, 0.74, 1.0) * (pocket * 1.65 + 0.20) * sheetGate * volStorm.a;
        col = mix(col, stormCol, volStorm.a);

        // Distant slanting rain curtains falling smoothly from cloud base into horizon haze
        float curtain = fbmCloud(vec2(dir.x * 7.5 + dir.z * 3.8 + dir.y * 2.2 + uTime * 0.18, dir.y * 1.4 - uTime * 0.38));
        float rainBand = smoothstep(0.24, -0.02, dir.y) * smoothstep(-0.08, 0.04, dir.y);
        col = mix(col, vec3(0.11, 0.15, 0.22), rainBand * (0.35 + 0.55 * curtain) * 0.65);
    }

    col += vec3(0.38, 0.54, 0.90) * uFlash * 0.28;
    return aces(col * 1.10);
}


// ------------------------------------------------------------------ 13: Golden Autumn
vec3 renderGoldenAutumn(vec3 dir) {
    vec3 sunDir = normalize(vec3(0.08, 0.21, -0.974));
    float sunDot = max(0.0001, dot(dir, sunDir));
    float up = clamp(dir.y, 0.0, 1.0);

    // Crisp October cobalt zenith grading into rich honey-copper horizon
    vec3 zenith = vec3(0.10, 0.22, 0.52);
    vec3 midSky = vec3(0.38, 0.42, 0.56);
    vec3 horizon = vec3(0.96, 0.58, 0.28);
    vec3 col = mix(horizon, midSky, smoothstep(0.03, 0.34, up));
    col = mix(col, zenith, smoothstep(0.28, 0.86, up));

    float sunAz = pow(max(0.0001, dot(normalize(vec3(dir.x, 0.0, dir.z)),
                                      normalize(vec3(sunDir.x, 0.0, sunDir.z)))), 2.4);
    col = mix(col, vec3(1.0, 0.68, 0.30), exp(-up * 6.8) * (0.30 + 0.60 * sunAz));

    // Cloud-occluded golden autumn crepuscular rays
    float cSun = cloudPlane(normalize(mix(dir, sunDir, 0.45)), 1.15, vec2(uTime * 0.012, -uTime * 0.004), 0.58);
    float gap = 1.0 - smoothstep(0.25, 0.82, cSun);
    col += vec3(1.0, 0.72, 0.36) * gap * pow(sunDot, 5.2) * smoothstep(-0.02, 0.16, up) * 0.46;

    // Warm crisp low sun
    col += softSun(dir, sunDir, vec3(1.0, 0.95, 0.82), vec3(1.0, 0.74, 0.38), 1.45, 1.00);

    // Volumetric copper-rimmed autumn clouds + wispy cirrus veil (Clouds 2.0)
    vec4 cl = evalVolClouds(dir, sunDir, vec2(uTime * 0.012, -uTime * 0.005), 1.12, 0.58,
                            vec3(0.24, 0.18, 0.26),
                            mix(vec3(0.90, 0.48, 0.24), vec3(1.0, 0.82, 0.48), pow(sunDot, 1.9)),
                            vec3(1.0, 0.82, 0.48),
                            0.45, 0.72, 0.88);
    col = mix(col, cl.rgb, cl.a);

    return aces(col * 1.04);
}

// ------------------------------------------------------------------ 14: Winter Frost (22° ice halo, sun dogs & pillar)
vec3 renderWinterFrost(vec3 dir) {
    float up = clamp(dir.y, 0.0, 1.0);
    // Crisp high-altitude arctic blue sky with sharp diamond-dust warmth near horizon
    vec3 horizonCol = vec3(0.76, 0.86, 0.96);
    vec3 midCol = vec3(0.32, 0.52, 0.82);
    vec3 zenithCol = vec3(0.09, 0.22, 0.54);
    vec3 col = mix(horizonCol, midCol, smoothstep(0.04, 0.38, up));
    col = mix(col, zenithCol, smoothstep(0.34, 0.90, up));

    vec3 sunDir = normalize(vec3(0.0, 0.29, -0.957));
    vec3 right = normalize(cross(vec3(0.0, 1.0, 0.0), sunDir));
    vec3 upA = cross(sunDir, right);
    float sd = dot(dir, sunDir);
    float ang = acos(clamp(sd, -1.0, 1.0));

    // Vertical solar pillar from hexagonal ice plates
    if (sd > 0.0) {
        float px = dot(dir, right);
        float py = dot(dir, upA);
        float pillar = exp(-px * px * 950.0) * exp(-abs(py) * 4.2);
        col += vec3(1.0, 0.88, 0.74) * pillar * 0.42;
    }

    // Crisp sun core & diamond corona
    col += softSun(dir, sunDir, vec3(1.0, 0.97, 0.94), vec3(0.95, 0.97, 1.0), 1.50, 0.55);
    col += vec3(0.84, 0.93, 1.0) * exp(-pow(ang * 3.8, 2.0)) * 0.36;

    // 22-degree spectral ice-crystal halo (red inner edge -> crisp cyan outer edge)
    float halo = exp(-pow((ang - 0.384) / 0.022, 2.0));
    vec3 haloCol = mix(vec3(1.0, 0.68, 0.44), vec3(0.56, 0.86, 1.0), smoothstep(0.366, 0.402, ang));
    col += haloCol * halo * 0.56;

    // Parhelia (bright left/right sun dogs) + delicate upper tangent arc
    float dy = abs(dir.y - sunDir.y);
    float dog = exp(-pow((ang - 0.384) / 0.030, 2.0)) * exp(-dy * dy * 175.0);
    col += mix(vec3(1.0, 0.74, 0.48), vec3(0.92, 0.97, 1.0), smoothstep(0.37, 0.41, ang)) * dog * 0.95;
    float topArc = exp(-pow((ang - 0.384) / 0.024, 2.0)) * smoothstep(sunDir.y + 0.25, sunDir.y + 0.38, dir.y);
    col += vec3(0.96, 0.92, 1.0) * topArc * 0.45;

    // Sweeping arctic ice cumulus + delicate high-altitude windswept cirrus (Clouds 2.0)
    vec4 cl = evalVolClouds(dir, sunDir, vec2(uTime * 0.014, 0.006 * uTime), 1.08, 0.44,
                            vec3(0.46, 0.60, 0.78),
                            vec3(0.90, 0.95, 1.00),
                            vec3(1.00, 0.98, 0.96),
                            0.72, 0.55, 0.66);
    col = mix(col, cl.rgb, cl.a);
    return aces(col * 1.03);
}

// ------------------------------------------------------------------ 15: Synthwave Sunset (Atmospheric Realism)
vec3 renderSynthwave(vec3 dir) {
    float up = clamp(dir.y, 0.0, 1.0);
    vec3 sunDir = normalize(vec3(0.0, 0.155, -0.988));
    float sunDot = max(0.0001, dot(dir, sunDir));
    float sunAz = pow(max(0.0001, dot(normalize(vec3(dir.x, 0.0, dir.z)),
                                      normalize(vec3(sunDir.x, 0.0, sunDir.z)))), 2.4);

    // Real Rayleigh-to-neon twilight curve
    vec3 horCol = mix(vec3(0.54, 0.16, 0.48), vec3(1.0, 0.28, 0.56), sunAz);
    vec3 midCol = vec3(0.20, 0.055, 0.36);
    vec3 zenithCol = vec3(0.022, 0.012, 0.105);
    vec3 col = mix(horCol, midCol, smoothstep(0.0, 0.32, up));
    col = mix(col, zenithCol, smoothstep(0.26, 0.80, up));
    if (up > 0.16) {
        col += starField(dir, 1.25, 1.05) * smoothstep(0.16, 0.50, up);
    }

    // Cloud-occluded crepuscular violet-gold rays fanning across twilight haze
    float cRay = cloudPlane(normalize(mix(dir, sunDir, 0.45)), 1.18, vec2(uTime * 0.014, 0.0), 0.56);
    float rayGap = 1.0 - smoothstep(0.22, 0.80, cRay);
    col += vec3(1.0, 0.46, 0.62) * rayGap * pow(sunDot, 5.0) * smoothstep(-0.02, 0.18, up) * 0.38;

    vec3 right = normalize(cross(vec3(0.0, 1.0, 0.0), sunDir));
    vec3 upA = cross(sunDir, right);
    float fwd = dot(dir, sunDir);
    if (fwd > 0.05) {
        vec2 sp = vec2(dot(dir, right), dot(dir, upA)) / max(0.32, fwd);
        // Subtle heat-mirage shimmer across the lower slice edges
        float mirage = sin(sp.y * 85.0 + uTime * 2.2) * 0.0024 * smoothstep(0.04, -0.20, sp.y);
        vec2 spM = vec2(sp.x + mirage, sp.y);
        float sr = length(spM);
        float disc = smoothstep(0.215, 0.206, sr);
        float limb = sqrt(max(0.0, 1.0 - clamp(sr / 0.215, 0.0, 1.0)));
        float grad = clamp((sp.y + 0.21) / 0.42, 0.0, 1.0);
        // Classic outrun horizontal slice cutouts on lower half of sun
        float stripes = 1.0;
        if (sp.y < 0.05) {
            float wave = fract((sp.y + 0.22) * 26.0);
            float cut = mix(0.62, 0.10, clamp((sp.y + 0.21) / 0.26, 0.0, 1.0));
            stripes = smoothstep(cut, cut + 0.07, wave);
        }
        vec3 sunCol = mix(vec3(1.0, 0.16, 0.56), vec3(1.0, 0.94, 0.38), grad) * (0.76 + 0.34 * limb);
        col = mix(col, sunCol * 1.42, disc * stripes);
        col += vec3(1.0, 0.22, 0.62) * exp(-sr * 4.2) * 0.50;
        col += vec3(1.0, 0.72, 0.26) * exp(-sr * 8.5) * 0.24;
        // Subtle anamorphic horizon lens flare
        col += vec3(1.0, 0.34, 0.68) * exp(-abs(sp.y) * 32.0) * exp(-abs(sp.x) * 2.4) * 0.22;
    }

    // Volumetric rim-lit storm clouds (Clouds 2.0) backlit by magenta & cyan twilight scatter
    float lr = smoothstep(-0.65, 0.65, dir.x);
    vec3 rimTint = mix(vec3(0.14, 0.88, 1.0), vec3(1.0, 0.20, 0.68), lr);
    vec4 cl = evalVolClouds(dir, sunDir, vec2(uTime * 0.018, 0.004 * uTime), 1.26, 0.58,
                            vec3(0.045, 0.020, 0.115),
                            mix(vec3(0.28, 0.09, 0.30), rimTint, 0.58 * exp(-max(0.0, dir.y) * 3.8) + 0.22),
                            mix(rimTint, vec3(1.0, 0.82, 0.48), pow(sunDot, 2.5)),
                            0.44, 0.86, 0.84);
    float sunClear = 1.0 - smoothstep(0.968, 0.992, sunDot) * 0.78;
    col = mix(col, cl.rgb, cl.a * sunClear);

    // Atmospheric twilight horizon mist
    vec3 horGlow = mix(vec3(0.08, 0.82, 1.0), vec3(1.0, 0.22, 0.66), smoothstep(-0.5, 0.5, dir.x));
    col += horGlow * exp(-max(0.0, dir.y) * 10.5) * 0.52;
    return aces(col * 1.05);
}

// ------------------------------------------------------------------ 16: Toxic Haze (cinematic sulfur smog)
vec3 renderToxicHaze(vec3 dir) {
    float up = clamp(dir.y, 0.0, 1.0);
    // Moody charcoal-olive industrial sky grading into dense ochre-sulfur ground smog
    vec3 horizonCol = vec3(0.32, 0.34, 0.14);
    vec3 midCol = vec3(0.11, 0.14, 0.08);
    vec3 zenithCol = vec3(0.032, 0.044, 0.032);
    vec3 col = mix(horizonCol, midCol, smoothstep(0.0, 0.30, up));
    col = mix(col, zenithCol, smoothstep(0.24, 0.80, up));

    vec3 sunDir = normalize(vec3(0.06, 0.22, -0.97));
    float sd = max(0.0, dot(dir, sunDir));
    // Muted amber-sulfur sun obscured behind layered drifting smoke banks
    col += vec3(0.66, 0.72, 0.24) * pow(sd, 6.5) * 0.42 * (0.78 + 0.30 * sin(uTime * 0.31) * sin(uTime * 0.117 + 1.7));
    col += vec3(0.90, 0.92, 0.56) * smoothstep(0.996, 0.9992, sd) * 1.45;

    if (dir.y > -0.05) {
        vec2 uv = dir.xz / (max(0.05, dir.y) + 0.16);
        float w1 = fbm2(uv * 0.78 + vec2(uTime * 0.028, -uTime * 0.015));
        float w2 = fbm2(uv * 1.75 + vec2(w1 * 0.85, -w1 * 0.55) - vec2(uTime * 0.020, 0.0));
        float smog = smoothstep(0.22, 0.82, w1 * 0.58 + w2 * 0.42);
        vec3 heavySmoke = vec3(0.045, 0.058, 0.038);
        vec3 sulfurGlow = mix(vec3(0.26, 0.36, 0.14), vec3(0.74, 0.76, 0.28), pow(sd, 1.8) * 0.75 + 0.20 * (1.0 - w2));
        float edge = clamp((1.0 - w2 * 0.6) * (0.35 + 0.65 * pow(sd, 1.4)), 0.0, 1.0);
        col = mix(col, mix(heavySmoke, sulfurGlow, edge), smog * smoothstep(-0.05, 0.14, dir.y) * 0.88);
    }
    // Volumetric sulfur smoke decks: billowing 3D banks lit from behind by the veiled sun
    vec4 smoke = evalVolClouds(dir, sunDir, vec2(uTime * 0.030, -uTime * 0.012), 1.30, 0.66,
                               vec3(0.030, 0.045, 0.030),
                               mix(vec3(0.20, 0.26, 0.10), vec3(0.55, 0.60, 0.24), pow(sd, 1.5)),
                               vec3(0.62, 0.66, 0.30),
                               0.25, 0.50, 0.85);
    col = mix(col, smoke.rgb, smoke.a * 0.90);
    return aces(col * 1.04);
}

// ------------------------------------------------------------------ 17: Emerald Mist
vec3 renderEmeraldMist(vec3 dir) {
    float up = clamp(dir.y, 0.0, 1.0);
    vec3 horizonCol = vec3(0.32, 0.64, 0.56);
    vec3 midCol = vec3(0.11, 0.32, 0.34);
    vec3 zenithCol = vec3(0.03, 0.10, 0.16);
    vec3 col = mix(horizonCol, midCol, smoothstep(0.02, 0.32, up));
    col = mix(col, zenithCol, smoothstep(0.28, 0.84, up));

    vec3 sunDir = normalize(vec3(-0.06, 0.23, -0.97));
    float s = max(0.0, dot(dir, sunDir));
    float cSun = cloudPlane(normalize(mix(dir, sunDir, 0.42)), 1.12, vec2(uTime * 0.016, -uTime * 0.006), 0.64);
    float gap = 1.0 - smoothstep(0.25, 0.80, cSun);

    col += vec3(0.66, 0.98, 0.84) * gap * pow(s, 5.5) * 0.52;
    col += vec3(0.92, 1.0, 0.96) * smoothstep(0.997, 0.9994, s) * 2.1;

    // Volumetric mint-lit emerald cumulus decks (Clouds 2.0)
    vec4 cl = evalVolClouds(dir, sunDir, vec2(uTime * 0.015, -uTime * 0.006), 1.10, 0.64,
                            vec3(0.05, 0.14, 0.18),
                            mix(vec3(0.38, 0.74, 0.66), vec3(0.84, 1.0, 0.92), pow(s, 2.0)),
                            vec3(0.84, 1.0, 0.92),
                            0.40, 0.65, 0.82);
    col = mix(col, cl.rgb, cl.a);
    float mistBand = 0.5 + 0.5 * sin(dir.y * 42.0 - uTime * 0.22 + fbm2(vec2(atan(dir.z, dir.x) * 3.0 - uTime * 0.05, dir.y * 4.0)) * 4.0);
    col = mix(col, vec3(0.30, 0.58, 0.50), mistBand * exp(-max(0.0, dir.y) * 6.5) * 0.34);
    return aces(col * 1.04);
}

// ------------------------------------------------------------------ 19: Radiant White (luminous dynamic pearlescent white)
vec3 renderRadiantWhite(vec3 dir) {
    float up = clamp(dir.y, 0.0, 1.0);
    // Gently breathing solar radiance overhead
    float driftX = sin(uTime * 0.09) * 0.24 + 0.08;
    float driftY = 0.42 + sin(uTime * 0.12) * 0.05;
    vec3 sunDir = normalize(vec3(driftX, driftY, -0.90));
    float sd = max(0.0, dot(dir, sunDir));
    float ang = acos(clamp(sd, -1.0, 1.0));

    // Luminous airy pearl-white sky curve (bright everywhere, sculpted depth — NEVER flat #FFFFFF)
    vec3 horizonCol = vec3(1.02, 1.00, 0.96);
    vec3 midCol     = vec3(0.94, 0.96, 1.01);
    vec3 zenithCol  = vec3(0.70, 0.80, 0.95);
    vec3 col = mix(horizonCol, midCol, smoothstep(0.0, 0.34, up));
    col = mix(col, zenithCol, smoothstep(0.30, 0.92, up));

    // Flowing mother-of-pearl silk light waves gliding dynamically across the bright dome
    vec2 skyUv = dir.xz / (max(0.08, dir.y) + 0.28);
    vec2 flow1 = vec2(uTime * 0.036, -uTime * 0.022);
    vec2 flow2 = vec2(-uTime * 0.028, uTime * 0.030);
    float warp = fbm2(skyUv * 0.95 + flow1);
    float silk1 = ridged2(skyUv * 1.35 + vec2(warp * 0.9, -warp * 0.6) + flow2);
    float silk2 = fbm2(skyUv * 2.15 - flow1 * 1.3 + vec2(silk1 * 0.55));
    float ribbon = smoothstep(0.28, 0.88, silk1 * 0.64 + silk2 * 0.36) * smoothstep(0.02, 0.28, up);
    // Subtle pearlescent iridescence shifting between warm champagne pearl, diamond-white & ice-lilac
    float iri = 0.5 + 0.5 * sin(warp * 5.2 + dir.x * 2.6 + uTime * 0.26);
    vec3 pearlTint = mix(vec3(1.16, 1.10, 1.02), vec3(0.96, 1.04, 1.18), iri);
    col = mix(col, pearlTint * 1.08, ribbon * 0.30);

    // Dynamic sweeping crepuscular light shafts through moving bright haze
    float rayMask = 0.55 + 0.45 * sin(atan(dir.x - sunDir.x, dir.y + 0.18) * 11.0 + uTime * 0.28 + warp * 2.2);
    col += vec3(1.24, 1.22, 1.16) * pow(sd, 5.5) * rayMask * smoothstep(-0.02, 0.18, up) * 0.20;

    // Bright soft solar glow + ultra-delicate opalescent 22-degree ice-pearl halo
    col += vec3(1.32, 1.29, 1.22) * exp(-pow(ang * 3.0, 2.0)) * 0.46;
    col += vec3(1.45, 1.44, 1.40) * smoothstep(0.9965, 0.9994, sd) * 1.15;
    float halo = exp(-pow((ang - 0.384) / 0.036, 2.0));
    vec3 haloCol = mix(vec3(1.14, 0.98, 0.94), vec3(0.92, 1.06, 1.20), smoothstep(0.355, 0.415, ang));
    col += haloCol * halo * 0.22;

    // Volumetric sculpted bright white Clouds 3.0 (alabaster crests over cool silver-blue bases,
    // dark enough to read as 3D structure against the luminous dome instead of blowing out)
    vec4 cl = evalVolClouds(dir, sunDir, vec2(uTime * 0.026, -uTime * 0.012), 1.06, 0.56,
                            vec3(0.50, 0.58, 0.73),
                            vec3(1.14, 1.13, 1.11),
                            vec3(1.26, 1.24, 1.19),
                            0.62, 0.60, 0.84);
    col = mix(col, cl.rgb, cl.a);

    // Subtle shimmering sunlit diamond-dust glints drifting slowly overhead
    vec3 sp = dir * 92.0 + vec3(uTime * 0.18, -uTime * 0.09, uTime * 0.12);
    vec3 sc = floor(sp);
    float sh = hash13(sc + 7.3);
    if (sh > 0.988) {
        vec3 dVec = fract(sp) - (0.3 + 0.4 * hash33(sc));
        float glint = exp(-dot(dVec, dVec) * 42.0);
        float tw = pow(0.5 + 0.5 * sin(uTime * (1.8 + 2.8 * fract(sh * 19.0)) + sh * 80.0), 3.0);
        col += vec3(1.35, 1.34, 1.30) * glint * tw * smoothstep(0.06, 0.30, up) * 0.65;
    }

    // Tone-mapped bright & crisp (never clips dead flat white, keeps lively luminance depth!)
    vec3 mapped = aces(col * 1.12);
    // Gentle lift toward clean luminous pearl so shadowed cloud folds stay airy rather than muddy
    mapped = mix(mapped, pow(max(vec3(0.0), mapped), vec3(0.86)), 0.35);
    return clamp(mapped, 0.0, 1.0);
}



// ------------------------------------------------------------------ 21: Bloody Sun (кровавое солнце)
vec3 renderBloodySun(vec3 dir) {
    vec3 sunDir = normalize(vec3(0.0, 0.145, -0.989));
    float cosT = dot(dir, sunDir);
    float sunDot = max(cosT, 0.0);
    float up = clamp(dir.y, 0.0, 1.0);
    vec2 dirAz = normalize(dir.xz + vec2(1e-5, 0.0));
    vec2 sunAz = normalize(sunDir.xz + vec2(1e-5, 0.0));
    float azSun = pow(max(dot(dirAz, sunAz), 0.0), 2.0);

    // Crimson gradient: dark wine zenith -> blood-red mid sky -> scarlet horizon toward the sun
    vec3 hor = mix(vec3(0.46, 0.080, 0.115), vec3(0.90, 0.19, 0.065), azSun);
    vec3 col = mix(hor, vec3(0.36, 0.045, 0.085), smoothstep(0.0, 0.22, up));
    col = mix(col, vec3(0.09, 0.015, 0.045), smoothstep(0.18, 0.65, up));
    col += starField(dir, 0.7, 0.5) * smoothstep(0.25, 0.7, up) * (1.0 - azSun * 0.7) * 0.6;

    // The bloody sun itself: huge low disc, limb-darkened, granulated surface churn
    vec3 sr = normalize(cross(sunDir, vec3(0.0, 1.0, 0.0)));
    vec3 su = cross(sr, sunDir);
    vec2 dp = vec2(dot(dir, sr), dot(dir, su)) / max(cosT, 0.2);
    float ang = acos(clamp(cosT, -1.0, 1.0));
    float discT = 1.0 - smoothstep(0.165, 0.195, ang);
    float gran = fbm2(dp * 38.0 + vec2(uTime * 0.03, 0.0)) * 0.6 + fbm2(dp * 120.0 - uTime * 0.02) * 0.4;

    // Corona rays + wide blood halo (strength follows the Sun glare setting)
    float rayWave = 0.85 + 0.28 * sin(atan(dp.y, dp.x + 1e-5) * 9.0 + gran * 4.0 - uTime * 0.15);
    float corona = pow(sunDot, 60.0) * 0.20 + pow(sunDot, 10.0) * 0.16 + pow(sunDot, 3.0) * 0.06;
    col += vec3(1.0, 0.24, 0.08) * corona * rayWave * (0.35 + 0.65 * clamp(uGlareStrength, 0.0, 2.0)) * smoothstep(-0.06, 0.02, dir.y);

    // Dark maroon storm decks, blood-lit toward the sun, crimson silver-lining
    vec4 cl = evalVolClouds(dir, sunDir, vec2(uTime * 0.012, uTime * 0.004), 1.2, 0.62,
                            vec3(0.16, 0.03, 0.05), vec3(0.72, 0.16, 0.10), vec3(1.05, 0.42, 0.18),
                            0.30, 0.9, 0.92);
    col = mix(col, cl.rgb, cl.a * 0.92);
    // The sun disc burns through the deck: composited over the clouds, veiled where they are thick
    float limbK = mix(0.30, 0.95, pow(clamp(1.0 - pow(length(dp) / 0.195, 2.0), 0.0, 1.0), 0.6));
    vec3 discCol = mix(vec3(0.26, 0.010, 0.005), vec3(0.82, 0.135, 0.033), gran) * limbK;
    // REPLACE (not add): the disc is darker than the sky behind it, so it must silhouette
    col = mix(col, discCol, discT * smoothstep(-0.08, 0.01, dir.y) * (1.0 - cl.a * 0.55));
    // Forward scatter burning through thin cloud near the corona
    col += vec3(1.0, 0.30, 0.10) * pow(sunDot, 18.0) * 0.12 * (1.0 - cl.a * 0.5) * (1.0 - discT);

    // Ash-dust horizon band
    float ash = exp(-max(dir.y, 0.0) * 7.0);
    col = mix(col, vec3(0.62, 0.16, 0.10), ash * 0.35);
    return aces(col * 1.06);
}

// ------------------------------------------------------------------ Unified Realistic Sky (mode 20)
// ONE dome driven purely by the clock (uDayPhase) + weather (uCloudCover): the sun arcs dawn->noon->
// sunset, colours keyframe night/dawn/day/dusk, stars & moon own the night, sculpted clouds are lit
// by the same sun, and uSunDir (from Ambience) keeps fog scatter, snow glints & screen glare aligned.
vec3 renderRealisticSky(vec3 dir, vec3 wdir) {
    vec3 sdir = normalize(uSunDir);
    vec3 sunW = normalize(rotY(sdir, uYaw)); // R31: true world sun for the world-space deck
    float e = sdir.y;
    float dayK = smoothstep(-0.10, 0.28, e);
    float duskK = exp(-pow(e / 0.20, 2.0));
    float nightK = 1.0 - smoothstep(-0.22, 0.02, e);
    vec2 dirAz = normalize(dir.xz + vec2(1e-5, 0.0));
    vec2 sunAz = normalize(sdir.xz + vec2(1e-5, 0.0));
    float azSun = pow(max(dot(dirAz, sunAz), 0.0), 2.0);
    float cloud = clamp(uCloudCover, 0.0, 1.0);
    float overcast = smoothstep(0.72, 1.0, cloud); // R28: storm/rain gloom factor

    vec3 zen = mix(vec3(0.008, 0.016, 0.045), vec3(0.13, 0.32, 0.72), dayK);
    vec3 hor = mix(vec3(0.035, 0.060, 0.110), vec3(0.62, 0.76, 0.92), dayK);
    vec3 duskHor = mix(vec3(0.42, 0.24, 0.38), vec3(1.05, 0.42, 0.16), azSun);
    hor = mix(hor, duskHor, duskK * 0.85);
    zen = mix(zen, vec3(0.26, 0.20, 0.42), duskK * 0.30);
    float gloomK = overcast * (0.25 + 0.75 * dayK);
    zen = mix(zen, vec3(0.10, 0.13, 0.20), gloomK * 0.85);
    hor = mix(hor, vec3(0.28, 0.34, 0.44), gloomK * 0.80);
    vec3 col = mix(hor, zen, pow(clamp(dir.y, 0.0, 1.0), 0.55));
    col = mix(col, hor * vec3(0.82, 0.88, 1.0), smoothstep(0.02, -0.08, dir.y));
    col *= 1.0 + (fbm3(dir * 1.35 + vec3(0.0, uTime * 0.002, 0.0)) - 0.5) * 0.055 * (0.30 + 0.70 * dayK);

    // Night: stars + faint Milky Way band, erased by cloud cover
    float nightStarK = nightK * (1.0 - cloud * 0.92) * smoothstep(0.0, 0.25, dir.y);
    col += starField(dir, 1.0, 1.15) * nightStarK;
    float mw = exp(-pow(dot(dir, normalize(vec3(0.45, 0.75, 0.35))), 2.0) * 10.0);
    col += vec3(0.55, 0.65, 0.85) * mw * nightStarK * (0.25 + 0.35 * fbm3(dir * 3.0)) * 0.35;

    // Sun: limb-darkened disc + soft aerosol aureole, gains capped so the disc
    // stays warm-white (never a blown hole), fed by gSoft below.
    float sd = max(dot(dir, sdir), 0.0);
    vec3 sunCol = mix(vec3(1.0, 0.55, 0.30), vec3(1.0, 0.92, 0.78), clamp(e * 2.2 + 0.35, 0.0, 1.0));
    float sunGate = smoothstep(-0.05, 0.02, e);
    float gRaw = clamp(uGlareStrength, 0.0, 2.0);
    float gSoft = gRaw / (1.0 + 0.35 * gRaw); // 1.0 -> 0.74, 2.0 -> 1.18 (gentle, no eye-sear)
    float discEdge = smoothstep(0.99950, 0.99988, sd);
    float limb = mix(0.76, 1.08, smoothstep(0.99950, 0.99996, sd));
    float disc = discEdge * limb;
    float aureole = pow(sd, 120.0) * 0.24 + pow(sd, 26.0) * 0.11 + pow(sd, 5.0) * 0.045;
    col += sunCol * sunGate * (disc * 1.42 * (1.0 - cloud * 0.78)
            + aureole * (0.45 + 0.55 * gSoft) * (1.0 - cloud * 0.50));

    // Moon opposite the sun: bright disc with soft halo, faded by cloud
    vec3 moonDir = normalize(-sdir);
    float md = max(dot(dir, moonDir), 0.0);
    float moonDisc = smoothstep(0.9990, 0.9996, md);
    float moonPhase = 0.55 + 0.45 * clamp(dot(dirAz, sunAz) * 0.5 + 0.5, 0.0, 1.0);
    col += vec3(0.82, 0.88, 1.0) * moonDisc * nightK * (1.0 - cloud * 0.90) * (0.5 + 0.5 * moonPhase) * 1.1;
    col += vec3(0.82, 0.88, 1.0) * pow(md, 180.0) * 0.18 * nightK * (1.0 - cloud * 0.70);

    // Sculpted volumetric clouds lit by the same sun (dusk decks burn toward the sun azimuth)
    vec3 cloudShadow = mix(vec3(0.10, 0.13, 0.22), vec3(0.22, 0.28, 0.42), dayK);
    cloudShadow = mix(cloudShadow, vec3(0.36, 0.24, 0.30), duskK * 0.55);
    vec3 cloudLit = mix(vec3(0.30, 0.36, 0.50), vec3(1.62, 1.54, 1.34), dayK);
    cloudLit = mix(cloudLit, vec3(1.05, 0.55, 0.32), clamp(duskK * azSun * 0.9 + duskK * 0.25, 0.0, 1.0));
    vec3 cloudRim = mix(vec3(0.45, 0.55, 0.80), vec3(1.0, 0.85, 0.62), dayK);
    cloudRim = mix(cloudRim, vec3(1.1, 0.5, 0.25), duskK * 0.8);
    cloudShadow = mix(cloudShadow, vec3(0.15, 0.19, 0.27), overcast * 0.7);
    cloudLit = mix(cloudLit, vec3(0.27, 0.33, 0.45), overcast * 0.85);
    cloudRim = mix(cloudRim, vec3(0.33, 0.41, 0.54), overcast * 0.6);
    // Living deck: coverage breathes slowly with time (wind drift + domain morph
    // inside cloudDensity do the rest), so the cloudscape never freezes.
    float breathe = 0.95 + 0.05 * sin(uTime * 0.045);
    float coverage = clamp((0.10 + cloud * 0.76) * breathe, 0.0, 0.95);
    vec4 cl = evalRealCloudsW(wdir, sunW, coverage,
                            cloudShadow, cloudLit, cloudRim, 0.12, 0.7, 0.88);
    cl.a *= mix(0.45, 1.0, clamp(dayK + duskK * 0.7, 0.0, 1.0));
    col = mix(col, cl.rgb, clamp(cl.a, 0.0, 1.0));

    // Просветы: soft shafts pour out of real breaks in the deck. The gap sample
    // uses the same field, wind and coverage as the rendered clouds above, so
    // the rays line up with the holes they escape from.
    if (dayK > 0.02 && cloud > 0.06) {
        float cSun = cloudPlaneW(normalize(mix(wdir, sunW, 0.45)), coverage);
        float gapK = 1.0 - smoothstep(0.20, 0.78, cSun);
        float upBand = smoothstep(-0.03, 0.16, dir.y);
        col += sunCol * gapK * pow(sd, 4.5) * 0.17 * dayK * upBand * (0.45 + 0.55 * gSoft) * sunGate;
        col += vec3(1.0, 0.62, 0.30) * gapK * pow(sd, 7.0) * 0.20 * duskK * upBand;
        col += sunCol * (1.0 - clamp(cl.a, 0.0, 1.0)) * pow(sd, 18.0) * 0.07 * dayK * (0.5 + 0.5 * gSoft);
    }

    // Horizon haze melts into the active fog colour; last warm forward-scatter kiss at dusk
    float haze = exp(-max(dir.y, 0.0) * 5.5);
    col = mix(col, uFogColor, haze * 0.52 * (1.0 - cloud * 0.25));
    col = mix(col, uFogColor * 1.02, smoothstep(0.05, -0.05, dir.y) * 0.92);
    col += sunCol * pow(sd, 8.0) * 0.10 * duskK * (0.4 + 0.6 * gSoft);
    col += vec3(0.55, 0.70, 1.0) * uFlash * 0.30;
    return clamp(aces(col * 1.05), 0.0, 1.0);
}


// ------------------------------------------------------------------ Mode dynamics (v3)
// Every sky mode gets its own travelling gust/brightness wave table: dust walls race,
// whiteout pulses roll, neon sectors buzz, mist bands drift. Cheap trig only (no extra
// noise fetches), strongest near the horizon where weather actually happens. Black Hole
// is exempt (amp 0): its accretion disk already shears at Keplerian speed and any
// luminance wave would band the lensed arches.
vec3 applyModeDynamics(vec3 col, vec3 dir) {
    float amp = 0.0;
    float speed = 0.0;
    float freq = 2.0;
    vec3 tint = vec3(1.0);
    if (uMode == 2)       { amp = 0.14;  speed = 0.90; freq = 3.0; tint = vec3(1.07, 0.95, 0.80); }
    else if (uMode == 3)  { amp = 0.12;  speed = 0.70; freq = 2.5; tint = vec3(0.92, 0.99, 1.10); }
    else if (uMode == 4)  { amp = 0.06;  speed = 0.25; freq = 2.0; tint = vec3(1.06, 0.99, 0.88); }
    else if (uMode == 5)  { amp = 0.16;  speed = 0.60; freq = 3.0; tint = vec3(0.90, 1.08, 0.98); }
    else if (uMode == 6)  { amp = 0.07;  speed = 0.30; freq = 2.0; tint = vec3(1.08, 0.92, 0.90); }
    else if (uMode == 7)  { amp = 0.05;  speed = 0.22; freq = 2.0; tint = vec3(1.05, 0.98, 0.99); }
    else if (uMode == 8)  { amp = 0.10;  speed = 0.50; freq = 3.0; tint = vec3(0.96, 1.00, 1.06); }
    else if (uMode == 9)  { amp = 0.06;  speed = 0.25; freq = 2.0; tint = vec3(1.06, 0.97, 0.86); }
    else if (uMode == 11) { amp = 0.11;  speed = 0.65; freq = 2.5; tint = vec3(0.92, 0.99, 1.08); }
    else if (uMode == 13) { amp = 0.06;  speed = 0.25; freq = 2.0; tint = vec3(1.06, 0.99, 0.88); }
    else if (uMode == 14) { amp = 0.05;  speed = 0.40; freq = 4.0; tint = vec3(0.94, 1.00, 1.08); }
    else if (uMode == 15) { amp = 0.07;  speed = 0.35; freq = 2.0; tint = vec3(1.05, 0.95, 1.03); }
    else if (uMode == 16) { amp = 0.12;  speed = 0.45; freq = 2.5; tint = vec3(0.94, 1.06, 0.88); }
    else if (uMode == 17) { amp = 0.09;  speed = 0.30; freq = 2.5; tint = vec3(0.94, 1.05, 0.98); }
    else if (uMode == 19) { amp = 0.035; speed = 0.15; freq = 2.0; }
    else if (uMode == 21) { amp = 0.07;  speed = 0.30; freq = 2.0; tint = vec3(1.08, 0.94, 0.90); }
    else if (uMode == 20) { amp = 0.04;  speed = 0.12; freq = 2.0; }
    if (amp <= 0.001) {
        return col;
    }
    float az = atan(dir.z, dir.x);
    float horizonK = 0.35 + 0.65 * exp(-abs(dir.y) * 2.4);
    float wave = sin(az * freq - uTime * speed + sin(dir.y * 9.0 + uTime * 0.11) * 0.6);
    float wave2 = sin(az * (freq * 2.3 + 1.0) + uTime * speed * 1.7 + dir.y * 5.0);
    float lum = 1.0 + amp * (0.65 * wave + 0.35 * wave2) * horizonK;
    if (uMode == 8) {
        // Tokyo neon: one sign sector buzzes/flickers against the rain gloom
        lum *= 0.95 + 0.09 * sin(uTime * 17.0) * sin(uTime * 2.63 + az * 3.0);
    }
    vec3 c2 = col * lum;
    c2 = mix(c2, c2 * tint, 0.35 * abs(wave) * horizonK);
    return c2;
}

uniform vec2 uTexel;

void main() {
    if (uMode == 0 || uStrength <= 0.001) {
        fragColor = vec4(0.0);
        return;
    }
    // Check 5-tap neighborhood at half-res texel spacing so bilinear composite never bleeds black on edges
    float dMax = texture(uDepth, vUv).r;
    dMax = max(dMax, texture(uDepth, vUv + vec2(uTexel.x, 0.0)).r);
    dMax = max(dMax, texture(uDepth, vUv - vec2(uTexel.x, 0.0)).r);
    dMax = max(dMax, texture(uDepth, vUv + vec2(0.0, uTexel.y)).r);
    dMax = max(dMax, texture(uDepth, vUv - vec2(0.0, uTexel.y)).r);
    if (dMax < 0.99995) {
        fragColor = vec4(0.0);
        return;
    }

    vec4 v = uInvProj * vec4(vUv * 2.0 - 1.0, 1.0, 1.0);
    vec3 rawDir = normalize((uInvView * vec4(normalize(v.xyz / v.w), 0.0)).xyz);
    vec3 dir = rotY(rawDir, uYaw);

    vec3 col;
    if (uMode == 1)       col = renderBlackHole(dir);
    else if (uMode == 2)  col = renderSandstorm(dir);
    else if (uMode == 3)  col = renderBlizzard(dir);
    else if (uMode == 4)  col = renderMorningDawn(dir);
    else if (uMode == 5)  col = renderAurora(dir);
    else if (uMode == 6)  col = renderBloodEclipse(dir);
    else if (uMode == 7)  col = renderSakuraDawn(dir);
    else if (uMode == 8)  col = renderTokyoRain(dir);
    else if (uMode == 9)  col = renderAmberSunset(dir);
    else if (uMode == 11) col = renderThunderstorm(dir);
    else if (uMode == 13) col = renderGoldenAutumn(dir);
    else if (uMode == 14) col = renderWinterFrost(dir);
    else if (uMode == 15) col = renderSynthwave(dir);
    else if (uMode == 16) col = renderToxicHaze(dir);
    else if (uMode == 17) col = renderEmeraldMist(dir);
    else if (uMode == 19) col = renderRadiantWhite(dir);
    else if (uMode == 21) col = renderBloodySun(dir);
    else                  col = renderRealisticSky(dir, rawDir);

    col = applyModeDynamics(col, dir);
    if (any(isnan(col)) || any(isinf(col))) {
        col = uFogColor;
    }
    if (uFlash > 0.001 && uMode != 1 && uMode != 11 && uMode != 19 && uMode != 21) {
        col += vec3(0.55, 0.70, 1.0) * uFlash * 0.35;
    }
    // Each sky blends naturally into its OWN horizon atmosphere — NEVER raw mismatched vanilla grey-blue fog!
    vec3 naturalHor = uMode == 1  ? vec3(0.004, 0.005, 0.010)
                    : uMode == 2  ? vec3(0.72, 0.40, 0.18)
                    : uMode == 3  ? vec3(0.66, 0.75, 0.86)
                    : uMode == 4  ? vec3(0.86, 0.56, 0.40)
                    : uMode == 5  ? vec3(0.018, 0.068, 0.105)
                    : uMode == 6  ? vec3(0.24, 0.032, 0.028)
                    : uMode == 7  ? vec3(0.92, 0.62, 0.70)
                    : uMode == 8  ? vec3(0.06, 0.08, 0.22)
                    : uMode == 9  ? vec3(0.84, 0.34, 0.14)
                    : uMode == 11 ? vec3(0.08, 0.11, 0.17)
                    : uMode == 13 ? vec3(0.84, 0.52, 0.26)
                    : uMode == 14 ? vec3(0.72, 0.84, 0.94)
                    : uMode == 15 ? vec3(0.45, 0.14, 0.42)
                    : uMode == 16 ? vec3(0.24, 0.26, 0.12)
                    : uMode == 17 ? vec3(0.24, 0.52, 0.48)
                    : uMode == 21 ? vec3(0.78, 0.20, 0.09)
                    :               vec3(0.91, 0.92, 0.94);

    if (uMode == 20) {
        // Realistic dome melts into the live fog colour at the horizon (no mismatched vanilla seam)
        float _day20 = smoothstep(-0.08, 0.30, uSunDir.y);
        vec3 _hor20 = mix(vec3(0.03, 0.05, 0.09), vec3(0.62, 0.74, 0.88), _day20);
        naturalHor = mix(_hor20, uFogColor, 0.45);
    }
    if (uMode == 1) {
        // Keep Black Hole deep cosmic sky solid black all the way to the horizon — zero pale vanilla sky bleed!
        col = mix(naturalHor, col, smoothstep(-0.08, 0.05, rawDir.y));
        col += (hash12(gl_FragCoord.xy) - 0.5) * (1.0 / 255.0);
        fragColor = vec4(clamp(col, 0.0, 1.0), clamp(uStrength, 0.0, 1.0));
        return;
    }
    col = mix(naturalHor, col, smoothstep(-0.08, 0.07, rawDir.y));
    col += (hash12(gl_FragCoord.xy) - 0.5) * (1.0 / 255.0);
    col = mix(col, vec3(1.0, 0.0, 1.0), 0.4); // DIAG MARKER (temporary)

    // Solid alpha across sky dome eliminates the pale chunk-edge seam at the flat horizon
    float alpha = clamp(uStrength, 0.0, 1.0);
    fragColor = vec4(clamp(col, 0.0, 1.0), alpha);
}
