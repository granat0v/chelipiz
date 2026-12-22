#version 330 core

// AmbienceSkyPass v2: photorealistic procedural 3D sky dome strictly on sky pixels (depth >= 0.99995).
// Uses inverse projection/view for exact per-pixel world rays, ACES Filmic tonemapping,
// filamentary ridged fBM for nebulae/plasma, cloud-occluded crepuscular rays, and screen dithering.
//
// Sky modes:
//   0 = None (vanilla sky)
//   1 = Black Hole (Gargantua: compact shadow, razor photon ring, crisp dual lensed arches, wide horizontal disk)
//   2 = Sandstorm (multi-layer blowing dust fronts, muted amber sun, diagonal sand streaks)
//   3 = Blizzard (dark slate winter storm ceiling, pale veiled sun, high-contrast blowing whiteout bank)
//   4 = Morning Dawn (physical sunrise, deep cobalt->coral->gold horizon, backlit clouds, natural rays)
//   5 = Aurora Borealis (real Norwegian green-bottom vertical curtains over dark arctic starfield)
//   6 = Blood Eclipse (dark crimson totality, jagged fiery corona & prominences, diamond ring, ash clouds)
//   7 = Sakura Dawn (rich pastel rose-apricot spring clouds, glowing low sun)
//   8 = Tokyo Rain (dark moody indigo clouds lit from below by cyan/magenta neon city haze)
//   9 = Amber Sunset (crimson-gold horizon, sculpted dark storm decks with blazing gold silver-lining)
//  10 = Supernova (JWST-style filamentary expanding shell, subtle bipolar jets, crisp pulsar core — zero blowout)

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
    float a = 0.5;
    mat2 rot = mat2(0.80, 0.60, -0.60, 0.80);
    for (int i = 0; i < 5; i++) {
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

float cloudPlane(vec3 dir, float scale, vec2 drift, float coverage) {
    float elev = max(dir.y, 0.05);
    vec2 uv = dir.xz / (elev + 0.16) * scale + drift;
    float c = fbm2(uv);
    float d = fbm2(uv * 2.5 - drift * 0.55);
    float shape = c * 0.74 + d * 0.26;
    return smoothstep(1.0 - coverage, 1.0 - coverage + 0.32, shape);
}

// ------------------------------------------------------------------ hero sky scenes

vec3 renderBlackHole(vec3 dir) {
    // Deep velvety pure cosmic black-indigo (no muddy brown wash!)
    vec3 col = mix(vec3(0.010, 0.010, 0.022), vec3(0.002, 0.003, 0.009), smoothstep(-0.04, 0.58, dir.y));
    // Cool silver-blue Milky Way ribbon tilted diagonally behind Gargantua
    float band = exp(-pow(dot(dir, normalize(vec3(0.58, 0.26, 0.77))) * 3.6, 2.0));
    float mw = fbm3(dir * 3.8 + vec3(0.0, 0.0, uTime * 0.001));
    float mwFine = fbm3(dir * 10.0 + 3.7);
    vec3 mwTint = mix(vec3(0.08, 0.12, 0.28), vec3(0.24, 0.22, 0.42), smoothstep(0.35, 0.75, mwFine));
    col += mwTint * band * smoothstep(0.34, 0.85, mw) * 0.42;
    col += starField(dir, 1.35, 1.05);

    // Compact Gargantua framed majestically with wide glowing accretion wings
    vec3 bhDir = normalize(vec3(0.0, 0.36, -0.93));
    vec3 right = normalize(cross(vec3(0.0, 1.0, 0.0), bhDir));
    vec3 up = cross(bhDir, right);
    float tilt = 0.20;
    float ct = cos(tilt), st = sin(tilt);
    vec3 rx = right * ct + up * st;
    vec3 ry = -right * st + up * ct;

    float fwd = dot(dir, bhDir);
    if (fwd > 0.05) {
        vec2 p = vec2(dot(dir, rx), dot(dir, ry)) / max(0.32, fwd);
        float r = length(p);
        float rs = 0.125;

        // Delicate lensing glow around shadow (very tight & refined, not a fat halo!)
        col += vec3(0.95, 0.54, 0.20) * exp(-max(0.0, r - rs) * 9.5) * 0.26;

        // --- Razorsharp gravitationally lensed upper & lower plasma arches ---
        float archAngle = atan(p.y, p.x);
        float archStreak = ridged2(vec2(r * 26.0 - uTime * 0.18, archAngle * 5.0 + uTime * 0.22));
        float archRings = 0.55 + 0.45 * sin(r * 135.0 + archStreak * 4.5 - uTime * 0.9);
        float topArch = exp(-pow((r - rs * 1.15) / (0.022 + 0.018 * abs(p.y / max(0.01, r))), 2.0))
                      * smoothstep(-0.01, 0.09, p.y);
        float botArch = exp(-pow((r - rs * 1.12) / (0.016 + 0.013 * abs(p.y / max(0.01, r))), 2.0))
                      * smoothstep(0.01, -0.09, p.y) * 0.72;
        float dopplerArch = clamp(0.62 - p.x * 2.1, 0.22, 1.35);
        vec3 archCol = mix(vec3(0.75, 0.24, 0.05), vec3(1.0, 0.88, 0.62), smoothstep(0.25, 1.15, dopplerArch));
        // Clean shadow occlusion inside the event horizon
        float shadow = smoothstep(rs * 0.955, rs * 1.008, r);
        col = col * shadow + archCol * (topArch + botArch) * (0.45 + 0.85 * archStreak) * archRings * dopplerArch * 1.08 * shadow;

        // --- Wide dramatic horizontal accretion disk cutting across the front ---
        vec2 dp = vec2(p.x, p.y * 6.8);
        float dr = length(dp);
        float dAng = atan(dp.y, dp.x);
        float swirl = ridged2(vec2(dr * 11.0 - uTime * 0.30, dAng * 2.5 + dr * 8.0 - uTime * 0.16));
        float lanes = 0.42 + 0.58 * sin(dr * 62.0 - uTime * 1.1 + swirl * 4.5);
        float radialEnv = smoothstep(rs * 0.90, rs * 1.15, dr) * exp(-max(0.0, dr - 0.18) * 3.1);
        float verticalEnv = exp(-pow(p.y / (0.014 + 0.018 * smoothstep(0.10, 0.55, abs(p.x))), 2.0));
        // Relativistic Doppler beaming: approaching (left) wing blazes crisp white-amber, right fades deep orange-red
        float doppler = clamp(0.66 - p.x * 1.85, 0.20, 1.55);
        vec3 diskCol = mix(vec3(0.62, 0.14, 0.04),
                           mix(vec3(1.0, 0.48, 0.12), vec3(1.0, 0.93, 0.76), smoothstep(0.60, 1.32, doppler)),
                           smoothstep(0.18, 0.90, doppler));
        // Front half (p.y <= 0) passes cleanly in front of the black shadow; back half hides behind it
        float diskVis = (p.y <= 0.025) ? 1.0 : shadow;
        col += diskCol * radialEnv * verticalEnv * (0.45 + 0.95 * swirl) * lanes * (0.8 + 0.75 * doppler) * diskVis * 2.1;

        //Razor-thin glowing golden photon ring hugging the black sphere edge
        float photonRing = exp(-pow((r - rs * 1.005) * 145.0, 2.0));
        col += mix(vec3(1.0, 0.56, 0.18), vec3(1.0, 0.96, 0.85), clamp(0.62 - p.x * 1.6, 0.0, 1.0)) * photonRing * 2.25;

        // Crisp subtle horizontal core flare line across front equatorial band
        float coreFlare = exp(-abs(p.y) * 95.0) * exp(-abs(p.x) * 3.4) * smoothstep(0.0, 0.03, -p.y + 0.02);
        col += vec3(1.0, 0.82, 0.50) * coreFlare * 0.95;
    }

    col = mix(vec3(0.025, 0.018, 0.035), col, smoothstep(-0.02, 0.14, dir.y));
    return aces(col);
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
              clamp(wall * (0.48 + 0.44 * w1), 0.0, 0.88));
    col = mix(col, vec3(0.88, 0.58, 0.30), smoothstep(0.45, 0.82, streaks) * wall * 0.32);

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

    // Heavy brooding winter clouds
    float c1 = cloudPlane(dir, 1.45, vec2(uTime * 0.16, uTime * 0.06), 0.80);
    float c2 = cloudPlane(dir, 3.2, vec2(uTime * 0.30, uTime * 0.11), 0.62);
    vec3 cDark = vec3(0.10, 0.15, 0.25);
    vec3 cLit = vec3(0.64, 0.74, 0.86);
    col = mix(col, mix(cDark, cLit, 0.25 + 0.50 * c2 + pow(sunDot, 5.0) * 0.42), c1 * 0.86);

    // Muted icy glow through storm ceiling
    col += vec3(0.76, 0.88, 1.0) * pow(sunDot, 14.0) * 0.48;
    col += vec3(0.92, 0.96, 1.0) * pow(sunDot, 95.0) * 0.35;

    // Whiteout wind-driven snow bank hugging the horizon
    float bank = smoothstep(0.28, -0.04, elev);
    float gust = fbm2(vec2(dir.x * 4.8 + uTime * 0.85, elev * 6.5));
    col = mix(col, vec3(0.78, 0.85, 0.94), bank * (0.50 + 0.38 * gust));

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

    // Layered morning clouds first so crepuscular rays emerge organically from cloud gaps!
    float c1 = cloudPlane(dir, 1.15, vec2(uTime * 0.008, -uTime * 0.003), 0.56);
    float cloudSample = cloudPlane(normalize(mix(dir, sunDir, 0.42)), 1.15, vec2(uTime * 0.008, -uTime * 0.003), 0.56);
    float gap = 1.0 - smoothstep(0.25, 0.85, cloudSample);

    // Soft organic golden light shafts piercing breaks in the clouds
    col += vec3(1.0, 0.76, 0.44) * gap * pow(sunDot, 5.5) * smoothstep(-0.02, 0.16, elev) * 0.48;

    // Warm golden solar glow + crisp sun disc
    col += vec3(1.0, 0.58, 0.24) * pow(sunDot, 14.0) * 0.58;
    col += vec3(1.0, 0.82, 0.50) * pow(sunDot, 95.0) * 0.90;
    col += vec3(1.0, 0.94, 0.80) * smoothstep(0.9988, 0.9995, sunDot) * 2.8;

    // Sculpted morning clouds with deep indigo shadows and molten coral-gold undersides
    if (c1 > 0.01 && dir.y > 0.01) {
        vec3 shadowC = vec3(0.24, 0.22, 0.40);
        vec3 rimC = mix(vec3(0.96, 0.48, 0.34), vec3(1.0, 0.86, 0.54), pow(sunDot, 2.2));
        float silver = pow(sunDot, 7.0) * (1.0 - c1 * 0.58);
        vec3 cCol = mix(shadowC, rimC, smoothstep(0.0, 0.82, 0.25 + pow(sunDot, 1.9) * 0.90 - c1 * 0.40))
                  + vec3(1.0, 0.82, 0.50) * silver * 0.65;
        col = mix(col, cCol, c1 * smoothstep(0.0, 0.12, dir.y) * 0.82);
    }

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
        // Three crisp sinuous vertical aurora ribbons (classic emerald bottom -> teal -> faint violet tips)
        for (int i = 0; i < 3; i++) {
            float fi = float(i);
            vec2 p = dir.xz / (dir.y + 0.22);
            float xOff = sin(p.x * (1.0 + fi * 0.25) + uTime * (0.14 + fi * 0.04) + fi * 2.1) * 0.55
                       + cos(p.x * 2.1 - uTime * 0.10 + fi) * 0.22;
            float baseY = 0.12 + fi * 0.065 + 0.045 * sin(dir.x * 2.8 + fi * 1.9 + uTime * 0.12);
            float arcDist = abs((p.y + 1.45 - fi * 0.42) - xOff);
            float ribbonMask = exp(-arcDist * (4.2 + fi * 0.6));

            // Sharp vertical magnetic-field ray striations
            float rayCoord = p.x * 16.0 + xOff * 4.5 + fi * 7.3;
            float rays = 0.30 + 0.70 * pow(max(0.0, vnoise2(vec2(rayCoord, uTime * 0.14 + fi))), 1.4);
            float fineRays = 0.5 + 0.5 * vnoise2(vec2(rayCoord * 2.7 + uTime * 0.22, dir.y * 1.5));

            // Sharp glowing lower edge fading softly upward into violet wisps
            float alt = (dir.y - baseY) / (0.28 + fi * 0.05);
            float vertEnv = smoothstep(-0.04, 0.08, alt) * exp(-max(0.0, alt) * 2.15);
            vec3 cBase = vec3(0.10, 1.0, 0.48);    // electric emerald bottom edge
            vec3 cMid  = vec3(0.06, 0.80, 0.72);   // crisp arctic cyan
            vec3 cTip  = vec3(0.55, 0.14, 0.72);   // delicate upper nitrogen violet
            vec3 tint = mix(cBase, mix(cMid, cTip, smoothstep(0.45, 1.15, alt)), smoothstep(0.08, 0.58, alt));

            aur += tint * ribbonMask * vertEnv * rays * fineRays * (1.25 - fi * 0.22);
        }
        col += aur * smoothstep(0.02, 0.14, dir.y) * 1.15;
        col += vec3(0.02, 0.16, 0.12) * exp(-max(0.0, dir.y) * 7.5) * 0.45;
    }

    return aces(col * 1.08);
}

vec3 renderBloodEclipse(vec3 dir) {
    vec3 sunDir = normalize(vec3(0.0, 0.32, -0.947));
    float sunDot = max(0.0001, dot(dir, sunDir));
    float elev = clamp(dir.y, -0.1, 1.0);

    vec3 horizonCol = vec3(0.32, 0.032, 0.028);
    vec3 midCol = vec3(0.09, 0.012, 0.020);
    vec3 zenithCol = vec3(0.014, 0.004, 0.010);
    vec3 col = mix(horizonCol, midCol, smoothstep(0.0, 0.26, elev));
    col = mix(col, zenithCol, smoothstep(0.22, 0.72, elev));
    col += starField(dir, 0.95, 0.55 * smoothstep(0.18, 0.62, elev));

    vec3 right = normalize(cross(vec3(0.0, 1.0, 0.0), sunDir));
    vec3 up = cross(sunDir, right);
    float fwd = dot(dir, sunDir);
    if (fwd > 0.05) {
        vec2 p = vec2(dot(dir, right), dot(dir, up)) / max(0.28, fwd);
        float r = length(p);
        float ang = atan(p.y, p.x);
        float moonR = 0.130;

        // Controlled deep crimson halo (keeps dark sky rich!)
        col += vec3(0.80, 0.07, 0.03) * exp(-r * 5.2) * 0.46;

        // Jagged solar streamers & fiery prominences
        float cn = ridged2(vec2(ang * 4.5 + uTime * 0.08, r * 9.0 - uTime * 0.25));
        float spikes = pow(0.5 + 0.5 * sin(ang * 7.0 + cn * 3.8), 3.0);
        float corona = exp(-max(0.0, r - moonR) * 14.5) * (0.40 + 0.95 * cn + 0.65 * spikes);
        col += mix(vec3(0.90, 0.08, 0.03), vec3(1.0, 0.52, 0.14), exp(-max(0.0, r - moonR) * 32.0)) * corona * 1.18;

        // Diamond-ring flash on upper-left rim
        vec2 dPos = p - vec2(-moonR * 0.70, moonR * 0.71);
        float diamond = exp(-dot(dPos, dPos) * 620.0);
        col += vec3(1.0, 0.76, 0.42) * diamond * 3.4;

        // Thin razor fire ring + pitch-black lunar occlusion
        float rim = exp(-pow((r - moonR) * 105.0, 2.0));
        float occ = smoothstep(moonR * 0.96, moonR * 1.005, r);
        col = col * occ + vec3(1.0, 0.28, 0.08) * rim * 2.4;
    }

    // Dark torn ash clouds rim-lit crimson from below
    float c1 = cloudPlane(dir, 1.45, vec2(uTime * 0.018, uTime * 0.005), 0.54);
    vec3 cCol = mix(vec3(0.03, 0.006, 0.010), vec3(0.62, 0.08, 0.04), pow(sunDot, 2.5) * 0.85 + exp(-max(0.0, elev) * 6.0) * 0.45);
    col = mix(col, cCol, c1 * smoothstep(0.0, 0.14, dir.y) * 0.68 * (1.0 - smoothstep(0.975, 0.990, sunDot) * 0.88));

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

    col += vec3(1.0, 0.78, 0.68) * pow(sunDot, 9.0) * 0.55;
    col += vec3(1.0, 0.92, 0.82) * pow(sunDot, 90.0) * 0.80;
    col += vec3(1.0, 0.96, 0.90) * smoothstep(0.9986, 0.9994, sunDot) * 2.2;

    float c1 = cloudPlane(dir, 1.10, vec2(uTime * 0.009, uTime * 0.003), 0.62);
    if (c1 > 0.01 && dir.y > 0.01) {
        vec3 base = vec3(0.46, 0.34, 0.58);
        vec3 lit = mix(vec3(1.0, 0.70, 0.76), vec3(1.0, 0.90, 0.82), pow(sunDot, 2.2));
        col = mix(col, mix(base, lit, smoothstep(0.0, 0.80, 0.35 + pow(sunDot, 1.6) * 0.65 - c1 * 0.30)),
                  c1 * smoothstep(0.0, 0.12, dir.y) * 0.84);
    }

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

    col += vec3(1.0, 0.46, 0.12) * pow(sunDot, 7.5) * 0.85;
    col += vec3(1.0, 0.78, 0.34) * pow(sunDot, 75.0) * 1.10;
    col += vec3(1.0, 0.92, 0.70) * smoothstep(0.9982, 0.9992, sunDot) * 3.0;

    float c1 = cloudPlane(dir, 1.30, vec2(uTime * 0.014, uTime * 0.004), 0.62);
    if (c1 > 0.01 && dir.y > 0.01) {
        vec3 darkC = vec3(0.14, 0.05, 0.10);
        vec3 goldEdge = vec3(1.0, 0.58, 0.18);
        float rim = (1.0 - c1 * 0.66) * (0.22 + 0.95 * pow(sunDot, 2.2));
        col = mix(col, mix(darkC, goldEdge, clamp(rim, 0.0, 1.0)), c1 * smoothstep(0.0, 0.12, dir.y) * 0.88);
    }

    return aces(col * 1.04);
}

vec3 renderSupernova(vec3 dir) {
    // JWST-inspired Crab/Veil nebula remnant: deep space + crisp filamentary shells (ZERO white blowout!)
    vec3 col = vec3(0.005, 0.005, 0.016);
    col += starField(dir, 1.45, 1.15);

    vec3 snDir = normalize(vec3(0.0, 0.34, -0.94));
    vec3 right = normalize(cross(vec3(0.0, 1.0, 0.0), snDir));
    vec3 up = cross(snDir, right);
    float fwd = dot(dir, snDir);
    if (fwd > 0.05) {
        vec2 p = vec2(dot(dir, right), dot(dir, up)) / max(0.32, fwd);
        float r = length(p);
        float ang = atan(p.y, p.x);

        // Web of glowing supernova shock filaments
        float web1 = ridged2(vec2(ang * 4.0 + r * 3.2, r * 7.5 - uTime * 0.08));
        float web2 = ridged2(p * 8.5 + vec2(uTime * 0.04, -uTime * 0.03));
        float outerEnv = exp(-pow((r - 0.30) * 4.6, 2.0));
        float innerEnv = exp(-pow((r - 0.14) * 9.5, 2.0));

        vec3 outerTint = mix(vec3(0.08, 0.72, 0.92), vec3(0.86, 0.14, 0.62), smoothstep(0.25, 0.78, web2));
        vec3 innerTint = mix(vec3(1.0, 0.56, 0.16), vec3(0.20, 0.88, 1.0), smoothstep(0.20, 0.80, web1));
        col += outerTint * outerEnv * pow(web1, 1.6) * 0.85;
        col += innerTint * innerEnv * pow(web2, 1.5) * 0.72;

        // Faint dusty interior cavity glow
        col += vec3(0.18, 0.08, 0.26) * exp(-r * 3.2) * 0.35;

        // Razor-thin tilted bipolar pulsar jets
        vec2 jp = vec2(p.x * 0.84 - p.y * 0.54, p.x * 0.54 + p.y * 0.84);
        float jet = exp(-abs(jp.x) * 68.0) * exp(-abs(jp.y) * 3.2)
                  * (0.55 + 0.45 * sin(abs(jp.y) * 26.0 - uTime * 3.5));
        col += vec3(0.42, 0.84, 1.0) * jet * 0.95;

        // Crisp small pulsar core + delicate diffraction spikes
        float core = exp(-r * 38.0);
        float spike = (exp(-abs(p.x) * 145.0) + exp(-abs(p.y) * 145.0)) * exp(-r * 5.8);
        col += vec3(0.95, 0.97, 1.0) * core * 1.9 + vec3(0.62, 0.86, 1.0) * spike * 0.52;
    }

    col = mix(vec3(0.025, 0.018, 0.050), col, smoothstep(-0.02, 0.14, dir.y));
    return aces(col);
}

void main() {
    if (uMode == 0 || uStrength <= 0.001) {
        discard;
    }
    float depth = texture(uDepth, vUv).r;
    if (depth < 0.99995) {
        discard;
    }

    vec4 v = uInvProj * vec4(vUv * 2.0 - 1.0, 1.0, 1.0);
    vec3 rawDir = normalize((uInvView * vec4(normalize(v.xyz / v.w), 0.0)).xyz);
    vec3 dir = rotY(rawDir, uYaw);

    vec3 col;
    if (uMode == 1)      col = renderBlackHole(dir);
    else if (uMode == 2) col = renderSandstorm(dir);
    else if (uMode == 3) col = renderBlizzard(dir);
    else if (uMode == 4) col = renderMorningDawn(dir);
    else if (uMode == 5) col = renderAurora(dir);
    else if (uMode == 6) col = renderBloodEclipse(dir);
    else if (uMode == 7) col = renderSakuraDawn(dir);
    else if (uMode == 8) col = renderTokyoRain(dir);
    else if (uMode == 9) col = renderAmberSunset(dir);
    else                 col = renderSupernova(dir);

    if (any(isnan(col)) || any(isinf(col))) {
        col = uFogColor;
    }
    float horizonFade = smoothstep(-0.14, 0.06, rawDir.y);
    col = mix(uFogColor, col, smoothstep(-0.08, 0.08, rawDir.y));
    col += (hash12(gl_FragCoord.xy) - 0.5) * (1.0 / 255.0);

    float alpha = clamp(uStrength * (0.68 + 0.32 * horizonFade), 0.0, 1.0);
    fragColor = vec4(clamp(col, 0.0, 1.0), alpha);
}
