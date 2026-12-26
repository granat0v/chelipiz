#version 330 core

// GPU-instanced 3D Tokyo Ghoul Lycoris radiata (White/Red Spider Lily / Higanbana)
// NaN-free procedural botanical curves: every flower smoothly unfurls from a sleek
// porcelain-white / icy-blue bud into a lush recurved crimson spider lily with soaring
// whisker stamens, swaying in travelling wind waves and parting around the player's feet.

layout(location = 0) in vec4 aPart;     // x=partType (0 stem, 1 mainPetal, 2 innerPetal, 3 stamen, 4 anther, 5 basalLeaf), y=uAlong, z=vAcross, w=radialAngle
layout(location = 1) in vec4 aMeta;     // x=memberSeed, y=tierOrFloret, z=ringRadiusOrCross, w=extra
layout(location = 2) in vec4 aInst;     // xy=world integer cellId (cellIx, cellIz), z=baseGroundY (for Far fast-path), w=keepHash (0..1)

uniform mat4 uView;
uniform mat4 uProj;
uniform vec3 uCamPos;
uniform float uTime;
uniform vec2 uWindDir;
uniform float uWindStrength;
uniform float uHeightScale;
uniform float uGridSpacing;
uniform float uRingRadius;
uniform float uInnerCut;
uniform float uGroundY;
uniform float uRingTier;    // 0=Hero, 1=Mid, 2=Far, 3=Horizon
uniform float uFogStart;
uniform float uFogEnd;

uniform sampler2D uHeightTex;
uniform vec4 uHeightInfo;   // xy=worldMinXZ, z=invWorldSize (1/128)
uniform sampler2D uTrailTex;
uniform vec4 uTrailInfo;    // xy=worldMinXZ, z=invWorldSize (1/32)

out vec3 vWorldPos;
out vec3 vNormal;
out float vPartType;
out float vAlong;
out float vAcross;
out float vBloom;
out float vHeight01;
out float vFlowerSeed;
out float vFogT;
out float vBaseAo;

// Fast power ~x^2.5 without log2/exp2 transcendentals
float fastPow25(float x) {
    float c = max(x, 0.0001);
    return c * c * sqrt(c);
}

vec3 safeNorm(vec3 v, vec3 fallback) {
    float l = length(v);
    return l > 0.00001 ? (v / l) : fallback;
}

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

float vnoise2(vec2 p) {
    vec2 i = floor(p);
    vec2 f = fract(p);
    f = f * f * (3.0 - 2.0 * f);
    return mix(mix(hash12(i), hash12(i + vec2(1.0, 0.0)), f.x),
               mix(hash12(i + vec2(0.0, 1.0)), hash12(i + vec2(1.0, 1.0)), f.x), f.y);
}

void cullVertex() {
    gl_Position = vec4(2.0, 2.0, 2.0, 1.0);
    vWorldPos = vec3(0.0);
    vNormal = vec3(0.0, 1.0, 0.0);
    vPartType = 0.0;
    vAlong = 0.0;
    vAcross = 0.0;
    vBloom = 0.0;
    vHeight01 = 0.0;
    vFlowerSeed = 0.0;
    vFogT = 1.0;
    vBaseAo = 1.0;
}

// Evaluates centerline of a narrow, airy Lycoris radiata ribbon petal in crown-local space (+X radial, +Y up, +Z width).
// Smoothly morphs from sleek upright porcelain bud (b=0) to dramatic ~255 deg recurved spider lily hook (b=1).
vec3 evalPetalCenter(float t, float b, float len, float curlMul, float tierBias, float pSeed) {
    float bCurve = b * sqrt(max(b, 0.0001));
    float startAngle = mix(1.40, 0.36 + tierBias * 0.28, b);
    float curlTotal  = mix(-0.18, 4.55 * curlMul, mix(b, bCurve, 0.52));
    float waveAmt    = mix(0.003, 0.028, b);
    float segL = len * t;
    float aMid = startAngle - curlTotal * (t * t * 0.54);
    float aEnd = startAngle - curlTotal * (t * t * 0.94);
    float r = segL * (0.46 * cos(startAngle * (1.0 - t * 0.42)) + 0.54 * cos(aMid))
            + sin(t * 6.28318 * 1.25 + pSeed * 6.0) * waveAmt * (1.0 - abs(t - 0.5) * 1.35);
    float y = segL * (0.44 * sin(startAngle) + 0.56 * sin(mix(aMid, aEnd, 0.44)))
            - b * t * t * t * len * 0.28 * curlMul;
    float z = sin(t * 5.2 + pSeed * 9.0) * mix(0.002, 0.032, b) * t;
    return vec3(r, y, z);
}

// Evaluates centerline of a graceful sweeping upward-curling whisker stamen (bowing outward, then soaring skyward).
vec3 evalStamenCenter(float t, float b, float len, float archBias, float sSeed) {
    float reach = len * mix(0.28, 1.04, b);
    float flare = mix(0.18, 0.88 + archBias * 0.22, b);
    float rOpen = reach * flare * sin(t * 1.36) * (0.95 + 0.14 * archBias);
    float yOpen = reach * (-0.08 * sin(t * 3.14159) + (0.68 + archBias * 0.30) * fastPow25(t) - 0.04 * t);
    float rBud  = reach * 0.22 * t;
    float yBud  = reach * 0.90 * t;
    float r = mix(rBud, rOpen, b);
    float y = mix(yBud, yOpen, b);
    float z = sin(t * 3.8 + sSeed * 11.0) * mix(0.002, 0.028, b) * t;
    return vec3(r, y, z);
}

void main() {
    float isHorizon = step(2.5, uRingTier);
    float isFar = step(1.5, uRingTier); // includes Horizon
    float isMid = step(0.5, uRingTier) * (1.0 - isFar);
    float isMidOrFar = step(0.5, uRingTier);

    vec2 cellId = aInst.xy;
    vec2 baseXZ = cellId * uGridSpacing;

    vec2 jit = hash22(cellId + vec2(uRingTier * 71.3, 19.7)) - 0.5;
    float clump = isFar > 0.5 ? 0.0 : (vnoise2(cellId * 0.34 + 3.1) - 0.5) * 0.42;
    vec2 worldXZ = baseXZ + (jit * 0.86 + vec2(clump, -clump) * 0.35) * uGridSpacing;

    float dist = length(worldXZ - uCamPos.xz);
    if (dist > uRingRadius || (uInnerCut > 0.01 && dist < uInnerCut)) {
        cullVertex();
        return;
    }

    float outerStart = mix(mix(0.68, 0.72, isFar), 0.78, isHorizon) * uRingRadius;
    float outerFade = 1.0 - smoothstep(outerStart, uRingRadius, dist);
    float innerFade = uInnerCut > 0.01
        ? smoothstep(uInnerCut, uInnerCut + mix(mix(2.0, 3.0, isFar), 16.0, isHorizon), dist)
        : 1.0;
    float edgeScale = outerFade * innerFade;
    if (edgeScale <= 0.02) {
        cullVertex();
        return;
    }

    float groundY;
    if (isFar > 0.5) {
        // CPU culling already verified and packed groundY into aInst.z (zero texture fetch for Far & Horizon!)
        groundY = aInst.z;
    } else {
        vec2 hUv = (worldXZ - uHeightInfo.xy) * uHeightInfo.z;
        if (hUv.x < 0.01 || hUv.x > 0.99 || hUv.y < 0.01 || hUv.y > 0.99) {
            cullVertex();
            return;
        }
        groundY = texture(uHeightTex, hUv).r;
    }
    if (groundY < -500.0 || abs(groundY - uGroundY) > mix(18.0, 48.0, isHorizon)) {
        cullVertex();
        return;
    }

    // Skip wake trail sample beyond 16.5 m (trail texture covers 32x32 m around player)
    vec4 trail = vec4(0.0);
    if (isFar < 0.5 && dist < 16.5) {
        vec2 tUv = (worldXZ - uTrailInfo.xy) * uTrailInfo.z;
        if (tUv.x > 0.005 && tUv.x < 0.995 && tUv.y > 0.005 && tUv.y < 0.995) {
            trail = texture(uTrailTex, tUv);
        }
    }

    float fSeed = hash12(cellId + vec2(aInst.w * 17.3, 41.9));
    float fSeed2 = hash12(cellId * 2.13 + vec2(7.4, aInst.w * 29.1));
    float fSeed3 = hash12(cellId * 0.77 + vec2(83.2, 11.4));

    // Sparse poetic wild crimson islands amidst the icy-white sea (matches snow_surface.fsh)
    float patchN = vnoise2(worldXZ * 0.14 + vec2(12.3, 4.7)) * 0.65
                 + (isHorizon > 0.5 ? 0.35 * fSeed3 : vnoise2(worldXZ * 0.37 + vec2(2.1, 21.4)) * 0.35);
    float wildBloom = smoothstep(0.64, 0.81, patchN) * smoothstep(0.14, 0.70, fSeed3);
    float colorBloom = clamp(max(trail.b, wildBloom), 0.0, 1.0);

    // Resting white lilies stay predominantly sleek upright tulip buds & airy half-blooms
    // so every unfurled blazing crimson spider lily pops cleanly above the misty sea!
    float restOpen = mix(0.05, 0.56, fSeed2 * fSeed2);
    float shapeBloom = clamp(mix(restOpen, 1.0, smoothstep(0.04, 0.68, colorBloom)), 0.0, 1.0);

    // Ultra-fast Horizon ring path (50..136 m crossed floral tufts, zero trig/bend/stem overhead!)
    if (isHorizon > 0.5) {
        float t = clamp(aPart.y, 0.0, 1.0);
        float s = aPart.z;
        float yaw = fSeed * 6.2831853 + aPart.w;
        float ca = cos(yaw);
        float sa = sin(yaw);
        float hH = mix(0.38, 0.72, fSeed2) * uHeightScale * edgeScale;
        float hW = mix(0.68, 1.22, fSeed3) * mix(0.86, 1.18, shapeBloom) * edgeScale;
        float sway = sin(dot(worldXZ, uWindDir) * 0.14 - uTime * (0.56 + uWindStrength * 0.22) + fSeed * 1.1)
                   * (0.032 + 0.045 * uWindStrength) * t;
        float leanR = t * 0.26 * hW * mix(0.35, 1.0, shapeBloom);
        vec3 p = vec3(leanR, t * hH, s * hW * mix(0.65, 1.15, t));
        vec3 wPos = vec3(worldXZ.x + p.x * ca - p.z * sa + uWindDir.x * sway,
                         groundY + p.y,
                         worldXZ.y + p.x * sa + p.z * ca + uWindDir.y * sway);
        vec3 camRel = wPos - uCamPos;
        gl_Position = uProj * uView * vec4(camRel, 1.0);
        vWorldPos = wPos;
        vNormal = safeNorm(vec3(ca * 0.22, 0.97, sa * 0.22), vec3(0.0, 1.0, 0.0));
        vPartType = 1.0;
        vAlong = t;
        vAcross = s;
        vBloom = colorBloom;
        vHeight01 = t;
        vFlowerSeed = fSeed;
        vFogT = smoothstep(uFogStart, uFogEnd, length(camRel));
        vBaseAo = mix(0.68, 1.0, t);
        return;
    }

    float clumpH = isFar > 0.5 ? (0.88 + 0.24 * fSeed3) : (0.80 + 0.36 * vnoise2(worldXZ * 0.24 + 5.2));
    float stemH = mix(0.30, 0.80, fSeed) * clumpH * uHeightScale * edgeScale * (1.0 + 0.10 * isFar);
    float midWiden = mix(mix(1.0, 1.36, isMid), 1.92, isFar);
    float headScale = mix(0.76, 1.12, fSeed2) * mix(0.90, 1.06, uHeightScale * 0.5 + 0.5) * edgeScale * midWiden;

    // Gentle serene meadow breeze: each flower sways smoothly on its own soft rhythm along uWindDir,
    // without erratic high-frequency beating or frantic post-step shaking.
    float wSpeed = 0.62 + uWindStrength * 0.28;
    float windPhase = dot(worldXZ, uWindDir) * 0.18 - uTime * wSpeed;
    // Small per-flower phase offset (1.1 rad) keeps neighbors flowing harmoniously while still moving individually
    float indPhase = windPhase + fSeed * 1.15;
    float swell = 0.50 + 0.50 * sin(indPhase);
    float breath = isFar > 0.5 ? 0.0
        : sin(uTime * (0.48 + 0.22 * fSeed2) + fSeed * 6.28318) * 0.016 * (0.45 + 0.55 * uWindStrength);
    float windAmp = (0.026 + 0.068 * uWindStrength) * (0.72 + 0.42 * fSeed3);
    float windAlong = windAmp * (0.28 + 0.72 * swell) + breath;
    vec2 windCrossDir = vec2(-uWindDir.y, uWindDir.x);
    float windCross = isFar > 0.5 ? 0.0
        : sin(indPhase * 0.65 + fSeed2 * 6.28318) * (0.008 + 0.018 * uWindStrength);

    // Subtle silky settle after feet pass (replaces the frantic 11.5 rad/s flutter!)
    float excite = trail.a;
    float softSettle = excite > 0.001
        ? sin(uTime * 2.35 + fSeed * 6.28318) * excite * 0.011
        : 0.0;

    float leanAng = fSeed3 * 6.2831853;
    vec2 leanDir = vec2(cos(leanAng), sin(leanAng));
    float leanMag = mix(0.022, 0.095, fSeed2) * uHeightScale;
    vec2 pushXZ = trail.rg * (0.90 + 0.22 * fSeed);
    vec2 totalDisp = leanDir * leanMag
                   + uWindDir * (windAlong + softSettle)
                   + windCrossDir * windCross
                   + pushXZ;
    // Soft rational saturation prevents hard kinks or lighting snaps at max bend
    float dispLen = length(totalDisp);
    float maxDisp = max(0.06, stemH * 0.80);
    if (dispLen > 0.0001) {
        float softLen = dispLen / (1.0 + dispLen / maxDisp);
        totalDisp *= softLen / dispLen;
    }

    float yaw = fSeed * 6.2831853 + fSeed2 * 2.1;
    float cy = cos(yaw);
    float sy = sin(yaw);
    mat2 rotYaw = mat2(cy, -sy, sy, cy);

    float partType = aPart.x;
    float uAlong = clamp(aPart.y, 0.0, 1.0);
    float vAcross = aPart.z;
    float rAng = aPart.w;
    float mSeed = aMeta.x;
    float tier = aMeta.y;
    float curlMul = mix(0.90, 1.18, fSeed3);

    vec3 localOffset = vec3(0.0);
    vec3 localN = vec3(0.0, 1.0, 0.0);
    float hFactor = 1.0;
    float baseAo = 1.0;

    if (partType < 0.5) {
        // 0: Hollow tapered stem
        float t = uAlong;
        float rad = mix(0.0155, 0.0105, t) * mix(mix(1.0, 1.32, isMid), 1.85, isFar);
        float cA = cos(rAng);
        float sA = sin(rAng);
        localOffset = vec3(cA * rad, t * stemH, sA * rad);
        localN = safeNorm(vec3(cA, 0.14, sA), vec3(1.0, 0.0, 0.0));
        hFactor = t * sqrt(max(t, 0.0001));
        baseAo = mix(0.56, 1.0, smoothstep(0.0, 0.35, t));
    } else if (partType < 2.5) {
        // 1: Main outer recurved ruffled ribbon petal (2 quads wide on Hero for V-crease midrib)
        // 2: Secondary inner staggered narrow petal
        bool inner = partType > 1.5;
        float t = uAlong;
        float s = vAcross;
        float pLen = (inner ? mix(0.20, 0.25, mSeed) : mix(0.24, 0.32, mSeed)) * headScale;
        float ca = cos(rAng);
        float sa = sin(rAng);

        if (isFar > 0.5) {
            // Ultra-lean analytic flared silhouette for distant horizon carpet (23..56 m)
            float reach = mix(0.26, 0.96, shapeBloom) * pLen;
            float r = reach * t;
            float y = pLen * mix(0.92 * t, 0.34 * sin(t * 2.35) - 0.18 * t * t, shapeBloom);
            float halfW = 0.026 * headScale * (0.42 + 0.68 * sin(t * 3.14159));
            vec3 p = vec3(r, y, s * halfW);
            localOffset = vec3(p.x * ca - p.z * sa, p.y + stemH, p.x * sa + p.z * ca);
            localN = safeNorm(vec3(ca * 0.38, 0.92, sa * 0.38), vec3(0.0, 1.0, 0.0));
            hFactor = 1.0 + 0.10 * t;
            baseAo = mix(0.70, 1.0, t);
        } else {
            float archW = sin(clamp(sqrt(max(t, 0.0001)) * 3.14159, 0.0, 3.14159));
            float halfW = (inner ? 0.0155 : 0.0225) * headScale
                        * (0.34 + 0.84 * archW)
                        * (1.0 - smoothstep(0.80, 1.0, t) * 0.68);

            float tierBias = inner ? 0.42 : (tier * 0.22);
            vec3 c0 = evalPetalCenter(t, shapeBloom, pLen, curlMul, tierBias, mSeed + fSeed);
            vec3 c1 = evalPetalCenter(min(1.0, t + 0.045), shapeBloom, pLen, curlMul, tierBias, mSeed + fSeed);
            vec3 tang = safeNorm(c1 - c0, vec3(1.0, 0.0, 0.0));
            vec3 side = vec3(0.0, 0.0, 1.0);
            vec3 upN = safeNorm(cross(side, tang), vec3(0.0, 1.0, 0.0));

            float microOff = 0.0;
            if (isMidOrFar < 0.5) {
                float ruffle = sin(t * 22.0 + mSeed * 15.0 + s * 1.4) * abs(s) * 0.016 * headScale * (0.28 + 0.72 * shapeBloom);
                float vCrease = (1.0 - abs(s)) * 0.007 * headScale;
                microOff = ruffle + vCrease;
            }
            float floretR = mix(0.004, inner ? 0.008 : 0.012, shapeBloom) * headScale;
            float floretY = (inner ? 0.016 : 0.004) * headScale;
            vec3 p = c0 + vec3(floretR, floretY, 0.0)
                   + side * (s * halfW)
                   + upN * microOff;

            localOffset = vec3(p.x * ca - p.z * sa, p.y + stemH, p.x * sa + p.z * ca);
            vec3 nP = safeNorm(upN - side * (s * 0.42), vec3(0.0, 1.0, 0.0));
            localN = vec3(nP.x * ca - nP.z * sa, nP.y, nP.x * sa + nP.z * ca);
            localOffset.y += (0.06 * sin(rAng + fSeed * 6.0)) * p.x;
            hFactor = 1.0 + 0.14 * t;
            baseAo = mix(0.68, 1.0, smoothstep(0.0, 0.45, t));
        }
    } else if (partType < 3.5) {
        // 3: Delicate hair-thin upward-curling whisker stamen (matching IMG_6045.jpeg)
        float t = uAlong;
        float s = vAcross;
        float sLen = mix(0.32, 0.48, mSeed) * headScale;
        float ca = cos(rAng);
        float sa = sin(rAng);
        if (isFar > 0.5) {
            float halfW = 0.0060 * headScale * (1.0 - t * 0.35);
            float r = sLen * mix(0.16, 0.72, shapeBloom) * t;
            float y = sLen * mix(0.95 * t, 0.70 * t * t + 0.08 * t, shapeBloom);
            vec3 p = vec3(r, y, s * halfW);
            localOffset = vec3(p.x * ca - p.z * sa, p.y + stemH, p.x * sa + p.z * ca);
            localN = vec3(0.0, 1.0, 0.0);
        } else {
            float halfW = mix(0.0036, 0.0019, t) * headScale * mix(1.0, 1.38, isMid);
            vec3 c0 = evalStamenCenter(t, shapeBloom, sLen, tier, mSeed + fSeed2);
            vec3 c1 = evalStamenCenter(min(1.0, t + 0.05), shapeBloom, sLen, tier, mSeed + fSeed2);
            vec3 tang = safeNorm(c1 - c0, vec3(1.0, 0.3, 0.0));
            float tw = t * 1.4 + mSeed * 6.0;
            vec3 side = isMid < 0.5
                ? safeNorm(vec3(-tang.y * sin(tw), tang.x * sin(tw), cos(tw)), vec3(0.0, 0.0, 1.0))
                : vec3(0.0, 0.0, 1.0);
            vec3 upN = safeNorm(cross(side, tang), vec3(0.0, 1.0, 0.0));
            vec3 p = c0 + vec3(0.005 * headScale, 0.012 * headScale, 0.0) + side * (s * halfW);
            localOffset = vec3(p.x * ca - p.z * sa, p.y + stemH, p.x * sa + p.z * ca);
            localN = vec3(upN.x * ca - upN.z * sa, upN.y, upN.x * sa + upN.z * ca);
        }
        hFactor = 1.0 + 0.22 * t;
        baseAo = mix(0.80, 1.0, t);
    } else if (partType < 4.5) {
        // 4: Tiny delicate pollen anther tip pinned to each whisker (Hero only)
        float sLen = mix(0.32, 0.48, mSeed) * headScale;
        vec3 tip = evalStamenCenter(1.0, shapeBloom, sLen, tier, mSeed + fSeed2);
        vec3 prev = evalStamenCenter(0.94, shapeBloom, sLen, tier, mSeed + fSeed2);
        vec3 tang = safeNorm(tip - prev, vec3(0.5, 0.86, 0.0));
        vec3 side = vec3(0.0, 0.0, 1.0);
        vec3 upN = safeNorm(cross(side, tang), vec3(0.0, 1.0, 0.0));
        float aSize = 0.0072 * headScale * mix(0.42, 1.0, shapeBloom);
        vec3 p = tip + vec3(0.005 * headScale, 0.012 * headScale, 0.0)
               + side * (vAcross * aSize * 0.62)
               + tang * (aPart.y * aSize * 1.45)
               + upN * (aMeta.z * aSize * 0.35);
        float ca = cos(rAng);
        float sa = sin(rAng);
        localOffset = vec3(p.x * ca - p.z * sa, p.y + stemH, p.x * sa + p.z * ca);
        localN = safeNorm(vec3(upN.x * ca - upN.z * sa, upN.y, upN.x * sa + upN.z * ca), vec3(0.0, 1.0, 0.0));
        hFactor = 1.24;
        baseAo = 1.0;
    } else {
        // 5: Sculpted upright-arching basal sword leaves framing the stem base
        float t = uAlong;
        float s = vAcross;
        float bLen = mix(0.24, 0.42, mSeed) * uHeightScale * edgeScale;
        float halfW = 0.028 * (1.0 - t * 0.72) * (0.70 + 0.45 * sin(t * 2.3)) * mix(mix(1.0, 1.25, isMid), 1.75, isFar);
        float r = t * 0.56 * bLen + 0.015;
        float y = sin(t * 1.95) * 0.54 * bLen + 0.020;
        vec3 p = vec3(r, y, s * halfW);
        float ca = cos(rAng);
        float sa = sin(rAng);
        localOffset = vec3(p.x * ca - p.z * sa, p.y, p.x * sa + p.z * ca);
        localN = safeNorm(vec3(ca * 0.55, 0.80, sa * 0.55), vec3(0.0, 1.0, 0.0));
        hFactor = t * 0.34;
        baseAo = mix(0.55, 0.96, t);
    }

    localOffset.xz = rotYaw * localOffset.xz;
    localN.xz = rotYaw * localN.xz;

    vec2 bendXZ = totalDisp * hFactor;
    float bendAmt = min(max(0.01, stemH * 0.86), length(totalDisp));
    float droopY = (stemH - sqrt(max(0.0025, stemH * stemH - bendAmt * bendAmt))) * min(1.0, hFactor);
    vec3 wPos = vec3(worldXZ.x + localOffset.x + bendXZ.x,
                     groundY + localOffset.y - droopY,
                     worldXZ.y + localOffset.z + bendXZ.y);

    vec3 bentN = safeNorm(localN + vec3(totalDisp.x * 0.85, 0.0, totalDisp.y * 0.85) * min(1.0, hFactor), vec3(0.0, 1.0, 0.0));

    vec3 camRel = wPos - uCamPos;
    gl_Position = uProj * uView * vec4(camRel, 1.0);

    vWorldPos = wPos;
    vNormal = bentN;
    vPartType = partType;
    vAlong = uAlong;
    vAcross = vAcross;
    vBloom = colorBloom;
    vHeight01 = clamp(localOffset.y / max(0.05, stemH), 0.0, 1.6);
    vFlowerSeed = fSeed;
    vFogT = smoothstep(uFogStart, uFogEnd, length(camRel));
    vBaseAo = baseAo;
}
