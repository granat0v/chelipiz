#version 330 core

// A perspective night trail with hand-built light flowers. The same program carries the one-time white / ink / pixel
// flower intro, so the title scene remains part of the existing OpenGL menu renderer. menu_common.glsl is prepended.

in vec2 vUv;
out vec4 fragColor;

uniform float uIntroActive;
uniform float uIntroTime;
uniform float uHoverFlower;
uniform float uPulseFlower;
uniform float uPulseAge;

const float TAU = 6.28318530718;

float segmentDistance(vec2 p, vec2 a, vec2 b) {
    vec2 ab = b - a;
    float h = clamp(dot(p - a, ab) / max(dot(ab, ab), 1.0e-5), 0.0, 1.0);
    return length(p - a - ab * h);
}

vec3 nightGarden(vec2 uv, float aspect, float time) {
    uv += uDrift * vec2(0.22, 0.12);
    float horizon = 0.565 + 0.012 * sin(uv.x * 5.0 + time * 0.035);
    float skyAmount = smoothstep(horizon - 0.014, horizon + 0.014, uv.y);

    vec3 sky = mix(vec3(0.007, 0.017, 0.048), vec3(0.018, 0.052, 0.12),
                   smoothstep(horizon, 1.02, uv.y));
    float horizonMist = exp(-abs(uv.y - horizon) * 24.0);
    sky += vec3(0.025, 0.073, 0.14) * horizonMist * 0.46;

    // Fine stars in the upper sky; their brightness changes slowly, never flashing.
    vec2 starCell = floor(uv * vec2(172.0, 108.0));
    float starSeed = hash12(starCell + vec2(13.0, 7.0));
    float star = step(0.9968, starSeed);
    float twinkle = 0.48 + 0.52 * sin(time * (0.55 + starSeed) + starSeed * TAU);
    sky += vec3(0.34, 0.54, 0.78) * star * twinkle * 0.34;

    vec2 moonPos = vec2(0.79, 0.82);
    float moonD = length((uv - moonPos) * vec2(aspect, 1.0));
    float moon = 1.0 - smoothstep(0.018, 0.024, moonD);
    float moonGlow = exp(-moonD * 38.0) * 0.22 + exp(-moonD * 9.0) * 0.075;
    sky += vec3(0.43, 0.67, 0.88) * moonGlow;
    sky = mix(sky, vec3(0.76, 0.87, 0.96), moon * 0.88);

    // A distant ridge holds the horizon and lets the path disappear into blue mist.
    float ridgeNoise = fbm4(vec2(uv.x * 3.2, 8.4));
    float ridgeY = horizon + 0.018 + ridgeNoise * 0.045;
    float ridge = 1.0 - smoothstep(ridgeY - 0.006, ridgeY + 0.006, uv.y);
    sky = mix(sky, vec3(0.009, 0.027, 0.064), ridge * 0.68);

    vec3 ground = vec3(0.006, 0.018, 0.031);
    vec2 screen = vec2((uv.x * 2.0 - 1.0) * aspect, uv.y * 2.0 - 1.0);
    vec3 ro = vec3(0.0, 1.34, -0.82);
    vec3 rd = normalize(vec3(screen.x * 0.64, (uv.y - horizon) * 1.78, 1.0));
    if (rd.y < -0.002) {
        float travel = ro.y / -rd.y;
        vec3 world = ro + rd * travel;
        float z = max(0.0, world.z);
        float centre = 0.24 * sin(z * 0.105) + 0.075 * sin(z * 0.31 + 0.7);
        float edge = abs(world.x - centre) - (0.72 + 0.025 * sin(z * 0.17));

        float grassNoise = fbm4(world.xz * 2.35 + vec2(1.7, 0.0));
        float bladeNoise = vnoise2(world.xz * 16.0 + vec2(time * 0.012, 0.0));
        vec3 grass = mix(vec3(0.006, 0.021, 0.031), vec3(0.018, 0.055, 0.071), grassNoise * 0.72);
        grass += vec3(0.006, 0.019, 0.025) * bladeNoise;

        float gravelNoise = fbm4(world.xz * 5.8 + vec2(0.0, 3.1));
        float grit = vnoise2(world.xz * 35.0);
        vec3 path = mix(vec3(0.012, 0.027, 0.055), vec3(0.042, 0.084, 0.13), gravelNoise * 0.8);
        path += vec3(0.011, 0.025, 0.042) * grit;
        float damp = exp(-abs(world.x - centre) * 1.9) * (0.023 + 0.075 * vnoise2(vec2(world.x * 3.0, z * 1.5)));
        path += vec3(0.035, 0.105, 0.18) * damp;

        float pathMask = 1.0 - smoothstep(-0.045, 0.055, edge);
        ground = mix(grass, path, pathMask);
        float edgeLight = exp(-abs(abs(world.x - centre) - 0.72) * 12.0) * 0.08;
        ground += vec3(0.025, 0.11, 0.16) * edgeLight;

        // Camera-height perspective: far gravel and grass soften into the blue horizon haze.
        float fog = smoothstep(5.0, 28.0, z);
        ground = mix(ground, vec3(0.012, 0.034, 0.076), fog * 0.9);
    }

    vec3 col = mix(ground, sky, skyAmount);
    col += vec3(0.012, 0.047, 0.083) * exp(-abs(uv.y - horizon) * 14.0) * 0.45;

    // The focus moves almost imperceptibly with the cursor, like a slow camera settling over the path.
    vec2 focus = (vec2(uv.x - 0.5, uv.y - 0.42) + uDrift * 0.12) * vec2(aspect, 1.0);
    col += mix(lin(uAccent), lin(uAccent2), 0.3) * exp(-dot(focus, focus) * 1.8) * uGlow * 0.034;

    // Foreground and midground daisies are laid in the same perspective as the trail. Their stems and leaves sway;
    // hovering raises their cool bloom, and a click sends one quiet ring through the petals.
    vec2 p = vec2((uv.x * 2.0 - 1.0) * aspect, uv.y * 2.0 - 1.0);
    for (int i = 0; i < 5; i++) {
        float fi = float(i);
        vec2 anchor;
        float size;
        if (i == 0) { anchor = vec2(0.43, 0.75); size = 0.135; }
        else if (i == 1) { anchor = vec2(0.88, 0.76); size = 0.19; }
        else if (i == 2) { anchor = vec2(0.77, 0.46); size = 0.105; }
        else if (i == 3) { anchor = vec2(0.95, 0.43); size = 0.086; }
        else { anchor = vec2(0.42, 0.48); size = 0.083; }

        float sway = sin(time * 0.74 + fi * 1.7) * 0.012;
        vec2 centrePos = vec2((anchor.x * 2.0 - 1.0) * aspect + sway, 1.0 - anchor.y * 2.0);
        float isHover = 1.0 - step(0.25, abs(uHoverFlower - fi));
        float isPulse = 1.0 - step(0.25, abs(uPulseFlower - fi));
        float pulseStrength = isPulse * (1.0 - smoothstep(0.0, 1.12, uPulseAge));
        float bloomScale = 1.0 + 0.045 * isHover + 0.035 * pulseStrength;
        vec2 q = (p - centrePos) / (size * bloomScale);
        q.x += sway * 1.6;

        float angle = atan(q.y, q.x);
        float radius = length(q);
        float contour = 0.39 + 0.13 * cos(7.0 * angle + 0.08 * sin(time + fi));
        float bloomD = radius - contour;
        float aa = max(0.012, fwidth(bloomD) * 1.2);
        float petals = 1.0 - smoothstep(-aa, aa, bloomD);
        float core = 1.0 - smoothstep(0.105, 0.145, radius);

        float stemD = segmentDistance(q, vec2(sway * 0.5, -0.12), vec2(-sway, -1.72));
        float stem = 1.0 - smoothstep(0.035, 0.075, stemD);
        float leafA = length((q - vec2(-0.13, -0.78)) * vec2(1.65, 3.6));
        float leafB = length((q - vec2(0.13, -1.14)) * vec2(1.65, 3.6));
        float leaves = max(1.0 - smoothstep(0.23, 0.31, leafA),
                           1.0 - smoothstep(0.23, 0.31, leafB));

        vec3 green = mix(vec3(0.018, 0.11, 0.09), vec3(0.06, 0.3, 0.22), 0.5 + 0.5 * sin(fi * 1.7));
        col = mix(col, green, max(stem * 0.9, leaves * 0.82));
        float facet = 0.9 + 0.1 * sin(angle * 14.0 + radius * 9.0 + fi);
        vec3 whitePetal = mix(vec3(0.52, 0.74, 0.87), vec3(0.94, 0.98, 1.0),
                              clamp(0.68 + 0.2 * sin(angle * 3.0 + time * 0.22), 0.0, 1.0));
        whitePetal *= facet * (1.0 + 0.11 * isHover);
        col = mix(col, whitePetal, petals);
        col = mix(col, vec3(0.98, 0.79, 0.42), core);

        float glow = exp(-max(bloomD, 0.0) * 14.0) * (0.045 + 0.085 * isHover + 0.10 * pulseStrength);
        col += vec3(0.28, 0.58, 0.82) * glow;
        if (pulseStrength > 0.001) {
            float ringRadius = 0.28 + uPulseAge * 0.76;
            float ring = exp(-pow((radius - ringRadius) / 0.045, 2.0)) * pulseStrength;
            col += vec3(0.34, 0.67, 0.91) * ring * 0.16;
        }
    }

    float vignette = 1.0 - 0.22 * smoothstep(0.48, 1.55, length(screen * vec2(0.72, 0.82)));
    col *= vignette;
    return col;
}

float paintWipe(vec2 uv, float progress) {
    float wobble = (fbm4(uv * 15.0 + vec2(2.0, 0.0)) - 0.5) * 0.095;
    float front = mix(1.045, -0.045, progress) + wobble;
    float mask = smoothstep(front - 0.012, front + 0.012, uv.y);
    for (int i = 0; i < 9; i++) {
        float fi = float(i);
        float x = (fi + 0.5) / 9.0 + (hash12(vec2(fi, 9.0)) - 0.5) * 0.07;
        float length_ = progress * (0.10 + 0.37 * hash12(vec2(fi, 4.0)));
        vec2 q = (uv - vec2(x, front - length_ * 0.47)) / vec2(0.012 + 0.014 * hash12(vec2(fi, 6.0)), max(0.015, length_ * 0.62));
        float drip = 1.0 - smoothstep(0.83, 1.04, length(q));
        mask = max(mask, drip);
    }
    return mask;
}

float pixelFlowerMask(vec2 uv, float time, out float angle, out float stem) {
    vec2 grid = vec2(112.0, 64.0);
    float row = floor(uv.y * grid.y);
    float glitch = step(0.80, hash12(vec2(row, floor(time * 6.0) + 23.0)));
    float offset = glitch * (hash12(vec2(row, 31.0)) - 0.5) * 0.22;
    vec2 pixel = floor((uv + vec2(offset, 0.0)) * grid) / grid + 0.5 / grid;
    vec2 q = pixel - vec2(0.5, 0.56);
    angle = atan(q.y, q.x);
    float r = length(q);
    float petals = 0.235 + 0.086 * cos(6.0 * angle + 0.12 * sin(time * 2.0));
    float bloom = 1.0 - smoothstep(petals - 0.012, petals + 0.012, r);
    float core = 1.0 - smoothstep(0.055, 0.082, length(q));
    float bloomMask = max(bloom, core);
    stem = 1.0 - smoothstep(0.012, 0.029, segmentDistance(uv, vec2(0.5, 0.33), vec2(0.5, 0.105)));
    float leafA = 1.0 - smoothstep(0.035, 0.055, length((uv - vec2(0.455, 0.23)) * vec2(1.0, 2.8)));
    float leafB = 1.0 - smoothstep(0.035, 0.055, length((uv - vec2(0.545, 0.18)) * vec2(1.0, 2.8)));
    stem = max(stem, max(leafA, leafB));
    return bloomMask;
}

vec3 pixelGlitchFlower(vec2 uv, float time) {
    vec3 ink = vec3(0.003, 0.008, 0.022);
    float angle;
    float stem;
    float bloom = pixelFlowerMask(uv, time, angle, stem);
    float row = floor(uv.y * 74.0);
    float slice = step(0.87, hash12(vec2(row, floor(time * 8.0) + 101.0)));
    float shift = slice * (hash12(vec2(row, 6.0)) - 0.5) * 0.11;
    float otherAngle;
    float otherStem;
    float cyan = pixelFlowerMask(uv + vec2(shift - 0.012, 0.0), time, otherAngle, otherStem);
    float magenta = pixelFlowerMask(uv + vec2(shift + 0.012, 0.0), time, otherAngle, otherStem);
    vec3 col = ink;
    col += vec3(0.05, 0.33, 0.57) * cyan * 0.36;
    col += vec3(0.52, 0.12, 0.46) * magenta * 0.28;
    col = mix(col, vec3(0.025, 0.19, 0.16), stem);
    vec3 petal = mix(lin(uAccent), lin(uAccent2), 0.5 + 0.5 * sin(angle * 1.6 + time * 0.3));
    petal = mix(petal, vec3(0.88, 0.94, 1.0), 0.35);
    col = mix(col, petal * (0.72 + 0.28 * sin(angle * 5.0 + 1.4)), bloom);
    float core = 1.0 - smoothstep(0.05, 0.08, length(uv - vec2(0.5, 0.56)));
    col = mix(col, vec3(1.0, 0.76, 0.32), core);

    // Individual RGB fragments peel away from the pixel silhouette during the glitch beat.
    float blockRow = floor(uv.y * 64.0);
    float blocks = step(0.91, hash12(vec2(blockRow, floor(time * 4.0) + 19.0)));
    float block = step(0.42, fract(uv.x * 19.0 + hash12(vec2(blockRow, 3.0))));
    col += vec3(0.04, 0.42, 0.63) * blocks * block * (0.06 + 0.12 * bloom);
    float scan = 0.96 + 0.04 * sin(floor(uv.y * 240.0) * 0.17);
    return col * scan;
}

void main() {
    float aspect = uRes.x / max(1.0, uRes.y);
    vec2 uv = vUv;
    vec3 col;

    if (uIntroActive > 0.5) {
        float t = uIntroTime;
        if (t < 1.02) {
            col = vec3(0.985, 0.99, 1.0);
        } else if (t < 2.04) {
            float p = clamp((t - 1.02) / 1.02, 0.0, 1.0);
            float ink = paintWipe(uv, p);
            col = mix(vec3(0.985, 0.99, 1.0), vec3(0.002, 0.005, 0.014), ink);
        } else {
            vec3 pixel = pixelGlitchFlower(uv, t);
            if (t < 3.48) {
                col = pixel;
            } else {
                float p = smoothstep(3.48, 4.35, t);
                col = mix(pixel, nightGarden(uv, aspect, uTime), p);
            }
        }
    } else {
        // The expensive perspective ground and five flower SDFs are skipped during the white, ink and pixel beats.
        col = nightGarden(uv, aspect, uTime);
    }

    fragColor = vec4(col, 1.0);
}
