#version 330 core

// Photorealistic procedural 3D snow cover + true recessed 3D footprints directly on world blocks.
// Uses depth-buffer world reconstruction and screen-space surface normal derivatives (dFdx/dFdy)
// to lay sparkling wind-carved snow only across upward-facing solid terrain faces, then stamps
// up to 64 anatomical boot-print SDF reliefs (heel, arch, tread, raised displacement rim,
// directional sun-lit inner walls, blue ambient occlusion, compressed dark snow on deep jumps,
// and gradual wind-drift refill as each print ages).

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

float sdCapsule(vec2 p, vec2 a, vec2 b, float r) {
    vec2 pa = p - a;
    vec2 ba = b - a;
    float h = clamp(dot(pa, ba) / max(dot(ba, ba), 1e-6), 0.0, 1.0);
    return length(pa - ba * h) - r;
}

// Anatomical boot footprint SDF in local shoe space (+Y forward toward toes, X across).
// Returns negative inside the pressed sole, positive outside.
float bootSdf(vec2 q, float side) {
    // True natural boot proportions (readable yet realistic — never oversized comic stickers)
    vec2 p = vec2(q.x * side, q.y) * 1.12;
    float toe = sdCapsule(p, vec2(-0.010, 0.045), vec2(0.006, 0.135), 0.082);
    float ball = length((p - vec2(-0.005, 0.088)) * vec2(1.06, 0.90)) - 0.086;
    float heel = length((p - vec2(0.005, -0.115)) * vec2(1.12, 1.00)) - 0.068;
    float bridge = sdCapsule(p, vec2(0.012, -0.082), vec2(0.010, 0.038), 0.040);
    float d = min(min(toe, ball), min(heel, bridge));
    float archCut = length((p - vec2(-0.082, -0.020)) * vec2(1.0, 0.60)) - 0.054;
    d = max(d, -archCut);
    return d;
}

// Height relief function for one footprint at local point q (negative = carved cavity, positive = pushed rim).
float printHeight(vec2 q, float side, float age, float depth, out float cavityMask, out float soleGroove) {
    float d = bootSdf(q, side);
    float refill = 1.0 - smoothstep(0.0, 1.0, age);
    float soften = mix(0.048, 0.022, refill);
    float effD = d - (1.0 - refill) * 0.014;

    // Soft feathered powdery depression inside the boot print
    float inside = 1.0 - smoothstep(-soften * 1.6, soften * 0.75, effD);
    // Subtle compressed snow sole lugs (never high-contrast zebra stripes!)
    float grain = fbm2(q * 28.0);
    float lugs = 0.0;
    if (effD < 0.012) {
        float tread = sin(q.y * 92.0) * 0.5 + 0.5;
        float gapMask = smoothstep(-0.045, 0.0, abs(q.y + 0.028) - 0.020);
        lugs = smoothstep(0.45, 0.85, tread) * gapMask * inside * refill * (0.45 + 0.55 * grain);
    }
    cavityMask = inside * refill;
    soleGroove = lugs;

    // Soft low mound of pushed snow around the rim (no bright white sticker ring!)
    float ridge = exp(-pow((effD - 0.028) / 0.048, 2.0)) * 0.22 * refill;
    float cavity = -inside * (0.68 - 0.10 * lugs) * depth * refill;
    return (cavity + ridge * depth) * uDepthScale;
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

    // True geometric world normal from screen-space derivatives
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

        // Only apply to upward-facing horizontal block tops (never walls, ceilings, or entities facing sideways)
    float topMask = smoothstep(0.60, 0.80, n.y);
    if (topMask <= 0.01) {
        discard;
    }
    // Gentle grazing fade avoids dark 1px seams along block top borders from 2x2 derivative quads
    float distFade = 1.0 - smoothstep(uRadius * 0.72, uRadius, dist);
    if (distFade <= 0.005) {
        discard;
    }

    // Subtle wind-drifted snow blanket micro-height & subsurface blue tint
    vec2 wUv = worldPos.xz;
    float drift = fbm2(wUv * 0.30);
    float ripple = fbm2(vec2(wUv.x * 1.15 + drift * 0.8, wUv.y * 0.42));
    float micro = fbm2(wUv * 4.2);
    float gx = fbm2((wUv + vec2(0.08, 0.0)) * 0.30) - drift;
    float gz = fbm2((wUv + vec2(0.0, 0.08)) * 0.30) - drift;
    vec3 surfN = normalize(vec3(-gx * 1.8, 1.0, -gz * 1.8));

    // Sample all nearby 3D footprints and accumulate carved depth, normal gradient & ridge
    float printH = 0.0;
    float printGradX = 0.0;
    float printGradZ = 0.0;
    float totalCavity = 0.0;
    float totalRidge = 0.0;
    float totalDeep = 0.0;
    float totalGroove = 0.0;

    int count = min(uPrintCount, 64);
    for (int i = 0; i < 64; i++) {
        if (i >= count) break;
        vec4 pPos = uPrintPos[i];
        float dy = abs(worldPos.y - pPos.y);
        if (dy > 0.45) continue;

        vec2 delta = worldPos.xz - pPos.xz;
        if (dot(delta, delta) > 0.48) continue;

        vec4 meta = uPrintMeta[i];
        float scale = max(0.7, meta.w);
        float c = cos(pPos.w);
        float s = sin(pPos.w);
        // Rotate world delta into foot-local frame (+Y along facing yaw)
        vec2 local = vec2(delta.x * c + delta.y * s, -delta.x * s + delta.y * c) / scale;
        if (abs(local.x) > 0.34 || abs(local.y) > 0.46) continue;

        float cav = 0.0;
        float lugs = 0.0;
        float h = printHeight(local, meta.z, meta.x, meta.y, cav, lugs);

        // Central-difference gradient in local space rotated back to world XZ for true 3D inner-wall lighting
        float eps = 0.016;
        float dummyC, dummyL;
        float hx = printHeight(local + vec2(eps, 0.0), meta.z, meta.x, meta.y, dummyC, dummyL)
                 - printHeight(local - vec2(eps, 0.0), meta.z, meta.x, meta.y, dummyC, dummyL);
        float hz = printHeight(local + vec2(0.0, eps), meta.z, meta.x, meta.y, dummyC, dummyL)
                 - printHeight(local - vec2(0.0, eps), meta.z, meta.x, meta.y, dummyC, dummyL);
        vec2 wGrad = vec2(hx * c - hz * s, hx * s + hz * c) / (2.0 * eps * scale);

        float wFade = 1.0 - smoothstep(0.22, 0.38, dy);
        printH += h * wFade;
        printGradX += wGrad.x * wFade;
        printGradZ += wGrad.y * wFade;
        totalCavity = max(totalCavity, cav * wFade);
        totalRidge = max(totalRidge, max(0.0, h) * 1.45 * wFade);
        totalDeep = max(totalDeep, cav * smoothstep(0.65, 1.25, meta.y) * (1.0 - meta.x * 0.8) * wFade);
        totalGroove = max(totalGroove, lugs * wFade);
    }

    // Blend footprint relief normal into snow normal (soft realistic wall shading)
    vec3 finalN = normalize(surfN + vec3(-printGradX * 0.22, 0.0, -printGradZ * 0.22));
    vec3 viewDir = normalize(-relPos);
    float ndl = max(0.0, dot(finalN, uSunDir));
    vec3 halfVec = normalize(uSunDir + viewDir);
    // Soft restrained snow sheen (prevents blown-out white glare around the player!)
    float spec = pow(max(0.0, dot(finalN, halfVec)), 52.0) * 0.085;

    // Natural powdery daylight snow (cool cobalt-blue shadows, restrained soft ivory lit tops)
    float lightLevel = clamp(uDaylight + uFlash * 0.7, 0.22, 1.05);
    vec3 shadowCol = vec3(0.62, 0.72, 0.86) * lightLevel;
    vec3 litCol = vec3(0.88, 0.91, 0.96) * min(1.0, lightLevel + 0.06);
    vec3 snowCol = mix(shadowCol, litCol, 0.42 + 0.58 * ndl);

    // Gentle wind-carved dune ripples & crisp powdery grain
    snowCol *= 0.92 + 0.07 * drift + 0.045 * ripple + 0.03 * micro;
    snowCol += vec3(0.92, 0.96, 1.0) * spec;

    // Snow crystal sparkle glints (high-frequency view-dependent specular)
    if (uSparkle > 0.01 && dist < 24.0) {
        vec3 spCell = floor(worldPos * 22.0);
        float sh = hash13(spCell);
        if (sh > 0.948) {
            vec3 jDir = normalize(vec3(hash13(spCell + 7.1) - 0.5, 0.85, hash13(spCell + 13.7) - 0.5));
            float glint = pow(max(0.0, dot(reflect(-viewDir, jDir), uSunDir)), 32.0);
            float twinkle = 0.65 + 0.35 * sin(uTime * 4.5 + sh * 80.0);
            snowCol += vec3(1.0, 0.98, 1.0) * glint * twinkle * uSparkle * (1.0 - dist / 24.0) * 1.15;
        }
    }

    // Photorealistic 3D footprint shading: subtle cool blue-grey depression, delicate tread texture & soft sunlit rim
    if (totalCavity > 0.01 || totalRidge > 0.01) {
        float cav = clamp(totalCavity, 0.0, 1.0);
        float ao = 1.0 - clamp(cav * 0.28 + totalGroove * 0.08, 0.0, 0.38);
        vec3 cavityTint = mix(vec3(0.50, 0.61, 0.78) * lightLevel, vec3(0.42, 0.49, 0.60) * lightLevel, totalDeep * 0.45);
        snowCol = mix(snowCol * ao, cavityTint, cav * 0.58);
        float wallLit = max(0.0, dot(normalize(vec3(-printGradX, 0.35, -printGradZ)), uSunDir));
        snowCol += vec3(0.95, 0.97, 1.0) * clamp(totalRidge * 0.22 + wallLit * cav * 0.14, 0.0, 0.26) * lightLevel;
    }

    // Dense solid snow blanket so green grass never bleeds through as sickly mint-teal!
    float blanketMask = smoothstep(0.05, 0.45, uCover);
    float driftThickness = 0.88 + 0.12 * smoothstep(0.10, 0.85, drift);
    float coverAlpha = clamp(uCover * 1.25, 0.0, 0.97) * blanketMask * driftThickness * topMask * distFade;
    float printAlpha = clamp(totalCavity * 0.90 + totalRidge * 0.30, 0.0, 0.94) * topMask * distFade;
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
