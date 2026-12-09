#version 330 core

// The hand holding the phone, ray marched into a float target: rgb = lit colour (linear, premultiplied), a = coverage.
// Everything outside a sphere around the phone and a capsule along the forearm is skipped at once, so the cost is
// paid only where the hand is. MenuShaders prepends menu_common.glsl.
//
// Spaces: stage (camera at +CAM_Z looking down -z), phone space P (phone centred at the origin, screen towards +z,
// x to its right, y up) and hand-local (the hand model of the beta menu: fingers along +y, palm towards +z, thumb on
// -x). P -> local is a reflection (the model is a left hand, ours is the right one).

in vec2 vUv;
out vec4 fragColor;

uniform mat3 uRigT;        // stage -> P rotation
uniform vec3 uRigPos;      // stage position of the phone centre
uniform float uRigScale;
uniform mat3 uHandT;       // P -> hand-local
uniform vec3 uHandC;       // hand-local position of the phone centre
uniform vec3 uDig[20];     // 5 digits x 4 joints, hand-local
uniform vec4 uDigR[5];
uniform vec4 uDigB[5];
uniform vec3 uDigLat[5];
uniform vec3 uElbow;       // P
uniform vec3 uWrist;       // P
uniform vec4 uBound;       // stage sphere around the phone and the hand
uniform vec3 uCapA;        // stage capsule along the forearm
uniform vec3 uCapB;
uniform float uCapR;
uniform sampler2D uScreen; // the phone display, drawn by the interface renderer
uniform float uPower;      // backlight 0..1
uniform float uPress;      // travel of the power key 0..1
uniform vec3 uScreenTint;  // average light of the display (linear)
uniform vec3 uScreenPos;   // stage
uniform vec3 uScreenN;     // stage
uniform float uTarget;     // height of this target in pixels

const float CAM_Z = 14.0;
const float TAN_HALF = 0.35714287;

const float PW = 0.68;
const float PH = 1.40;
const float PT = 0.10;
const float RC = 0.20;
const float RE = 0.07;
const vec2 SCR_C = vec2(0.0, 0.43);
const vec2 SCR_H = vec2(0.53, 0.66);
const vec2 KEY_OK = vec2(0.0, -0.56);
const vec2 KEY_L = vec2(-0.43, -0.56);
const vec2 KEY_R = vec2(0.43, -0.56);
const float KEY_TOP = 0.016;

#ifndef MARCH_STEPS
#define MARCH_STEPS 96
#endif
#ifndef SHADOW_STEPS
#define SHADOW_STEPS 18
#endif

float smin(float a, float b, float k) {
    float h = max(k - abs(a - b), 0.0) / k;
    return min(a, b) - h * h * k * 0.25;
}

vec2 sdCone(vec3 p, vec3 a, float ra, vec3 b, float rb) {
    vec3 pa = p - a;
    vec3 ba = b - a;
    float h = saturate1(dot(pa, ba) / dot(ba, ba));
    return vec2(length(pa - ba * h) - mix(ra, rb, h), h);
}

float sdEllipsoid(vec3 p, vec3 r) {
    float k0 = length(p / r);
    float k1 = length(p / (r * r));
    return k1 < 1.0e-6 ? -min(r.x, min(r.y, r.z)) : k0 * (k0 - 1.0) / k1;
}

float sdRoundRect(vec2 p, vec2 b, float r) {
    vec2 q = abs(p) - b + vec2(r);
    return length(max(q, vec2(0.0))) + min(max(q.x, q.y), 0.0) - r;
}

float sdSegment2(vec2 p, vec2 a, vec2 b) {
    vec2 pa = p - a;
    vec2 ba = b - a;
    float h = saturate1(dot(pa, ba) / dot(ba, ba));
    return length(pa - ba * h);
}

float sdCurve(vec2 p, vec2 a, vec2 c, vec2 b) {
    float d = FAR;
    vec2 prev = a;
    for (int i = 1; i <= 4; i++) {
        float t = float(i) * 0.25;
        vec2 q = mix(mix(a, c, t), mix(c, b, t), t);
        d = min(d, sdSegment2(p, prev, q));
        prev = q;
    }
    return d;
}

// ------------------------------------------------------------------ hand (hand-local units)

float palmLines(vec3 h) {
    if (h.z < 0.05 || h.y < -0.05 || h.y > 1.6 || abs(h.x) > 0.85) {
        return 0.0;
    }
    vec2 p = vec2(h.x, h.y);
    float heart = sdCurve(p, vec2(0.7, 1.08), vec2(0.25, 1.28), vec2(-0.26, 1.33));
    float head = sdCurve(p, vec2(-0.68, 1.02), vec2(-0.05, 0.98), vec2(0.5, 0.74));
    float life = sdCurve(p, vec2(-0.64, 1.0), vec2(-0.12, 0.62), vec2(-0.2, 0.1));
    float g = exp(-pow(heart / 0.016, 2.0)) + exp(-pow(head / 0.014, 2.0)) * 0.85 + exp(-pow(life / 0.016, 2.0)) * 0.95;
    return min(g, 1.2) * smoothstep(0.08, 0.24, h.z);
}

float jointCrease(vec3 h, vec3 j, vec3 dir, vec3 lat, float w) {
    vec3 rel = h - j;
    float s = dot(rel, dir);
    vec3 radial = rel - dir * s;
    float rl = length(radial) + 1.0e-5;
    vec3 palmN = cross(lat, dir);
    float side = smoothstep(0.35, 0.9, dot(radial / rl, palmN));
    return exp(-s * s / (w * w)) * side;
}

// x = distance, y = material (1 skin, 2 nail)
vec2 handModel(vec3 h) {
    // the wrist: a short stub, the forearm itself is added in phone space (the wrist is bent)
    float arm = sdCone(vec3(h.x, h.y, h.z * 1.12), vec3(0.0, -0.62, 0.0), 0.43, vec3(0.0, -0.08, 0.0), 0.41).x / 1.06;
    arm = smin(arm, length(h - vec3(0.36, -0.3, -0.12)) - 0.16, 0.18);
    float dhb = length(h - vec3(0.0, 1.3, 0.2)) - 2.0;
    if (dhb > 0.3) {
        return vec2(min(arm, dhb), 1.0);
    }
    float k = saturate1((h.y - 0.05) / 1.5);
    float halfX = 0.6 + 0.1 * k;
    vec3 q = vec3(abs(h.x) - halfX + 0.24, abs(h.y - 0.8) - 0.74 + 0.24, abs(h.z) - 0.27 + 0.24);
    float palm = length(max(q, vec3(0.0))) + min(max(q.x, max(q.y, q.z)), 0.0) - 0.24;
    palm = smin(palm, sdEllipsoid(h - vec3(-0.4, 0.42, 0.1), vec3(0.38, 0.52, 0.28)), 0.16);
    palm = smin(palm, sdEllipsoid(h - vec3(0.44, 0.52, 0.06), vec3(0.3, 0.58, 0.24)), 0.14);
    palm = smin(palm, sdEllipsoid(h - vec3(0.02, 1.33, 0.1), vec3(0.6, 0.17, 0.19)), 0.12);
    palm += 0.03 * exp(-dot(h - vec3(0.02, 0.8, 0.3), h - vec3(0.02, 0.8, 0.3)) / 0.09);
    float d = smin(palm, arm, 0.3);
    d += palmLines(h) * 0.008;

    float nail = FAR;
    for (int f = 0; f < 5; f++) {
        vec4 b = uDigB[f];
        if (length(h - b.xyz) - b.w > d + 0.15) {
            continue;
        }
        vec3 p0 = uDig[f * 4];
        vec3 p1 = uDig[f * 4 + 1];
        vec3 p2 = uDig[f * 4 + 2];
        vec3 p3 = uDig[f * 4 + 3];
        vec4 r = uDigR[f];
        vec3 lat = uDigLat[f];
        float d0 = sdCone(h, p0, r.x, p1, r.y).x;
        float d1 = sdCone(h, p1, r.y * 1.03, p2, r.z).x;
        float d2 = sdCone(h, p2, r.z * 1.02, p3, r.w).x;
        float dd = smin(d0, d1, 0.05);
        dd = smin(dd, d2, 0.04);
        dd = smin(dd, length(h - p1) - r.y * 1.035, 0.07);
        dd = smin(dd, length(h - p2) - r.z * 1.03, 0.06);
        vec3 s0 = normalize(p1 - p0);
        vec3 s1 = normalize(p2 - p1);
        vec3 s2 = normalize(p3 - p2);
        float crease = jointCrease(h, p1, normalize(s0 + s1), lat, 0.018)
                + jointCrease(h, p2, normalize(s1 + s2), lat, 0.015);
        dd += crease * 0.0055;
        d = smin(d, dd, f == 4 ? 0.16 : 0.1);

        vec3 back = -normalize(cross(lat, s2));
        float len = length(p3 - p2);
        vec3 c = p3 - s2 * (len * 0.3) + back * (r.w * 0.8);
        vec3 rel = h - c;
        vec3 side = cross(s2, back);
        vec3 local = vec3(dot(rel, side), dot(rel, s2), dot(rel, back));
        local.z += local.x * local.x * 2.2;
        nail = min(nail, sdEllipsoid(local, vec3(r.w * 0.8, len * 0.4, r.w * 0.24)));
    }
    if (nail < d + 0.003) {
        return vec2(min(d, nail), 2.0);
    }
    return vec2(d, 1.0);
}

// ------------------------------------------------------------------ phone (P units)

float keys2d(vec2 p) {
    float d = length(p - KEY_OK) - 0.19;
    d = min(d, length(p - KEY_L) - 0.13);
    d = min(d, length(p - KEY_R) - 0.13);
    d = min(d, sdRoundRect(vec2(abs(p.x), p.y) - vec2(0.33, -0.95), vec2(0.14, 0.034), 0.034));
    d = min(d, sdRoundRect(vec2(abs(p.x), p.y) - vec2(0.2, -1.17), vec2(0.1, 0.028), 0.028));
    return d;
}

float phone(vec3 q) {
    float r2 = sdRoundRect(q.xy, vec2(PW, PH), RC);
    vec2 w = vec2(r2 + RE, abs(q.z) - PT + RE);
    float d = length(max(w, vec2(0.0))) + min(max(w.x, w.y), 0.0) - RE;
    if (q.z > PT - 0.06 && d < 0.06) {
        // the display window, sunk a hair into the face
        float scr = sdRoundRect(q.xy - SCR_C, SCR_H, 0.05);
        d = max(d, -max(scr, PT - 0.008 - q.z));
        // earpiece slot
        float sp = sdRoundRect(q.xy - vec2(0.0, 1.235), vec2(0.13, 0.014), 0.014);
        d = max(d, -max(sp, PT - 0.02 - q.z));
        // keys standing on the face; the power key (right) goes down when pressed
        float top = PT + KEY_TOP - (length(q.xy - KEY_R) < 0.15 ? uPress * 0.012 : 0.0);
        float k2 = keys2d(q.xy);
        float kd = max(k2 + 0.006, q.z - top + 0.006) - 0.006;
        d = min(d, kd);
        // a fine groove around the round keys
        float ring = min(abs(length(q.xy - KEY_OK) - 0.215), min(abs(length(q.xy - KEY_L) - 0.155), abs(length(q.xy - KEY_R) - 0.155))) - 0.006;
        d = max(d, -max(ring, PT - 0.006 - q.z));
    }
    return d;
}

// ------------------------------------------------------------------ scene (stage units)

vec3 toP(vec3 p) {
    return uRigT * ((p - uRigPos) / uRigScale);
}

vec2 handP(vec3 q) {
    vec3 l = uHandT * q + uHandC;
    vec2 h = handModel(l);
    float fore = sdCone(q, uElbow, 0.64, uWrist, 0.42).x;
    float dh = smin(h.x, fore, 0.3);
    return vec2(dh, h.x < fore + 0.02 ? h.y : 1.0);
}

vec2 scene(vec3 p) {
    vec3 q = toP(p);
    float ph = phone(q);
    vec2 h = handP(q);
    if (ph < h.x) {
        return vec2(ph * uRigScale, 3.0);
    }
    return vec2(h.x * uRigScale, h.y);
}

float sceneD(vec3 p) {
    return scene(p).x;
}

vec3 calcNormal(vec3 p, float e) {
    vec3 k1 = vec3(1.0, -1.0, -1.0);
    vec3 k2 = vec3(-1.0, -1.0, 1.0);
    vec3 k3 = vec3(-1.0, 1.0, -1.0);
    vec3 k4 = vec3(1.0, 1.0, 1.0);
    return normalize(k1 * sceneD(p + k1 * e) + k2 * sceneD(p + k2 * e) + k3 * sceneD(p + k3 * e) + k4 * sceneD(p + k4 * e));
}

float softShadow(vec3 ro, vec3 rd, float k) {
    float res = 1.0;
    float t = 0.02 * uRigScale;
    for (int i = 0; i < SHADOW_STEPS; i++) {
        float h = sceneD(ro + rd * t);
        res = min(res, k * h / t);
        t += clamp(h, 0.03, 0.5);
        if (res < 0.002 || t > 8.0) {
            break;
        }
    }
    return saturate1(res);
}

float calcAO(vec3 p, vec3 n) {
    float occ = 0.0;
    float w = 1.0;
    for (int i = 1; i <= 4; i++) {
        float h = (0.03 + 0.08 * float(i)) * uRigScale;
        occ += (h - sceneD(p + n * h)) * w / uRigScale;
        w *= 0.7;
    }
    return saturate1(1.0 - occ * 2.2);
}

vec2 raySphere(vec3 ro, vec3 rd, vec3 c, float r) {
    vec3 oc = ro - c;
    float b = dot(oc, rd);
    float cc = dot(oc, oc) - r * r;
    float h = b * b - cc;
    if (h < 0.0) {
        return vec2(FAR, -FAR);
    }
    h = sqrt(h);
    return vec2(-b - h, -b + h);
}

vec2 rayCapsule(vec3 ro, vec3 rd, vec3 a, vec3 b, float r) {
    vec3 ba = b - a;
    vec3 oa = ro - a;
    float baba = dot(ba, ba);
    float bard = dot(ba, rd);
    float baoa = dot(ba, oa);
    float rdoa = dot(rd, oa);
    float oaoa = dot(oa, oa);
    float qa = baba - bard * bard;
    float qb = baba * rdoa - baoa * bard;
    float qc = baba * oaoa - baoa * baoa - r * r * baba;
    float h = qb * qb - qa * qc;
    if (h < 0.0 || abs(qa) < 1.0e-8) {
        return vec2(FAR, -FAR);
    }
    h = sqrt(h);
    float t0 = (-qb - h) / qa;
    float t1 = (-qb + h) / qa;
    vec2 sa = raySphere(ro, rd, a, r);
    vec2 sb = raySphere(ro, rd, b, r);
    return vec2(min(t0, min(sa.x, sb.x)), max(t1, max(sa.y, sb.y)));
}

// ------------------------------------------------------------------ shading

const vec3 KEY = vec3(-0.5, 0.7, 0.52);

// what the glossy surfaces reflect: a dark room, the bright window high on the left, the glow behind
vec3 envLight(vec3 r, vec3 acc) {
    vec3 c = lin(vec3(0.02, 0.022, 0.03)) + lin(vec3(0.1, 0.11, 0.14)) * saturate1(r.y * 0.5 + 0.5) * 0.35;
    vec3 win = normalize(vec3(-0.55, 0.75, 0.35));
    float s = saturate1(dot(r, win));
    c += lin(vec3(0.9, 0.93, 1.0)) * (pow(s, 40.0) * 2.2 + pow(s, 6.0) * 0.12);
    c += acc * saturate1(-r.z * 0.6 + 0.2) * 0.05 * (0.4 + uPower);
    return c;
}

// light of the display on whatever is in front of it
vec3 screenLight(vec3 p, vec3 n) {
    if (uPower < 0.01) {
        return vec3(0.0);
    }
    vec3 lp = uScreenPos - p;
    float ld = length(lp) + 1.0e-4;
    vec3 l = lp / ld;
    float facing = saturate1(dot(-l, uScreenN) * 1.4 + 0.15);
    float lam = saturate1(dot(n, l) * 0.8 + 0.2);
    float s = uRigScale;
    return uScreenTint * uPower * lam * facing * 1.4 / (1.0 + ld * ld / (s * s) * 2.0);
}

vec3 shadeSkin(vec3 p, vec3 n, vec3 rd, float mat, vec3 acc, vec3 acc2, float sh, float ao) {
    vec3 L = normalize(KEY);
    vec3 hl = uHandT * toP(p) + uHandC;
    float ndl = dot(n, L);
    float ndv = saturate1(-dot(n, rd));

    vec3 albedo = lin(vec3(0.93, 0.79, 0.67));
    float tip = 0.0;
    for (int f = 0; f < 5; f++) {
        vec3 t = uDig[f * 4 + 3] - hl;
        tip = max(tip, exp(-dot(t, t) / 0.05));
    }
    albedo = mix(albedo, lin(vec3(0.93, 0.68, 0.6)), tip * 0.55);
    float mottle = vnoise3(hl * 9.0) * 0.6 + vnoise3(hl * 23.0) * 0.4;
    albedo *= 0.94 + 0.12 * mottle;
    float lines = palmLines(hl);
    albedo = mix(albedo, albedo * lin(vec3(0.84, 0.72, 0.68)), saturate1(lines * 0.6));
    if (mat > 1.5) {
        albedo = lin(vec3(0.95, 0.83, 0.79));
    }

    vec3 wrap = vec3(0.42, 0.22, 0.14);
    vec3 diff = clamp((vec3(ndl) + wrap) / (vec3(1.0) + wrap), 0.0, 1.0);
    vec3 shadowTint = vec3(sh, pow(sh, 1.25), pow(sh, 1.45));
    vec3 key = lin(vec3(1.0, 0.94, 0.86)) * 1.25 * diff * shadowTint;
    vec3 sky = mix(lin(vec3(0.62, 0.6, 0.66)), lin(vec3(0.75, 0.55, 0.45)), 0.45) * (0.55 + 0.45 * n.y) * 0.22 * ao;
    vec3 fill = mix(lin(vec3(1.0, 0.9, 0.84)), acc2, 0.15)
            * saturate1(dot(n, normalize(vec3(0.5, -0.45, 0.75))) * 0.5 + 0.2) * 0.1 * ao;
    vec3 rimL = normalize(vec3(0.65, 0.35, -0.7));
    float rim = pow(1.0 - ndv, 3.0) * saturate1(dot(n, rimL) * 0.7 + 0.3);
    vec3 rimC = mix(acc, vec3(1.0, 0.85, 0.75), 0.45) * rim * (0.35 + 0.35 * uPower);
    vec3 sss = lin(vec3(0.85, 0.38, 0.28)) * saturate1(1.0 - abs(ndl + 0.1) * 1.6) * 0.14 * ao;
    vec3 col = albedo * (key + sky + fill + sss + screenLight(p, n) * ao) + rimC * albedo * 1.4;

    vec3 H = normalize(L - rd);
    float ndh = saturate1(dot(n, H));
    float fres = 0.028 + 0.972 * pow(1.0 - ndv, 5.0);
    float gloss = mat > 1.5 ? 140.0 : 34.0;
    float specK = mat > 1.5 ? 1.1 : 0.22;
    float spec = pow(ndh, gloss) * specK * (gloss + 8.0) / 60.0 * sh;
    col += vec3(spec) * (0.4 + fres) * (1.0 - lines * 0.6);
    col += mix(acc, vec3(1.0), 0.5) * fres * 0.05 * ao;
    return col;
}

vec3 shadePhone(vec3 p, vec3 n, vec3 rd, vec3 acc, vec3 acc2, float sh, float ao) {
    vec3 q = toP(p);
    vec3 nq = uRigT * n;
    vec3 L = normalize(KEY);
    vec3 r = reflect(rd, n);
    float ndv = saturate1(-dot(n, rd));
    float fres = 0.04 + 0.96 * pow(1.0 - ndv, 5.0);
    float ndl = saturate1(dot(n, L));
    vec3 H = normalize(L - rd);
    float ndh = saturate1(dot(n, H));
    vec3 keyC = lin(vec3(1.0, 0.95, 0.88)) * 1.2;

    float scr = sdRoundRect(q.xy - SCR_C, SCR_H, 0.05);
    bool front = nq.z > 0.6 && q.z > PT - 0.03;
    if (front && scr < 0.0) {
        // the display: emissive pixels under a sheet of glass
        vec2 uv = (q.xy - (SCR_C - SCR_H)) / (2.0 * SCR_H);
        vec3 px = lin(texture(uScreen, uv).rgb);
        float inner = smoothstep(0.0, -0.025, scr);
        vec3 col = px * uPower * 1.25 * (0.55 + 0.45 * inner);
        // an unlit panel is not pure black: a deep blue-grey
        col += lin(vec3(0.012, 0.014, 0.02)) * (1.0 - uPower * 0.5);
        col += envLight(r, acc) * (0.03 + fres * 0.9) * mix(1.0, sh, 0.6);
        col += keyC * pow(ndh, 220.0) * 2.0 * sh;
        return col;
    }

    float k2 = keys2d(q.xy);
    bool isKey = front && k2 < 0.004 && q.z > PT + 0.002;
    vec3 base;
    float gloss;
    float specK;
    float refl;
    if (isKey) {
        base = lin(vec3(0.03, 0.032, 0.036));
        gloss = 90.0;
        specK = 0.9;
        refl = 0.5;
    } else if (front) {
        // piano-black face
        base = lin(vec3(0.016, 0.017, 0.02));
        gloss = 160.0;
        specK = 1.4;
        refl = 1.0;
    } else {
        // the frame: anodised metal, a hint of the accent
        base = mix(lin(vec3(0.12, 0.125, 0.135)), acc * 0.35, 0.18);
        gloss = 48.0;
        specK = 1.0;
        refl = 0.8;
    }
    vec3 col = base * (keyC * ndl * sh + lin(vec3(0.3, 0.32, 0.38)) * 0.18 * ao + screenLight(p, n) * 0.3);
    col += keyC * pow(ndh, gloss) * specK * (gloss + 8.0) / 80.0 * sh;
    col += envLight(r, acc) * mix(0.04, 1.0, fres) * refl * ao;
    if (!front) {
        // brushed highlights along the frame
        col += lin(vec3(0.85, 0.9, 1.0)) * pow(saturate1(dot(r, normalize(vec3(-0.4, 0.8, 0.45)))), 18.0) * 0.25 * ao;
    }
    if (isKey) {
        // the rings of the round keys light up with the phone
        float ring = min(abs(length(q.xy - KEY_OK) - 0.17), min(abs(length(q.xy - KEY_L) - 0.11), abs(length(q.xy - KEY_R) - 0.11)));
        float glyph = exp(-ring * ring / 0.00009);
        vec3 tint = length(q.xy - KEY_R) < 0.15 ? mix(acc, vec3(1.0, 0.35, 0.3), 0.55) : mix(acc, acc2, 0.3);
        col += tint * glyph * (0.08 + 0.9 * uPower);
    }
    return col;
}

void main() {
    float aspect = uRes.x / uRes.y;
    vec2 ndc = vec2((vUv.x * 2.0 - 1.0) * aspect, vUv.y * 2.0 - 1.0);
    vec3 ro = vec3(0.0, 0.0, CAM_Z);
    vec3 rd = normalize(vec3(ndc * TAN_HALF, -1.0));

    vec2 b0 = raySphere(ro, rd, uBound.xyz, uBound.w);
    vec2 b1 = rayCapsule(ro, rd, uCapA, uCapB, uCapR);
    float t0 = min(b0.x, b1.x);
    float t1 = max(b0.y, b1.y);
    if (t1 < t0 || t1 < 0.0) {
        fragColor = vec4(0.0);
        return;
    }
    t0 = max(t0, 0.0);
    float pix = 2.0 * TAN_HALF / uTarget;
    float t = t0;
    float mat = 0.0;
    bool hit = false;
    float dmin = FAR;
    float tmin = t0;
    for (int i = 0; i < MARCH_STEPS; i++) {
        vec2 h = scene(ro + rd * t);
        float eps = pix * t * 0.35;
        if (h.x < dmin) {
            dmin = h.x;
            tmin = t;
        }
        if (h.x < eps) {
            hit = true;
            mat = h.y;
            break;
        }
        t += h.x * 0.9;
        if (t > t1) {
            break;
        }
    }
    float cover = 1.0;
    if (!hit) {
        // the silhouette is smoothed with the closest approach of the missed rays
        float w = pix * tmin * 1.2;
        cover = 1.0 - saturate1(dmin / w);
        if (cover <= 0.0) {
            fragColor = vec4(0.0);
            return;
        }
        t = tmin;
        mat = scene(ro + rd * t).y;
    }
    vec3 p = ro + rd * t;
    vec3 n = calcNormal(p, max(0.0006, pix * t * 0.5));
    vec3 acc = lin(uAccent);
    vec3 acc2 = lin(uAccent2);
    vec3 L = normalize(KEY);
    float sh = softShadow(p + n * 0.01 * uRigScale, L, 10.0);
    float ao = calcAO(p, n);
    vec3 col = mat > 2.5 ? shadePhone(p, n, rd, acc, acc2, sh, ao) : shadeSkin(p, n, rd, mat, acc, acc2, sh, ao);
    // the far end of the forearm sinks into the dark at the bottom
    float depthFade = smoothstep(-6.5, -3.0, p.y);
    col *= mix(0.25, 1.0, depthFade);
    col *= uFade;
    fragColor = vec4(col * cover, cover);
}
