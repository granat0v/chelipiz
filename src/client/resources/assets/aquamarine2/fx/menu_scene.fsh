#version 330 core

// The hand holding the phone, as real geometry: a signed distance model ray marched per pixel. The phone is an
// iPhone 6 / SE kind of slab inked like a drawing (paper white body, black lines, the display mapped onto its glass);
// the hand is soft, warm, a little cartoonish and smooth (no hair, no pores), lit with a wrapped diffuse that fakes
// light passing through skin. Both can turn in 3D: the rig gives a 2D placement on the screen (centre, size, roll)
// and a tilt (yaw, pitch) of the phone around its middle, seen through a perspective camera.
//
// Phone space: units of half the phone's height, x right, y up, z towards the viewer, origin in the middle of the
// phone. The front glass is the plane z = T. Output premultiplied. MenuShaders prepends menu_common.glsl.
//
// Cost: the march only runs inside the bounds of the model (a box test per pixel) and every finger is skipped
// cheaply while the point is far from it.

in vec2 vUv;
out vec4 fragColor;

uniform sampler2D uScreen;    // what the display shows, sRGB, bottom row first
uniform vec2 uRigPos;         // phone centre, ndc (x scaled by the aspect)
uniform float uRigScale;      // ndc per phone unit, in the plane of the phone
uniform float uRigRot;        // roll, radians, counter-clockwise
uniform vec2 uTilt;           // yaw (around y), pitch (around x), radians
uniform float uCamD;          // distance of the camera from the phone plane, phone units
uniform float uPower;         // backlight 0..1.15
uniform vec3 uKeys;           // y: pressed amount of the home button
uniform vec3 uScreenTint;     // linear, rough colour of the display

// the phone (MenuRig keeps the same numbers)
const vec3 PHONE = vec3(0.48, 1.0, 0.052);  // half extents
const float CORNER = 0.105;                  // corner radius seen from the front
const float EDGE = 0.045;                    // rounding of the sides
const vec4 DISPLAY = vec4(-0.405, -0.70, 0.405, 0.74);  // x0 y0 x1 y1 on the glass
const vec2 HOME = vec2(0.0, -0.852);
const float HOME_R = 0.074;

const int MAT_PHONE = 0;
const int MAT_SKIN = 1;

// ------------------------------------------------------------------ distance functions

float sdRoundBox3(vec3 p, vec3 b, float r) {
    vec3 q = abs(p) - b + r;
    return length(max(q, 0.0)) + min(max(q.x, max(q.y, q.z)), 0.0) - r;
}

// a slab rounded like a phone: big corners in xy, smaller rounding on the sides
float sdPhone(vec3 p) {
    vec2 q2 = abs(p.xy) - PHONE.xy + CORNER;
    float d2 = length(max(q2, 0.0)) + min(max(q2.x, q2.y), 0.0) - CORNER;
    vec2 w = vec2(d2 + EDGE, abs(p.z) - PHONE.z + EDGE);
    return length(max(w, 0.0)) + min(max(w.x, w.y), 0.0) - EDGE;
}

// cone between two spheres (iq)
float sdRoundCone(vec3 p, vec3 a, vec3 b, float r1, float r2) {
    vec3 ba = b - a;
    float l2 = dot(ba, ba);
    float rr = r1 - r2;
    float a2 = l2 - rr * rr;
    float il2 = 1.0 / l2;
    vec3 pa = p - a;
    float y = dot(pa, ba);
    float z = y - l2;
    vec3 xv = pa * l2 - ba * y;
    float x2 = dot(xv, xv);
    float y2 = y * y * l2;
    float z2 = z * z * l2;
    float k = sign(rr) * rr * rr * x2;
    if (sign(z) * a2 * z2 > k) return sqrt(x2 + z2) * il2 - r2;
    if (sign(y) * a2 * y2 < k) return sqrt(x2 + y2) * il2 - r1;
    return (sqrt(x2 * a2 * il2) + y * rr) * il2 - r1;
}

float sdEllipsoid(vec3 p, vec3 r) {
    float k0 = length(p / r);
    float k1 = length(p / (r * r));
    return k0 * (k0 - 1.0) / k1;
}

float smin(float a, float b, float k) {
    float h = max(k - abs(a - b), 0.0) / k;
    return min(a, b) - h * h * k * 0.25;
}

// one finger: three phalanges through four joints, tapering; nail side bookkeeping via t
float finger(vec3 p, vec3 j0, vec3 j1, vec3 j2, vec3 j3, float r) {
    float d = sdRoundCone(p, j0, j1, r * 1.08, r);
    d = smin(d, sdRoundCone(p, j1, j2, r, r * 0.93), 0.03);
    d = smin(d, sdRoundCone(p, j2, j3, r * 0.93, r * 0.84), 0.025);
    return d;
}

// The fingers wrap the left edge from behind, their tips coming round onto the front; the thumb runs up the right
// edge in front; the palm is behind the phone, its heel and the wrist below it on the right, the forearm going off
// down and to the right.
const float BACK = -PHONE.z;

// nail of the nearest digit: .x how much of the nail plate the point is on, yzw the outward direction
vec4 gNail;
// skin crease of the nearest digit at its last joint (0..1)
float gCrease;

// a nail plate lying on the back of a fingertip: centre c, along the finger dir, outward n
float nailPlate(vec3 p, vec3 c, vec3 dir, vec3 n, float r) {
    vec3 side = normalize(cross(dir, n));
    vec3 q = vec3(dot(p - c, side), dot(p - c, dir), dot(p - c, n));
    // a little curved across, like a real nail
    q.z += q.x * q.x * 2.2;
    return sdEllipsoid(q, vec3(r * 0.6, r * 0.78, r * 0.16));
}

float fingers(vec3 p) {
    float d = 1.0e3;
    for (int i = 0; i < 4; i++) {
        float fi = float(i);
        // index, middle, ring, little: y of the knuckle, thickness, length, a slight fan
        float y = 0.47 - fi * 0.335;
        float r = i == 3 ? 0.084 : (i == 0 ? 0.097 : (i == 1 ? 0.102 : 0.098));
        float len = i == 3 ? 0.84 : (i == 1 ? 1.04 : (i == 2 ? 0.98 : 1.0));
        float fan = (fi - 1.5) * -0.035;
        vec3 j0 = vec3(0.27, y - 0.06 * fi, BACK - r - 0.05);
        vec3 j1 = vec3(-PHONE.x + 0.1 - 0.06 * len, y + fan * 0.5, BACK - r * 0.95);
        vec3 j2 = vec3(-PHONE.x - r * 0.82, y + fan * 0.9, -0.01);
        // the little finger is too short to come round: it stays on the side
        vec3 j3 = i == 3 ? vec3(-PHONE.x - r * 0.05, y + fan - 0.02, PHONE.z + r * 0.45)
                         : vec3(-PHONE.x + 0.035, y + fan - 0.012, PHONE.z + r * 0.62);
        vec3 c = (j0 + j3) * 0.5;
        if (length(p.xy - c.xy) > 0.9) continue;
        float f = finger(p, j0, j1, j2, j3, r);
        vec3 dir = normalize(j3 - j2);
        vec3 out_ = normalize(vec3(-dir.z, 0.0, dir.x));
        vec3 nc = j3 - dir * (r * 0.3) + out_ * (r * 0.78);
        float nl = nailPlate(p, nc, dir, out_, r);
        float fn = smin(f, nl, 0.012);
        if (fn < d) {
            d = fn;
            gNail = vec4(smoothstep(0.004, -0.002, nl - f), out_);
            // the crease where the last phalanx bends, on the back of the finger
            float along = dot(p - j2, normalize(j2 - j1));
            gCrease = exp(-pow(along / (r * 0.16), 2.0)) * smoothstep(0.0, 0.6, dot(normalize(p - j2), out_));
        }
    }
    return d;
}

float handSdf(vec3 p) {
    // palm: a slim, hand-shaped slab behind the lower right of the phone, tapering into the knuckles
    vec3 pc = p - vec3(0.40, -0.18, BACK - 0.14);
    float d = sdRoundBox3(pc, vec3(0.21, 0.38, 0.052), 0.08);
    // thenar eminence (the muscle at the base of the thumb) and the heel of the palm under it
    d = smin(d, sdEllipsoid(p - vec3(0.58, -0.5, BACK - 0.09), vec3(0.18, 0.24, 0.13)), 0.085);
    d = smin(d, sdEllipsoid(p - vec3(0.66, -0.74, BACK - 0.18), vec3(0.19, 0.16, 0.14)), 0.085);
    // wrist and forearm: a slim column going down and back, so the perspective shrinks it and the bottom
    // of the frame cuts it off; it never bulges toward the viewer as a fat sausage
    d = smin(d, sdRoundCone(p, vec3(0.74, -0.88, BACK - 0.18), vec3(0.84, -1.25, BACK - 0.22), 0.085, 0.07), 0.07);
    d = smin(d, sdRoundCone(p, vec3(0.84, -1.25, BACK - 0.22), vec3(0.98, -1.75, BACK - 0.42), 0.07, 0.085), 0.07);
    // a hint of the wrist bone on the outer side
    d = smin(d, sdEllipsoid(p - vec3(0.82, -1.08, BACK - 0.02), vec3(0.045, 0.05, 0.04)), 0.07);
    // thumb: from the ball, bending at its two joints, the tip leaning over the edge of the glass
    vec3 t0 = vec3(0.68, -0.6, BACK - 0.06);
    vec3 t1 = vec3(0.67, -0.2, PHONE.z * 0.1);
    vec3 t2 = vec3(0.61, 0.13, PHONE.z + 0.035);
    vec3 t3 = vec3(0.535, 0.43, PHONE.z + 0.07);
    float th = sdRoundCone(p, t0, t1, 0.14, 0.115);
    th = smin(th, sdRoundCone(p, t1, t2, 0.115, 0.108), 0.03);
    th = smin(th, sdRoundCone(p, t2, t3, 0.108, 0.094), 0.02);
    d = smin(d, th, 0.1);
    vec3 tdir = normalize(t3 - t2);
    vec3 tout = normalize(vec3(0.35, 0.0, 0.94) - tdir * dot(vec3(0.35, 0.0, 0.94), tdir));
    float tn = nailPlate(p, t3 - tdir * 0.03 + tout * 0.074, tdir, tout, 0.094);
    float thn = smin(th, tn, 0.012);
    d = smin(d, thn, 0.012);
    vec4 thumbNail = vec4(smoothstep(0.004, -0.002, tn - th), tout);
    float thumbCrease = exp(-pow(dot(p - t2, normalize(t2 - t1)) / 0.018, 2.0)) * smoothstep(0.0, 0.6, dot(normalize(p - t2), tout));
    float f = fingers(p);
    if (f >= thn) {
        gNail = thumbNail;
        gCrease = thumbCrease;
    }
    // fingers melt into the palm at the knuckles only
    float all_ = smin(d, f, 0.05);
    // nails and creases only where that digit is the surface
    float w = smoothstep(0.012, 0.0, min(f, thn) - all_);
    gNail.x *= w;
    gCrease *= w;
    return all_;
}

// whole scene: distance and material
float sceneSdf(vec3 p, out int mat) {
    float h = handSdf(p);
    float ph = sdPhone(p);
    // the power button on the top edge
    ph = min(ph, sdRoundBox3(p - vec3(0.24, PHONE.y + 0.004, 0.0), vec3(0.075, 0.012, 0.018), 0.01));
    if (ph < h) {
        mat = MAT_PHONE;
        return ph;
    }
    mat = MAT_SKIN;
    return h;
}

float mapD(vec3 p) {
    int m;
    return sceneSdf(p, m);
}

vec3 calcNormal(vec3 p) {
    const vec2 k = vec2(1.0, -1.0);
    const float e = 0.0012;
    return normalize(k.xyy * mapD(p + k.xyy * e) + k.yyx * mapD(p + k.yyx * e)
            + k.yxy * mapD(p + k.yxy * e) + k.xxx * mapD(p + k.xxx * e));
}

// a few taps of occlusion along the normal
float occlusion(vec3 p, vec3 n) {
    float o = 0.0;
    float w = 1.0;
    for (int i = 1; i <= 4; i++) {
        float h = 0.03 * float(i);
        o += (h - mapD(p + n * h)) * w;
        w *= 0.7;
    }
    return clamp(1.0 - o * 3.2, 0.0, 1.0);
}

float rayBox(vec3 ro, vec3 rd, vec3 lo, vec3 hi, out float tFar) {
    vec3 inv = 1.0 / rd;
    vec3 t0 = (lo - ro) * inv;
    vec3 t1 = (hi - ro) * inv;
    vec3 tmin = min(t0, t1);
    vec3 tmax = max(t0, t1);
    float tn = max(max(tmin.x, tmin.y), tmin.z);
    tFar = min(min(tmax.x, tmax.y), tmax.z);
    return tFar >= max(tn, 0.0) ? max(tn, 0.0) : -1.0;
}

mat3 rotY(float a) {
    float c = cos(a), s = sin(a);
    return mat3(c, 0.0, -s, 0.0, 1.0, 0.0, s, 0.0, c);
}

mat3 rotX(float a) {
    float c = cos(a), s = sin(a);
    return mat3(1.0, 0.0, 0.0, 0.0, c, s, 0.0, -s, c);
}

// ------------------------------------------------------------------ shading

// the ink of the drawing: lines on the glass around the display, the home button, the earpiece and the camera
float glassInk(vec2 p, float px) {
    float ink = 0.0;
    vec2 dc = (DISPLAY.xy + DISPLAY.zw) * 0.5;
    vec2 dh = (DISPLAY.zw - DISPLAY.xy) * 0.5;
    vec2 q = abs(p - dc) - dh + 0.008;
    float rect = length(max(q, 0.0)) + min(max(q.x, q.y), 0.0) - 0.008;
    ink = max(ink, smoothstep(px * 1.6, px * 0.4, abs(rect)));
    float home = abs(length(p - HOME) - HOME_R);
    ink = max(ink, smoothstep(px * 1.8, px * 0.5, home));
    float homeIn = abs(length(p - HOME) - HOME_R * 0.72);
    ink = max(ink, 0.35 * smoothstep(px * 1.4, px * 0.3, homeIn));
    vec2 ear = p - vec2(0.0, 0.862);
    vec2 eq = abs(ear) - vec2(0.07, 0.0);
    float slot = length(max(eq, 0.0)) - 0.012;
    ink = max(ink, smoothstep(px * 1.2, -px * 0.2, slot));
    float cam = length(p - vec2(0.0, 0.93)) - 0.016;
    ink = max(ink, smoothstep(px * 1.2, -px * 0.2, cam));
    float sensor = length(p - vec2(-0.13, 0.862)) - 0.018;
    ink = max(ink, smoothstep(px * 1.2, -px * 0.2, sensor) * 0.9);
    return ink;
}

vec3 shadePhone(vec3 p, vec3 n, vec3 rd, float px, vec3 L, float ao, out float glow) {
    glow = 0.0;
    vec3 V = -rd;
    float ndl = dot(n, L);
    // toon: paper white in the light, a flat cool grey in the shade, a soft step between
    float lit = smoothstep(-0.1, 0.25, ndl);
    vec3 paper = vec3(0.86, 0.865, 0.88);
    vec3 shade = vec3(0.6, 0.62, 0.68);
    vec3 col = mix(shade, paper, lit) * mix(0.75, 1.0, ao);
    // the side band (aluminium in the drawing) a touch darker, with a drawn line where it meets the faces
    float side = 1.0 - smoothstep(0.55, 0.8, abs(n.z));
    col *= 1.0 - 0.12 * side;
    float seam = smoothstep(0.25, 0.0, abs(abs(n.z) - 0.72));
    col = mix(col, vec3(0.1), 0.6 * seam * step(0.0, n.z + 0.9));
    // brushed metal of the band: a soft gradient along it and a polished chamfer catching the light
    col *= 1.0 + side * (0.06 * sin(p.y * 3.0 + 1.0));
    float chamfer = smoothstep(0.2, 0.0, abs(abs(n.z) - 0.86)) * step(0.0, n.z);
    col += vec3(0.25) * chamfer * smoothstep(-0.2, 0.6, dot(reflect(rd, n), L));

    bool front = n.z > 0.92 && p.z > PHONE.z - 0.01;
    if (front) {
        float ink = glassInk(p.xy, px);
        if (p.x > DISPLAY.x && p.x < DISPLAY.z && p.y > DISPLAY.y && p.y < DISPLAY.w) {
            vec2 suv = vec2((p.x - DISPLAY.x) / (DISPLAY.z - DISPLAY.x), (DISPLAY.w - p.y) / (DISPLAY.w - DISPLAY.y));
            vec3 img = lin(texture(uScreen, vec2(suv.x, 1.0 - suv.y)).rgb);
            vec3 shown = img * (0.95 * min(uPower, 1.15)) + vec3(0.003, 0.0032, 0.004);
            // glass: a broad sheen following the view, two drawn diagonal glints
            float diag = suv.x * 0.8 + suv.y * 0.55;
            float glint = smoothstep(0.035, 0.0, abs(diag - 0.32)) * 0.7 + smoothstep(0.012, 0.0, abs(diag - 0.4)) * 0.5;
            glint *= smoothstep(0.75, 0.2, suv.y) * smoothstep(0.0, 0.15, suv.x);
            vec3 R = reflect(rd, n);
            float sheen = pow(clamp(R.y * 0.6 + R.x * 0.4 + 0.5, 0.0, 1.0), 6.0) * 0.05;
            shown += vec3(0.05, 0.052, 0.058) * glint + vec3(sheen);
            vec2 e = min(suv, 1.0 - suv);
            shown *= 0.82 + 0.18 * smoothstep(0.0, 0.03, min(e.x, e.y * 0.56));
            col = shown;
            glow = 1.0;
        } else {
            // the home button sinks when pressed
            float hb = smoothstep(HOME_R, HOME_R * 0.8, length(p.xy - HOME));
            col *= 1.0 - (0.06 + 0.3 * uKeys.y) * hb;
        }
        col = mix(col, vec3(0.06, 0.065, 0.075), ink);
    }
    // the outline of the drawing where the surface turns away
    float rim = 1.0 - abs(dot(n, V));
    col = mix(col, vec3(0.07), smoothstep(0.72, 0.92, rim));
    return col;
}

vec3 shadeSkin(vec3 p, vec3 n, vec3 rd, vec3 L, float ao, float nail, float crease) {
    vec3 V = -rd;
    float ndl = dot(n, L);
    // warm skin with a sculpted terminator, so the hand reads as a form, not a flat beige sausage
    vec3 skin = vec3(0.82, 0.43, 0.28);
    vec3 deep = vec3(0.34, 0.11, 0.07);
    float wrap = clamp((ndl + 0.3) / 1.3, 0.0, 1.0);
    // a clear two band ramp: a bright lit face, a defined shade side, a soft red glow in the terminator
    float band = smoothstep(0.18, 0.6, wrap);
    vec3 col = mix(deep, skin, band);
    // a warm core light across the lit face, a red glow where the light falls off
    col += vec3(0.30, 0.10, 0.05) * smoothstep(0.2, 0.6, wrap) * smoothstep(0.75, 0.35, wrap) * 0.8;
    vec3 H = normalize(L + V);
    col += vec3(1.0, 0.9, 0.85) * pow(max(dot(n, H), 0.0), 18.0) * 0.1;
    // rim light from behind, in the accent of the theme
    float rim = pow(1.0 - max(dot(n, V), 0.0), 3.0);
    col += lin(uAccent) * rim * 0.22;
    // a cool bounce from below
    col += vec3(0.02, 0.025, 0.04) * clamp(-n.y, 0.0, 1.0);
    // creases at the joints, soft and thin
    col *= 1.0 - 0.32 * crease;
    // nails: glossy plates, pinker at the bed, a pale free edge and a sharp highlight
    vec3 nailCol = vec3(0.7, 0.4, 0.34) * (0.5 + 0.5 * band) + 0.01;
    nailCol += vec3(1.0) * pow(max(dot(n, H), 0.0), 60.0) * 0.18;
    col = mix(col, nailCol, nail * 0.9);
    col *= mix(0.55, 1.0, ao);
    // the display lights the skin in front of it
    vec2 dc = clamp(p.xy, DISPLAY.xy, DISPLAY.zw);
    float near = exp(-length(p.xy - dc) * 6.0) * smoothstep(-0.05, 0.12, p.z) * max(n.z, 0.0);
    col += uScreenTint * near * min(uPower, 1.15) * 0.14;
    // the receding forearm falls softly out of the light (a gentle dim, never a flat beige sausage)
    float far = clamp((-p.y - 1.1) / 1.6, 0.0, 1.0);
    col *= 1.0 - 0.3 * far;
    return col;
}

void main() {
    float aspect = uRes.x / uRes.y;
    vec2 ndc = vec2((vUv.x * 2.0 - 1.0) * aspect, vUv.y * 2.0 - 1.0);
    float cs = cos(uRigRot);
    float sn = sin(uRigRot);
    mat2 unroll = mat2(cs, -sn, sn, cs);
    vec2 plane = unroll * ((ndc - uRigPos) / uRigScale);
    vec3 cam = vec3(unroll * (-uRigPos / uRigScale), uCamD);
    vec3 ro = cam;
    vec3 rd = normalize(vec3(plane, 0.0) - cam);
    // into the frame of the tilted phone
    mat3 tilt = rotY(uTilt.x) * rotX(uTilt.y);
    mat3 toLocal = transpose(tilt);
    ro = toLocal * ro;
    rd = toLocal * rd;
    // size of a pixel at the phone, for antialiasing and line widths
    float px = 2.0 / (uRes.y * uRigScale);

    float tFar;
    float t = rayBox(ro, rd, vec3(-0.75, -6.2, -1.0), vec3(3.4, 1.08, 4.2), tFar);
    if (t < 0.0) {
        fragColor = vec4(0.0);
        return;
    }
    float minD = 1.0e3;
    float minT = t;
    bool hit = false;
    for (int i = 0; i < 96; i++) {
        vec3 p = ro + rd * t;
        float d = mapD(p);
        float pxAt = px * (t / uCamD);
        if (d < minD) {
            minD = d;
            minT = t;
        }
        if (d < pxAt * 0.25) {
            hit = true;
            break;
        }
        t += d * 0.9;
        if (t > tFar) {
            break;
        }
    }
    float pxAt = px * (minT / uCamD);
    vec3 p = ro + rd * (hit ? t : minT);
    // coverage: a miss that passed within a pixel of the surface still covers part of it (antialiased silhouette)
    float cover = hit ? 1.0 : smoothstep(pxAt, 0.0, minD);
    if (cover <= 0.0) {
        fragColor = vec4(0.0);
        return;
    }
    int mat;
    gNail = vec4(0.0);
    gCrease = 0.0;
    sceneSdf(p, mat);
    vec4 nailInfo = gNail;
    float crease = gCrease;
    vec3 n = calcNormal(p);
    float nail = nailInfo.x;
    vec3 L = normalize(toLocal * vec3(-0.55, 0.7, 0.62));
    float ao = occlusion(p, n);
    vec3 col;
    float glow = 0.0;
    if (mat == MAT_PHONE) {
        col = shadePhone(p, n, rd, pxAt, L, ao, glow);
        // the drawing's outer contour: misses near the phone draw ink
        if (!hit) {
            col = vec3(0.05);
        }
    } else {
        col = shadeSkin(p, n, rd, L, ao, nail, crease);
        // the hand has a soft dark edge, never an ink line
        if (!hit) {
            col *= 0.6;
        }
    }
    // the backdrop's dusk: everything a little dimmer and cooler than daylight
    if (glow < 0.5) {
        col *= vec3(0.86, 0.87, 0.92);
    }
    fragColor = vec4(col * uFade * cover, cover);
}
