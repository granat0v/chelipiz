#version 330 core

// Chams: redraws players over the frame. The players were drawn a second time on their own (uMask, uMaskDepth);
// comparing that depth with the world's tells the visible pixels from those behind a wall. Normals come from the
// mask depth, positions are rebuilt with the inverse projection, so the effects light and shade like real surfaces.
//
// Modes: 0 glass, 1 glow, 2 crystals, 3 galaxy, 4 chrome, 5 circuit, 6 thermal.
in vec2 vUv;
out vec4 fragColor;

uniform sampler2D uScene;      // the frame, players included
uniform sampler2D uBack;       // the frame without the visible players (what is behind them)
uniform sampler2D uBlur;       // uBack, blurred (frosted glass, reflections)
uniform sampler2D uDepth;      // the world's depth
uniform sampler2D uMask;       // the players alone: skin colour
uniform sampler2D uMaskDepth;  // the players alone: depth
uniform sampler2D uGlow;       // blurred coverage: r all shown pixels, g visible ones

uniform vec2 uTexel;
uniform float uScale;          // screen height / 1080
uniform float uTime;
#ifdef MODE
const int uMode = MODE;     // compiled per mode: the other modes' code is dropped
#else
uniform int uMode;
#endif
uniform float uOpacity;        // visible players
uniform float uWalls;          // players behind walls; 0 = not shown
uniform float uSkin;           // how much of the skin is kept
uniform float uOutline;        // outline width, pixels
uniform float uGate;           // 1 = the blurred coverage (uGlow.r) reaches past the outline: zero there means no edge nearby
uniform vec3 uColA;
uniform vec3 uColB;
uniform mat4 uInvProj;
uniform mat4 uInvView;
uniform vec3 uCamera;          // camera position, wrapped
uniform float uP[8];

const float NONE = 0.99999;

const vec2 RING12[12] = vec2[12](
    vec2(1.0, 0.0), vec2(0.8660254, 0.5), vec2(0.5, 0.8660254), vec2(0.0, 1.0),
    vec2(-0.5, 0.8660254), vec2(-0.8660254, 0.5), vec2(-1.0, 0.0), vec2(-0.8660254, -0.5),
    vec2(-0.5, -0.8660254), vec2(0.0, -1.0), vec2(0.5, -0.8660254), vec2(0.8660254, -0.5)
);

// ---------------------------------------------------------------- noise

float hash1(vec3 p) {
    p = fract(p * 0.3183099 + 0.1);
    p *= 17.0;
    return fract(p.x * p.y * p.z * (p.x + p.y + p.z));
}

vec3 hash3(vec3 p) {
    p = vec3(dot(p, vec3(127.1, 311.7, 74.7)), dot(p, vec3(269.5, 183.3, 246.1)), dot(p, vec3(113.5, 271.9, 124.6)));
    return fract(sin(p) * 43758.5453123);
}

float hash2(vec2 p) {
    return fract(sin(dot(p, vec2(127.1, 311.7))) * 43758.5453123);
}

float vnoise(vec3 p) {
    vec3 i = floor(p);
    vec3 f = fract(p);
    vec3 u = f * f * (3.0 - 2.0 * f);
    return mix(mix(mix(hash1(i), hash1(i + vec3(1, 0, 0)), u.x),
                   mix(hash1(i + vec3(0, 1, 0)), hash1(i + vec3(1, 1, 0)), u.x), u.y),
               mix(mix(hash1(i + vec3(0, 0, 1)), hash1(i + vec3(1, 0, 1)), u.x),
                   mix(hash1(i + vec3(0, 1, 1)), hash1(i + vec3(1, 1, 1)), u.x), u.y), u.z);
}

float fbm(vec3 p) {
    float v = 0.0;
    float a = 0.5;
    for (int i = 0; i < 5; i++) {
        v += a * vnoise(p);
        p = p * 2.03 + vec3(1.7, 9.2, 3.1);
        a *= 0.5;
    }
    return v;
}

// 3 octaves: for normal ripples, where the two finest octaves of fbm() only add sub-pixel noise
float fbm3(vec3 p) {
    float v = 0.0;
    float a = 0.5;
    for (int i = 0; i < 3; i++) {
        v += a * vnoise(p);
        p = p * 2.03 + vec3(1.7, 9.2, 3.1);
        a *= 0.5;
    }
    return v * 1.107;   // same range as the 5-octave sum
}

// ---------------------------------------------------------------- geometry

vec3 viewPos(vec2 uv, float d) {
    vec4 v = uInvProj * vec4(uv * 2.0 - 1.0, d * 2.0 - 1.0, 1.0);
    return v.xyz / v.w;
}

float viewDistance(float d) {
    float z = d * 2.0 - 1.0;
    return -(uInvProj[2].z * z + uInvProj[3].z) / (uInvProj[2].w * z + uInvProj[3].w);
}

float maskDepth(vec2 uv) {
    return texture(uMaskDepth, uv).r;
}

/** 0 = not a player, else how strongly this pixel is shown (visible or behind a wall). */
float shown(vec2 uv) {
    float m = maskDepth(uv);
    if (m >= NONE) {
        return 0.0;
    }
    float d = texture(uDepth, uv).r;
    return viewDistance(m) <= viewDistance(d) * 1.003 + 0.03 ? uOpacity : uWalls;
}

vec3 normalAt(vec2 uv, vec3 p, float m) {
    vec2 dx = vec2(uTexel.x, 0.0);
    vec2 dy = vec2(0.0, uTexel.y);
    float mr = maskDepth(uv + dx);
    float ml = maskDepth(uv - dx);
    float mu = maskDepth(uv + dy);
    float md = maskDepth(uv - dy);
    // the neighbour on the same surface: the one closer in depth (and on the player at all)
    vec3 px = mr < NONE && (ml >= NONE || abs(mr - m) < abs(ml - m))
            ? viewPos(uv + dx, mr) - p : p - viewPos(uv - dx, ml);
    vec3 py = mu < NONE && (md >= NONE || abs(mu - m) < abs(md - m))
            ? viewPos(uv + dy, mu) - p : p - viewPos(uv - dy, md);
    if (ml >= NONE && mr >= NONE) {
        px = vec3(1.0, 0.0, 0.0);
    }
    if (mu >= NONE && md >= NONE) {
        py = vec3(0.0, 1.0, 0.0);
    }
    vec3 c = cross(px, py);
    float cl = dot(c, c);
    vec3 n = cl > 1.0e-12 ? c * inversesqrt(cl) : vec3(0.0, 0.0, 1.0);
    return dot(n, -p) < 0.0 ? -n : n;
}

vec3 gradient(float t) {
    return mix(uColA, uColB, 0.5 + 0.5 * sin(t));
}

vec2 aspectFix(vec2 v) {
    return vec2(v.x * uTexel.x / uTexel.y, v.y);
}

vec3 back(vec2 uv) {
    return texture(uBack, clamp(uv, uTexel, 1.0 - uTexel)).rgb;
}

vec3 backBlur(vec2 uv) {
    return texture(uBlur, clamp(uv, uTexel, 1.0 - uTexel)).rgb;
}

float luma(vec3 c) {
    return dot(c, vec3(0.2126, 0.7152, 0.0722));
}

// ---------------------------------------------------------------- modes

vec3 glass(vec2 uv, vec3 n, vec3 v, float fres) {
    float strength = (0.008 + 0.05 * uP[0]);
    vec2 off = aspectFix(n.xy) * strength;
    vec3 col;
    // a little dispersion at the edges
    float disp = 0.12 + 0.25 * fres;
    col.r = mix(back(uv + off * (1.0 + disp)), backBlur(uv + off * (1.0 + disp)), uP[1]).r;
    col.g = mix(back(uv + off), backBlur(uv + off), uP[1]).g;
    col.b = mix(back(uv + off * (1.0 - disp)), backBlur(uv + off * (1.0 - disp)), uP[1]).b;
    col = mix(col, col * mix(vec3(1.0), gradient(uv.y * 3.0 + uTime * 0.6) * 1.4, uP[2]), 0.7);
    vec3 l = normalize(vec3(-0.4, 0.8, 0.5));
    float spec = pow(max(dot(reflect(-v, n), l), 0.0), 60.0);
    col += vec3(1.0) * spec * 0.9 + mix(gradient(uTime), vec3(1.0), 0.4) * fres * 0.8;
    return col;
}

vec3 glow(vec2 uv, vec3 n, vec3 v, float fres, float coverBlur) {
    vec3 g = gradient(uv.y * 3.0 + uTime * 1.3);
    float shade = 0.75 + 0.25 * n.y;
    vec3 core = mix(g * 0.12, g * shade, uP[2]);
    // inner light along the silhouette and the creases between limbs
    float inner = smoothstep(0.95, 0.35, coverBlur);
    return core + g * (inner * 1.1 + fres * 0.8) * (0.5 + 0.5 * uP[1]);
}

vec3 crystals(vec2 uv, vec3 n, vec3 v, vec3 w, float fres) {
    vec3 q = w * (3.2 / max(0.3, uP[0]));
    vec3 cell = floor(q);
    vec3 f = fract(q);
    float f1 = 8.0;
    float f2 = 8.0;
    vec3 id = vec3(0.0);
    for (int z = -1; z <= 1; z++) {
        for (int y = -1; y <= 1; y++) {
            for (int x = -1; x <= 1; x++) {
                vec3 g = vec3(x, y, z);
                vec3 o = hash3(cell + g);
                vec3 r = g + o - f;
                float d = dot(r, r);
                if (d < f1) {
                    f2 = f1;
                    f1 = d;
                    id = cell + g;
                } else if (d < f2) {
                    f2 = d;
                }
            }
        }
    }
    vec3 h = hash3(id);
    // every shard is a flat facet tilted its own way
    vec3 nf = normalize(n + (h - 0.5) * 1.6 * uP[2]);
    float fresF = pow(1.0 - max(dot(nf, v), 0.0), 2.5);
    vec3 refr = backBlur(uv + aspectFix(nf.xy) * 0.05);
    vec3 refl = backBlur(uv - aspectFix(reflect(-v, nf).xy) * 0.12);
    vec3 tint = gradient(h.x * 6.2831 + uTime * 0.4);
    vec3 col = mix(refr * tint * 1.25, tint * (0.35 + 0.65 * max(dot(nf, normalize(vec3(-0.3, 0.9, 0.4))), 0.0)),
            0.55);
    col = mix(col, refl + tint * 0.3, fresF * 0.6);
    // bright seams between shards
    float edge = 1.0 - smoothstep(0.0, 0.08, sqrt(f2) - sqrt(f1));
    col += mix(tint, vec3(1.0), 0.6) * edge * (0.35 + 0.5 * uP[2]);
    vec3 l = normalize(vec3(-0.4, 0.8, 0.5));
    float spec = pow(max(dot(reflect(-v, nf), l), 0.0), 50.0);
    col += vec3(1.0) * spec * 1.2;
    // sparkles: a few shards flash in turn
    float tw = fract(h.y + uTime * (0.25 + 0.5 * h.z));
    float flash = smoothstep(0.0, 0.05, tw) * smoothstep(0.18, 0.05, tw) * step(0.55, h.z);
    float star = exp(-f1 * 40.0);
    col += vec3(1.0) * flash * star * 2.2 * uP[1];
    return col + tint * fres * 0.25;
}

vec3 galaxy(vec2 uv, vec3 n, vec3 v, float fres) {
    vec2 q = aspectFix(uv - 0.5) * 2.0 + n.xy * 0.08;
    float t = uTime * 0.04;
    vec3 col = mix(vec3(0.01, 0.0, 0.03), uColA * 0.08, 0.5);
    float neb = fbm(vec3(q * 2.2 + vec2(t, -t * 0.6), t * 2.0));
    float neb2 = fbm(vec3(q * 4.1 - vec2(t * 0.7, t), 5.0 + t));
    col += mix(uColA, uColB, smoothstep(0.3, 0.8, neb2)) * pow(neb, 3.2) * 1.6 * uP[1];
    col += vec3(0.8, 0.4, 1.0) * pow(neb2, 5.0) * 0.7 * uP[1];
    // three layers of stars, the nearer ones larger and drifting faster
    for (int i = 0; i < 3; i++) {
        float s = 34.0 + 30.0 * float(i);
        vec2 p = q * s + vec2(uTime * (0.15 + 0.15 * float(i)), float(i) * 17.3);
        vec2 c = floor(p);
        vec2 f = fract(p) - 0.5;
        float h = hash2(c + float(i) * 31.0);
        vec2 o = vec2(hash2(c + 7.1), hash2(c + 3.7)) - 0.5;
        float d = length(f - o * 0.6);
        float tw = 0.6 + 0.4 * sin(uTime * (2.0 + 3.0 * h) + h * 40.0);
        float size = 0.05 + 0.06 * (2.0 - float(i)) / 2.0;
        col += vec3(1.0, 0.95, 0.9) * smoothstep(size, 0.0, d) * step(1.0 - 0.18 * uP[0], h) * tw * 1.6;
    }
    return col + mix(uColA, uColB, 0.5) * fres * 0.7;
}

vec3 chrome(vec2 uv, vec3 n, vec3 v, vec3 w) {
    // ripples flowing over the metal bend the normal
    vec3 flow = w * 1.3 + vec3(0.0, -uTime * 0.5, 0.0);
    float e = 0.2;
    float n0 = fbm3(flow);
    vec3 grad = vec3(fbm3(flow + vec3(e, 0, 0)) - n0, fbm3(flow + vec3(0, e, 0)) - n0,
                     fbm3(flow + vec3(0, 0, e)) - n0);
    vec3 nn = normalize(n + grad * 2.0 * uP[1]);
    vec3 r = reflect(-v, nn);
    vec3 rw = normalize(mat3(uInvView) * r);
    // a studio environment: bright sky, a hard horizon, dark ground tinted by the colours
    vec3 sky = mix(vec3(0.85, 0.9, 1.0), uColB * 0.6 + 0.25, smoothstep(0.0, 0.9, rw.y));
    vec3 ground = mix(vec3(0.08, 0.08, 0.1), uColA * 0.35, smoothstep(0.0, -0.8, rw.y));
    vec3 env = rw.y > 0.0 ? sky : ground;
    env += vec3(1.0) * exp(-abs(rw.y) * 24.0) * 0.8;
    vec3 refl = backBlur(uv + aspectFix(r.xy) * 0.1);
    vec3 col = mix(env, refl * 1.1, 0.2);
    float fresC = pow(1.0 - max(dot(nn, v), 0.0), 4.0);
    col = mix(col * 0.85, vec3(1.0), fresC * 0.35);
    vec3 l = normalize(vec3(-0.4, 0.8, 0.5));
    col += vec3(1.0) * pow(max(dot(r, l), 0.0), 90.0) * 2.0 * uP[0];
    return col * (0.7 + 0.5 * uP[0]);
}

vec3 circuit(vec2 uv, vec3 n, vec3 v, vec3 w, vec3 nw, float fres) {
    // the board is projected along the axis the surface faces most
    vec3 an = abs(nw);
    vec2 p = an.x > an.y && an.x > an.z ? w.zy : an.y > an.z ? w.xz : w.xy;
    p *= 7.0 * uP[0];
    vec2 c = floor(p);
    vec2 f = fract(p);
    float h = hash2(c);
    float h2 = hash2(c + 13.7);
    float width = 0.09;
    float tr = 0.0;
    float pulse = 0.0;
    float speed = uTime * 0.9;
    if (h < 0.45) {
        float d = abs(f.y - 0.5);
        float l = smoothstep(width, width * 0.4, d);
        tr = max(tr, l);
        pulse = max(pulse, l * pow(fract(p.x * 0.18 - speed + h2 * 3.0), 10.0));
    }
    if (h > 0.3 && h < 0.8) {
        float d = abs(f.x - 0.5);
        float l = smoothstep(width, width * 0.4, d);
        tr = max(tr, l);
        pulse = max(pulse, l * pow(fract(p.y * 0.18 + speed + h2 * 5.0), 10.0));
    }
    // pads and vias
    float pad = smoothstep(0.2, 0.14, length(f - 0.5)) * step(0.72, h2);
    float hole = smoothstep(0.08, 0.04, length(f - 0.5)) * step(0.72, h2);
    float grid = (1.0 - smoothstep(0.0, 0.03, min(f.x, f.y))) * 0.12;
    vec3 base = mix(vec3(0.01, 0.02, 0.03), uColA * 0.07, 0.6) + uColA * grid;
    vec3 col = base + uColA * (tr * 0.55 + pad * 0.8) - uColA * hole * 0.6;
    col += mix(uColB, vec3(1.0), 0.35) * pulse * 2.5 * uP[1];
    col *= 0.8 + 0.2 * max(n.y, 0.0);
    return col + uColA * fres * 0.9;
}

vec3 palette(float t) {
    t = clamp(t, 0.0, 1.0);
    int p = int(uP[0] + 0.5);
    if (p == 1) {
        // ice
        return mix(mix(vec3(0.02, 0.03, 0.12), vec3(0.1, 0.45, 0.95), smoothstep(0.0, 0.5, t)),
                   vec3(0.9, 0.98, 1.0), smoothstep(0.5, 1.0, t));
    }
    if (p == 2) {
        // toxic
        return mix(mix(vec3(0.0, 0.06, 0.02), vec3(0.2, 0.85, 0.15), smoothstep(0.0, 0.55, t)),
                   vec3(0.95, 1.0, 0.4), smoothstep(0.55, 1.0, t));
    }
    if (p == 3) {
        return mix(mix(uColA * 0.08, uColA, smoothstep(0.0, 0.55, t)), mix(uColB, vec3(1.0), 0.3),
                smoothstep(0.55, 1.0, t));
    }
    // heat: black, violet, red, orange, yellow, white
    vec3 c = mix(vec3(0.02, 0.0, 0.06), vec3(0.45, 0.05, 0.6), smoothstep(0.0, 0.25, t));
    c = mix(c, vec3(0.95, 0.12, 0.1), smoothstep(0.2, 0.5, t));
    c = mix(c, vec3(1.0, 0.6, 0.05), smoothstep(0.45, 0.72, t));
    c = mix(c, vec3(1.0, 0.95, 0.5), smoothstep(0.7, 0.9, t));
    return mix(c, vec3(1.0), smoothstep(0.9, 1.0, t));
}

vec3 thermal(vec2 uv, vec3 n, vec3 v, vec3 w, float coverBlur) {
    float facing = max(dot(n, v), 0.0);
    // the core of the body glows, the silhouette cools down
    float heat = 0.12 + 0.42 * pow(facing, 1.5) + 0.16 * smoothstep(0.5, 1.0, coverBlur);
    float flick = fbm(w * 3.0 + vec3(0.0, -uTime * 1.6, uTime * 0.3));
    heat += (flick - 0.5) * (0.15 + 0.5 * uP[1]);
    float scan = 0.94 + 0.06 * sin(uv.y / uTexel.y * 1.6 + uTime * 8.0);
    return palette(heat) * scan;
}

// ---------------------------------------------------------------- main

void main() {
    vec2 uv = vUv;
    vec3 scene = texture(uScene, uv).rgb;
    vec4 glowTex = texture(uGlow, uv);
    float m = maskDepth(uv);
    float a = shown(uv);
    vec3 col = scene;

    if (a > 0.0) {
        vec3 p = viewPos(uv, m);
        vec3 n = normalAt(uv, p, m);
        vec3 v = normalize(-p);
        vec3 w = (uInvView * vec4(p, 1.0)).xyz + uCamera;
        vec3 nw = normalize(mat3(uInvView) * n);
        float fres = pow(1.0 - max(dot(n, v), 0.0), 3.0);
        vec3 fx;
        if (uMode == 0) {
            fx = glass(uv, n, v, fres);
        } else if (uMode == 1) {
            fx = glow(uv, n, v, fres, glowTex.r);
        } else if (uMode == 2) {
            fx = crystals(uv, n, v, w, fres);
        } else if (uMode == 3) {
            fx = galaxy(uv, n, v, fres);
        } else if (uMode == 4) {
            fx = chrome(uv, n, v, w);
        } else if (uMode == 5) {
            fx = circuit(uv, n, v, w, nw, fres);
        } else {
            fx = thermal(uv, n, v, w, glowTex.r);
        }
        vec3 skin = texture(uMask, uv).rgb;
        fx = mix(fx, skin, uSkin);
        if (uMode == 1 && uP[3] > 0.5) {
            // glow without fill: the body keeps its own look (or the wall stays when hidden), only the light along
            // the silhouette and the halo outside remain
            vec3 g = gradient(uv.y * 3.0 + uTime * 1.3);
            float inner = smoothstep(0.95, 0.35, glowTex.r);
            bool visible = viewDistance(m) <= viewDistance(texture(uDepth, uv).r) * 1.003 + 0.03;
            col = scene + g * (inner * 1.1 + fres * 0.6) * (0.5 + 0.5 * uP[1]) * (visible ? uOpacity : uWalls);
        } else {
            // what lies under this pixel: the player itself when visible, the wall when hidden
            col = mix(scene, fx, a);
        }
    }

    // outline just outside the silhouette (and along it, for players behind walls)
    if (uOutline > 0.0) {
        float o = 0.0;
        if (a <= 0.0 && (uGate < 0.5 || glowTex.r > 0.0)) {
            for (int i = 0; i < 12; i++) {
                vec2 d = RING12[i] * uTexel * uOutline;
                o = max(o, shown(uv + d));
                o = max(o, shown(uv + d * 0.5));
            }
        }
        if (o > 0.0) {
            vec3 oc = uMode == 6 ? palette(0.85) : gradient(uv.y * 4.0 - uTime * 1.5);
            col = mix(col, mix(oc, vec3(1.0), 0.25), o);
        }
    }

    // the glow around the players
    if (uMode == 1) {
        float halo = glowTex.r * (1.0 - step(0.001, a));
        vec3 g = gradient(uv.y * 3.0 + uTime * 1.3);
        col += g * halo * uP[1] * 1.3 * max(uOpacity, uWalls);
    } else if (uMode == 3 || uMode == 5) {
        float halo = glowTex.r * (1.0 - step(0.001, a));
        col += mix(uColA, uColB, 0.5) * halo * 0.35 * max(uOpacity, uWalls);
    }

    fragColor = vec4(col, 1.0);
}
