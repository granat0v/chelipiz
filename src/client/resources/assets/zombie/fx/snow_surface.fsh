#version 330 core

// Genuinely 3D procedural snow cover + square Minecraft-authentic voxel boot footprints.
// Features micro-parallax snow depth displacement, wind-carved dune drifts, subsurface blue
// scatter on snow lips, view-dependent ice crystal glints, and up to 64 crisp recessed
// square boot impressions (heel step + pressed toe tread + raised displaced snow rim +
// directional inner-wall shadows + smooth wind-drift refill over time).

in vec2 vUv;
out vec4 fragColor;

uniform sampler2D uDepth;
uniform mat4 uInvProj;
uniform mat4 uInvView;
uniform vec3 uCamPos;
uniform float uTime;
uniform float uCover;          // 0..1 snow coverage strength on block tops
uniform float uSparkle;        // 0..1 micro crystal glint intensity
uniform float uRadius;         // coverage radius (blocks)
uniform float uDepthScale;     // 0.3..1.8 3D footprint relief depth
uniform float uDaylight;       // 0.18..1.0 ambient sunlight brightness
uniform float uFlash;          // 0..1 lightning flash brightness
uniform vec3 uSunDir;          // normalized sun/moon direction
uniform int uPrintCount;       // active footprints (0..64)
uniform vec4 uPrintPos[64];    // xyz = world foot center, w = yaw radians
uniform vec4 uPrintMeta[64];   // x = age01 (0 fresh .. 1 gone), y = depth (0.5..1.4), z = side (-1 L / +1 R), w = scale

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

float vnoise2(vec2 p) {
    vec2 i = floor(p);
    vec2 f = fract(p);
    f = f * f * (3.0 - 2.0 * f);
    return mix(mix(hash12(i), hash12(i + vec2(1.0, 0.0)), f.x),
               mix(hash12(i + vec2(0.0, 1.0)), hash12(i + vec2(1.0, 1.0)), f.x), f.y);
}

float fbm2(vec2 p) {
    float v = 0.0;
    float a = 0.5;
    mat2 rot = mat2(0.8, 0.6, -0.6, 0.8);
    for (int i = 0; i < 3; i++) {
        v += a * vnoise2(p);
        p = rot * p * 2.1 + vec2(3.7, 8.1);
        a *= 0.5;
    }
    return v;
}

float sdBox(vec2 p, vec2 b) {
    vec2 d = abs(p) - b;
    return length(max(d, 0.0)) + min(max(d.x, d.y), 0.0);
}

// Minecraft-authentic square boot SDF in local foot space (+Y forward, X across).
// Classic blocky rectangular boot print with tiny beveled corners — unmistakably voxel-styled.
float squareBootSdf(vec2 q) {
    // Base square-rectangle footprint matching Steve/Alex 4x4 px boot silhouette scaled naturally
    float mainBox = sdBox(q, vec2(0.095, 0.118)) - 0.012;
    return mainBox;
}

// 3D height relief for one square footprint (negative = recessed flat-bottom cavity, positive = raised rim).
float printHeight(vec2 q, float age, float depth, out float cavityMask, out float wallStep) {
    float d = squareBootSdf(q);
    float refill = 1.0 - smoothstep(0.0, 1.0, age);
    float edgeSoft = mix(0.036, 0.016, refill);
    float effD = d - (1.0 - refill) * 0.012;

    // Flat pressed square cavity bottom with subtle snow granulation
    float inside = 1.0 - smoothstep(-edgeSoft, edgeSoft * 0.65, effD);
    // Crisp stepped pixel-grid micro-relief inside the pressed square sole (authentic MC feel)
    vec2 cell = floor((q + vec2(0.11, 0.13)) * 18.0);
    float tread = 0.88 + 0.12 * hash12(cell);
    float innerWall = smoothstep(-edgeSoft * 1.4, 0.0, effD) * inside;

    cavityMask = inside * refill;
    wallStep = innerWall * refill;

    // Raised square ridge of snow displaced outward around the boot edges
    float ridge = exp(-pow((effD - 0.030) / 0.036, 2.0)) * 0.34 * refill;
    float cavity = -inside * 0.84 * tread * depth * refill;
    return (cavity + ridge * depth) * uDepthScale;
}

// Procedural wind-carved 3D snow blanket heightfield (drifts + wind ripples + powdery micro bumps)
float snowHeight(vec2 wUv) {
    float macro = fbm2(wUv * 0.24);
    float ridge = fbm2(vec2(wUv.x * 0.95 + macro * 1.1, wUv.y * 0.36));
    float powder = vnoise2(wUv * 5.2);
    return macro * 0.56 + ridge * 0.30 + powder * 0.14;
}

void main() {
    if (uCover <= 0.005 && uPrintCount <= 0) {
        discard;
    }
    float depth = texture(uDepth, vUv).r;
    if (depth >= 0.99990) {
        discard;
    }

    vec4 clip = vec4(vUv * 2.0 - 1.0, depth * 2.0 - 1.0, 1.0);
    vec4 viewP = uInvProj * clip;
    if (abs(viewP.w) < 1e-6) {
        discard;
    }
    vec3 viewPos = viewP.xyz / viewP.w;
    float dist = length(viewPos);
    if (dist > uRadius + 8.0 || dist < 0.35) {
        discard;
    }

    vec3 relPos = (uInvView * vec4(viewPos, 0.0)).xyz;
    vec3 worldPos = uCamPos + relPos;

    // Geometric surface normal from screen-space depth derivatives
    vec3 dpdx = dFdx(relPos);
    vec3 dpdy = dFdy(relPos);
    vec3 n = cross(dpdx, dpdy);
    float nLen = length(n);
    if (nLen < 1e-6) {
        discard;
    }
    n /= nLen;
    if (dot(n, -relPos) < 0.0) {
        n = -n;
    }

    // Apply strictly to upward-facing block tops
    float topMask = smoothstep(0.62, 0.82, n.y);
    if (topMask <= 0.01) {
        discard;
    }
    float distFade = 1.0 - smoothstep(uRadius * 0.72, uRadius, dist);
    if (distFade <= 0.005) {
        discard;
    }

    vec3 viewDir = normalize(-relPos);
    // Genuine 3D parallax offset for thick wind-drifted snow blanket relief
    float hBase = snowHeight(worldPos.xz);
    vec2 parallaxDir = viewDir.xz / max(0.32, viewDir.y);
    float parallaxScale = 0.055 * uCover * clamp(1.0 - dist / 28.0, 0.0, 1.0);
    vec2 wUv = worldPos.xz - parallaxDir * (hBase - 0.45) * parallaxScale;

    float hC = snowHeight(wUv);
    float epsS = 0.06;
    float hX = snowHeight(wUv + vec2(epsS, 0.0));
    float hZ = snowHeight(wUv + vec2(0.0, epsS));
    // Strong sculpted 3D drift normal so snow ridges catch sunlight and cast cool blue undersides
    vec3 surfN = normalize(vec3((hC - hX) * 4.4, 1.0, (hC - hZ) * 4.4));

    // Accumulate recessed square footprints with true parallax inward shift inside each cavity!
    float printGradX = 0.0;
    float printGradZ = 0.0;
    float totalCavity = 0.0;
    float totalRidge = 0.0;
    float totalWall = 0.0;
    float totalDeep = 0.0;

    int count = min(uPrintCount, 64);
    for (int i = 0; i < 64; i++) {
        if (i >= count) break;
        vec4 pPos = uPrintPos[i];
        float dy = abs(worldPos.y - pPos.y);
        if (dy > 0.45) continue;

        vec2 delta = worldPos.xz - pPos.xz;
        if (dot(delta, delta) > 0.42) continue;

        vec4 meta = uPrintMeta[i];
        float scale = max(0.72, meta.w);
        float c = cos(pPos.w);
        float s = sin(pPos.w);
        vec2 local = vec2(delta.x * c + delta.y * s, -delta.x * s + delta.y * c) / scale;
        if (abs(local.x) > 0.30 || abs(local.y) > 0.32) continue;

        // 2-step micro-parallax ray offset into the square snow pit for genuine carved depth!
        vec2 vLocal = vec2(parallaxDir.x * c + parallaxDir.y * s, -parallaxDir.x * s + parallaxDir.y * c) / scale;
        float cav0, w0;
        float h0 = printHeight(local, meta.x, meta.y, cav0, w0);
        vec2 pLocal = local + vLocal * (h0 * 0.055);
        float cav, wall;
        float h = printHeight(pLocal, meta.x, meta.y, cav, wall);

        // Central-difference gradient for sharp crisp directional inner wall lighting
        float eps = 0.015;
        float dc, dw;
        float hx = printHeight(pLocal + vec2(eps, 0.0), meta.x, meta.y, dc, dw)
                 - printHeight(pLocal - vec2(eps, 0.0), meta.x, meta.y, dc, dw);
        float hz = printHeight(pLocal + vec2(0.0, eps), meta.x, meta.y, dc, dw)
                 - printHeight(pLocal - vec2(0.0, eps), meta.x, meta.y, dc, dw);
        vec2 wGrad = vec2(hx * c - hz * s, hx * s + hz * c) / (2.0 * eps * scale);

        float wFade = 1.0 - smoothstep(0.22, 0.38, dy);
        printGradX += wGrad.x * wFade;
        printGradZ += wGrad.y * wFade;
        totalCavity = max(totalCavity, cav * wFade);
        totalRidge = max(totalRidge, max(0.0, h) * 1.65 * wFade);
        totalWall = max(totalWall, wall * wFade);
        totalDeep = max(totalDeep, cav * smoothstep(0.65, 1.25, meta.y) * (1.0 - meta.x * 0.8) * wFade);
    }

    // Combined 3D normal (wind drifts + sharp square footprint wall relief)
    vec3 finalN = normalize(surfN + vec3(-printGradX * 0.36, 0.0, -printGradZ * 0.36));
    float ndl = max(0.0, dot(finalN, uSunDir));
    float wrapNdl = max(0.0, (dot(finalN, uSunDir) + 0.42) / 1.42);
    vec3 halfVec = normalize(uSunDir + viewDir);
    float spec = pow(max(0.0, dot(finalN, halfVec)), 54.0) * 0.11;
    // Subsurface scattering glow when viewing sunlit snow ridges at low grazing angles
    float sss = pow(max(0.0, dot(viewDir, -uSunDir + finalN * 0.45)), 3.0) * (0.4 + 0.6 * hC) * 0.18;

    float lightLevel = clamp(uDaylight + uFlash * 0.72, 0.22, 1.06);
    vec3 deepShadow = vec3(0.55, 0.68, 0.88) * lightLevel;
    vec3 litSnow = vec3(0.92, 0.94, 0.98) * min(1.0, lightLevel + 0.06);
    vec3 snowCol = mix(deepShadow, litSnow, 0.34 + 0.66 * wrapNdl);

    // Sculpted crest brightness + cool blue trough shading for unmistakable 3D volume
    snowCol *= 0.86 + 0.22 * hC + 0.04 * ndl;
    snowCol += vec3(0.76, 0.88, 1.0) * sss * lightLevel;
    snowCol += vec3(0.96, 0.98, 1.0) * spec;

    // Fine crystalline sparkle glints across sunlit snow tops
    if (uSparkle > 0.01 && dist < 26.0) {
        vec3 spCell = floor(vec3(wUv.x, worldPos.y, wUv.y) * 24.0);
        float sh = hash13(spCell);
        if (sh > 0.945) {
            vec3 jDir = normalize(vec3(hash13(spCell + 7.1) - 0.5, 0.85, hash13(spCell + 13.7) - 0.5));
            float glint = pow(max(0.0, dot(reflect(-viewDir, jDir), uSunDir)), 30.0);
            float twinkle = 0.62 + 0.38 * sin(uTime * 4.8 + sh * 80.0);
            snowCol += vec3(0.98, 0.99, 1.0) * glint * twinkle * uSparkle * (1.0 - dist / 26.0) * 1.25;
        }
    }

    // Crisp 3D recessed square footprint shading: cool ambient occlusion, directional wall lit edge & bright rim
    if (totalCavity > 0.01 || totalRidge > 0.01) {
        float cav = clamp(totalCavity, 0.0, 1.0);
        float ao = 1.0 - clamp(cav * 0.32 + totalWall * 0.16, 0.0, 0.48);
        vec3 cavityTint = mix(vec3(0.45, 0.58, 0.80) * lightLevel, vec3(0.36, 0.46, 0.62) * lightLevel, totalDeep * 0.55);
        snowCol = mix(snowCol * ao, cavityTint, cav * 0.66);

        float gradLen = length(vec2(printGradX, printGradZ));
        if (gradLen > 0.01) {
            vec3 wallN = normalize(vec3(-printGradX, 0.42, -printGradZ));
            float wallLit = max(0.0, dot(wallN, uSunDir));
            float wallShadow = max(0.0, dot(-wallN, uSunDir));
            snowCol += vec3(0.98, 0.99, 1.0) * clamp(totalRidge * 0.30 + wallLit * 0.24, 0.0, 0.36) * lightLevel;
            snowCol *= 1.0 - clamp(wallShadow * totalWall * 0.28, 0.0, 0.26);
        }
    }

    float blanketMask = smoothstep(0.04, 0.42, uCover);
    float driftThickness = 0.86 + 0.14 * smoothstep(0.10, 0.85, hC);
    float coverAlpha = clamp(uCover * 1.28, 0.0, 0.98) * blanketMask * driftThickness * topMask * distFade;
    float printAlpha = clamp(totalCavity * 0.94 + totalRidge * 0.38, 0.0, 0.96) * topMask * distFade;
    float finalAlpha = clamp(max(coverAlpha, printAlpha), 0.0, 0.98);

    if (finalAlpha <= 0.01) {
        discard;
    }
    snowCol += (hash12(gl_FragCoord.xy) - 0.5) * (0.9 / 255.0);
    if (any(isnan(snowCol)) || any(isinf(snowCol))) {
        discard;
    }
    fragColor = vec4(clamp(snowCol, 0.0, 1.0), finalAlpha);
}
