#version 330 core

// AmbienceSkyPass: procedural cinematic 3D sky dome drawn strictly on sky pixels (depth >= 0.99995).
// Uses inverse projection/view to trace the exact world ray per pixel, ACES Filmic tonemapping
// for realistic solar/accretion glare, and blue-free screen dithering to eliminate banding.
//
// Sky modes:
//   0 = None (vanilla sky)
//   1 = Black Hole (relativistic Gargantua: shadow, photon ring, Doppler-shifted disk, dual lensed arcs)
//   2 = Sandstorm (multi-layer blowing dust walls, muted amber sun with Mie haze)
//   3 = Blizzard (heavy slate storm clouds, howling wind streaks, pale shrouded sun/moon)
//   4 = Morning Dawn (physical Rayleigh-Mie sunrise, golden crepuscular rays, backlit cirrus/cumulus)
//   5 = Aurora Borealis (swaying emerald-cyan-violet curtains over crisp arctic starfield)
//   6 = Blood Eclipse (total solar eclipse, fiery crimson corona, prominences, diamond ring, torn clouds)
//   7 = Sakura Dawn (pastel peach-pink spring horizon, soft lit clouds, gentle low sun)
//   8 = Tokyo Rain (wet indigo overcast with cyan/magenta neon horizon glow beneath clouds)
//   9 = Amber Sunset (dramatic dark clouds with blazing gold silver-lining, huge low sun)
//  10 = Supernova (cosmic rift, glowing pulsar core, dual shock rings, teal-violet nebula, jets)

in vec2 vUv;
out vec4 fragColor;

uniform sampler2D uDepth;
uniform mat4 uInvProj;
uniform mat4 uInvView;
uniform float uTime;
uniform int uMode;
uniform float uStrength;
uniform float uYaw;          // user rotation of sky hero feature (radians)
uniform vec3 uFogColor;      // live horizon fog color for seamless ground blending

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
    float a = hash12(i);
    float b = hash12(i + vec2(1.0, 0.0));
    float c = hash12(i + vec2(0.0, 1.0));
    float d = hash12(i + vec2(1.0, 1.0));
    return mix(mix(a, b, f.x), mix(c, d, f.x), f.y);
}

float vnoise3(vec3 p) {
    vec3 i = floor(p);
    vec3 f = fract(p);
    f = f * f * (3.0 - 2.0 * f);
    float n000 = hash13(i);
    float n100 = hash13(i + vec3(1, 0, 0));
    float n010 = hash13(i + vec3(0, 1, 0));
    float n110 = hash13(i + vec3(1, 1, 0));
    float n001 = hash13(i + vec3(0, 0, 1));
    float n101 = hash13(i + vec3(1, 0, 1));
    float n011 = hash13(i + vec3(0, 1, 1));
    float n111 = hash13(i + vec3(1, 1, 1));
    return mix(mix(mix(n000, n100, f.x), mix(n010, n110, f.x), f.y),
               mix(mix(n001, n101, f.x), mix(n011, n111, f.x), f.y), f.z);
}

float fbm2(vec2 p) {
    float v = 0.0;
    float a = 0.5;
    mat2 rot = mat2(0.80, 0.60, -0.60, 0.80);
    for (int i = 0; i < 5; i++) {
        v += a * vnoise2(p);
        p = rot * p * 2.03 + vec2(7.3, 4.1);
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
    // Two crisp depth layers
    for (int layer = 0; layer < 2; layer++) {
        float scale = (layer == 0) ? 135.0 : 250.0;
        float thresh = 1.0 - (layer == 0 ? 0.085 : 0.13) * density;
        vec3 p = dir * scale;
        vec3 cell = floor(p);
        float h = hash13(cell + float(layer) * 19.7);
        if (h > thresh) {
            vec3 sd = normalize(cell + 0.25 + 0.5 * hash33(cell));
            float d = length(dir - sd) * scale;
            float k = (h - thresh) / max(0.0001, 1.0 - thresh);
            float sz = (layer == 0 ? 0.13 : 0.10) * (0.6 + 0.75 * k);
            float core = exp(-d * d / (sz * sz));
            float tw = 0.78 + 0.22 * sin(uTime * (1.3 + 2.7 * fract(h * 31.0)) + h * 90.0);
            float temp = fract(h * 17.3);
            vec3 tint = temp < 0.28 ? vec3(0.72, 0.85, 1.0)
                      : temp < 0.76 ? vec3(1.0, 0.98, 0.95)
                      : vec3(1.0, 0.82, 0.62);
            col += tint * core * (0.35 + 0.65 * k) * tw * (layer == 0 ? 1.5 : 0.85);
        }
    }
    return col * brightness;
}

float cloudPlane(vec3 dir, float scale, vec2 drift, float coverage) {
    float elev = max(dir.y, 0.045);
    vec2 uv = dir.xz / (elev + 0.16) * scale + drift;
    float c = fbm2(uv);
    float detail = fbm2(uv * 2.4 - drift * 0.6);
    float shape = c * 0.76 + detail * 0.24;
    return smoothstep(1.0 - coverage, 1.0 - coverage + 0.34, shape);
}

// ------------------------------------------------------------------ hero sky scenes

vec3 renderBlackHole(vec3 dir) {
    // Deep cosmic background with Milky Way band
    vec3 col = mix(vec3(0.015, 0.010, 0.032), vec3(0.003, 0.004, 0.014), smoothstep(-0.08, 0.65, dir.y));
    float band = exp(-pow(dot(dir, normalize(vec3(0.45, 0.32, 0.83))) * 3.1, 2.0));
    float mw = fbm3(dir * 3.6 + vec3(0.0, 0.0, uTime * 0.002));
    float mwFine = fbm3(dir * 9.5 + 3.7);
    vec3 mwTint = mix(vec3(0.16, 0.19, 0.42), vec3(0.46, 0.24, 0.36), smoothstep(0.32, 0.72, mwFine));
    col += mwTint * band * smoothstep(0.28, 0.82, mw) * 0.55;
    col += starField(dir, 1.25, 1.05);

    // Hero black hole frame facing forward-up (+Z tilted +26°)
    vec3 bhDir = normalize(vec3(0.0, 0.44, -0.90));
    vec3 right = normalize(cross(vec3(0.0, 1.0, 0.0), bhDir));
    vec3 up = cross(bhDir, right);
    // Subtle orbital tilt so the accretion disk slices dramatically diagonally
    float tilt = 0.24;
    float ct = cos(tilt), st = sin(tilt);
    vec3 rx = right * ct + up * st;
    vec3 ry = -right * st + up * ct;

    float fwd = dot(dir, bhDir);
    if (fwd > -0.15) {
        vec2 p = vec2(dot(dir, rx), dot(dir, ry)) / max(0.28, fwd + 0.08);
        float r = length(p);
        float rs = 0.185; // event horizon angular radius

        // Subtle starfield lensing magnification halo just outside the shadow
        float lensHalo = exp(-pow((r - rs * 1.18) * 14.0, 2.0));
        col += vec3(0.30, 0.40, 0.65) * lensHalo * 0.32;

        // Warm outer scatter bloom
        col += vec3(1.0, 0.48, 0.16) * exp(-r * 4.2) * 0.48;
        col += vec3(1.0, 0.82, 0.52) * exp(-r * 10.5) * 0.28;

        // --- Thin flat main accretion disk (front & sides) ---
        vec2 dp = vec2(p.x, p.y * 4.8);
        float dr = length(dp);
        float angle = atan(dp.y, dp.x);
        float swirl = fbm2(vec2(dr * 9.0 - uTime * 0.32, angle * 3.0 + dr * 7.5 - uTime * 0.22));
        float rings = 0.52 + 0.48 * sin(dr * 48.0 - uTime * 1.1 + swirl * 5.0);
        float diskBand = exp(-pow((dr - 0.34) * 5.6, 2.0)) * smoothstep(rs * 0.92, rs * 1.06, dr);
        float diskMask = diskBand * smoothstep(0.08, 0.0, abs(p.y) - 0.042 * smoothstep(0.18, 0.72, abs(p.x)));
        // Relativistic Doppler beaming: approaching (left) side glows hot white-gold, receding is deep crimson-amber
        float doppler = clamp(0.68 - p.x * 1.45, 0.18, 1.55);
        vec3 hotCol = vec3(1.0, 0.92, 0.72);
        vec3 midCol = vec3(1.0, 0.52, 0.14);
        vec3 coolCol = vec3(0.68, 0.18, 0.06);
        vec3 diskCol = mix(coolCol, mix(midCol, hotCol, smoothstep(0.55, 1.25, doppler)), smoothstep(0.15, 0.9, doppler));

        // --- Gravitationally lensed upper & lower warped arches (back of the disk bent around shadow!) ---
        float archDist = abs(r - rs * 1.13);
        float archFadeTop = smoothstep(-0.02, 0.14, p.y);
        float archFadeBot = smoothstep(0.02, -0.14, p.y) * 0.80;
        float archThick = 0.068 * (0.45 + 0.55 * abs(p.y) / max(0.001, r));
        float archMask = exp(-pow(archDist / archThick, 2.0)) * (archFadeTop + archFadeBot);
        float archAngle = atan(p.y, p.x);
        float archTurb = fbm2(vec2(r * 18.0 - uTime * 0.25, archAngle * 4.0 + uTime * 0.35));
        float archBands = 0.55 + 0.45 * sin(r * 65.0 + archTurb * 6.0 - uTime * 0.8);
        vec3 archCol = mix(vec3(0.88, 0.34, 0.08), vec3(1.0, 0.88, 0.62), clamp(0.55 - p.x * 1.1, 0.0, 1.0));

        // Back arch sits behind the event horizon edge
        vec3 lightAcc = archCol * archMask * archBands * (0.65 + 0.65 * archTurb) * 2.15;

        // Shadow mask: pure black inside horizon (except front horizontal strip passing in front of sphere!)
        float shadow = smoothstep(rs * 0.94, rs * 1.02, r);
        col = col * shadow + lightAcc * shadow;

        // Razor-sharp golden photon ring hugging the shadow edge
        float photonRing = exp(-pow((r - rs * 1.015) * 68.0, 2.0));
        col += mix(vec3(1.0, 0.58, 0.18), vec3(1.0, 0.95, 0.80), clamp(0.6 - p.x * 1.1, 0.0, 1.0)) * photonRing * 2.8;

        // Front half of main disk crosses cleanly IN FRONT of the black shadow
        float frontWeight = smoothstep(0.015, -0.025, p.y) * smoothstep(rs * 1.05, rs * 0.55, abs(p.x)) + (1.0 - smoothstep(0.0, 0.12, abs(p.x) - rs * 0.92));
        float diskAlpha = diskMask * (0.55 + 0.75 * swirl) * rings * (1.1 + 0.65 * doppler);
        float frontBoost = (p.y < 0.03) ? 1.0 : shadow;
        col += diskCol * diskAlpha * mix(shadow, 1.0, smoothstep(0.06, -0.02, p.y) * clamp(frontWeight, 0.0, 1.0)) * frontBoost * 1.65;

        // Subtle dark horizon glow rim
        col += vec3(0.08, 0.02, 0.01) * (1.0 - shadow) * smoothstep(rs * 0.6, rs, r);
    }

    // Soft atmospheric rim near horizon
    col = mix(vec3(0.08, 0.04, 0.07), col, smoothstep(-0.02, 0.18, dir.y));
    return aces(col * 1.05);
}

vec3 renderSandstorm(vec3 dir) {
    vec3 sunDir = normalize(vec3(0.28, 0.25, -0.92));
    float sunDot = max(0.0, dot(dir, sunDir));
    float elev = clamp(dir.y, -0.1, 1.0);

    // Dense ochre-terracotta dust dome
    vec3 horizonCol = vec3(0.76, 0.44, 0.20);
    vec3 midCol = vec3(0.62, 0.34, 0.16);
    vec3 zenithCol = vec3(0.30, 0.17, 0.10);
    vec3 col = mix(horizonCol, midCol, smoothstep(0.0, 0.30, elev));
    col = mix(col, zenithCol, smoothstep(0.28, 0.90, elev));

    // Shrouded sun disk + wide Mie sand glow
    col += vec3(1.0, 0.66, 0.32) * pow(sunDot, 5.0) * 0.72;
    col += vec3(1.0, 0.80, 0.48) * pow(sunDot, 42.0) * 0.85;
    col += vec3(1.0, 0.90, 0.68) * smoothstep(0.9965, 0.9990, sunDot) * 0.95;

    // Multi-layer fast-moving blowing dust walls
    float d1 = fbm2(vec2(dir.x * 3.0 + dir.z * 2.0 + uTime * 0.42, elev * 4.5 - uTime * 0.06));
    float d2 = fbm2(vec2(dir.x * 6.2 - dir.z * 3.5 + uTime * 0.78, elev * 7.5 + 3.1));
    float wallMask = smoothstep(0.42, -0.04, elev);
    vec3 dustBright = vec3(0.86, 0.56, 0.29);
    vec3 dustDark = vec3(0.42, 0.21, 0.10);
    vec3 wallCol = mix(dustDark, dustBright, d1 * 0.65 + d2 * 0.35 + pow(sunDot, 3.0) * 0.30);
    col = mix(col, wallCol, clamp(wallMask * (0.55 + 0.40 * d1), 0.0, 0.90));

    // Streaking high dust veil
    float streak = vnoise2(vec2(dir.x * 4.0 + uTime * 1.1, dir.y * 18.0));
    col = mix(col, vec3(0.84, 0.55, 0.30), streak * wallMask * 0.22);

    return aces(col * 1.05);
}

vec3 renderBlizzard(vec3 dir) {
    vec3 moonDir = normalize(vec3(-0.22, 0.42, -0.88));
    float sunDot = max(0.0, dot(dir, moonDir));
    float elev = clamp(dir.y, -0.1, 1.0);

    // Lead-blue storm atmosphere
    vec3 horizonCol = vec3(0.70, 0.78, 0.88);
    vec3 zenithCol = vec3(0.18, 0.26, 0.40);
    vec3 col = mix(horizonCol, zenithCol, smoothstep(0.0, 0.72, elev));

    // Heavy fast rolling cloud ceiling
    float c1 = cloudPlane(dir, 1.5, vec2(uTime * 0.14, uTime * 0.05), 0.82);
    float c2 = cloudPlane(dir, 3.0, vec2(uTime * 0.26, uTime * 0.09), 0.68);
    vec3 cloudDark = vec3(0.16, 0.22, 0.32);
    vec3 cloudLit = vec3(0.76, 0.84, 0.94);
    col = mix(col, mix(cloudDark, cloudLit, 0.40 + 0.45 * c2 + pow(sunDot, 4.0) * 0.42), c1 * 0.78);

    // Pale veiled sun/moon diffusion
    col += vec3(0.82, 0.92, 1.0) * pow(sunDot, 12.0) * 0.55;
    col += vec3(0.95, 0.98, 1.0) * pow(sunDot, 90.0) * 0.40;

    // Whiteout blowing snow bank near the horizon
    float bank = smoothstep(0.32, -0.04, elev);
    float gust = fbm2(vec2(dir.x * 5.0 + uTime * 0.65, elev * 6.0));
    col = mix(col, vec3(0.80, 0.87, 0.95), bank * (0.55 + 0.35 * gust));

    return aces(col * 1.08);
}

vec3 renderMorningDawn(vec3 dir) {
    vec3 sunDir = normalize(vec3(0.06, 0.185, -0.98));
    float sunDot = max(0.0, dot(dir, sunDir));
    float elev = clamp(dir.y, -0.1, 1.0);

    // Physical Rayleigh-Mie sunrise gradient
    vec3 zenithCol = vec3(0.08, 0.22, 0.56);
    vec3 midBlue = vec3(0.28, 0.44, 0.74);
    vec3 peach = vec3(0.98, 0.60, 0.46);
    vec3 gold = vec3(1.0, 0.82, 0.48);

    vec3 col = mix(peach, midBlue, smoothstep(0.05, 0.38, elev));
    col = mix(col, zenithCol, smoothstep(0.34, 0.92, elev));
    // Warm golden horizon concentrated toward the sun azimuth
    float sunAz = pow(max(0.0, dot(normalize(vec3(dir.x, 0.0, dir.z)), normalize(vec3(sunDir.x, 0.0, sunDir.z)))), 2.5);
    col = mix(col, gold, exp(-elev * 7.5) * (0.45 + 0.55 * sunAz));

    // Crepuscular rays radiating behind clouds
    float ang = atan(dir.y - sunDir.y, dot(dir, normalize(cross(vec3(0.0, 1.0, 0.0), sunDir))));
    float rays = pow(0.5 + 0.5 * sin(ang * 14.0 + uTime * 0.04), 3.0)
               * (0.55 + 0.45 * cos(ang * 7.0 - uTime * 0.03));
    col += vec3(1.0, 0.78, 0.46) * rays * pow(sunDot, 5.0) * 0.42;

    // Bright solar corona + crisp sun disc
    col += vec3(1.0, 0.68, 0.34) * pow(sunDot, 12.0) * 0.78;
    col += vec3(1.0, 0.88, 0.64) * pow(sunDot, 90.0) * 1.15;
    col += vec3(1.0, 0.97, 0.90) * smoothstep(0.9986, 0.99945, sunDot) * 4.5;

    // Wispy golden-rimmed dawn clouds
    float c1 = cloudPlane(dir, 1.15, vec2(uTime * 0.008, -uTime * 0.004), 0.56);
    if (c1 > 0.01 && dir.y > 0.01) {
        vec3 shadowC = vec3(0.32, 0.28, 0.46);
        vec3 rimC = mix(vec3(1.0, 0.58, 0.42), vec3(1.0, 0.92, 0.64), pow(sunDot, 2.0));
        float silver = pow(sunDot, 6.0) * (1.0 - c1 * 0.6);
        vec3 cCol = mix(shadowC, rimC, smoothstep(0.0, 0.75, 0.35 + pow(sunDot, 1.8) * 0.85 - c1 * 0.35)) + vec3(1.0, 0.86, 0.62) * silver * 0.9;
        col = mix(col, cCol, c1 * smoothstep(0.0, 0.14, dir.y) * 0.78);
    }

    // Subtle fading morning stars near zenith
    col += starField(dir, 0.55, 0.38 * smoothstep(0.35, 0.85, elev));

    return aces(col * 1.02);
}

vec3 renderAurora(vec3 dir) {
    // Deep crisp arctic night sky
    vec3 horizonCol = vec3(0.04, 0.13, 0.18);
    vec3 zenithCol = vec3(0.012, 0.024, 0.068);
    vec3 col = mix(horizonCol, zenithCol, smoothstep(-0.02, 0.60, dir.y));
    col += starField(dir, 1.35, 1.25 * smoothstep(0.0, 0.22, dir.y));

    if (dir.y > 0.01) {
        // Multi-curtain raymarched-style aurora ribbons
        vec3 aur = vec3(0.0);
        for (int i = 0; i < 4; i++) {
            float fi = float(i);
            float h = 0.22 + fi * 0.11;
            vec2 p = dir.xz / (dir.y + 0.20 + fi * 0.04);
            float wave = sin(p.x * 1.15 + uTime * (0.20 + fi * 0.03) + fi * 1.8) * 0.65
                       + cos(p.x * 0.55 - p.y * 0.45 + uTime * 0.12) * 0.45;
            float ridge = abs(p.y + 1.35 - fi * 0.38 - wave);
            float curtain = exp(-ridge * (2.6 + fi * 0.35));
            // Fine vertical striations characteristic of real polar aurora
            float streaks = 0.45 + 0.55 * vnoise2(vec2(p.x * 7.5 + fi * 4.2 + uTime * 0.15, p.y * 1.2 + uTime * 0.06));
            float shimmer = 0.55 + 0.45 * sin(p.x * 11.0 + uTime * 0.65 + fi * 2.1);
            float alt = clamp((dir.y - 0.06) / 0.52, 0.0, 1.0);
            // Green-emerald base -> turquoise mid -> magenta/violet upper tips
            vec3 cLow = vec3(0.10, 0.96, 0.58);
            vec3 cMid = vec3(0.12, 0.78, 0.92);
            vec3 cTop = vec3(0.66, 0.20, 0.88);
            vec3 bandCol = mix(cLow, mix(cMid, cTop, smoothstep(0.40, 0.92, alt)), smoothstep(0.12, 0.62, alt));
            aur += bandCol * curtain * streaks * (0.65 + 0.35 * shimmer) * (0.52 - fi * 0.07);
        }
        col += aur * smoothstep(0.01, 0.18, dir.y) * smoothstep(0.95, 0.42, dir.y) * 1.25;
        // Soft polar bounce glow on lower sky
        col += vec3(0.05, 0.26, 0.22) * exp(-dir.y * 6.5) * 0.45;
    }

    return aces(col * 1.12);
}

vec3 renderBloodEclipse(vec3 dir) {
    vec3 sunDir = normalize(vec3(0.0, 0.36, -0.93));
    float sunDot = max(0.0, dot(dir, sunDir));
    float elev = clamp(dir.y, -0.1, 1.0);

    vec3 horizonCol = vec3(0.48, 0.055, 0.045);
    vec3 midCol = vec3(0.14, 0.022, 0.032);
    vec3 zenithCol = vec3(0.025, 0.008, 0.018);
    vec3 col = mix(horizonCol, midCol, smoothstep(0.0, 0.28, elev));
    col = mix(col, zenithCol, smoothstep(0.24, 0.78, elev));

    // Faint blood-lit stars visible during totality
    col += starField(dir, 0.85, 0.55 * smoothstep(0.18, 0.65, elev));

    // Eclipse geometry
    vec3 right = normalize(cross(vec3(0.0, 1.0, 0.0), sunDir));
    vec3 up = cross(sunDir, right);
    float fwd = dot(dir, sunDir);
    if (fwd > 0.0) {
        vec2 p = vec2(dot(dir, right), dot(dir, up)) / max(0.25, fwd);
        float r = length(p);
        float ang = atan(p.y, p.x);
        float moonR = 0.145;

        // Wide crimson atmospheric halo
        col += vec3(0.95, 0.12, 0.06) * exp(-r * 4.5) * 0.72;

        // Fiery turbulent coronal streamers
        float coronaNoise = fbm2(vec2(ang * 5.0 + uTime * 0.12, r * 8.0 - uTime * 0.35));
        float spikes = pow(0.5 + 0.5 * sin(ang * 9.0 + coronaNoise * 4.0), 2.5);
        float corona = exp(-(r - moonR) * 11.5) * (0.55 + 0.90 * coronaNoise + 0.55 * spikes);
        col += mix(vec3(0.95, 0.10, 0.04), vec3(1.0, 0.56, 0.18), exp(-(r - moonR) * 28.0)) * corona * 1.45;

        // Diamond-ring flare on the upper-left limb
        vec2 dPos = p - vec2(-moonR * 0.72, moonR * 0.70);
        float diamond = exp(-dot(dPos, dPos) * 480.0);
        col += vec3(1.0, 0.78, 0.45) * diamond * 4.2;

        // razor-hot solar edge + pitch-black lunar occlusion disc
        float rim = exp(-pow((r - moonR) * 72.0, 2.0));
        float occ = smoothstep(moonR * 0.95, moonR * 1.005, r);
        col = col * occ + vec3(1.0, 0.32, 0.10) * rim * 3.0;
    }

    // Torn ash clouds lit fiery crimson from below
    float c1 = cloudPlane(dir, 1.35, vec2(uTime * 0.018, uTime * 0.006), 0.58);
    vec3 cCol = mix(vec3(0.05, 0.01, 0.015), vec3(0.75, 0.10, 0.06), pow(sunDot, 2.2) * 0.9 + exp(-elev * 5.0) * 0.5);
    col = mix(col, cCol, c1 * smoothstep(0.0, 0.14, dir.y) * 0.62 * (1.0 - smoothstep(0.978, 0.992, sunDot) * 0.85));

    return aces(col * 1.15);
}

vec3 renderSakuraDawn(vec3 dir) {
    vec3 sunDir = normalize(vec3(-0.12, 0.24, -0.96));
    float sunDot = max(0.0, dot(dir, sunDir));
    float elev = clamp(dir.y, -0.1, 1.0);

    vec3 horizonCol = vec3(1.0, 0.78, 0.82);
    vec3 midCol = vec3(0.92, 0.66, 0.82);
    vec3 zenithCol = vec3(0.32, 0.44, 0.76);
    vec3 col = mix(horizonCol, midCol, smoothstep(0.04, 0.34, elev));
    col = mix(col, zenithCol, smoothstep(0.32, 0.92, elev));

    // Soft pastel sun & bloom
    col += vec3(1.0, 0.84, 0.78) * pow(sunDot, 8.0) * 0.65;
    col += vec3(1.0, 0.94, 0.88) * pow(sunDot, 85.0) * 0.95;
    col += vec3(1.0, 0.98, 0.94) * smoothstep(0.9984, 0.99935, sunDot) * 3.0;

    // Fluffy Shinkai-style rose-lit cumulus
    float c1 = cloudPlane(dir, 1.05, vec2(uTime * 0.008, uTime * 0.004), 0.60);
    if (c1 > 0.01 && dir.y > 0.01) {
        vec3 base = vec3(0.68, 0.56, 0.76);
        vec3 lit = mix(vec3(1.0, 0.82, 0.86), vec3(1.0, 0.96, 0.92), pow(sunDot, 2.0));
        col = mix(col, mix(base, lit, smoothstep(0.0, 0.75, 0.45 + pow(sunDot, 1.4) * 0.55 - c1 * 0.25)), c1 * smoothstep(0.0, 0.14, dir.y) * 0.80);
    }

    return aces(col * 1.02);
}

vec3 renderTokyoRain(vec3 dir) {
    float elev = clamp(dir.y, -0.1, 1.0);
    vec3 zenithCol = vec3(0.025, 0.028, 0.095);
    vec3 midCol = vec3(0.08, 0.06, 0.22);
    vec3 col = mix(midCol, zenithCol, smoothstep(0.06, 0.75, elev));

    // Dual-sided neon cityscape horizon bounce (cyan left, magenta right)
    float lr = smoothstep(-0.6, 0.6, dir.x);
    vec3 cityGlow = mix(vec3(0.10, 0.76, 0.96), vec3(0.95, 0.22, 0.74), lr);
    col += cityGlow * exp(-elev * 5.8) * 0.72;

    // Low wet storm clouds catching neon from below
    float c1 = cloudPlane(dir, 1.35, vec2(uTime * 0.045, uTime * 0.018), 0.74);
    vec3 cDark = vec3(0.04, 0.04, 0.12);
    vec3 cNeon = mix(cDark, cityGlow * 0.78, smoothstep(0.65, 0.0, elev) * 0.85 + 0.15);
    col = mix(col, cNeon, c1 * smoothstep(-0.01, 0.12, dir.y) * 0.84);

    // Subtle peeking stars above gaps
    col += starField(dir, 0.9, (1.0 - c1) * 0.65 * smoothstep(0.28, 0.75, elev));

    return aces(col * 1.15);
}

vec3 renderAmberSunset(vec3 dir) {
    vec3 sunDir = normalize(vec3(0.0, 0.115, -0.99));
    float sunDot = max(0.0, dot(dir, sunDir));
    float elev = clamp(dir.y, -0.1, 1.0);

    vec3 horizonCol = vec3(1.0, 0.42, 0.14);
    vec3 midCol = vec3(0.82, 0.30, 0.24);
    vec3 zenithCol = vec3(0.10, 0.10, 0.30);
    vec3 col = mix(horizonCol, midCol, smoothstep(0.04, 0.30, elev));
    col = mix(col, zenithCol, smoothstep(0.26, 0.84, elev));

    // Huge golden-crimson setting sun
    col += vec3(1.0, 0.50, 0.14) * pow(sunDot, 7.0) * 0.95;
    col += vec3(1.0, 0.80, 0.38) * pow(sunDot, 65.0) * 1.35;
    col += vec3(1.0, 0.94, 0.74) * smoothstep(0.9978, 0.9990, sunDot) * 4.5;

    // Dramatic dark sunset cloud decks with blazing gold edges
    float c1 = cloudPlane(dir, 1.25, vec2(uTime * 0.014, uTime * 0.004), 0.62);
    if (c1 > 0.01 && dir.y > 0.01) {
        vec3 darkC = vec3(0.20, 0.08, 0.12);
        vec3 goldEdge = vec3(1.0, 0.62, 0.22);
        float rim = (1.0 - c1 * 0.62) * (0.28 + 0.95 * pow(sunDot, 2.2));
        col = mix(col, mix(darkC, goldEdge, clamp(rim, 0.0, 1.0)), c1 * smoothstep(0.0, 0.12, dir.y) * 0.86);
    }

    return aces(col * 1.06);
}

vec3 renderSupernova(vec3 dir) {
    vec3 col = vec3(0.008, 0.006, 0.024);
    col += starField(dir, 1.4, 1.15);

    vec3 snDir = normalize(vec3(0.0, 0.38, -0.92));
    vec3 right = normalize(cross(vec3(0.0, 1.0, 0.0), snDir));
    vec3 up = cross(snDir, right);
    float fwd = dot(dir, snDir);
    if (fwd > -0.1) {
        vec2 p = vec2(dot(dir, right), dot(dir, up)) / max(0.28, fwd + 0.06);
        float r = length(p);
        float ang = atan(p.y, p.x);

        // Explosive expanding teal-violet nebula cloud
        float n = fbm2(vec2(ang * 3.0 + r * 2.5, r * 5.0 - uTime * 0.12));
        float shell = exp(-pow((r - 0.32) * 3.8, 2.0)) * (0.45 + 0.9 * n);
        float innerShell = exp(-pow((r - 0.16) * 8.5, 2.0)) * (0.6 + 0.7 * n);
        col += mix(vec3(0.10, 0.85, 0.95), vec3(0.88, 0.18, 0.92), smoothstep(0.25, 0.75, n)) * shell * 1.25;
        col += mix(vec3(1.0, 0.82, 0.35), vec3(0.35, 0.95, 1.0), smoothstep(0.1, 0.8, n)) * innerShell * 1.4;

        // Relativistic bipolar pulsar jets
        vec2 jp = vec2(p.x * 0.85 - p.y * 0.52, p.x * 0.52 + p.y * 0.85);
        float jet = exp(-abs(jp.x) * 28.0) * exp(-abs(jp.y) * 2.8) * (0.6 + 0.4 * sin(abs(jp.y) * 18.0 - uTime * 4.0));
        col += vec3(0.55, 0.90, 1.0) * jet * 1.85;

        // Blinding core + subtle diffraction spikes
        float core = exp(-r * 16.0);
        float spike = (exp(-abs(p.x) * 85.0) + exp(-abs(p.y) * 85.0)) * exp(-r * 4.5);
        col += vec3(1.0, 0.96, 0.92) * core * 3.6 + vec3(0.75, 0.92, 1.0) * spike * 0.85;
    }

    col = mix(vec3(0.06, 0.04, 0.12), col, smoothstep(-0.02, 0.18, dir.y));
    return aces(col * 1.12);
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
    // Keep hero sky phenomenon cleanly framed around the player's chosen horizon yaw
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

    // Seamless blend into the horizon / fog line below eye level
    if (any(isnan(col)) || any(isinf(col))) {
        col = uFogColor;
    }
    float horizonFade = smoothstep(-0.14, 0.06, rawDir.y);
    col = mix(uFogColor, col, smoothstep(-0.08, 0.08, rawDir.y));

    // Tiny anti-banding dither
    col += (hash12(gl_FragCoord.xy) - 0.5) * (1.0 / 255.0);

    float alpha = clamp(uStrength * (0.65 + 0.35 * horizonFade), 0.0, 1.0);
    fragColor = vec4(clamp(col, 0.0, 1.0), alpha);
}
