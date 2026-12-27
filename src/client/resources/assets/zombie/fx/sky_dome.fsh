#version 330 core

// ---------------------------------------------------------------------------
// Procedural realistic sky dome (fully replaces the vanilla sky).
// Analytic gradient sky + sun disc/halo + moon with phase shading + twinkling
// stars & Milky Way. No clouds of any kind: the dome is clear sky only.
// Drawn directly into the main framebuffer by the vanilla sky pass renderer
// (see AmbienceSkyPass.drawSky), before terrain, so world geometry depth-tests
// over it normally — nothing is composited on top of the finished frame.
// All colours come from per-mode palettes computed in Java; this shader only
// shades. Uniforms: sun/moon direction in world space, inverse view/proj.
// ---------------------------------------------------------------------------

uniform vec3 uSunDir;
uniform vec3 uMoonDir;
uniform mat4 uInvProj;
uniform mat4 uInvView;
uniform float uTime;

uniform vec3 uZenith;
uniform vec3 uMid;
uniform vec3 uHorizon;
uniform vec3 uSunColor;
uniform float uSunI;
uniform float uGlowI;
uniform float uStarI;
uniform float uMoonI;
uniform vec3 uHazeColor;
uniform float uHazeI;
uniform float uExposure;

in vec2 vUv;
out vec4 fragColor;

// ---- noise (stars / milky way / moon surface) -------------------------------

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
    float elev = uSunDir.y;
    float sdC = clamp(sd, 0.0, 1.0);
    float ext = smoothstep(-0.06, 0.22, elev);
    // Broad aureole depends on sd alone: integer powers as multiplies (identical result,
    // no pow) and no tangent frame needed.
    if (uGlowI > 0.001) {
        float sd2 = sdC * sdC;
        float aureole = sd2 * sd2 * sd2 * sd2 * sd2 * 0.16 + sd2 * sdC * 0.07;
        col += uSunColor * aureole * uGlowI * (0.30 + 0.70 * ext);
    }
    // Tangent frame, disc and corona rays only matter near the sun: below sd 0.95 the
    // corona is under 1e-4 and the disc is zero, so most sky pixels skip atan/cross/fbm.
    if (sd < 0.95) return col;
    // Tangent-plane coords around the sun (approx. radians from disc centre).
    vec3 upRef = abs(uSunDir.y) > 0.95 ? vec3(1.0, 0.0, 0.0) : vec3(0.0, 1.0, 0.0);
    vec3 t1 = normalize(cross(uSunDir, upRef));
    vec3 t2 = cross(uSunDir, t1);
    vec3 tang = dir - uSunDir * sd;
    vec2 sp = vec2(dot(tang, t1), dot(tang, t2)) / max(sd, 1e-4);
    float ang = atan(sp.y, sp.x);
    float r = length(sp);

    // Atmospheric refraction: a low sun's disc is squashed vertically.
    float horizonBand = exp(-max(elev, 0.0) * 7.0);
    vec2 rsp = vec2(sp.x, sp.y * (1.0 + 0.28 * horizonBand));
    float rr = length(rsp);

    // Living rim: slow heat shimmer wobbles the disc edge (near-disc only).
    float diaR = 0.0175;
    float shim = 0.0;
    if (rr < diaR * 2.5) {
        shim = (fbm3(sp * 190.0 + vec2(uTime * 0.31, -uTime * 0.23)) - 0.5) * 0.05;
    }
    float dia = 1.0 - smoothstep(diaR * 0.94, diaR * 1.03, rr + shim * diaR);

    // Limb darkening: disc centre brighter than the rim, like a real photosphere.
    float limb = clamp(1.0 - 0.62 * pow(clamp(rr / diaR, 0.0, 1.0), 1.6), 0.30, 1.0);

    // Extinction: low sun dimmer + redder, high sun white-hot.
    vec3 discCol = mix(uSunColor * vec3(1.05, 0.62, 0.38),
                       mix(uSunColor, vec3(1.0, 0.99, 0.96), 0.55), ext);
    col += discCol * dia * limb * uSunI * (0.46 + 0.40 * ext);

    // Animated corona rays (slow counter-rotation) + forward-scattering aureole.
    // Skipped entirely when the sun light is off (the pow/sin cost is what tanks FPS facing the sun).
    if (uGlowI > 0.001) {
        float rays = 0.78 + 0.22 * sin(ang * 7.0 + uTime * 0.12 + sin(ang * 3.0 - uTime * 0.07) * 1.25);
        rays *= 0.90 + 0.10 * sin(ang * 13.0 - uTime * 0.05);
        float corona = pow(sdC, 170.0) * rays;
        col += uSunColor * corona * 0.26 * uGlowI * (0.30 + 0.70 * ext);
    }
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
    if (uGlowI > 0.001 && dl > 1e-4 && sl2 > 1e-4) {
        float az = max(dot(d2 / dl, s2 / sl2), 0.0);
        float hb = 1.0 - abs(h);
        col += uSunColor * (az * az * az) * (hb * hb * hb * hb) * 0.10 * uGlowI;
    }

    // below-horizon falloff (seen only through voids / over the void edge)
    col = mix(col, uHazeColor * 0.8, smoothstep(0.0, -0.10, h));

    col = applySun(dir, col);
    col = applyStars(dir, col);
    col = applyMoon(dir, col);

    // aerial perspective: distant sky melts into the fog colour at the horizon
    float hzN = 1.0 - clamp(abs(h), 0.0, 1.0);
    float hz = hzN * hzN * hzN * hzN * hzN * uHazeI;
    col = mix(col, uHazeColor, clamp(hz, 0.0, 1.0) * smoothstep(-0.03, 0.05, h) * 0.88);

    fragColor = vec4(col * uExposure, 1.0);
}
