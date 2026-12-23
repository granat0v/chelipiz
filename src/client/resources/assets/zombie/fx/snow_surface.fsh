#version 330 core

// Genuinely 3D procedural snow cover + soft, realistic Minecraft-authentic square footprints.
// Features smooth wind-carved 3D snow dunes, subsurface blue scattering on drift crests,
// subtle crystalline sparkle glints, and up to 64 naturally pressed square boot impressions
// (continuous soft-walled square depression, subtle displaced snow rim, natural blue AO shade,
// directional sun-lit inner wall, fine snow grain, and gradual wind-drift refill).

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
// Softly rounded blocky corners mimic snow collapsing slightly around a voxel boot.
float squareBootSdf(vec2 q, float seed) {
    float warp = (vnoise2(q * 22.0 + vec2(seed * 7.3, seed * 3.1)) - 0.5) * 0.010;
    return sdBox(q, vec2(0.088, 0.112)) - 0.018 + warp;
}

// Continuous powdery height relief for one square footprint (no hard steps, no white outline border).
float printHeight(vec2 q, float seed, float age, float depth, out float cavityMask, out float rimMask) {
    float d = squareBootSdf(q, seed);
    float refill = 1.0 - smoothstep(0.0, 1.0, age);
    float effD = d - (1.0 - refill) * 0.012;

    // Smooth powdery depression: sloped inner walls, flat compressed snow floor
    float slopeW = mix(0.058, 0.036, refill);
    float inside = smoothstep(slopeW * 0.45, -slopeW * 1.15, effD);
    // Subtle compressed snow micro-grain at the bottom of the square footprint (no stripes!)
    float grain = (vnoise2(q * 34.0 + seed * 5.0) - 0.5) * 0.06;

    // Very soft low mound of snow pushed outward (blends naturally into snowfield)
    float ridge = exp(-pow((effD - 0.036) / 0.056, 2.0)) * 0.14 * refill;

    cavityMask = inside * refill;
    rimMask = ridge * depth;
    float cavity = -inside * (0.72 + grain) * depth * refill;
    return (cavity + ridge * depth) * uDepthScale;
}

// Procedural wind-carved 3D snow blanket heightfield (broad dunes + wind ripples + fine powder grain)
float snowHeight(vec2 wUv) {
    float macro = fbm2(wUv * 0.22);
    float ridge = fbm2(vec2(wUv.x * 0.88 + macro * 1.15, wUv.y * 0.34));
    float powder = vnoise2(wUv * 5.0);
    return macro * 0.58 + ridge * 0.30 + powder * 0.12;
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

    // Geometric world normal from screen-space depth derivatives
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

    float topMask = smoothstep(0.62, 0.82, n.y);
    if (topMask <= 0.01) {
        discard;
    }
    float distFade = 1.0 - smoothstep(uRadius * 0.72, uRadius, dist);
    if (distFade <= 0.005) {
        discard;
    }

    vec3 viewDir = normalize(-relPos);
    // Gentle continuous parallax shift across wind-carved snow drifts (zero tearing on prints!)
    float hBase = snowHeight(worldPos.xz);
    vec2 parallaxDir = viewDir.xz / max(0.38, viewDir.y);
    float parallaxScale = 0.036 * uCover * clamp(1.0 - dist / 28.0, 0.0, 1.0);
    vec2 wUv = worldPos.xz - parallaxDir * (hBase - 0.45) * parallaxScale;

    float hC = snowHeight(wUv);
    float epsS = 0.07;
    float hX = snowHeight(wUv + vec2(epsS, 0.0));
    float hZ = snowHeight(wUv + vec2(0.0, epsS));
    vec3 surfN = normalize(vec3((hC - hX) * 4.2, 1.0, (hC - hZ) * 4.2));

    // Accumulate continuous soft-walled square footprints
    float printGradX = 0.0;
    float printGradZ = 0.0;
    float totalCavity = 0.0;
    float totalRim = 0.0;
    float totalDeep = 0.0;

    int count = min(uPrintCount, 64);
    for (int i = 0; i < 64; i++) {
        if (i >= count) break;
        vec4 pPos = uPrintPos[i];
        float dy = abs(worldPos.y - pPos.y);
        if (dy > 0.45) continue;

        vec2 delta = worldPos.xz - pPos.xz;
        if (dot(delta, delta) > 0.38) continue;

        vec4 meta = uPrintMeta[i];
        float scale = max(0.75, meta.w);
        float c = cos(pPos.w);
        float s = sin(pPos.w);
        vec2 local = vec2(delta.x * c + delta.y * s, -delta.x * s + delta.y * c) / scale;
        if (abs(local.x) > 0.28 || abs(local.y) > 0.30) continue;

        float seed = fract(pPos.x * 0.37 + pPos.z * 0.71);
        float cav, rim;
        printHeight(local, seed, meta.x, meta.y, cav, rim);

        // Smooth central-difference gradient yields authentic sunlit/shadowed inner walls
        float eps = 0.022;
        float dc, dr;
        float hx = printHeight(local + vec2(eps, 0.0), seed, meta.x, meta.y, dc, dr)
                 - printHeight(local - vec2(eps, 0.0), seed, meta.x, meta.y, dc, dr);
        float hz = printHeight(local + vec2(0.0, eps), seed, meta.x, meta.y, dc, dr)
                 - printHeight(local - vec2(0.0, eps), seed, meta.x, meta.y, dc, dr);
        vec2 wGrad = vec2(hx * c - hz * s, hx * s + hz * c) / (2.0 * eps * scale);

        float wFade = 1.0 - smoothstep(0.22, 0.38, dy);
        printGradX += wGrad.x * wFade;
        printGradZ += wGrad.y * wFade;
        totalCavity = max(totalCavity, cav * wFade);
        totalRim = max(totalRim, rim * wFade);
        totalDeep = max(totalDeep, cav * smoothstep(0.7, 1.3, meta.y) * (1.0 - meta.x * 0.7) * wFade);
    }

    // Blend footprint relief normal smoothly into snow surface normal
    vec3 finalN = normalize(surfN + vec3(-printGradX * 0.30, 0.0, -printGradZ * 0.30));
    float wrapNdl = max(0.0, (dot(finalN, uSunDir) + 0.38) / 1.38);
    vec3 halfVec = normalize(uSunDir + viewDir);
    float spec = pow(max(0.0, dot(finalN, halfVec)), 58.0) * 0.075;
    float sss = pow(max(0.0, dot(viewDir, -uSunDir + finalN * 0.45)), 3.0) * (0.4 + 0.6 * hC) * 0.14;

    // Restrained natural snow albedo so 3D dune relief & square footprints always read crisply
    float lightLevel = clamp(uDaylight + uFlash * 0.70, 0.22, 1.02);
    vec3 deepShadow = vec3(0.58, 0.69, 0.85) * lightLevel;
    vec3 litSnow = vec3(0.86, 0.89, 0.94) * min(1.0, lightLevel + 0.04);
    vec3 snowCol = mix(deepShadow, litSnow, 0.32 + 0.68 * wrapNdl);

    // Sculpted 3D dune shading & delicate surface powder
    snowCol *= 0.88 + 0.18 * hC;
    snowCol += vec3(0.78, 0.89, 1.0) * sss * lightLevel;
    snowCol += vec3(0.95, 0.98, 1.0) * spec;

    // Subtle crystalline sparkle glints across sunlit snow tops
    if (uSparkle > 0.01 && dist < 24.0) {
        vec3 spCell = floor(vec3(wUv.x, worldPos.y, wUv.y) * 24.0);
        float sh = hash13(spCell);
        if (sh > 0.948) {
            vec3 jDir = normalize(vec3(hash13(spCell + 7.1) - 0.5, 0.85, hash13(spCell + 13.7) - 0.5));
            float glint = pow(max(0.0, dot(reflect(-viewDir, jDir), uSunDir)), 32.0);
            float twinkle = 0.62 + 0.38 * sin(uTime * 4.5 + sh * 80.0);
            snowCol += vec3(0.98, 0.99, 1.0) * glint * twinkle * uSparkle * (1.0 - dist / 24.0) * 1.1;
        }
    }

    // Soft natural AO inside each square footprint (same snow, shaded cool blue — never a flat grey sticker!)
    if (totalCavity > 0.005 || totalRim > 0.005) {
        float cav = clamp(totalCavity, 0.0, 1.0);
        vec3 aoMul = mix(vec3(1.0), mix(vec3(0.73, 0.81, 0.93), vec3(0.64, 0.72, 0.86), totalDeep * 0.5), cav * 0.78);
        snowCol *= aoMul;
        // Gentle directional lift on the sun-facing pushed edge (never a hard white sticker border!)
        float gradLen = length(vec2(printGradX, printGradZ));
        if (gradLen > 0.01) {
            vec3 wallN = normalize(vec3(-printGradX, 0.55, -printGradZ));
            float wallLit = max(0.0, dot(wallN, uSunDir));
            float wallDark = max(0.0, dot(-wallN, uSunDir));
            snowCol += vec3(0.92, 0.95, 1.0) * clamp(totalRim * 0.16 + wallLit * cav * 0.06, 0.0, 0.11) * lightLevel;
            snowCol *= 1.0 - clamp(wallDark * cav * 0.12, 0.0, 0.12);
        }
    }

    float blanketMask = smoothstep(0.04, 0.42, uCover);
    float driftThickness = 0.86 + 0.14 * smoothstep(0.10, 0.85, hC);
    float coverAlpha = clamp(uCover * 1.28, 0.0, 0.98) * blanketMask * driftThickness * topMask * distFade;
    float printAlpha = clamp(totalCavity * 0.88 + totalRim * 0.22, 0.0, 0.94) * topMask * distFade;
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
