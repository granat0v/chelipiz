#version 330 core

// HandChams: redraws the first-person hand (arm and held items) as gradient, glow, flame, glass, crystals,
// hologram or smoke.
//
// Inputs are the world before the hand was drawn, the frame with the hand, and the depth buffer, which holds
// only the hand (it is cleared right before the hand pass). Depth gives the silhouette and, through the hand's
// own projection, the view-space position of every hand pixel. Smooth face normals come from a least-squares fit
// at a low resolution (hand_normal.fsh), face borders from the second difference of 1/z, which is exactly zero on
// flat faces. Because the world behind
// the hand is known, the hand can turn transparent, refract, dissolve or change its outline freely. The mip-mapped
// coverage, shrunk to one texel, gives the hand's centre on screen, so patterns stay attached to the hand while it bobs and swings.
in vec2 vUv;
out vec4 fragColor;

uniform sampler2D uScene;   // world without the hand
uniform sampler2D uHand;    // world with the hand
uniform sampler2D uDepth;   // hand depth
uniform sampler2D uPrep;    // coverage at a low resolution: r coverage, gb coverage * uv, a coverage * brightness
uniform sampler2D uCentre;  // 1x1 average of uPrep: the hand's coverage and centre
uniform sampler2D uBlur;    // gradient, glow, hologram: blurred coverage; glass and crystals: blurred world
uniform sampler2D uFluid;   // flame heat / smoke density
uniform sampler2D uNormal;  // smooth view-space normals (xyz), coverage (a)

uniform vec2 uTexel;
uniform float uAspect;
uniform float uTime;        // already scaled by the speed setting
uniform vec2 uTanHalf;      // tan(fov / 2) * (aspect, 1) of the hand projection
// 0 gradient, 1 glow, 2 flame, 3 glass, 4 crystals, 5 hologram, 6 smoke. Compiled per mode (MODE) so the other
// modes' code is dropped; the uniform remains as a fallback.
#ifdef MODE
const int uMode = MODE;
#else
uniform int uMode;
#endif
uniform float uOpacity;
uniform vec3 uColA;
uniform vec3 uColB;
uniform float uP[8];
uniform float uRim;         // width of the inner rim in pixels
uniform sampler2D uItem;    // 1x1: rgb = weighted colour of the item and hand, a = weight
uniform float uUseItem;     // 1: glow / flame take the item colour instead of uColA / uColB

vec3 colA;
vec3 colB;

const float NEAR = 0.05;
const float FAR = 100.0;
const vec3 LUMA = vec3(0.2126, 0.7152, 0.0722);

// ------------------------------------------------------------------ noise

float hash12(vec2 p) {
    vec3 p3 = fract(vec3(p.xyx) * 0.1031);
    p3 += dot(p3, p3.yzx + 33.33);
    return fract((p3.x + p3.y) * p3.z);
}

vec2 hash22(vec2 p) {
    vec3 p3 = fract(vec3(p.xyx) * vec3(0.1031, 0.1030, 0.0973));
    p3 += dot(p3, p3.yzx + 33.33);
    return fract((p3.xx + p3.yz) * p3.zy);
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
    float a = 0.5;
    for (int i = 0; i < 4; i++) {
        v += a * vnoise(p);
        p = p * 2.02 + vec2(11.3, 5.7);
        a *= 0.5;
    }
    return v;
}

vec2 voronoiBorderDir;     // set by voronoi(): direction from the pixel towards the nearest border

// Voronoi: x = distance to the nearest centre, y = distance to the border between the two nearest cells,
// zw = id of the nearest cell.
vec4 voronoi(vec2 p) {
    vec2 n = floor(p);
    vec2 f = fract(p);
    vec2 nearest = vec2(0.0);
    vec2 toNearest = vec2(0.0);
    float best = 8.0;
    for (int j = -1; j <= 1; j++) {
        for (int i = -1; i <= 1; i++) {
            vec2 g = vec2(float(i), float(j));
            vec2 r = g + hash22(n + g) - f;
            float d = dot(r, r);
            if (d < best) {
                best = d;
                toNearest = r;
                nearest = n + g;
            }
        }
    }
    vec2 base = nearest - n;
    float border = 8.0;
    vec2 dir = vec2(0.0);
    for (int j = -1; j <= 1; j++) {
        for (int i = -1; i <= 1; i++) {
            vec2 g = base + vec2(float(i), float(j));
            vec2 r = g + hash22(n + g) - f;
            vec2 diff = r - toNearest;
            if (dot(diff, diff) > 0.00001) {
                vec2 nd = normalize(diff);
                float b = dot(0.5 * (toNearest + r), nd);
                if (b < border) {
                    border = b;
                    dir = nd;
                }
            }
        }
    }
    voronoiBorderDir = dir;
    return vec4(sqrt(best), border, nearest);
}

// ------------------------------------------------------------------ hand geometry

float depthAt(vec2 uv) {
    return texture(uDepth, uv).r;
}

float coverAt(vec2 uv) {
    return depthAt(uv) < 0.99999 ? 1.0 : 0.0;
}

float linZ(float d) {
    float ndc = d * 2.0 - 1.0;
    return 2.0 * NEAR * FAR / (FAR + NEAR - ndc * (FAR - NEAR));
}

vec3 viewPos(vec2 uv, float d) {
    float z = linZ(d);
    return vec3((uv * 2.0 - 1.0) * uTanHalf * z, -z);
}

// Face borders (and the silhouette): 1/z is linear across a flat face in screen space.
float creaseAt(vec2 uv) {
    vec2 ox = vec2(uTexel.x, 0.0);
    vec2 oy = vec2(0.0, uTexel.y);
    float wc = 1.0 / linZ(depthAt(uv));
    float wl = 1.0 / linZ(depthAt(uv - ox));
    float wr = 1.0 / linZ(depthAt(uv + ox));
    float wd = 1.0 / linZ(depthAt(uv - oy));
    float wu = 1.0 / linZ(depthAt(uv + oy));
    float e = abs(wl + wr - 2.0 * wc) + abs(wd + wu - 2.0 * wc);
    float pixel = 2.0 * uTanHalf.y * uTexel.y;
    return smoothstep(0.3, 0.9, e / (wc * pixel));
}

// ------------------------------------------------------------------ colours

vec3 firePalette(float t, int palette) {
    vec3 c0;
    vec3 c1;
    vec3 c2;
    vec3 c3;
    if (palette == 0) {
        c0 = vec3(0.32, 0.02, 0.0);
        c1 = vec3(0.95, 0.24, 0.02);
        c2 = vec3(1.0, 0.6, 0.1);
        c3 = vec3(1.0, 0.93, 0.7);
    } else if (palette == 1) {
        c0 = vec3(0.0, 0.02, 0.22);
        c1 = vec3(0.05, 0.25, 0.95);
        c2 = vec3(0.3, 0.68, 1.0);
        c3 = vec3(0.86, 0.96, 1.0);
    } else if (palette == 2) {
        c0 = vec3(0.0, 0.1, 0.13);
        c1 = vec3(0.0, 0.52, 0.6);
        c2 = vec3(0.35, 0.93, 0.95);
        c3 = vec3(0.9, 1.0, 1.0);
    } else {
        c0 = colA * 0.22;
        c1 = colA;
        c2 = mix(colA, colB, 0.75) * 1.15;
        c3 = mix(colB, vec3(1.0), 0.7);
    }
    t = clamp(t, 0.0, 1.0);
    vec3 c = mix(c0, c1, smoothstep(0.0, 0.35, t));
    c = mix(c, c2, smoothstep(0.3, 0.7, t));
    return mix(c, c3, smoothstep(0.68, 1.0, t));
}

vec2 clampUv(vec2 uv) {
    return clamp(uv, uTexel, 1.0 - uTexel);
}

float fluidAt(vec2 uv) {
    float v = texture(uFluid, clamp(uv, 0.0, 1.0)).r;
    return (v >= 0.0 && v <= 10.0) ? v : 0.0;
}

// ------------------------------------------------------------------ main

vec3 itemColour() {
    vec4 c = texture(uItem, vec2(0.5));
    vec3 col = c.a > 1e-5 ? c.rgb / c.a : vec3(0.8);
    float hi = max(col.r, max(col.g, col.b));
    // keep the hue, lift it to a bright, glowing value
    col = col / max(hi, 1e-3);
    float grey = dot(col, LUMA);
    return mix(vec3(grey), col, 1.25) * 0.95;
}

void main() {
    vec2 uv = vUv;
    colA = uColA;
    colB = uColB;
    if (uUseItem > 0.5) {
        vec3 item = clamp(itemColour(), 0.0, 1.0);
        colA = item;
        colB = mix(item, vec3(1.0), 0.35);
    }
    float t = uTime;
    vec4 top = texture(uCentre, vec2(0.5));
    vec2 centre = top.r > 0.00001 ? top.gb / top.r : vec2(0.75, 0.25);
    vec2 aspect = vec2(uAspect, 1.0);
    vec2 ap = (uv - centre) * aspect;

    // reshaping: the liquid glass surface wobbles, the hologram glitches
    vec2 shapeUv = uv;
    if (uMode == 3 && uP[4] > 0.0) {
        vec2 w = vec2(fbm(ap * 5.0 + vec2(t * 0.6, 0.0)), fbm(ap * 5.0 + vec2(7.3, 2.1) - vec2(0.0, t * 0.6))) - 0.5;
        shapeUv += w * uP[4] * 12.0 * uTexel;
    } else if (uMode == 5 && uP[5] > 0.0) {
        float slot = floor(t * 9.0);
        if (hash12(vec2(slot, 1.7)) > 1.0 - uP[5] * 0.3) {
            float band = floor(uv.y * 22.0 + hash12(vec2(slot, 3.1)) * 9.0);
            float shift = hash12(vec2(band, slot)) - 0.5;
            if (abs(shift) > 0.28) {
                shapeUv.x += shift * 0.035 * uP[5];
            }
        }
    }

    float mask = coverAt(shapeUv);
    vec3 scene = texture(uScene, uv).rgb;
    vec3 handCol = texture(uHand, shapeUv).rgb;
    float handLuma = dot(handCol, LUMA);

    vec3 handFx = handCol;
    float keep = 1.0;
    vec3 overCol = vec3(0.0);
    float overA = 0.0;
    vec3 add = vec3(0.0);

#if !defined(MODE) || (MODE != 0 && MODE != 6)
    const vec2 RING8[8] = vec2[8](
        vec2(1.0, 0.0), vec2(0.70710678, 0.70710678), vec2(0.0, 1.0), vec2(-0.70710678, 0.70710678),
        vec2(-1.0, 0.0), vec2(-0.70710678, -0.70710678), vec2(0.0, -1.0), vec2(0.70710678, -0.70710678)
    );
    float rimIn = 0.0;
    if (mask > 0.5) {
        float soft = 0.0;
        for (int i = 0; i < 8; i++) {
            vec2 o = RING8[i] * uTexel * uRim;
            soft += coverAt(shapeUv + o) + coverAt(shapeUv + o * 0.5);
        }
        rimIn = 1.0 - smoothstep(0.55, 1.0, soft / 16.0);
    }

    float d = depthAt(shapeUv);
    vec3 P = viewPos(shapeUv, d);
    vec4 packedN = texture(uNormal, shapeUv);
    vec3 N = mask > 0.5 && dot(packedN.xyz, packedN.xyz) > 0.0001 ? normalize(packedN.xyz) : vec3(0.0, 0.0, 1.0);
    vec3 V = normalize(-P);
    float NdotV = max(dot(N, V), 0.0);
#endif

#if !defined(MODE) || (MODE == 0)
#ifndef MODE
    if (uMode == 0)
#endif
    {
        // ---------------------------------------------------------- gradient with borders
        const vec2 dir = vec2(0.8499027, 0.5269397);
        float g = dot(ap, dir) * uP[4] * 2.2 - t * 0.35;
        float w = 0.5 + 0.5 * sin(g * 6.2831853 + 0.7 * sin(g * 2.7 + t * 0.4));
        vec3 grad = mix(colA, colB, smoothstep(0.0, 1.0, w));
        if (mask > 0.5) {
            vec3 textured = grad * mix(1.0, 0.3 + 1.35 * handLuma, uP[3]);
            vec3 fill = mix(handCol, textured, uP[0]);
            float crease = creaseAt(shapeUv) * step(0.01, uP[1]);
            handFx = mix(fill, grad * 1.3 + 0.08, crease * 0.75);
        }
        if (uP[1] > 0.0 && mask < 0.5) {
            const vec2 RING16[16] = vec2[16](
                vec2(1.0, 0.0), vec2(0.92387953, 0.38268343), vec2(0.70710678, 0.70710678), vec2(0.38268343, 0.92387953),
                vec2(0.0, 1.0), vec2(-0.38268343, 0.92387953), vec2(-0.70710678, 0.70710678), vec2(-0.92387953, 0.38268343),
                vec2(-1.0, 0.0), vec2(-0.92387953, -0.38268343), vec2(-0.70710678, -0.70710678), vec2(-0.38268343, -0.92387953),
                vec2(0.0, -1.0), vec2(0.38268343, -0.92387953), vec2(0.70710678, -0.70710678), vec2(0.92387953, -0.38268343)
            );
            float ring = 0.0;
            for (int i = 0; i < 16; i++) {
                vec2 o = RING16[i] * uTexel;
                ring = max(ring, coverAt(uv + o * uP[1]));
                ring = max(ring, coverAt(uv + o * uP[1] * 0.5));
            }
            overCol = grad * 1.15 + 0.05;
            overA = ring;
        }
        float halo = texture(uBlur, uv).r * (1.0 - mask);
        add += grad * halo * uP[2] * 1.1;
    }
#endif
#if !defined(MODE) || (MODE == 1)
#ifndef MODE
    else if (uMode == 1)
#endif
    {
        // ---------------------------------------------------------- glow
        float wide = texture(uBlur, uv).r;
        float tight = texture(uPrep, uv).r;
        float pulse = 1.0 + uP[3] * 0.35 * sin(t * 3.0);
        vec3 gcol = mix(colA, colB, 0.5 + 0.5 * sin(dot(ap, vec2(1.3, 0.8)) * 2.6 - t * 0.8));
        float outside = 1.0 - mask;
        float glow = 1.0 - exp(-(wide * 1.25 + tight * 0.55) * 1.7 * uP[1] * pulse);
        add += gcol * glow * outside * 1.15;
        add += mix(gcol, vec3(1.0), 0.65) * pow(tight, 3.0) * outside * uP[5] * 0.45 * pulse;
        if (mask > 0.5) {
            // a smooth, untextured body: a dark core lit up to the glow colour, shaded by its faces
            const vec3 L = vec3(-0.3547874, 0.7095749, 0.6082070);
            float shade = 0.72 + 0.28 * max(dot(N, L), 0.0);
            vec3 body = mix(gcol * 0.08 + 0.015, gcol * 0.95, uP[4]) * shade;
            float rim = rimIn + pow(1.0 - NdotV, 2.0) * 0.7;
            handFx = body + mix(gcol, vec3(1.0), 0.25) * rim * uP[2] * 1.2 * pulse;
        }
    }
#endif
#if !defined(MODE) || (MODE == 2)
#ifndef MODE
    else if (uMode == 2)
#endif
    {
        // ---------------------------------------------------------- flame
        float heat = fluidAt(uv);
        int palette = int(uP[2] + 0.5);
        vec2 fp = uv * aspect * vec2(7.0, 4.5) + vec2(0.0, -t * 2.2);
        float n1 = fbm(fp);
        float n2 = fbm(fp * 2.1 + vec2(3.1, -t * 1.3));
        float f = heat * (0.55 + 0.95 * mix(n1, n2, 0.4)) - 0.16;
        float flame = smoothstep(0.0, 0.45 + uP[3] * 0.5, f);
        vec3 fc = firePalette(f * 1.35, palette);
        // flames live around the hand; over it only a thin lick along the silhouette
        add += fc * flame * uP[0] * 1.5 * mix(1.0, rimIn * 0.45, mask);
        if (mask < 0.5 && uP[4] > 0.0) {
            vec2 haze = vec2(vnoise(uv * aspect * 45.0 + vec2(0.0, -t * 7.0)),
                             vnoise(uv * aspect * 45.0 + vec2(5.2, -t * 7.0))) - 0.5;
            scene = texture(uScene, clampUv(uv + haze * min(heat, 1.0) * uP[4] * 0.012)).rgb;
        }
        if (mask > 0.5) {
            // a smooth glowing body, hotter towards the edges and the top, with no texture at all
            float edgeHeat = clamp(rimIn * 0.9 + pow(1.0 - NdotV, 2.0) * 0.8, 0.0, 1.0);
            float breathe = 0.92 + 0.08 * sin(t * 2.3);
            // a very slow, large-scale swell of heat (smooth light, not a texture), like metal in a forge
            float swell = 0.5 + 0.5 * sin(dot(ap, vec2(2.1, 3.4)) - t * 1.4) * sin(dot(ap, vec2(-3.0, 1.7)) + t);
            float lightUp = 0.6 + 0.4 * max(dot(N, normalize(vec3(-0.3, 0.6, 0.75))), 0.0);
            float hot = (0.42 + 0.45 * edgeHeat + 0.18 * swell) * breathe * lightUp;
            vec3 body = firePalette(0.3 + hot * 0.7, palette) * (0.75 + 0.55 * hot);
            vec3 dark = firePalette(0.12, palette) * 0.5;
            handFx = mix(dark, body, 0.35 + 0.65 * uP[1]);
        }
    }
#endif
#if !defined(MODE) || (MODE == 3)
#ifndef MODE
    else if (uMode == 3)
#endif
    {
        // ---------------------------------------------------------- liquid glass
        if (mask > 0.5) {
            vec2 q = ap * 6.0;
            float e = 0.04;
            float h0 = fbm(q + vec2(t * 0.5, -t * 0.3));
            float hx = fbm(q + vec2(e, 0.0) + vec2(t * 0.5, -t * 0.3));
            float hy = fbm(q + vec2(0.0, e) + vec2(t * 0.5, -t * 0.3));
            vec3 n = normalize(N + vec3((h0 - hx) / e, (h0 - hy) / e, 0.0) * uP[4] * 0.12);
            float fres = 0.04 + 0.96 * pow(1.0 - max(dot(n, V), 0.0), 5.0);
            vec2 off = n.xy * uP[0] * 0.08;
            float k = uP[2] * 0.4;
            vec3 sharp = vec3(texture(uScene, clampUv(uv + off * (1.0 + k))).r,
                              texture(uScene, clampUv(uv + off)).g,
                              texture(uScene, clampUv(uv + off * (1.0 - k))).b);
            vec3 blurred = vec3(texture(uBlur, clampUv(uv + off * (1.0 + k))).r,
                                texture(uBlur, clampUv(uv + off)).g,
                                texture(uBlur, clampUv(uv + off * (1.0 - k))).b);
            vec3 refr = mix(sharp, blurred, uP[1]);
            vec3 tint = mix(vec3(1.0), mix(colA, colB, 0.5 + 0.5 * n.y) * 1.15, uP[5]);
            refr *= tint;
            vec3 env = texture(uBlur, clampUv(vec2(uv.x, 1.0 - uv.y * 0.6) + n.xy * 0.18)).rgb * 1.1 + 0.05;
            vec3 h1 = normalize(normalize(vec3(-0.45, 0.75, 0.55)) + V);
            vec3 h2 = normalize(normalize(vec3(0.6, 0.25, 0.75)) + V);
            float spec = pow(max(dot(n, h1), 0.0), 90.0) * 1.6 + pow(max(dot(n, h2), 0.0), 28.0) * 0.22;
            float crease = creaseAt(shapeUv);
            vec3 glass = mix(refr, env, clamp(fres * uP[3] * 1.3, 0.0, 1.0));
            glass += vec3(spec * uP[3]);
            glass += vec3(0.92, 0.96, 1.0) * (crease * 0.3 + rimIn * 0.4) * (0.4 + 0.6 * uP[3]);
            glass += (handLuma - 0.45) * 0.06;
            handFx = glass;
        }
    }
#endif
#if !defined(MODE) || (MODE == 4)
#ifndef MODE
    else if (uMode == 4)
#endif
    {
        // ---------------------------------------------------------- shattered crystal, raised shards
        if (mask > 0.5) {
            vec2 cp = ap * (9.0 / max(uP[0], 0.2));
            vec4 vo = voronoi(cp);
            vec2 bdir = voronoiBorderDir;
            vec2 id = vo.zw;
            vec2 rnd = hash22(id);
            float rr = hash12(id + 3.7);
            float relief = uP[6];

            // every shard is a raised gem: a tilted table in the middle and a bevel sloping down to the cracks
            float bevelW = 0.22;
            float b = clamp(vo.y / bevelW, 0.0, 1.0);
            float bevel = 1.0 - b;
            float height = sqrt(b) * (0.6 + 0.4 * rr);
            vec2 table = (rnd - 0.5) * 0.7;
            vec2 slope = bdir * (0.25 + 1.6 * bevel * bevel);
            vec2 tilt = mix(table, slope, smoothstep(0.0, 0.9, bevel)) * relief * 1.4;
            vec3 ns = normalize(N + vec3(tilt, 0.0));

            // light: a key light slowly circling, a cool fill from below
            float spin = t * 0.35;
            vec3 key = normalize(vec3(cos(spin) * 0.55 - 0.15, 0.75, 0.55 + sin(spin) * 0.25));
            vec3 fillL = normalize(vec3(0.4, -0.6, 0.7));
            float diff = max(dot(ns, key), 0.0);
            float fillD = max(dot(ns, fillL), 0.0);

            // look into the shard: raised parts refract the world further (parallax through the thickness)
            float fres = 0.04 + 0.96 * pow(1.0 - max(dot(ns, V), 0.0), 5.0);
            vec2 off = ns.xy * uP[3] * (0.04 + 0.05 * height) + (rnd - 0.5) * uP[3] * 0.02;
            vec3 refr = mix(texture(uScene, clampUv(uv + off)).rgb, texture(uBlur, clampUv(uv + off)).rgb, uP[2]);
            refr *= 0.8 + 0.3 * rr;
            refr = mix(refr, vec3(dot(refr, LUMA)) * 0.9 + 0.09, uP[2] * 0.3);
            // thicker in the middle: slightly deeper colour there
            vec3 metal = mix(vec3(1.0), mix(colA, colB, rr) * 1.25, uP[4]);
            refr = mix(refr, refr * mix(vec3(0.85, 0.95, 1.0), metal, 0.5), height * 0.5);

            vec3 R = reflect(-V, ns);
            vec3 env = texture(uBlur, clampUv(vec2(0.5 + R.x * 0.45, 0.5 + R.y * 0.45))).rgb * 1.15 + 0.04;
            vec3 col = mix(refr, env * metal, clamp(fres * 1.4 + uP[4] * 0.35, 0.0, 1.0));

            // shading of the facets gives the volume: lit bevels, dark ones on the far side, a soft occlusion
            // in the cracks
            float lit = 0.62 + 0.55 * diff + 0.18 * fillD;
            col *= mix(1.0, lit, relief);
            float ao = mix(1.0, 0.45 + 0.55 * smoothstep(0.0, 0.5, b), relief);
            col *= ao;

            float spec = pow(max(dot(ns, normalize(key + V)), 0.0), 120.0) * 2.4 * uP[5];
            float edgeSpec = pow(max(dot(ns, normalize(key + V)), 0.0), 18.0) * bevel * relief * 0.6;
            vec2 gcell = fract(cp * 3.0 + rnd * 7.0) - 0.5;
            float twinkle = pow(max(0.0, sin(t * 3.0 + rr * 40.0)), 16.0);
            float glint = twinkle * smoothstep(0.09, 0.0, length(gcell)) * uP[5];
            col += (spec + edgeSpec) * metal + vec3(glint);

            // the cracks themselves: a dark gap with a bright lip on the lit side
            float core = 1.0 - smoothstep(0.0, 0.022, vo.y);
            float lip = (1.0 - smoothstep(0.02, 0.07, vo.y)) * (1.0 - core);
            float litSide = clamp(0.5 + 0.5 * dot(-bdir, normalize(key.xy + vec2(1e-4))), 0.0, 1.0);
            col = mix(col, col * 0.18, core * uP[1]);
            col += vec3(0.88, 0.94, 1.0) * lip * (0.25 + 0.75 * litSide) * 0.6 * uP[1];
            col *= 0.8 + 0.4 * handLuma;
            col += vec3(rimIn * 0.25);
            handFx = col;
        }
    }
#endif
#if !defined(MODE) || (MODE == 5)
#ifndef MODE
    else if (uMode == 5)
#endif
    {
        // ---------------------------------------------------------- hologram: a window into deep space
        if (mask > 0.5) {
            vec3 col = vec3(0.004, 0.004, 0.012);
            for (int k = 0; k < 4; k++) {
                float fk = float(k);
                float depth = 1.0 + fk * uP[0] * 0.6;
                vec2 lp = ap / depth + N.xy * fk * uP[0] * 0.05 + vec2(t * 0.004 * (fk + 1.0), t * 0.002);
                float scale = 22.0 + fk * 16.0;
                vec2 g = lp * scale;
                vec2 cell = floor(g);
                vec2 f = fract(g) - 0.5;
                float h = hash12(cell + fk * 13.1);
                if (h > 1.0 - uP[1] * 0.35) {
                    vec2 sp = (hash22(cell + fk * 7.0) - 0.5) * 0.7;
                    float size = 0.03 + 0.08 * hash12(cell + 5.1);
                    float tw = 0.6 + 0.4 * sin(t * 2.0 + h * 50.0);
                    float s = smoothstep(size, 0.0, length(f - sp)) * tw / (1.0 + fk * 0.6);
                    col += mix(vec3(1.0), mix(colA, colB, hash12(cell + 9.0)), 0.5) * s * 1.6;
                }
                float neb = fbm(lp * 2.2 + fk * 3.3);
                col += mix(colA, colB, fbm(lp * 1.3 - fk)) * pow(neb, 3.0) * uP[2] * 0.3 / (1.0 + fk);
            }
            vec3 rimCol = mix(colA, colB, 0.5 + 0.5 * sin(t + uv.y * 4.0));
            col += rimCol * (pow(1.0 - NdotV, 3.0) * 0.8 + rimIn) * uP[3];
            col += colA * creaseAt(shapeUv) * 0.3 * uP[3];
            float line = 0.5 + 0.5 * sin(uv.y / uTexel.y * 1.4 - t * 4.0);
            col *= 1.0 - uP[4] * 0.35 * line;
            col += colB * smoothstep(0.03, 0.0, abs(fract(uv.y * 0.6 - t * 0.15) - 0.5)) * uP[4] * 0.25;
            handFx = col;
        }
        add += colA * texture(uBlur, uv).r * (1.0 - mask) * uP[3] * 0.22;
    }
#endif
#if !defined(MODE) || (MODE == 6)
#ifndef MODE
    else
#endif
    {
        // ---------------------------------------------------------- smoke
        float dens = fluidAt(uv);
        vec2 sp = uv * aspect * 4.0 + vec2(0.0, -t * 0.35);
        float n = fbm(sp + 0.7 * vec2(fbm(sp * 1.7 + t * 0.1), fbm(sp * 1.7 - t * 0.1)));
        vec2 o = uTexel * 4.0;
        float dx = fluidAt(uv + vec2(o.x, 0.0)) - fluidAt(uv - vec2(o.x, 0.0));
        float dy = fluidAt(uv + vec2(0.0, o.y)) - fluidAt(uv - vec2(0.0, o.y));
        float light = clamp(0.8 + (-dx * 0.6 + dy * 1.2) * uP[2] * 3.0 + (n - 0.5) * 0.45, 0.3, 1.3);
        vec3 tone = uP[3] < 0.5 ? vec3(0.78, 0.8, 0.83) : mix(colA, colB, n) * 0.85 + 0.12;
        vec3 smoke = tone * light;
        float s = smoothstep(0.03, 0.85, dens * (0.45 + 0.9 * n));
        overCol = smoke;
        overA = s * uP[0] * (uP[5] > 0.5 ? 1.0 - mask * 0.5 : mask * 0.8);
        if (mask > 0.5) {
            float diss = fbm(ap * 7.0 + vec2(0.0, -t * 0.6));
            float th = uP[1] * 0.75;
            keep = uP[1] > 0.0 ? smoothstep(th, th + 0.06, diss) : 1.0;
            float band = smoothstep(th - 0.03, th + 0.02, diss) - smoothstep(th + 0.02, th + 0.1, diss);
            handFx = mix(handCol, smoke * 0.9, uP[4] * (0.4 + 0.6 * n));
            add += smoke * band * uP[1] * 0.7;
        }
    }
#endif

    float handA = mask * uOpacity * keep;
    vec3 col = mix(scene, handFx, handA);
    col = mix(col, overCol, clamp(overA, 0.0, 1.0));
    col += add;
    fragColor = vec4(col, 1.0);
}
