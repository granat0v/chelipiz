#version 330 core
// The night meadow behind the menu: a real 3D field of white umbels under heavy
// drifting clouds, moon light from behind them, rolling fog and a slow living wind.
in vec2 vUv;
out vec4 fragColor;

uniform vec2 uRes;
uniform float uTime;
uniform vec2 uMouse;   // -1..1 parallax
uniform float uGrow;   // 0..1 how much of the field has grown (intro)
uniform float uDim;    // extra darkening (splash layers)

// ------------------------------------------------------------------ noise

float hash12(vec2 p) {
    vec3 p3 = fract(vec3(p.xyx) * 0.1031);
    p3 += dot(p3, p3.yzx + 33.33);
    return fract((p3.x + p3.y) * p3.z);
}

vec2 hash22(vec2 p) {
    vec3 p3 = fract(vec3(p.xyx) * vec3(0.1031, 0.1030, 0.0973));
    p3 += dot(p3, p3.yxz + 33.33);
    return fract((p3.xx + p3.yz) * p3.zy);
}

float vnoise(vec2 p) {
    vec2 i = floor(p), f = fract(p);
    f = f * f * (3.0 - 2.0 * f);
    float a = hash12(i), b = hash12(i + vec2(1, 0));
    float c = hash12(i + vec2(0, 1)), d = hash12(i + vec2(1, 1));
    return mix(mix(a, b, f.x), mix(c, d, f.x), f.y);
}

float fbm(vec2 p) {
    float v = 0.0, a = 0.5;
    mat2 r = mat2(0.8, -0.6, 0.6, 0.8);
    for (int i = 0; i < 5; i++) {
        v += a * vnoise(p);
        p = r * p * 2.02 + 17.7;
        a *= 0.52;
    }
    return v;
}

// ------------------------------------------------------------------ sky

vec3 skyColor(vec3 rd, float t) {
    vec3 top = vec3(0.010, 0.022, 0.062);
    vec3 mid = vec3(0.038, 0.082, 0.178);
    vec3 low = vec3(0.135, 0.225, 0.392);
    vec3 col = mix(mix(top, mid, smoothstep(0.62, 0.10, rd.y)), low, smoothstep(0.02, -0.06, rd.y));
    float glow = exp(-6.0 * length(rd.xz / max(0.12, rd.y + 0.22) - vec2(0.85, 1.25)));
    col += vec3(0.105, 0.150, 0.235) * glow;

    if (rd.y > 0.012) {
        vec2 wind = vec2(0.0105, 0.0038) * t;
        vec2 uv = rd.xz / (rd.y + 0.16) * 0.42 + wind;
        vec2 warp = vec2(fbm(uv * 1.7 + 3.1), fbm(uv * 1.7 - 8.7)) - 0.5;
        float n = fbm(uv * 1.05 + warp * 0.9);
        float mass = smoothstep(0.30, 0.82, n);
        float shade = fbm(uv * 2.6 + 11.0 - wind * 1.6);
        vec3 dark = vec3(0.042, 0.072, 0.142);
        vec3 lit = vec3(0.195, 0.265, 0.415);
        vec3 cloud = mix(dark, lit, shade * shade * 1.35);
        cloud += vec3(0.11, 0.14, 0.21) * pow(max(shade - 0.22, 0.0), 2.4) * 1.8;
        float edgeFade = smoothstep(0.012, 0.10, rd.y) * (1.0 - smoothstep(0.62, 1.0, rd.y) * 0.35);
        col = mix(col, cloud, mass * 0.95 * edgeFade);

        vec2 uv2 = rd.xz / (rd.y + 0.30) * 0.9 + wind * 0.5 + 27.0;
        float n2 = smoothstep(0.42, 0.95, fbm(uv2 * 0.8));
        col = mix(col, vec3(0.095, 0.140, 0.235), n2 * 0.35 * smoothstep(0.05, 0.45, rd.y));

        float open = 1.0 - mass * 0.92;
        vec3 sd = rd * 42.0;
        vec3 cell = floor(sd);
        float h = fract(sin(dot(cell, vec3(12.9898, 78.233, 37.719))) * 43758.5453);
        float star = step(0.9955, h);
        float tw = 0.5 + 0.5 * sin(t * (0.8 + 2.6 * fract(h * 7.0)) + h * 40.0);
        col += vec3(0.62, 0.70, 0.92) * star * tw * open * smoothstep(0.02, 0.30, rd.y) * 0.85;
    }
    return col;
}

// ------------------------------------------------------------------ wind

vec2 windAt(vec2 xz, float t) {
    float w1 = fbm(xz * 0.19 + vec2(t * 0.075, t * 0.026));
    float w2 = fbm(xz * 0.48 - vec2(t * 0.105, -t * 0.042) + 31.0);
    return (vec2(w1, w2) - 0.5) * (0.65 + 0.85 * w2);
}

// ------------------------------------------------------------------ flower field
// March over the ground from the horizon towards the camera and project each
// flower head as a billboard: true perspective sizes, ordered occlusion.

vec3 flowerField(vec3 ro, vec3 rd, vec3 fw, vec3 rt, vec3 up, vec2 uv, float tmin, float tmax,
                 vec3 col, float t, float grow) {
    const int STEPS = 46;
    float cell = 1.02;

    for (int i = 0; i < STEPS; i++) {
        float u = (float(i) + 0.5) / float(STEPS);
        float tt = mix(tmax, tmin, pow(u, 1.55));    // far -> near
        vec3 p = ro + rd * tt;
        vec2 xz = p.xz;
        vec2 g = floor(xz / cell);

        for (int k = 0; k < 2; k++) {
            vec2 c = g + vec2(float(k), 0.0);
            vec2 rnd = hash22(c * 1.7 + 13.1);
            vec2 cxz = (c + 0.5) * cell;
            float ptc = fbm(cxz * 0.33 + 7.0);
            if (rnd.x > (0.30 + 0.62 * ptc * ptc) * grow + 0.08) continue;
            float hgt = (0.26 + 0.72 * hash12(c + 7.7)) * grow;
            float rad = 0.062 + 0.088 * hash12(c + 3.3);
            vec2 hxz = (c + 0.10 + 0.80 * rnd) * cell;
            hxz += windAt(hxz, t) * hgt * 0.55;

            vec3 head = vec3(hxz.x, hgt, hxz.y);
            vec3 d = head - ro;
            float tz = dot(d, fw);
            if (tz < 0.35 || tz > tmax + 2.0) continue;
            vec2 s = vec2(dot(d, rt), dot(d, up)) / tz * 1.55;
            float rUv = rad * 1.55 / tz;
            vec2 rel = uv - s;
            float dist = length(rel);
            if (dist > rUv * 1.9) continue;

            // umbel of florets in head-local space
            vec2 fuv = rel / rUv;
            float rr = length(fuv);
            float scallop = 0.80 + 0.20 * vnoise(fuv * 3.4 + rnd.y * 17.0);
            float soft = mix(0.34, 1.0, smoothstep(0.7, 2.4, tz));
            float alpha = smoothstep(scallop + 0.42 * soft, scallop - 0.10 * soft, rr);
            float florets = vnoise(fuv * 2.9 + rnd.y * 31.0) * 0.58 + vnoise(fuv * 6.3 + rnd.y * 13.0) * 0.42;
            florets = smoothstep(0.22, 0.88, florets);
            alpha *= mix(0.34, 1.0, florets);

            float litness = 0.50 + 0.50 * clamp(dot(normalize(vec3(0.55, 0.42, 0.30)), normalize(vec3(fuv, 0.9))), 0.0, 1.0);
            vec3 c3 = mix(vec3(0.26, 0.33, 0.52), vec3(0.88, 0.92, 1.0), litness * (0.32 + 0.68 * florets));
            c3 *= 0.92 + 0.36 * hash12(vec2(rnd.y, 3.7));

            // stem: a soft vertical bar under the head down to the ground
            float gy = dot(vec3(hxz.x, 0.0, hxz.y) - ro, up) / tz * 1.55;
            float along = clamp((s.y - uv.y) / max(s.y - gy, 0.001), 0.0, 1.0);
            float stemW = rUv * 0.16;
            float stem = exp(-pow((uv.x - (s.x + (0.02 * along * sin(t * 0.7 + rnd.y * 6.0)))), 2.0) / (stemW * stemW))
                       * step(uv.y, s.y) * step(gy - 0.01, uv.y) * 0.5;
            alpha = max(alpha, stem);

            float fade = smoothstep(0.0035, 0.010, rUv);      // stop painting sub-pixel dust
            fade *= smoothstep(tmax + 1.5, tmax * 0.55, tt);  // melt into the fog band
            col = mix(col, c3, clamp(alpha * fade * 1.2, 0.0, 1.0));
        }
    }
    return col;
}

// ------------------------------------------------------------------ ground

vec3 groundBase(vec3 ro, vec3 rd, vec3 col) {
    if (rd.y >= -0.005) return col;
    float t = -ro.y / rd.y;
    vec3 p = ro + rd * t;
    float n = fbm(p.xz * 0.65);
    float n2 = vnoise(p.xz * 7.0);
    vec3 soil = mix(vec3(0.020, 0.048, 0.082), vec3(0.038, 0.078, 0.122), n);
    soil *= 0.82 + 0.36 * n2;
    float fog = 1.0 - exp(-t * 0.045);
    col = mix(soil, col, clamp(fog * 1.6, 0.0, 1.0));
    return col;
}

// ------------------------------------------------------------------ grass near camera

vec3 grassBlades(vec3 ro, vec3 rd, float t, vec3 col) {
    float jitter = hash12(gl_FragCoord.xy * 0.7 + 3.0);
    for (int i = 0; i < 0; i++) {
        float s = 1.05 + float(i) * 0.17 + jitter * 0.10;
        vec3 p = ro + rd * s;
        float ph = float(i) * 1.7;
        vec2 sway = windAt(p.xz * 1.6, t * 1.1 + ph) * 0.12;
        float bx = mod(p.x + sway.x + 20.0, 1.35) - 0.675;
        float w = 0.030 + 0.026 * hash12(vec2(ph, 1.0));
        float blade = exp(-bx * bx / w);
        blade *= smoothstep(1.55, 0.10, p.y) * smoothstep(-0.25, 0.42, p.y);
        float fade = 0.5 + 0.5 * hash12(vec2(ph, 2.0));
        col = mix(col, vec3(0.012, 0.030, 0.070), clamp(blade * fade * 0.55, 0.0, 1.0));
    }
    return col;
}

// ------------------------------------------------------------------ main

void main() {
    vec2 frag = vUv * uRes;
    vec2 uv = (frag - 0.5 * uRes) / uRes.y;
    float t = uTime;

    vec2 par = uMouse * vec2(0.055, 0.035);
    float breath = sin(t * 0.16) * 0.5 + sin(t * 0.083 + 2.0) * 0.5;
    vec3 ro = vec3(par.x * 2.0 + breath * 0.13, 1.42 + par.y * 0.8 + breath * 0.05,
                   -t * 0.026);
    vec3 fw = normalize(vec3(par.x * 0.45 + breath * 0.02, -0.055 + par.y * 0.25, 1.0));
    vec3 rt = normalize(cross(fw, vec3(0, 1, 0)));
    vec3 up = cross(rt, fw);
    vec3 rd = normalize(fw * 1.55 + rt * uv.x + up * uv.y);

    vec3 col = skyColor(rd, t);
    col = groundBase(ro, rd, col);

    float tmax = clamp(13.0 / max(0.055, rd.y + 0.13), 5.5, 40.0);
    col = flowerField(ro, rd, fw, rt, up, uv, 1.15, tmax, col, t, clamp(uGrow, 0.03, 1.0));
    col = grassBlades(ro, rd, t, col);

    float fog = 1.0 - exp(-max(0.0, tmax - 2.5) * 0.030);
    float haze = fbm(uv * 2.6 + vec2(t * 0.018, 0.0));
    col = mix(col, vec3(0.075, 0.130, 0.225), fog * (0.50 + 0.32 * haze) * smoothstep(0.30, -0.18, rd.y));

    col = max(col, 0.0);
    col = col * (1.0 + col * 0.55) / (1.0 + col * 1.25);
    float vig = 1.0 - 0.40 * dot(uv * vec2(0.82, 1.0), uv * vec2(0.82, 1.0));
    col *= vig;
    col *= 1.0 - uDim;
    col += (hash12(frag + fract(t) * 293.0) - 0.5) * 0.012;

    fragColor = vec4(pow(max(col, 0.0), vec3(0.94)), 1.0);
}
