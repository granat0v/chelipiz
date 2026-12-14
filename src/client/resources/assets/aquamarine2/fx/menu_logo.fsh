#version 330 core
// The Aquamarine mark as a real 3D object: a thick extrusion of the exact glyph
// (signed distance field of the user's logo), dark brushed steel with beveled
// rims, studio softbox reflections and hairline scratches. It breathes and
// turns slowly with a living, uneven motion.
in vec2 vUv;
out vec4 fragColor;

uniform vec2 uRes;
uniform float uTime;
uniform sampler2D uSdf;
uniform vec2 uMouse;   // -1..1 parallax
uniform float uSpin;   // extra yaw (intro), radians
uniform float uLogoY;  // screen offset in uv units (menu layout)
uniform float uLogoScale;

// ------------------------------------------------------------------ noise

float hash12(vec2 p) {
    vec3 p3 = fract(vec3(p.xyx) * 0.1031);
    p3 += dot(p3, p3.yzx + 33.33);
    return fract((p3.x + p3.y) * p3.z);
}

float vnoise(vec2 p) {
    vec2 i = floor(p), f = fract(p);
    f = f * f * (3.0 - 2.0 * f);
    return mix(mix(hash12(i), hash12(i + vec2(1, 0)), f.x),
               mix(hash12(i + vec2(0, 1)), hash12(i + vec2(1, 1)), f.x), f.y);
}

// ------------------------------------------------------------------ glyph sdf
// texture: R,G = 16-bit packed signed distance in [-1..1] (1.0 == 220px of 1024),
// B = coverage. The plane maps to xy in [-1, 1].

// standard SDF convention: negative inside the glyph
float sd2d(vec2 p) {
    vec2 uv = p * 0.5 + 0.5;
    vec4 t = texture(uSdf, uv);
    float d = (t.r * 255.0 * 256.0 + t.g * 255.0) / 65535.0;
    d = d * 2.0 - 1.0;
    d *= -1.367;                     // baked field is positive inside (unit 700px)
    // beyond the plane the distance must keep growing or the march invents ghosts
    vec2 q = max(abs(p) - vec2(1.0), vec2(0.0));
    return d + length(q);
}

const float ZMAX = 0.255;
const float BEVEL = 0.030;

float map(vec3 p) {
    float d2 = sd2d(p.xy);
    float z = abs(p.z);
    // chamfered extrusion: the silhouette shrinks near the top/bottom faces
    return max(d2 + max(z - (ZMAX - BEVEL), 0.0) * 1.35, z - ZMAX);
}

vec3 calcNormal(vec3 p) {
    const vec2 e = vec2(0.0012, 0.0);
    return normalize(vec3(
        map(p + e.xyy) - map(p - e.xyy),
        map(p + e.yxy) - map(p - e.yxy),
        map(p + e.yyx) - map(p - e.yyx)));
}

// ------------------------------------------------------------------ studio environment
// A dark blue room with two softbox strips: the long sweeps on the metal come
// from these reflected along the bevels and sides.

vec3 envColor(vec3 r, float rough) {
    vec3 base = mix(vec3(0.012, 0.016, 0.028), vec3(0.058, 0.082, 0.138),
                    smoothstep(-0.6, 0.9, r.y));
    float az = atan(r.x, r.z);
    float w = 0.26 + rough * 0.75;
    // the softboxes sit at eye level: only bevels and sides sweep through them,
    // the flat top stays dark and reads the ceiling gradient
    float band = smoothstep(0.62, 0.12, r.y) * smoothstep(-0.95, -0.25, r.y);
    float bar1 = exp(-pow((az + 1.05) / w, 2.0)) * band * 2.15;
    float bar2 = exp(-pow((az - 1.45) / (w * 0.62), 2.0)) * band * 1.05;
    // ceiling: dark, with a broad soft gradient across the top face
    float top = smoothstep(0.30, 1.0, r.y) * (0.16 + 0.20 * smoothstep(-0.4, 0.9, r.x));
    // big softbox up-left of the camera: the broad sweep over the face turned to us
    float front = exp(-pow(length(r.xy - vec2(-0.30, 0.55)) / 0.95, 2.0)) * 0.62;
    return base + vec3(1.00, 0.98, 0.95) * bar1 + vec3(0.62, 0.74, 1.00) * bar2
         + vec3(0.30, 0.38, 0.56) * top + vec3(0.52, 0.60, 0.78) * front;
}

// ------------------------------------------------------------------ main

void main() {
    vec2 frag = vUv * uRes;
    vec2 uv = (frag - 0.5 * uRes) / uRes.y;
    uv = (uv - vec2(0.0, uLogoY)) / max(uLogoScale, 0.05);
    float t = uTime;

    // camera: a touch above, like the reference studio shot
    vec3 ro = vec3(0.46 + uMouse.x * 0.14, 1.52 + uMouse.y * 0.11 + 0.03 * sin(t * 0.23), 3.35);
    vec3 ta = vec3(0.0, -0.06 + 0.02 * sin(t * 0.17 + 2.0), 0.0);
    vec3 fw = normalize(ta - ro);
    vec3 rt = normalize(cross(fw, vec3(0, 1, 0)));
    vec3 up = cross(rt, fw);
    vec3 rd = normalize(fw * 1.35 + rt * uv.x + up * uv.y);

    // the mark turns with a slow uneven drift and bobs gently
    float yaw = uSpin + 0.20 + 0.16 * sin(t * 0.12) + 0.05 * sin(t * 0.31 + 1.2);
    float pit = 0.045 + 0.055 * sin(t * 0.09 + 2.1) + 0.02 * sin(t * 0.27);
    float rol = 0.045 * sin(t * 0.071 + 0.6);
    float cy = cos(yaw), sy = sin(yaw);
    float cx = cos(pit), sx = sin(pit);
    float cz = cos(rol), sz = sin(rol);
    mat3 rot = mat3(cz, -sz, 0.0, sz, cz, 0.0, 0.0, 0.0, 1.0)
             * mat3(1.0, 0.0, 0.0, 0.0, cx, -sx, 0.0, sx, cx)
             * mat3(cy, 0.0, sy, 0.0, 1.0, 0.0, -sy, 0.0, cy);
    vec3 bob = vec3(0.0, 0.030 * sin(t * 0.29), 0.0);

    // raymarch in object space
    vec3 roO = rot * (ro - bob);
    vec3 rdO = rot * rd;
    float dist = 0.0;
    float d = 1.0;
    bool hit = false;
    for (int i = 0; i < 90; i++) {
        vec3 p = roO + rdO * dist;
        d = map(p);
        if (d < 0.0009 * max(1.0, dist)) { hit = true; break; }
        dist += min(d * 0.85, 0.25);
        if (dist > 6.0) break;
    }

    vec4 outCol = vec4(0.0);
    if (hit) {
        vec3 p = roO + rdO * dist;
        vec3 n = calcNormal(p);
        vec3 V = -rdO;
        vec3 r = reflect(-V, n);

        // brushed steel: fine anisotropic streaks + sparse hairline scratches
        float brush = vnoise(vec2(p.x * 120.0 + p.z * 40.0, p.y * 10.0)) * 0.5
                    + vnoise(vec2(p.x * 34.0 + p.z * 9.0, p.y * 5.0)) * 0.5;
        float scr = vnoise(vec2(p.x * 220.0 + p.y * 15.0, p.y * 3.0));
        float scratch = smoothstep(0.865, 0.985, scr);
        float rough = 0.32 + (brush - 0.5) * 0.10 + scratch * 0.22;

        // cheap ambient occlusion from the glyph itself
        float ao = clamp(map(p + n * 0.045) / 0.045, 0.0, 1.0);
        ao = mix(0.45, 1.0, ao);

        vec3 F0 = vec3(0.78, 0.79, 0.82);
        vec3 env = envColor(r, rough);
        float fres = pow(1.0 - clamp(dot(n, V), 0.0, 1.0), 5.0);
        vec3 F = F0 + (1.0 - F0) * fres;

        // diffuse: near-black steel with a slight blue-grey tone
        vec3 albedo = vec3(0.040, 0.045, 0.058) * (0.90 + 0.18 * brush);
        vec3 keyDir = normalize(vec3(-0.55, 0.75, 0.42));
        float ndl = clamp(dot(n, keyDir), 0.0, 1.0);
        vec3 col = albedo * (0.32 + 1.35 * ndl) * ao;
        col += env * F * ao * (1.0 - rough * 0.35);
        // the flat top face reads a broad soft gradient, like a big softbox above-left
        float faceTop = smoothstep(0.25, 0.92, abs(n.z));
        float grad = 0.16 + 0.34 * smoothstep(-1.35, 1.05, p.x * 0.80 - p.y * 0.62);
        col += vec3(0.46, 0.55, 0.74) * grad * faceTop * ao;
        col += vec3(0.72, 0.80, 1.0) * scratch * 0.10 * (0.3 + 0.7 * ndl);

        // rim on the outer silhouette
        float rim = pow(1.0 - clamp(dot(n, V), 0.0, 1.0), 3.0);
        col += vec3(0.18, 0.26, 0.45) * rim * 0.35;

        // soft contact glow underneath
        float under = smoothstep(-0.18, -0.42, p.y) * smoothstep(0.30, 0.02, length(p.xz));
        col += vec3(0.05, 0.08, 0.16) * under * 0.6;

        // grade
        col = col * (1.0 + col * 0.6) / (1.0 + col * 1.1);
        float alpha = 1.0;
        outCol = vec4(col, alpha);
    }

    // vignette on the void behind
    float vig = 1.0 - 0.15 * dot(uv, uv);
    fragColor = vec4(outCol.rgb * vig, outCol.a);
}
