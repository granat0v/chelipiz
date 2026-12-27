#version 330 core

// Shapes of the world effects, computed from the quad UV (shape ids mirrored in WorldFx.java). Signed distances are
// anti-aliased with fwidth, so every shape stays crisp at any distance and soft at its edges; nothing is a texture.
//
// vParam carries three per-shape numbers (seed, light, progress...). The refraction pass (uRefract = 1) also gets a
// copy of the frame in uScene for bubbles and liquid-glass waves.
in vec4 vColor;
in vec2 vUv;
in vec3 vParam;
in vec3 vRel;
flat in int vShape;

uniform float uTime;
uniform int uAdditive;
uniform int uRefract;
uniform sampler2D uScene;
uniform vec2 uScreen;
uniform float uDaylight;

out vec4 fragColor;

const float PI = 3.14159265;
const float TAU = 6.2831853;

// ------------------------------------------------------------------ helpers

float aa(float d) {
    float w = max(fwidth(d), 1e-4);
    return clamp(0.5 - d / w, 0.0, 1.0);
}

float dot2(vec2 v) {
    return dot(v, v);
}

float hash1(float n) {
    return fract(sin(n * 12.9898 + 4.1414) * 43758.5453);
}

float hash2(vec2 p) {
    p = fract(p * vec2(123.34, 456.21));
    p += dot(p, p + 45.32);
    return fract(p.x * p.y);
}

float vnoise(vec2 p) {
    vec2 i = floor(p);
    vec2 f = fract(p);
    f = f * f * (3.0 - 2.0 * f);
    float a = hash2(i);
    float b = hash2(i + vec2(1.0, 0.0));
    float c = hash2(i + vec2(0.0, 1.0));
    float d = hash2(i + vec2(1.0, 1.0));
    return mix(mix(a, b, f.x), mix(c, d, f.x), f.y);
}

float fbm(vec2 p) {
    float v = 0.0;
    float amp = 0.5;
    for (int i = 0; i < 4; i++) {
        v += vnoise(p) * amp;
        p = p * 2.03 + vec2(17.1, 9.2);
        amp *= 0.5;
    }
    return v;
}

float sdSeg(vec2 p, vec2 a, vec2 b) {
    vec2 pa = p - a;
    vec2 ba = b - a;
    float h = clamp(dot(pa, ba) / dot(ba, ba), 0.0, 1.0);
    return length(pa - ba * h);
}

float sdEllipse(vec2 p, vec2 r) {
    // cheap approximation, good enough for soft shapes
    float k0 = length(p / r);
    float k1 = length(p / (r * r));
    return k0 * (k0 - 1.0) / max(k1, 1e-4);
}

float smin(float a, float b, float k) {
    float h = clamp(0.5 + 0.5 * (b - a) / k, 0.0, 1.0);
    return mix(b, a, h) - k * h * (1.0 - h);
}

float sdStar5(vec2 p, float r, float rf) {
    const vec2 k1 = vec2(0.809016994375, -0.587785252292);
    const vec2 k2 = vec2(-0.809016994375, -0.587785252292);
    p.x = abs(p.x);
    p -= 2.0 * max(dot(k1, p), 0.0) * k1;
    p -= 2.0 * max(dot(k2, p), 0.0) * k2;
    p.x = abs(p.x);
    p.y -= r;
    vec2 ba = rf * vec2(-k1.y, k1.x) - vec2(0.0, 1.0);
    float h = clamp(dot(p, ba) / dot(ba, ba), 0.0, r);
    return length(p - ba * h) * sign(p.y * ba.x - p.x * ba.y);
}

float sdHeart(vec2 p) {
    p.x = abs(p.x);
    if (p.y + p.x > 1.0) {
        return sqrt(dot2(p - vec2(0.25, 0.75))) - sqrt(2.0) / 4.0;
    }
    return sqrt(min(dot2(p - vec2(0.0, 1.0)), dot2(p - 0.5 * max(p.x + p.y, 0.0)))) * sign(p.x - p.y);
}

float sdSnow(vec2 p) {
    float r = length(p);
    float sector = PI / 3.0;
    float ang = atan(p.y, p.x);
    ang = mod(ang + sector * 0.5, sector) - sector * 0.5;
    vec2 q = vec2(cos(ang), abs(sin(ang))) * r;
    float d = sdSeg(q, vec2(0.0), vec2(0.84, 0.0)) - 0.06;
    d = min(d, sdSeg(q, vec2(0.46, 0.0), vec2(0.64, 0.18)) - 0.045);
    d = min(d, sdSeg(q, vec2(0.24, 0.0), vec2(0.36, 0.12)) - 0.04);
    d = min(d, r - 0.16);
    return d;
}

float sdLeafOld(vec2 p) {
    vec2 q = vec2(abs(p.x), p.y);
    return length(vec2(q.x + 0.6, q.y)) - 0.98;
}

// glow outside a signed distance, fading out before the quad border
// Smooth radial window: 1 in the middle, 0 with a flat slope at the quad's inscribed circle. Every soft falloff is
// multiplied by it, so no glow is ever cut by the edge of its quad.
float win(float r) {
    float k = clamp(1.0 - r * r, 0.0, 1.0);
    return k * k;
}

float halo(float d, float k, vec2 p) {
    float r = length(p);
    return exp(-max(d, 0.0) * k) * (1.0 - smoothstep(0.55, 1.0, r));
}

vec2 glassMarbleOffset(vec3 pFront, vec3 N1, float ior, float radPx, float gain) {
    // Two-surface solid sphere lens (air -> glass -> air) with smooth optical curvature.
    const vec3 I = vec3(0.0, 0.0, -1.0);
    vec3 d1 = refract(I, N1, 1.0 / ior);
    float chord = max(0.0, -2.0 * dot(pFront, d1));
    vec3 pBack = pFront + d1 * chord;
    vec3 N2 = -normalize(pBack);
    vec3 d2 = refract(d1, N2, ior);
    if (dot(d2, d2) < 1.0e-4) {
        d2 = reflect(d1, N2);
    }
    return ((pBack.xy - pFront.xy) * 0.45 + d2.xy * gain) * radPx;
}

vec3 sceneAt(vec2 offsetPx) {
    vec2 uv = (gl_FragCoord.xy + offsetPx) / uScreen;
    return texture(uScene, clamp(uv, vec2(0.001), vec2(0.999))).rgb;
}

vec3 sceneSoft(vec2 offsetPx, float blurPx, float ang) {
    // Rotated 5-tap optical bokeh sample so blocky scene textures refract smoothly like real glass.
    float c = cos(ang);
    float s = sin(ang);
    vec2 d1 = vec2(c, s) * blurPx;
    vec2 d2 = vec2(-s, c) * blurPx;
    vec3 acc = sceneAt(offsetPx) * 0.36;
    acc += sceneAt(offsetPx + d1) * 0.16;
    acc += sceneAt(offsetPx - d1) * 0.16;
    acc += sceneAt(offsetPx + d2) * 0.16;
    acc += sceneAt(offsetPx - d2) * 0.16;
    return acc;
}

// ------------------------------------------------------------------ leaves (autumn, sakura)

// colour work shared by the leaves: darker veins, a dry rim, the paler underside when the leaf turns over
vec3 leafTint(vec3 rgb, float vein, float rim, float seed) {
    rgb *= 1.0 - 0.28 * vein;
    vec3 dry = rgb * vec3(0.62, 0.48, 0.36);
    rgb = mix(rgb, dry, rim * (0.35 + 0.35 * hash1(seed * 3.1)));
    float side = vParam.z;
    rgb = mix(rgb * 0.82 + vec3(0.06), rgb, side);
    return rgb * vParam.x;
}

// Gently curls leaf/petal UVs to give flat quads genuine dried-leaf 3D curvature & ridge shading
vec2 curlLeaf(vec2 p, float seed, out float curlShade) {
    float amt = mix(0.14, 0.38, fract(seed * 0.731));
    float dir = (fract(seed * 0.419) > 0.5) ? 1.0 : -1.0;
    float bend = p.x * p.x * amt * dir;
    float twist = sin(p.y * 2.4 + seed * 3.1) * amt * 0.28;
    vec2 q = vec2(p.x + twist * p.y, p.y - bend);
    // Warm sunlit ridge along the raised curve vs soft cool crease in the curled trough
    curlShade = clamp(0.88 + 0.22 * (bend * 2.5 - p.x * amt * dir * 0.8), 0.68, 1.18);
    return q;
}

vec4 maple(vec2 p, vec3 rgb, float seed) {
    float curlShade;
    vec2 cp = curlLeaf(p, seed, curlShade);
    vec2 c = cp - vec2(0.0, 0.08);
    float a = atan(c.x, c.y);
    float r = length(c);
    // five pointed lobes, the two lower ones smaller, fine teeth along the rim
    float lobes = pow(0.5 + 0.5 * cos(5.0 * a), 1.7);
    float lower = 1.0 - 0.42 * smoothstep(1.7, 2.9, abs(a));
    float rr = (0.36 + 0.5 * lobes) * lower + 0.035 * pow(abs(cos(15.0 * a)), 4.0) - 0.07 * smoothstep(2.75, 3.14, abs(a));
    float d = (r - rr * 0.92) * 0.8;
    float stem = sdSeg(cp, vec2(0.0, -0.12), vec2(0.03, -0.96)) - 0.028;
    float alpha = max(aa(d), aa(stem));
    float vein = 0.0;
    for (int k = 0; k < 5; k++) {
        float ang = float(k - 2) * TAU / 5.0;
        vec2 dir = vec2(sin(ang), cos(ang));
        float along = dot(c, dir);
        float off = length(c - dir * along);
        vein = max(vein, (1.0 - smoothstep(0.0, 0.03, off)) * step(0.0, along) * (1.0 - smoothstep(0.55, 0.8, along)));
    }
    float rim = smoothstep(0.55, 1.0, r / max(rr, 0.05));
    return vec4(leafTint(rgb * curlShade * (0.9 + 0.2 * (1.0 - r)), vein, rim, seed), alpha);
}

vec4 oak(vec2 p, vec3 rgb, float seed) {
    float curlShade;
    vec2 cp = curlLeaf(p, seed, curlShade);
    vec2 q = vec2(cp.x / 0.56, (cp.y - 0.05) / 0.9);
    float a = atan(q.x, q.y);
    float r = length(q);
    float lobes = 0.86 + 0.14 * cos(a * 9.0 + 0.6) - 0.22 * smoothstep(2.4, 3.14, abs(a));
    float d = (r - lobes) * 0.55;
    float stem = sdSeg(cp, vec2(0.0, -0.78), vec2(0.0, -0.98)) - 0.03;
    float alpha = max(aa(d), aa(stem));
    float rib = (1.0 - smoothstep(0.0, 0.03, abs(cp.x))) * step(cp.y, 0.85);
    float side = (1.0 - smoothstep(0.0, 0.025, abs(fract((cp.y - abs(cp.x) * 0.8) * 3.5) - 0.5) - 0.46))
            * smoothstep(0.03, 0.1, abs(cp.x));
    float rim = smoothstep(0.6, 1.0, r / lobes);
    return vec4(leafTint(rgb * curlShade, max(rib, side * 0.6), rim, seed), alpha);
}

vec4 birch(vec2 p, vec3 rgb, float seed) {
    float curlShade;
    vec2 cp = curlLeaf(p, seed, curlShade);
    vec2 q = vec2(cp.x / 0.6, (cp.y + 0.05) / 0.86);
    float a = atan(q.x, q.y);
    float r = length(q);
    float tip = 1.0 + 0.18 * smoothstep(0.9, 0.0, abs(a));
    float teeth = 0.025 * abs(sin(a * 26.0));
    float d = (r - tip + teeth) * 0.55;
    float stem = sdSeg(cp, vec2(0.0, -0.75), vec2(-0.03, -0.98)) - 0.026;
    float alpha = max(aa(d), aa(stem));
    float rib = (1.0 - smoothstep(0.0, 0.028, abs(cp.x))) * step(cp.y, 0.9);
    float side = (1.0 - smoothstep(0.0, 0.022, abs(fract((cp.y - abs(cp.x) * 1.1) * 4.5) - 0.5) - 0.47))
            * smoothstep(0.03, 0.1, abs(cp.x));
    float rim = smoothstep(0.65, 1.0, r / tip);
    return vec4(leafTint(rgb * curlShade, max(rib, side * 0.5), rim, seed), alpha);
}

vec4 petal(vec2 p, vec3 rgb, float seed) {
    // Gently curled sakura petal: narrow rose base, silky wide middle, authentic V-notch tip
    float curlShade;
    vec2 cp = curlLeaf(p, seed, curlShade);
    vec2 q = cp - vec2(0.0, 0.05);
    float widen = mix(0.26, 0.68, smoothstep(-0.95, 0.35, q.y));
    float notch = (q.y - 0.56) - abs(q.x) * 0.95;
    float d = max(sdEllipse(vec2(q.x / widen * 0.62, q.y), vec2(0.62, 0.9)), notch * 0.85);
    float alpha = aa(d * 0.8);
    float base = smoothstep(-0.85, 0.55, q.y);
    vec3 col = mix(rgb * vec3(1.02, 0.72, 0.82), mix(rgb, vec3(1.0, 0.95, 0.97), 0.38), base);
    float veins = (1.0 - smoothstep(0.0, 0.022, abs(fract(atan(q.x, q.y + 1.1) * 7.0) - 0.5) - 0.47)) * base * 0.30;
    col *= (1.0 - 0.16 * veins) * curlShade;
    float side = vParam.z;
    col = mix(col * 0.88 + vec3(0.06), col, side);
    return vec4(col * vParam.x, alpha);
}

vec4 blossom(vec2 p, vec3 rgb, float seed) {
    float r = length(p);
    float a = atan(p.y, p.x) + seed * 6.0;
    float sector = TAU / 5.0;
    float a2 = mod(a + sector * 0.5, sector) - sector * 0.5;
    vec2 q = vec2(cos(a2), sin(a2)) * r;
    float body = sdEllipse(q - vec2(0.48, 0.0), vec2(0.46, 0.3));
    float notch = 0.06 - length(q - vec2(0.93, 0.0));
    float d = max(body, notch);
    float alpha = aa(d * 0.8);
    vec3 col = mix(vec3(1.0, 0.94, 0.96), rgb, smoothstep(0.1, 0.8, r));
    col *= 0.9 + 0.12 * (1.0 - abs(q.y) * 2.0);
    float centre = 1.0 - smoothstep(0.1, 0.16, r);
    float stamen = 0.0;
    for (int k = 0; k < 7; k++) {
        float ang = float(k) * TAU / 7.0 + seed;
        vec2 tip = vec2(cos(ang), sin(ang)) * 0.24;
        stamen = max(stamen, 1.0 - smoothstep(0.025, 0.045, length(p - tip)));
    }
    col = mix(col, vec3(0.86, 0.32, 0.45), centre * 0.8);
    col = mix(col, vec3(1.0, 0.86, 0.45), stamen);
    alpha = max(alpha, stamen);
    float side = vParam.z;
    col = mix(col * 0.88 + vec3(0.06), col, side);
    return vec4(col * vParam.x, alpha);
}

// ------------------------------------------------------------------ snow

// a random snowflake: dendrite arms with side branches, or a hexagonal plate; seed picks the design
vec4 flake(vec2 p, vec3 rgb, float seed) {
    float r = length(p);
    float sector = PI / 3.0;
    float ang = atan(p.y, p.x);
    ang = mod(ang + sector * 0.5, sector) - sector * 0.5;
    vec2 q = vec2(cos(ang), abs(sin(ang))) * r;
    float h0 = hash1(seed);
    float h1 = hash1(seed + 1.7);
    float h2 = hash1(seed + 3.3);
    float h3 = hash1(seed + 5.9);
    float th = mix(0.032, 0.062, h1);
    float d;
    if (h0 < 0.22) {
        // Type 1: Minecraft-authentic crisp pixel snow crystal (tiny soft voxel cluster)
        vec2 gp = floor(p * 3.5 + 0.5) / 3.5;
        float bx = max(abs(gp.x), abs(gp.y)) - mix(0.28, 0.44, h2);
        float cross = min(max(abs(gp.x) - 0.14, abs(gp.y) - 0.56), max(abs(gp.y) - 0.14, abs(gp.x) - 0.56));
        d = h1 > 0.45 ? bx : cross;
        float alpha = (1.0 - smoothstep(-0.08, 0.16, d)) * 0.90;
        vec3 col = rgb * (0.94 + 0.10 * (1.0 - r));
        return vec4(col * vParam.x, alpha);
    } else if (h0 < 0.40) {
        // Type 2: Hexagonal crystal plate with stepped inner ribs
        vec2 hq = abs(p);
        float hex = max(hq.x * 0.866 + hq.y * 0.5, hq.y) - mix(0.48, 0.72, h2);
        d = abs(hex) - th;
        d = min(d, sdSeg(q, vec2(0.0), vec2(mix(0.44, 0.68, h2), 0.0)) - th * 0.78);
        d = min(d, abs(max(hq.x * 0.866 + hq.y * 0.5, hq.y) - mix(0.20, 0.34, h3)) - th * 0.55);
    } else if (h0 < 0.58) {
        // Type 3: Delicate needle-fern star (long crisp rays, sparse side barbs)
        float len = mix(0.76, 0.96, h2);
        d = sdSeg(q, vec2(0.0), vec2(len, 0.0)) - th * 0.62;
        vec2 b1 = vec2(len * 0.52, 0.0);
        vec2 b2 = vec2(len * 0.76, 0.0);
        d = min(d, sdSeg(q, b1, b1 + vec2(0.5, 0.866) * len * 0.30) - th * 0.48);
        d = min(d, sdSeg(q, b2, b2 + vec2(0.5, 0.866) * len * 0.18) - th * 0.42);
        d = min(d, r - 0.10);
    } else if (h0 < 0.76) {
        // Type 4: Broad sector diamond plate (ornate floral arms)
        vec2 dp = vec2(q.x - 0.44, q.y * 1.45);
        float diamond = (abs(dp.x) + abs(dp.y)) - mix(0.24, 0.34, h2);
        d = min(sdSeg(q, vec2(0.0), vec2(0.72, 0.0)) - th * 0.8, abs(diamond) - th * 0.65);
        d = min(d, length(q - vec2(0.76, 0.0)) - th * 1.5);
        d = min(d, r - 0.18);
    } else if (h0 < 0.88) {
        // Type 5: Classic stellar dendrite with asymmetric organic side branches
        float len = mix(0.70, 0.92, h2);
        d = sdSeg(q, vec2(0.0), vec2(len, 0.0)) - th;
        int branches = 2 + int(h3 * 2.99);
        for (int i = 0; i < 4; i++) {
            if (i >= branches) {
                break;
            }
            float t = mix(0.24, 0.76, (float(i) + 0.5) / float(branches)) * len + (hash1(seed + float(i) * 9.1) - 0.5) * 0.06;
            float bl = mix(0.14, 0.36, hash1(seed + float(i) * 4.7)) * (1.08 - t / len * 0.58);
            vec2 a = vec2(t, 0.0);
            d = min(d, sdSeg(q, a, a + vec2(0.5, 0.866) * bl) - th * 0.72);
        }
        d = min(d, r - mix(0.09, 0.16, h1));
    } else {
        // Type 6: Soft fluffy snow-puff / graupel crystal for layered blizzard depth
        float n = (vnoise(p * 4.5 + seed * 12.0) - 0.5) * 0.18;
        float puff = r + n - mix(0.32, 0.52, h2);
        float alpha = (1.0 - smoothstep(-0.18, 0.25, puff)) * 0.82;
        vec3 col = rgb * (0.88 + 0.16 * (1.0 - r));
        return vec4(col * vParam.x, alpha);
    }
    float alpha = aa(d) + halo(d, 10.0, p) * 0.30;
    vec3 col = rgb * (0.90 + 0.15 * (1.0 - r));
    return vec4(col * vParam.x, alpha);
}

vec4 snowball(vec2 p, vec3 rgb, float seed) {
    float ang = atan(p.y, p.x);
    float r = length(p);
    float rough = (vnoise(vec2(ang * 2.2 + seed * 11.0, seed * 3.0)) - 0.5) * 0.18;
    float d = r + rough - 0.82;
    float alpha = aa(d);
    float z = sqrt(max(0.0, 1.0 - r * r / 0.7));
    vec3 n = normalize(vec3(p, z * 1.2));
    float diff = max(dot(n, normalize(vec3(-0.4, 0.7, 0.6))), 0.0);
    float grain = vnoise(p * 9.0 + seed * 20.0);
    vec3 col = rgb * (0.62 + 0.42 * diff) * (0.94 + 0.08 * grain);
    col += vec3(0.05, 0.07, 0.1) * (1.0 - z);
    return vec4(col * vParam.x, alpha);
}

// ------------------------------------------------------------------ others

vec4 footprint(vec2 p, vec3 rgb) {
    // Minecraft-authentic crisp square voxel footprint with slight beveled edge
    vec2 ad = abs(p) - vec2(0.42, 0.54);
    float d = length(max(ad, 0.0)) + min(max(ad.x, ad.y), 0.0) - 0.05;
    float ridges = 0.86 + 0.14 * step(0.5, fract((p.x + p.y) * 4.0));
    float inner = aa(d) * ridges * 0.76;
    float line = aa(abs(d + 0.025) - 0.036);
    float alpha = max(inner, line) + halo(d, 9.0, p) * 0.42;
    return vec4(mix(rgb, vec3(1.0), line * 0.35), alpha);
}

vec2 rotate2(vec2 p) {
    const float c = 0.866;
    const float s = 0.5;
    return vec2(c * p.x + s * p.y, -s * p.x + c * p.y);
}

vec4 note(vec2 p, vec3 rgb, int type) {
    float d;
    if (type == 1) {
        // two beamed eighths
        float h1 = sdEllipse(rotate2(p - vec2(-0.42, -0.5)), vec2(0.22, 0.15));
        float h2 = sdEllipse(rotate2(p - vec2(0.38, -0.36)), vec2(0.22, 0.15));
        float s1 = sdSeg(p, vec2(-0.23, -0.47), vec2(-0.23, 0.55)) - 0.045;
        float s2 = sdSeg(p, vec2(0.57, -0.33), vec2(0.57, 0.69)) - 0.045;
        float beam = sdSeg(p, vec2(-0.23, 0.55), vec2(0.57, 0.69)) - 0.09;
        d = min(min(min(h1, h2), min(s1, s2)), beam);
    } else {
        float head = sdEllipse(rotate2(p - vec2(-0.14, -0.48)), vec2(0.26, 0.18));
        float stem = sdSeg(p, vec2(0.08, -0.45), vec2(0.08, 0.72)) - 0.05;
        d = min(head, stem);
        if (type == 0) {
            vec2 f = p - vec2(0.08, 0.72);
            float flag = abs(length(f - vec2(0.3, -0.18)) - 0.3) - 0.05;
            flag = max(flag, -f.x);
            flag = max(flag, f.y - 0.02);
            flag = max(flag, -0.55 - f.y);
            d = min(d, flag);
        }
    }
    float alpha = aa(d) + halo(d, 8.0, p) * 0.45;
    return vec4(mix(rgb, vec3(1.0), aa(d + 0.06) * 0.25), alpha);
}

vec4 edgeFace(vec3 rgb, int style) {
    vec2 size = max(vParam.xy, vec2(1e-4));
    float lw = max(vParam.z, 1e-4);
    vec2 uv = vUv;
    float e = min(min(uv.x, size.x - uv.x), min(uv.y, size.y - uv.y));
    float w = max(fwidth(e), 1e-5);
    float core = 1.0 - smoothstep(lw * 0.5, lw * 0.5 + w * 1.2, e);
    float glow = exp(-e / (lw * 2.6)) * 0.6;
    float a = max(core, glow);
    vec3 col = mix(rgb, vec3(1.0), core * 0.35);
    if (style == 0) {
        return vec4(col, a);
    }
    vec2 q = uv / max(size.x, size.y);
    float t = uTime;
    vec3 fill;
    float fa;
    if (style == 1) {
        // space: drifting nebula and twinkling stars
        float n = fbm(q * 3.0 + vec2(t * 0.05, -t * 0.03));
        float n2 = fbm(q * 6.0 - vec2(t * 0.04, t * 0.06) + n);
        vec3 deep = vec3(0.02, 0.01, 0.06);
        vec3 neb = mix(rgb * 0.7, vec3(0.55, 0.2, 0.85), n2);
        fill = mix(deep, neb, smoothstep(0.35, 0.85, n) * 0.9);
        vec2 cell = floor(q * 26.0);
        float star = step(0.93, hash2(cell));
        float tw = 0.5 + 0.5 * sin(t * (2.0 + hash2(cell + 3.1) * 4.0) + hash2(cell) * 40.0);
        float sd = length(fract(q * 26.0) - 0.5 - (vec2(hash2(cell + 1.3), hash2(cell + 7.7)) - 0.5) * 0.6);
        fill += vec3(1.0) * star * tw * (1.0 - smoothstep(0.0, 0.12, sd));
        fa = 0.9;
    } else if (style == 2) {
        // aurora: soft curtains of light flowing across the face
        float flow = fbm(vec2(q.x * 2.0 + t * 0.12, q.y * 0.6));
        float band = 0.0;
        for (int k = 0; k < 3; k++) {
            float y = 0.25 + 0.25 * float(k) + (flow - 0.5) * 0.5 + 0.08 * sin(q.x * 5.0 + t * 0.7 + float(k) * 2.0);
            band += exp(-pow((q.y - y) * 9.0, 2.0)) * (0.6 + 0.4 * sin(q.x * 18.0 + t * 1.3 + float(k)));
        }
        vec3 c1 = rgb;
        vec3 c2 = vec3(0.35, 1.0, 0.75);
        fill = mix(vec3(0.01, 0.03, 0.05), mix(c1, c2, q.y), clamp(band, 0.0, 1.0));
        fa = 0.35 + 0.55 * clamp(band, 0.0, 1.0);
    } else {
        // hologram: a fine grid, a scan line sweeping up, a little flicker
        vec2 g = abs(fract(uv * 8.0) - 0.5);
        float grid = smoothstep(0.44, 0.5, max(g.x, g.y));
        float scan = exp(-pow((fract(uv.y / size.y - t * 0.35) - 0.5) * 14.0, 2.0));
        float flicker = 0.92 + 0.08 * sin(t * 37.0 + uv.y * 40.0);
        fill = rgb * (0.15 + grid * 0.5 + scan * 0.9) * flicker;
        fa = 0.18 + grid * 0.35 + scan * 0.5;
    }
    col = mix(fill, col, a);
    return vec4(col, max(a, fa));
}

// ------------------------------------------------------------------ main

void main() {
    vec2 uv = vUv;
    vec2 p = uv * 2.0 - 1.0;
    float a = 1.0;
    vec3 rgb = vColor.rgb;
    int shape = vShape;
    float seed = vParam.y;
    float t = uTime;

    if (shape == 1) {
        float d = length(p);
        a = (exp(-d * d * 4.2) + exp(-d * d * 30.0) * 0.35) * win(d);
    } else if (shape == 2) {
        a = pow(sin(PI * clamp(uv.y, 0.0, 1.0)), 1.6);
    } else if (shape == 3) {
        float d = sdStar5(p * vec2(1.0, -1.0) + vec2(0.0, 0.08), 0.82, 0.45);
        a = aa(d) + halo(d, 7.0, p) * 0.45;
    } else if (shape == 4) {
        vec2 q = p * 1.22 + vec2(0.0, 0.62);
        float d = sdHeart(q) / 1.22;
        a = aa(d) + halo(d, 8.0, p) * 0.4;
    } else if (shape == 5) {
        float d = sdSnow(p);
        a = aa(d) + halo(d, 9.0, p) * 0.35;
    } else if (shape == 6) {
        float d = sdLeafOld(p * 1.05);
        float stem = sdSeg(p, vec2(0.0, -0.95), vec2(0.0, -0.6)) - 0.035;
        a = max(aa(d), aa(stem));
        float rib = (1.0 - smoothstep(0.0, 0.05, abs(p.x))) * step(p.y, 0.7);
        rgb *= 1.0 - 0.32 * rib;
    } else if (shape == 7) {
        vec2 q = vec2(p.x, p.y * 3.2);
        float d2 = dot(q, q);
        a = exp(-d2 * 3.2) + exp(-d2 * 14.0) * 0.6;
        a *= win(length(p));
    } else if (shape == 8) {
        float d = length(p) - 0.8;
        a = aa(d) + halo(d, 9.0, p) * 0.35;
    } else if (shape == 9) {
        float d = abs(length(p) - 0.74) - 0.06;
        a = aa(d) + halo(d, 11.0, p) * 0.55;
    } else if (shape == 10) {
        float v = abs(uv.y - 0.5) * 2.0;
        a = (exp(-v * v * 5.0) * 0.75 + exp(-v * v * 40.0) * 0.6) * win(v);
    } else if (shape == 11) {
        float d = (abs(p.x) + abs(p.y) * 0.72 - 0.78) * 0.7;
        a = aa(d) + halo(d, 10.0, p) * 0.4;
    } else if (shape == 12) {
        float e = min(min(uv.x, 1.0 - uv.x), min(uv.y, 1.0 - uv.y));
        a = mix(1.0, 0.28, smoothstep(0.0, 0.35, e));
    } else if (shape >= 13 && shape <= 16) {
        vec4 r = edgeFace(rgb, shape - 13);
        rgb = r.rgb;
        a = r.a;
    } else if (shape == 17) {
        // Atmospheric 3D liquid-glass bubble / soft optical orb (zero harsh dark 2D outlines, zero pixel-hash noise):
        // gently breathing organic contour, two-surface spherical lens refraction with silky rotated bokeh,
        // subtle pearlescent dispersion, real blurred scene reflection, warm backlit inner glow, soft curved sky
        // sheen and distance-aware atmospheric feathering so orbs blend into the world like cinema macro glass.
        float r = length(p);
        // Compute screen-space derivatives before any discard so AA & bokeh scale stay uniform across edges
        float duv = max(length(vec2(dFdx(uv.x), dFdy(uv.x))), length(vec2(dFdx(uv.y), dFdy(uv.y))));
        float radPx = clamp(0.5 / max(duv, 1.0e-4), 2.0, 220.0);
        if (r > 1.0) {
            discard;
        }
        float pop = clamp(vParam.x, 0.0, 1.0);
        float ang = atan(p.y, p.x);
        float wobble = 1.0
                + 0.024 * sin(ang * 2.0 + t * 1.35 + seed * 13.7)
                + 0.015 * cos(ang * 3.0 - t * 1.85 + seed * 7.1);
        float radScale = 0.895 * wobble * (1.0 - pop * 0.14);
        vec2 sp = p / radScale;
        float r2 = dot(sp, sp);
        float sr = sqrt(r2);

        float depthFade = mix(0.52, 1.0, smoothstep(6.0, 34.0, radPx));

        // Soft optical feather around the orb (kills hard 2D sticker cut-out) + subtle outer aura inside quad
        float edgePx = clamp(1.7 / radPx, 0.018, 0.09);
        float bodyMask = 1.0 - smoothstep(1.0 - edgePx * 1.9, 1.0 + edgePx * 0.9, sr);
        float aura = exp(-max(sr - 0.94, 0.0) * 14.0) * (1.0 - smoothstep(0.86, 1.0, r));
        if (bodyMask <= 0.001 && aura <= 0.002) {
            discard;
        }

        // Gently perturbed 3D normal so highlights and reflections flow across the surface
        float z = sqrt(max(0.0, 1.0 - min(r2, 1.0)));
        float nw1 = sin(sp.x * 2.6 + t * 1.1 + seed * 9.3) * cos(sp.y * 2.3 - t * 0.9 + seed * 5.7);
        float nw2 = cos(sp.x * 2.1 - t * 0.85 + seed * 11.1) * sin(sp.y * 2.9 + t * 1.2 + seed * 4.3);
        vec3 N = normalize(vec3(sp + vec2(nw1, nw2) * (0.045 * z), max(z, 0.001)));
        vec3 pFront = vec3(sp, z);

        // Two-surface lens refraction with soft bokeh (silky macro glass, zero harsh RGB pixel mosaic)
        const float lensGain = 1.45;
        vec2 offR = glassMarbleOffset(pFront, N, 1.385, radPx, lensGain);
        vec2 offG = glassMarbleOffset(pFront, N, 1.420, radPx, lensGain);
        vec2 offB = glassMarbleOffset(pFront, N, 1.460, radPx, lensGain);
        float blurPx = clamp(radPx * 0.055, 1.0, 4.4);
        float tapAng = seed * 6.283 + 0.785;

        // Soft pearlescent glass tint blending a gentle whisper of theme hue with clean airy opal
        vec3 themeWhisper = mix(vec3(0.92, 0.97, 1.0), rgb, 0.24);
        float opalPhase = (1.0 - z) * 0.95 + dot(sp, vec2(0.45, -0.55)) * 0.4 + t * 0.16 + seed * 0.73;
        vec3 opal = mix(vec3(0.90, 0.96, 1.0), 0.58 + 0.42 * cos(TAU * (opalPhase + vec3(0.0, 0.28, 0.58))), 0.42);
        vec3 glassTone = mix(opal, themeWhisper, 0.35);

        vec3 back;
        vec3 reflWorld;
        if (uRefract == 1) {
            vec3 gSample = sceneSoft(offG, blurPx, tapAng);
            // Smooth chromatic split blended gently so the heart stays pure and edges shimmer like crystal
            float dispW = smoothstep(0.28, 0.92, sr) * 0.72;
            vec2 oR = mix(offG, offR, dispW);
            vec2 oB = mix(offG, offB, dispW);
            back = vec3(
                mix(gSample.r, sceneSoft(oR, blurPx * 1.05, tapAng + 0.35).r, 0.85),
                gSample.g,
                mix(gSample.b, sceneSoft(oB, blurPx * 1.05, tapAng - 0.35).b, 0.85)
            );
            // Airy translucent lift (no dark heavy bowl, feels light, luminous and atmospheric)
            back = mix(back, back * mix(vec3(1.0), glassTone, 0.22) + glassTone * 0.045, 0.55 + 0.35 * (1.0 - z));
            // Real world reflection softly sampled along view reflection vector (never a fake black circle)
            vec3 V0 = vec3(0.0, 0.0, 1.0);
            vec3 R0 = reflect(-V0, N);
            vec2 reflOff = R0.xy * radPx * 0.62;
            reflWorld = mix(sceneSoft(reflOff, blurPx * 1.9, tapAng + 1.1), vec3(0.94, 0.98, 1.0), 0.32 + 0.18 * max(R0.y, 0.0));
        } else {
            back = glassTone * (0.20 + 0.16 * z);
            reflWorld = mix(glassTone, vec3(0.96, 0.99, 1.0), 0.45);
        }

        // Velvety airy Fresnel — light, seamless, luminous on both dark forests and bright skies
        vec3 V = vec3(0.0, 0.0, 1.0);
        float fres = pow(1.0 - z, 2.95);
        vec3 rimTint = mix(reflWorld, glassTone * 1.08, 0.42);
        vec3 col = mix(back, rimTint, fres * 0.62);

        // Warm-pearlescent subsurface backlit glow inside the lower hemisphere (gives lush 3D volume)
        float innerGlow = exp(-dot2((sp - vec2(0.18 + nw1 * 0.08, -0.36 + nw2 * 0.06)) * vec2(1.45, 1.85))) * (0.35 + 0.65 * z);
        float crescent = exp(-pow((sr - 0.78) * 7.5, 2.0)) * smoothstep(-0.25, 0.85, -N.y * 0.85 + N.x * 0.28);
        col += mix(vec3(1.0, 0.98, 0.95), glassTone, 0.55) * (innerGlow * 0.16 + crescent * 0.20);

        // Delicate curved sky reflection ribbon on upper-left curvature + soft airy key sparkle (no fat sticker dot)
        float skyArc = exp(-pow((sr - 0.74) * 10.5, 2.0))
                * smoothstep(-0.08, 0.62, -N.x * 0.75 + N.y * 0.66)
                * smoothstep(0.06, 0.45, z);
        vec3 L1 = normalize(vec3(-0.48, 0.64, 0.60));
        vec3 H1 = normalize(L1 + V);
        float ndh1 = max(dot(N, H1), 0.0);
        float glintCore = pow(ndh1, 140.0) * 0.78;
        float glintHalo = pow(ndh1, 18.0) * 0.11;
        col += mix(vec3(0.98, 0.99, 1.0), opal, 0.25) * (skyArc * 0.28 + glintCore + glintHalo);

        // Whisper-soft luminous outer halo hugging the glass (zero hard dark contour)
        float softLip = exp(-pow((sr - 0.955) * 18.0, 2.0)) * 0.24;
        col += mix(vec3(0.96, 0.99, 1.0), opal, 0.45) * softLip;
        vec3 auraCol = mix(glassTone, vec3(0.95, 0.99, 1.0), 0.35);

        float bodyAlpha = bodyMask * (uRefract == 1 ? mix(0.66, 0.92, fres * 0.85 + 0.15) : clamp(0.14 + fres * 0.58 + glintCore * 0.65, 0.0, 0.92));
        float auraAlpha = aura * (0.14 + 0.06 * sin(t * 1.4 + seed * 8.0));
        float outA = (bodyAlpha + auraAlpha * (1.0 - bodyMask * 0.7)) * depthFade;
        rgb = mix(auraCol, col, clamp(bodyMask * 1.05, 0.0, 1.0));
        a = outA;
        if (pop > 0.0) {
            a *= (1.0 - pop) * (1.0 - pop);
        }
    } else if (shape == 41) {
        // 3D rain capsule body: real 3D geometry (a tapered teardrop) with baked sun shading in rgb. The UV runs
        // around the axis (u) and along it (v). Smooth the slice edges so the sides quads blend into one capsule
        // with no seams, then bend the light behind it and add a rim and a glint.
        float u = uv.x;
        float v = uv.y;
        float edge = smoothstep(0.0, 0.09, min(u, 1.0 - u));
        float px = max(fwidth(u) * uScreen.x, 1.0);
        vec2 off = vec2((u - 0.5) * px * 1.7, (v - 0.5) * px * 0.45);
        vec3 back = uRefract == 1 ? sceneAt(off) : rgb * 0.2;
        vec3 col = mix(back * vec3(0.82, 0.9, 1.0), rgb, 0.5);
        // a cool rim where the surface curves away, and a travelling glint near the bead
        float rim = pow(1.0 - abs(u - 0.5) * 2.0, 4.0);
        col += vec3(0.6, 0.8, 1.0) * rim * 0.35;
        float glint = exp(-dot2(vec2((u - 0.3) * 9.0, (v - 0.78) * 18.0)));
        col += vec3(1.0) * glint * 0.5;
        a = edge * (uRefract == 1 ? 0.92 : 0.5);
        rgb = col;
    } else if (shape == 43) {
        // true 3D bubble: a real sphere mesh with baked sun shading (rgb). The normal is reconstructed from the UV
        // (the sphere is built on world axes). Refract the scene through the volume, with a thin-film rim at the
        // equator (where the surface is edge-on to the view), an internal caustic and a glint. Pops expand and fade.
        float u = uv.x;
        float v = uv.y;
        float aa_ = u * 6.2831853;
        float bb_ = v * 3.1415927;
        float nx = sin(bb_) * cos(aa_);
        float ny = cos(bb_);
        float nz = sin(bb_) * sin(aa_);
        float pop = vParam.x;
        float seam = smoothstep(0.0, 0.07, min(u, 1.0 - u));
        float px = max(fwidth(u) * uScreen.x, 1.0);
        vec2 off = vec2(nx, nz) * px * 0.55;
        vec3 back = uRefract == 1 ? sceneAt(off) : rgb * 0.2;
        float rim = pow(1.0 - abs(ny), 3.0);
        vec3 film = 0.5 + 0.5 * cos(TAU * (rim * 1.5 + seed + vec3(0.0, 0.33, 0.67)) + t * 0.6);
        vec3 col = mix(back, film * mix(vec3(1.0), rgb, 0.35), rim * 0.7);
        float caust = exp(-pow((abs(ny) - 0.55) * 5.0, 2.0)) * (0.5 + 0.5 * sin(t * 2.0 + seed * 8.0));
        col += vec3(0.7, 0.85, 1.0) * caust * 0.4;
        float glint = exp(-dot2(vec2((u - 0.35) * 7.0, (v - 0.62) * 12.0)));
        col += vec3(1.0) * glint * 0.6;
        a = seam * (0.22 + rim * 0.78) * (1.0 - pop) * (uRefract == 1 ? 1.0 : 0.8);
        rgb = col;
    } else if (shape == 42) {
        // water bead at the end of a rain streak: a small sphere that refracts the scene behind it
        float r = length(p);
        float edge = aa(r - 0.95);
        float z = sqrt(max(0.0, 1.0 - r * r));
        float px = max(fwidth(uv.x) * uScreen.x, 1.0);
        vec2 off = p * (1.0 - z) * px * 0.45;
        vec3 back = uRefract == 1 ? sceneAt(off) : rgb * 0.3;
        vec3 col = back * vec3(0.82, 0.9, 1.0);
        float rim = pow(1.0 - z, 2.0);
        col = mix(col, vec3(0.62, 0.82, 1.0), rim * 0.55);
        float spot = exp(-dot2((p - vec2(-0.3, 0.4)) * vec2(4.0, 5.0)));
        col += vec3(1.0) * spot * 0.85;
        a = edge * (uRefract == 1 ? 1.0 : rim * 0.7 + spot * 0.5);
        rgb = col;
    } else if (shape == 18) {
        // Realistic flame tongue: varied silhouette per seed (vParam.y) and width style (vParam.z: narrow lick .. broad campfire puff),
        // multi-octave turbulent sway, detached licking tip wisp, and physically inspired blackbody colour ramp.
        float styleK = clamp(vParam.z, 0.35, 1.8);
        vec2 q = vec2((uv.x - 0.5) * 2.0, uv.y);
        float speed = 2.0 + hash1(seed * 7.3) * 1.9;
        float sway = (fbm(vec2(seed * 19.1, q.y * 2.1 - t * speed)) - 0.5) * (0.45 + 0.35 * q.y) * q.y;
        float warp = (vnoise(vec2(q.x * 3.8 + seed * 11.0, q.y * 4.5 - t * (speed * 1.55))) - 0.5) * 0.42;
        float detail = (fbm(vec2(q.x * 5.2 - seed * 5.7, q.y * 6.2 - t * (speed * 1.9))) - 0.5) * 0.48;
        float curve = mix(0.92, 0.04, pow(clamp(q.y, 0.0, 1.0), mix(0.55, 1.15, clamp(styleK * 0.55, 0.0, 1.0))));
        float bulge = 1.0 + 0.25 * sin(q.y * 3.4 + seed * 6.0) * (1.0 - q.y);
        float w = max(curve * bulge * (0.72 + 0.28 * styleK), 0.03);
        float d = abs(q.x + sway + warp * q.y) / w;
        float edge = 1.0 - smoothstep(0.32, 1.0, d + detail * 0.65);
        float baseSoft = smoothstep(0.0, 0.14, uv.y);
        float tipCut = 1.0 - smoothstep(0.55, 1.0, q.y + detail * 0.52);
        // Detached curling tip wisp on taller tongues
        float wisp = exp(-dot2(vec2((q.x + sway * 1.35) * 3.2, (q.y - 0.84 - 0.08 * sin(t * 4.0 + seed * 13.0)) * 5.5)))
                * smoothstep(0.45, 0.85, hash1(seed * 31.7 + floor(t * 3.5)));
        float body = clamp(edge * baseSoft * tipCut + wisp * 0.45, 0.0, 1.0);
        float heat = clamp(body * (1.08 - q.y * 0.88) + smoothstep(0.55, 0.0, length(vec2(q.x * 1.2, (q.y - 0.16) * 2.2))) * 0.35, 0.0, 1.0);
        vec3 deep = rgb * vec3(0.38, 0.12, 0.06);
        vec3 mid = rgb * 1.05;
        vec3 hot = mix(rgb, vec3(1.0, 0.92, 0.56), 0.68);
        vec3 core = mix(rgb, vec3(1.0, 0.98, 0.90), 0.90);
        vec3 col = mix(deep, mid, smoothstep(0.05, 0.38, heat));
        col = mix(col, hot, smoothstep(0.38, 0.72, heat));
        col = mix(col, core, smoothstep(0.72, 0.98, heat));
        rgb = col;
        a = body * vParam.x * (0.85 + 0.15 * sin(t * 9.0 + seed * 29.0));
    } else if (shape == 19) {
        // glitch hole: a jagged opening into a tunnel of rings, torn by sliding scanline blocks and colour split
        float slice = floor((p.y + 1.0) * 10.0);
        float tick = floor(t * 12.0 + seed * 7.0);
        float jitter = step(0.78, hash2(vec2(slice, tick))) * (hash2(vec2(slice + 3.0, tick)) - 0.5) * 0.35;
        vec2 q = p + vec2(jitter, 0.0);
        float ang = atan(q.y, q.x);
        float rimR = 0.78 + (floor(vnoise(vec2(ang * 2.5 + seed * 9.0, seed)) * 5.0) / 5.0 - 0.5) * 0.18;
        float r = length(q) / rimR;
        float open = aa(r - 1.0);
        vec3 col = vec3(0.0);
        for (int k = 0; k < 3; k++) {
            float rk = length(q + vec2(float(k - 1) * 0.035, 0.0)) / rimR;
            float tunnel = fract(0.35 / max(rk, 0.04) - t * 0.9);
            float ringk = (1.0 - smoothstep(0.0, 0.12, abs(tunnel - 0.5) - 0.38)) * smoothstep(0.02, 0.5, rk);
            col[k] = ringk * (0.25 + 0.75 * rk);
        }
        col *= mix(rgb, vec3(1.0), 0.3);
        float noiseBlock = step(0.9, hash2(vec2(floor(q.x * 8.0), floor(q.y * 8.0) + tick)));
        col += vec3(0.8, 0.2, 1.0) * noiseBlock * 0.4 * open;
        float rimGlow = exp(-abs(r - 1.0) * 14.0);
        col = mix(col, rgb * 1.2 + 0.1, rimGlow * 0.8);
        rgb = col;
        a = max(open * 0.96, rimGlow * 0.9) * vParam.x;
    } else if (shape == 20) {
        vec4 r = note(p, rgb, int(vParam.x + 0.5));
        rgb = r.rgb;
        a = r.a;
    } else if (shape == 21) {
        if (vParam.x > 0.5) {
            // a radiant cross, the long arm down
            float d = min(max(abs(p.x) - 0.11, abs(p.y + 0.1) - 0.78), max(abs(p.y - 0.25) - 0.11, abs(p.x) - 0.5));
            a = aa(d) + halo(d, 6.0, p) * 0.6;
            rgb = mix(rgb, vec3(1.0), aa(d + 0.05) * 0.5);
        } else {
            float ax = abs(p.x);
            float ay = abs(p.y);
            float ray = max(exp(-ax * 22.0) * exp(-ay * 3.0), exp(-ay * 22.0) * exp(-ax * 3.0));
            float diag = max(exp(-abs(p.x - p.y) * 30.0), exp(-abs(p.x + p.y) * 30.0)) * exp(-length(p) * 4.0) * 0.5;
            a = (ray + diag) * win(max(ax, ay)) + exp(-dot(p, p) * 18.0) * win(length(p));
            rgb = mix(rgb, vec3(1.0), exp(-dot(p, p) * 30.0));
        }
    } else if (shape == 22) {
        // smoke puff
        float n = fbm(p * 1.4 + vec2(seed * 7.0, t * 0.12 + seed * 3.0));
        float d = length(p) + (n - 0.5) * 0.7;
        a = (1.0 - smoothstep(0.25, 0.95, d)) * 0.85;
        rgb *= 0.75 + 0.5 * n;
    } else if (shape == 23) {
        vec4 r = maple(p, rgb, seed);
        rgb = r.rgb;
        a = r.a;
    } else if (shape == 24) {
        vec4 r = oak(p, rgb, seed);
        rgb = r.rgb;
        a = r.a;
    } else if (shape == 25) {
        vec4 r = birch(p, rgb, seed);
        rgb = r.rgb;
        a = r.a;
    } else if (shape == 26) {
        vec4 r = petal(p, rgb, seed);
        rgb = r.rgb;
        a = r.a;
    } else if (shape == 27) {
        vec4 r = blossom(p, rgb, seed);
        rgb = r.rgb;
        a = r.a;
    } else if (shape == 28) {
        vec4 r = flake(p, rgb, seed);
        rgb = r.rgb;
        a = r.a;
    } else if (shape == 29) {
        vec4 r = snowball(p, rgb, seed);
        rgb = r.rgb;
        a = r.a;
    } else if (shape == 30) {
        vec4 r = footprint(p, rgb);
        rgb = r.rgb;
        a = r.a;
    } else if (shape == 31) {
        // Liquid-glass shock wave: volumetric dome distortion INSIDE the ring as well as a crisp crest/trough
        // ripple travelling along and outside the ring, animated faint caustics, chromatic split, and glossy specular rim.
        float r = length(p);
        float ringR = max(vParam.x, 0.06);
        float th = max(vParam.y, 0.02);
        float strength = vParam.z;
        float x = (r - ringR) / th;
        float outerEnv = exp(-x * x * 0.55);
        float outerWave = sin(x * 2.3) * outerEnv;

        // Volumetric liquid-glass body inside and right under the glowing ring
        float inside = 1.0 - smoothstep(ringR - th * 0.15, ringR + th * 1.15, r);
        float rn = clamp(r / ringR, 0.0, 1.0);
        float dome = rn * (1.0 - rn * rn) * 1.45; // smooth convex lens gradient from center to ring
        float innerRip = sin((r - ringR) * 15.0 - t * 3.5) * exp(-max(0.0, ringR - r) * 3.6) * inside;
        float nShift = (fbm(p * 4.5 + vec2(t * 0.35, -t * 0.28)) - 0.5) * 0.45;
        float refractAmt = outerWave * 1.15 + (dome * 0.72 + innerRip * 0.42 + nShift * (0.28 * inside + 0.22 * outerEnv)) * inside;

        vec2 gr = vec2(dFdx(r), dFdy(r));
        float gLen = max(length(gr), 1e-6);
        vec2 sdir = gr / gLen;
        float pxPerUnit = 1.0 / gLen;
        float push = clamp(refractAmt * strength * th * pxPerUnit * 0.95, -56.0, 56.0);
        float outerClip = 1.0 - smoothstep(0.86, 1.0, r);
        float crest = exp(-pow((x + 0.3) * 1.85, 2.0));
        float caust = pow(max(0.0, fbm(p * 6.5 + sdir * 0.25 + vec2(t * 0.45, -t * 0.35))), 2.2) * (inside * 0.75 + outerEnv * 0.35);

        if (uRefract == 1) {
            vec2 off = -sdir * push;
            // Subtle swirl perturbation inside the liquid glass pool
            vec2 swirl = vec2(-sdir.y, sdir.x) * (nShift * strength * th * pxPerUnit * 0.42 * inside);
            vec3 sc;
            sc.r = sceneAt((off + swirl) * 1.22).r;
            sc.g = sceneAt(off + swirl).g;
            sc.b = sceneAt((off + swirl) * 0.80).b;
            // Subtle liquid glass depth shading + specular crest & moving caustics
            sc *= 1.0 + (outerWave * 0.14 + dome * 0.08) * strength;
            vec3 glassTint = mix(vec3(0.92, 0.97, 1.0), rgb, 0.45);
            sc += glassTint * (crest * 0.32 + caust * 0.28) * strength;
            rgb = sc;
            float cov = max(smoothstep(0.02, 0.18, outerEnv), inside * 0.92);
            a = cov * outerClip;
        } else {
            a = (crest * 0.38 + caust * 0.18) * outerClip;
        }
    } else if (shape == 32) {
        // five lines of a music staff, fading at the ends
        float lines = 0.0;
        for (int k = 0; k < 5; k++) {
            float y = 0.1 + 0.2 * float(k);
            lines = max(lines, exp(-pow((uv.y - y) / 0.03, 2.0)));
        }
        a = lines * smoothstep(0.0, 0.12, uv.x) * (1.0 - smoothstep(0.88, 1.0, uv.x));
    } else if (shape == 33) {
        // spirit: an orb hollowed inside, light gathering at its rim
        float r = length(p);
        float body = aa(r - 0.78);
        float depth = smoothstep(0.0, 0.78, r);
        vec3 inner = mix(rgb * 0.18, rgb * 1.15, pow(depth, 2.2));
        float rim = exp(-pow((r - 0.72) * 9.0, 2.0));
        vec3 col = inner + vec3(1.0) * rim * 0.45;
        float glow = halo(r - 0.78, 5.0, p) * 0.55;
        rgb = mix(rgb, col, body);
        a = max(body * 0.95, glow);
    } else if (shape == 34) {
        // ghost: round head, a body ending in a wavy hem, dark eyes; brighter at the top
        vec2 q = p;
        float sway = sin(t * 3.0 + seed * 6.0);
        q.x += sway * 0.06 * (0.4 - q.y);
        float head = length(q - vec2(0.0, 0.2)) - 0.5;
        float body = max(abs(q.x) - 0.5 + 0.08 * (q.y + 0.2), abs(q.y + 0.25) - 0.45);
        float d = smin(head, body, 0.12);
        float hem = q.y + 0.62 + 0.09 * sin(q.x * 11.0 + t * 7.0 + seed * 4.0);
        d = max(d, -hem);
        float eyes = min(sdEllipse(q - vec2(-0.18, 0.25), vec2(0.08, 0.13)), sdEllipse(q - vec2(0.18, 0.25), vec2(0.08, 0.13)));
        float mouth = sdEllipse(q - vec2(0.0, 0.0), vec2(0.07, 0.06 + 0.03 * sway));
        float body2 = aa(d);
        float fadeDown = smoothstep(-0.8, 0.3, q.y);
        vec3 col = mix(rgb, vec3(1.0), 0.25 + 0.4 * smoothstep(0.0, 0.7, q.y));
        float holes = max(aa(eyes), aa(mouth));
        col = mix(col, rgb * 0.12, holes);
        rgb = col;
        a = body2 * (0.55 + 0.4 * fadeDown) + halo(d, 6.0, p) * 0.5;
    } else if (shape == 35) {
        float flicker = 0.7 + 0.3 * sin(t * 13.0 + seed * 40.0) * sin(t * 7.3 + seed * 13.0);
        float r = length(p);
        a = (exp(-r * r * 9.0) + exp(-r * r * 40.0) * 0.8) * flicker;
        rgb = mix(rgb, vec3(1.0, 0.95, 0.8), exp(-r * r * 40.0));
    } else if (shape == 36) {
        // droplet pointing up, a highlight and a darker rim
        vec2 q = p;
        float circle = length(q - vec2(0.0, -0.25)) - 0.52;
        float cone = (abs(q.x) - (0.85 - q.y) * 0.42) * 0.85;
        float d = smin(circle, max(cone, -q.y - 0.25), 0.15);
        d = max(d, q.y - 0.85);
        float inside = aa(d);
        float rim = smoothstep(-0.25, 0.0, d);
        float spot = exp(-dot2((q - vec2(-0.18, -0.12)) * vec2(6.0, 4.0)));
        rgb = mix(rgb * 0.8, rgb * 1.25, rim) + vec3(1.0) * spot * 0.8;
        a = inside * (0.55 + 0.45 * rim) + halo(d, 10.0, p) * 0.3;
    } else if (shape == 37) {
        // a falling raindrop: a thin motion-blurred trail that ends in a round bead bending the light behind it
        float x = uv.x;
        float y = p.y;
        float w = mix(0.14, 0.9, smoothstep(0.5, 0.9, x)) * (1.0 - smoothstep(0.95, 1.0, x));
        float d = abs(y) - w;
        float body = 1.0 - smoothstep(-0.12, 0.06, d);
        float trail = smoothstep(0.0, 0.6, x);
        float ww = max(w, 0.05);
        float z = sqrt(max(0.0, 1.0 - (y * y) / (ww * ww)));
        vec3 back = uRefract == 1 ? sceneAt(vec2(-y / ww * 7.0, (z - 1.0) * 9.0)) : rgb * 0.45;
        float spec = exp(-dot2(vec2((y + 0.4 * ww) / max(0.04, ww * 0.25), (x - 0.82) * 9.0)));
        // the scene bent through the drop, brightened a touch (water catches the sky light), plus its glint
        rgb = back * mix(vec3(0.92, 0.96, 1.0), rgb, 0.3) * (1.0 + 0.45 * (1.0 - z)) + rgb * 0.12
                + vec3(1.0) * spec * 0.8;
        a = body * trail * (uRefract == 1 ? 0.95 : 0.5);
    } else if (shape == 38) {
        // snow drift mesh: shading baked in the colour, light from the world, a few glints
        float light = max(vParam.x * uDaylight, vParam.y) * 0.84 + 0.16;
        vec2 g = floor(uv * 22.0);
        float glint = step(0.994, hash2(g)) * pow(0.5 + 0.5 * sin(t * 2.5 + hash2(g + 2.0) * 50.0), 6.0);
        rgb = rgb * light + vec3(0.6, 0.7, 0.8) * glint * light;
    } else if (shape == 40) {
        // a pool of light with slow soft rays
        float r = length(p);
        float ang = atan(p.y, p.x);
        float rays = 0.8 + 0.2 * sin(ang * 7.0 + t * 0.7 + seed * 6.0) * sin(ang * 3.0 - t * 0.4);
        a = (exp(-r * r * 3.2) * rays + exp(-r * r * 22.0) * 0.4) * win(r);
    } else if (shape == 44) {
        // a glowing plus/cross: two soft bars crossing, a hot core at the intersection, a soft halo
        vec2 q = p;
        float hw = 0.13;
        float barX = 1.0 - smoothstep(0.0, hw, abs(q.y));
        float barY = 1.0 - smoothstep(0.0, hw, abs(q.x));
        float body = max(barX, barY);
        float core = exp(-dot2(q) * 14.0);
        float rim = smoothstep(0.92, 1.0, max(abs(q.x), abs(q.y)));
        vec3 col = rgb * (0.55 + 0.45 * body) + vec3(1.0) * core * 0.8;
        col += vec3(1.0) * body * rim * 0.3;
        a = body * vParam.x + core * 0.5;
        rgb = col;
    } else if (shape == 45) {
        // a lens glow: wide soft body, tight hot core that runs to white, faint chromatic fringe
        float r = length(p);
        float w = win(r);
        float body = exp(-r * r * 5.0);
        float core = exp(-r * r * 46.0);
        float fringe = exp(-pow(r - 0.42, 2.0) * 60.0) * 0.08;
        a = (body * 0.7 + core * 0.8 + fringe) * w;
        rgb = mix(rgb, vec3(1.0), clamp(core * 0.6, 0.0, 1.0)) + vec3(0.0, 0.03, 0.06) * fringe;
    } else if (shape == 46) {
        // an energy trail (U along it, tail 0 to tip 1, V across): it narrows toward the tail, has a white-hot
        // thread in the middle, a coloured body that flows toward the tail and a wide faint haze
        float u = clamp(uv.x, 0.0, 1.0);
        float v = abs(uv.y - 0.5) * 2.0;
        float hw = mix(0.18, 1.0, pow(u, 0.55));
        float q = v / hw;
        float w = win(q) * step(q, 1.0);
        float flow = vnoise(vec2(u * 22.0 - t * 7.0 + seed * 17.0, uv.y * 2.0 + seed * 3.0));
        float core = exp(-q * q * 70.0);
        float body = exp(-q * q * 7.0) * (0.7 + 0.6 * flow);
        float haze = exp(-q * q * 1.8) * 0.28;
        a = (core * 0.95 + body * 0.75 + haze) * w * smoothstep(0.0, 0.12, u);
        rgb = mix(rgb, vec3(1.0), clamp(core * 0.8 * u, 0.0, 1.0));
    } else if (shape == 47) {
        // a twinkling mote: round glow, four thin rays and a pin-point core
        float r = length(p);
        float ax = abs(p.x);
        float ay = abs(p.y);
        float tw = 0.55 + 0.45 * sin(t * 8.0 + seed * 43.0);
        float rays = (exp(-ax * 26.0) * exp(-ay * 3.4) + exp(-ay * 26.0) * exp(-ax * 3.4)) * tw;
        float core = exp(-r * r * 70.0);
        a = (exp(-r * r * 9.0) * 0.75 + rays * 0.7 + core) * win(r);
        rgb = mix(rgb, vec3(1.0), clamp(core * 0.9 + rays * 0.25, 0.0, 1.0));
    } else if (shape == 48) {
        // a pillar of light (U up: 0 at the base, 1 at the top; V across): a white thread, a coloured shaft with
        // slow rising bands, fading up and softly into the ground
        float u = clamp(uv.x, 0.0, 1.0);
        float v = abs(uv.y - 0.5) * 2.0;
        float bands = 0.78 + 0.22 * sin(u * 26.0 - t * 3.2 + seed * 6.0) * sin(u * 9.0 - t * 1.3);
        float core = exp(-v * v * 120.0) * 0.8;
        float shaft = exp(-v * v * 10.0) * bands;
        float haze = exp(-v * v * 2.4) * 0.22;
        float along = pow(1.0 - u, 1.35) * smoothstep(0.0, 0.05, u);
        a = (core + shaft * 0.7 + haze) * win(v) * along;
        rgb = mix(rgb, vec3(1.0), clamp(core * 0.5, 0.0, 1.0));
    } else if (shape == 50) {
        // glossy little sphere
        float r = length(p);
        float body = aa(r - 0.62);
        float z = sqrt(max(0.0, 1.0 - r * r / 0.384));
        vec3 n = normalize(vec3(p / 0.62, z));
        float diff = max(dot(n, normalize(vec3(-0.4, 0.6, 0.7))), 0.0);
        float spec = pow(max(dot(reflect(-normalize(vec3(-0.4, 0.6, 0.7)), n), vec3(0.0, 0.0, 1.0)), 0.0), 18.0);
        vec3 col = rgb * (0.35 + 0.75 * diff) + vec3(1.0) * spec * 0.8;
        rgb = mix(rgb, col, body);
        a = max(body, halo(r - 0.62, 6.0, p) * 0.6);
    } else if (shape == 51) {
        // spike: a four-pointed star whose sides curve in smoothly to sharp tips (a p-norm below 1), a white-hot
        // centre and a soft glow that hugs the shape and dies out well inside the quad (never clipped)
        vec2 q = abs(p) / 0.86 + 1e-4;
        float m = pow(pow(q.x, 0.58) + pow(q.y, 0.58), 1.0 / 0.58);
        float w = max(fwidth(m), 1e-4);
        float body = 1.0 - smoothstep(1.0 - w, 1.0 + w, m);
        float glowK = exp(-max(m - 1.0, 0.0) * 2.6) * win(length(p));
        float core = exp(-dot2(p) * 26.0);
        float inner = 1.0 - smoothstep(0.0, 0.85, m);
        rgb = mix(rgb, vec3(1.0), clamp(core * 1.4 + inner * 0.35, 0.0, 1.0));
        a = max(body * (0.75 + 0.25 * inner), glowK * 0.42) + core * 0.6;
    } else if (shape == 52) {
        // Scorched / charred ground decal beneath Fire jump circles: organic soot ring + fading embers.
        // vParam.x = life progress (0..1), vParam.y = seed.
        float p0 = clamp(vParam.x, 0.0, 1.0);
        float r = length(p);
        float ang = atan(p.y, p.x);
        float warp = fbm(p * 3.4 + seed * 17.0);
        float fine = vnoise(p * 11.0 - seed * 9.0);
        float raggedR = r + (warp - 0.5) * 0.26;
        float sootRing = exp(-pow((raggedR - 0.52) / 0.26, 2.0));
        float innerChar = (1.0 - smoothstep(0.0, 0.68, raggedR)) * 0.48 * (0.65 + 0.35 * fine);
        float scorch = clamp((sootRing * 0.85 + innerChar) * (0.55 + 0.65 * warp), 0.0, 1.0) * win(r);
        // Glowing ember cracks cooling smoothly from bright orange to ash
        float cool = 1.0 - smoothstep(0.18, 0.92, p0);
        float crack = smoothstep(0.68, 0.84, fbm(vec2(ang * 3.2 + seed * 5.0, r * 5.5 + warp * 1.6)))
                * sootRing * cool * (0.65 + 0.35 * sin(t * 6.0 + warp * 15.0));
        vec3 ash = vec3(0.05, 0.04, 0.035) * (0.75 + 0.5 * fine);
        vec3 ember = mix(rgb * vec3(1.1, 0.42, 0.08), vec3(1.0, 0.72, 0.25), clamp(crack * 1.1, 0.0, 1.0));
        rgb = mix(ash, ember, clamp(crack * 1.15, 0.0, 1.0));
        float fadeIn = smoothstep(0.0, 0.14, p0);
        float fadeOut = 1.0 - smoothstep(0.55, 1.0, p0);
        a = clamp(scorch * 0.72 + crack * 0.6, 0.0, 0.88) * fadeIn * fadeOut;
    } else if (shape == 53) {
        // Volumetric bullet-in-glass fracture: parallax layers, jagged random radial cracks, secondary forks,
        // concentric spiderweb rings, bright impact crater. vParam.x = expand progress (0..1), vParam.y = seed, vParam.z = ray count.
        float prog = clamp(vParam.x, 0.0, 1.0);
        float spread = smoothstep(0.0, 1.0, min(1.0, prog * 4.5)); // cracks burst outward quickly
        float raysF = clamp(floor(vParam.z + 0.5), 5.0, 16.0);
        int rays = int(raysF);
        float r0 = length(p);
        float outerClip = 1.0 - smoothstep(0.84, 1.0, r0);
        float crackSum = 0.0;
        float coreGlow = 0.0;
        vec2 refractDir = vec2(0.0);
        float parallaxAccum = 0.0;

        // 2-layer volumetric depth stack (top glass lip + deeper inner fracture reflection)
        for (int layer = 0; layer < 2; layer++) {
            float lf = float(layer);
            vec2 q = p * (1.0 + lf * 0.11) + (lf * 0.032) * vec2(sin(seed * 7.0), cos(seed * 5.0));
            float r = length(q);
            float ang = atan(q.y, q.x);
            float layerW = layer == 0 ? 1.0 : 0.42;
            float layerCrack = 0.0;

            for (int i = 0; i < 16; i++) {
                if (i >= rays) {
                    break;
                }
                float fi = float(i);
                float baseAng = -PI + (fi + 0.15 + 0.7 * hash1(seed * 19.3 + fi * 4.17)) * (TAU / raysF);
                float rayLen = (0.42 + 0.50 * hash1(seed * 31.1 + fi * 7.73)) * spread;
                float da = mod(ang - baseAng + PI, TAU) - PI;
                // Multi-segment jagged bend along the crack
                float seg1 = (hash1(seed * 13.7 + fi * 9.31 + floor(r * 6.5)) - 0.5) * 0.18;
                float bend = (vnoise(vec2(r * 9.0 + fi * 3.1, seed * 23.0)) - 0.5) * 0.16 + seg1 * smoothstep(0.05, 0.28, r);
                float dist = abs(da - bend) * max(r, 0.02);
                float widthR = mix(0.020, 0.005, clamp(r / max(rayLen, 0.05), 0.0, 1.0));
                float inRay = smoothstep(0.0, 0.04, r) * (1.0 - smoothstep(rayLen - 0.05, rayLen, r));
                float mainLine = exp(-pow(dist / widthR, 2.0)) * inRay;
                float lip = exp(-pow(dist / (widthR * 2.6), 2.0)) * inRay;
                layerCrack = max(layerCrack, mainLine * 1.1 + lip * 0.35);

                // Side fork branching off halfway along selected rays
                if (hash1(seed * 53.3 + fi * 2.91) > 0.35) {
                    float forkR = 0.22 + 0.24 * hash1(seed * 17.9 + fi * 5.1);
                    float forkSide = hash1(seed * 7.1 + fi * 11.3) > 0.5 ? 1.0 : -1.0;
                    float forkAng = baseAng + bend + forkSide * (0.35 + 0.25 * hash1(seed * 29.0 + fi));
                    float fd = sdSeg(q, vec2(cos(baseAng + bend), sin(baseAng + bend)) * forkR,
                            vec2(cos(forkAng), sin(forkAng)) * (forkR + 0.22 * spread));
                    layerCrack = max(layerCrack, exp(-pow(fd / 0.009, 2.0)) * step(forkR, rayLen));
                }
                if (layer == 0 && mainLine > 0.15) {
                    refractDir += vec2(-sin(baseAng), cos(baseAng)) * (da - bend >= 0.0 ? 1.0 : -1.0) * mainLine;
                }
            }

            // Concentric spiderweb rings linking neighbouring rays
            for (int ri = 0; ri < 3; ri++) {
                float fr = float(ri);
                float ringR = (0.16 + fr * 0.18 + (hash1(seed * 41.0 + fr * 6.3) - 0.5) * 0.06) * spread;
                float sectorHash = hash1(seed * 67.0 + floor((ang + PI) / TAU * raysF) * 3.7 + fr * 13.0);
                if (sectorHash > 0.24) {
                    float jitter = (sectorHash - 0.5) * 0.045;
                    float rd = abs(r - (ringR + jitter));
                    layerCrack = max(layerCrack, exp(-pow(rd / 0.0095, 2.0)) * smoothstep(0.06, 0.1, ringR) * 0.9);
                }
            }

            crackSum = max(crackSum, layerCrack * layerW);
            parallaxAccum += layerCrack * layerW;
        }

        // Bullet impact crater in the middle: hot shattered core + faceted rim
        float craterR = 0.095 * spread;
        float crater = exp(-dot2(p / max(craterR * 1.15, 0.02)) * 2.2);
        float craterRim = exp(-pow((r0 - craterR) / 0.022, 2.0)) * smoothstep(0.02, 0.08, craterR);
        coreGlow = crater * 0.95 + craterRim * 0.85;

        if (uRefract == 1) {
            float px = max(fwidth(uv.x) * uScreen.x, 1.0);
            float sectorTilt = (hash1(floor((atan(p.y, p.x) + PI) / TAU * raysF) + seed * 11.0) - 0.5) * 2.0;
            vec2 glassOff = (refractDir * 0.26 + normalize(p + vec2(1e-4)) * (crater * 0.35 + sectorTilt * 0.09 * smoothstep(0.05, 0.65, r0) * spread)) * px * 0.16;
            vec3 sc;
            sc.r = sceneAt(glassOff * 1.24).r;
            sc.g = sceneAt(glassOff).g;
            sc.b = sceneAt(glassOff * 0.78).b;
            float shard = smoothstep(0.02, 0.16, crackSum + crater * 0.7 + smoothstep(0.55 * spread, 0.0, r0) * 0.55);
            rgb = sc + mix(vec3(0.95, 0.98, 1.0), rgb, 0.45) * (crackSum * 0.28 + craterRim * 0.35);
            a = shard * outerClip;
        } else {
            float energy = clamp(crackSum * 1.05 + coreGlow + parallaxAccum * 0.25, 0.0, 1.5);
            vec3 hotCol = mix(rgb, vec3(0.96, 0.99, 1.0), clamp(coreGlow * 0.75 + crackSum * 0.55, 0.0, 0.95));
            rgb = hotCol;
            a = energy * outerClip;
        }
    } else if (shape == 54) {
        // Soft volumetric vapour/mist trail (U = arc length in blocks, V = 0..1 across). Zero sharp edges, no seams.
        float v = clamp(uv.y, 0.0, 1.0);
        float across = sin(PI * v);
        float softBand = pow(across, 2.1);
        float n1 = fbm(vec2(uv.x * 1.15 + t * 0.85, v * 2.6 + seed * 9.0));
        float n2 = fbm(vec2(uv.x * 2.25 + t * 1.35 + 4.3, v * 3.8 - t * 0.45 + n1 * 0.9));
        float wisps = smoothstep(0.22, 0.88, mix(n1, n2, 0.5));
        float core = exp(-pow((v - 0.5) * 3.4, 2.0)) * (0.45 + 0.55 * n1);
        float edgeErode = smoothstep(0.0, 0.55, across - (1.0 - n1) * 0.22);
        a = (softBand * (0.35 + 0.65 * wisps) * 0.78 + core * 0.28) * edgeErode;
        rgb = mix(rgb, vec3(1.0), clamp(core * 0.42 + wisps * 0.16, 0.0, 0.6));
    } else if (shape == 55) {
        // Unified single-pass neon beam ribbon: bright crisp filament + smooth saturated tube + wide soft halo.
        float v = abs(uv.y - 0.5) * 2.0;
        float core = exp(-v * v * 95.0);
        float body = exp(-v * v * 15.0);
        float haloV = exp(-v * v * 3.2) * 0.42;
        float wv = win(v);
        a = (core * 0.95 + body * 0.72 + haloV) * wv;
        rgb = mix(rgb, vec3(1.0), clamp(core * 0.62, 0.0, 0.85));
    }
    a = clamp(a, 0.0, 1.0) * vColor.a;
    if (a < 0.002) {
        discard;
    }
    fragColor = vec4(rgb, a);
}
