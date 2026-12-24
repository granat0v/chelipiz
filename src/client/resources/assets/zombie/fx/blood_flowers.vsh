#version 330 core

// GPU-instanced 3D Tokyo Ghoul Lycoris radiata (White/Red Spider Lily / Higanbana)
// NaN-free procedural botanical curves: every flower smoothly unfurls from a sleek
// porcelain-white / icy-blue bud into a lush recurved crimson spider lily with soaring
// whisker stamens, swaying in travelling wind waves and parting around the player's feet.

layout(location = 0) in vec4 aPart;     // x=partType (0 stem, 1 mainPetal, 2 innerPetal, 3 stamen, 4 anther, 5 basalLeaf), y=uAlong, z=vAcross, w=radialAngle
layout(location = 1) in vec4 aMeta;     // x=memberSeed, y=tierOrFloret, z=ringRadiusOrCross, w=extra
layout(location = 2) in vec4 aInst;     // xy=gridOffsetXZ (world-snap multiples), z=densityRoll (0..1), w=instSeed

uniform mat4 uView;
uniform mat4 uProj;
uniform vec3 uCamPos;
uniform float uTime;
uniform vec2 uWindDir;
uniform float uWindStrength;
uniform float uHeightScale;
uniform float uDensityKeep;
uniform float uGridSpacing;
uniform float uRingRadius;
uniform float uInnerCut;
uniform float uGroundY;
uniform float uIsMid;
uniform float uDebugMode;
uniform vec3 uDebugPos;

uniform sampler2D uHeightTex;
uniform vec4 uHeightInfo;   // xy=worldMinXZ, z=invWorldSize (1/64)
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
out float vFogDist;
out float vBaseAo;

float safePow(float x, float y) {
    return pow(max(x, 0.0001), y);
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
    vFogDist = 999.0;
    vBaseAo = 1.0;
}

// Evaluates centerline of a Lycoris radiata ribbon petal in crown-local space (+X radial, +Y up, +Z width).
// Smoothly morphs from sleek upright pale bud (b=0) to dramatic ~235 deg recurved spider lily hook (b=1).
vec3 evalPetalCenter(float t, float b, float len, float curlMul, float tierBias, float pSeed) {
    float bCurve = b * sqrt(max(b, 0.0001));
    float startAngle = mix(1.32, 0.34 + tierBias * 0.30, b);
    float curlTotal  = mix(-0.24, 3.95 * curlMul, mix(b, bCurve, 0.5));
    float waveAmt    = mix(0.004, 0.024, b);
    float segL = len * t;
    float aMid = startAngle - curlTotal * (t * t * 0.56);
    float aEnd = startAngle - curlTotal * (t * t * 0.92);
    float r = segL * (0.48 * cos(startAngle * (1.0 - t * 0.45)) + 0.52 * cos(aMid))
            + sin(t * 6.28318 * 1.15 + pSeed * 6.0) * waveAmt * (1.0 - abs(t - 0.5) * 1.4);
    float y = segL * (0.45 * sin(startAngle) + 0.55 * sin(mix(aMid, aEnd, 0.42)))
            - b * t * t * t * len * 0.25 * curlMul;
    float z = sin(t * 4.5 + pSeed * 9.0) * mix(0.003, 0.028, b) * t;
    return vec3(r, y, z);
}

// Evaluates centerline of a long sweeping upward-arching whisker stamen filament.
vec3 evalStamenCenter(float t, float b, float len, float archBias, float sSeed) {
    float reach = len * mix(0.32, 1.06, b);
    float flare = mix(0.24, 0.96 + archBias * 0.16, b);
    float r = reach * flare * safePow(t, 0.78) * (1.0 + 0.12 * sin(t * 2.2));
    float y = reach * mix(0.84 * t,
                          0.06 * sin(t * 3.14159) + (0.64 + archBias * 0.26) * (t * t) - 0.12 * t,
                          b);
    float z = sin(t * 3.2 + sSeed * 11.0) * mix(0.004, 0.036, b) * t;
    return vec3(r, y, z);
}

void main() {
    if (uDebugMode > 4.5) {
        // Probe C (uDebugMode=5): pure gl_VertexID procedural 6-petal spider lily calling evalPetalCenter (NO aPart/aMeta/aInst)
        int vid = gl_VertexID;
        int petal = (vid / 36) % 6;
        int lv = vid % 36;
        int seg = lv / 6;
        int c = lv % 6;
        int ci[6] = int[6](0, 1, 2, 0, 2, 3);
        int k = ci[c];
        float t = float(seg + ((k == 2 || k == 3) ? 1 : 0)) / 6.0;
        float s = (k == 0 || k == 3) ? -1.0 : 1.0;
        float rAng = float(petal) * 1.0471975;
        vec3 c0 = evalPetalCenter(t, 1.0, 0.36, 1.0, 0.1, float(petal) * 0.17);
        vec3 c1 = evalPetalCenter(min(1.0, t + 0.05), 1.0, 0.36, 1.0, 0.1, float(petal) * 0.17);
        vec3 tang = safeNorm(c1 - c0, vec3(1.0, 0.0, 0.0));
        vec3 upN = safeNorm(cross(vec3(0.0, 0.0, 1.0), tang), vec3(0.0, 1.0, 0.0));
        vec3 p = c0 + vec3(0.0, 0.0, s * 0.05) + upN * 0.01;
        float ca = cos(rAng), sa = sin(rAng);
        vec3 wp = uDebugPos + vec3(p.x * ca - p.z * sa, p.y + 0.55, p.x * sa + p.z * ca);
        gl_Position = uProj * uView * vec4(wp - uCamPos, 1.0);
        vWorldPos = wp; vNormal = vec3(0.0, 1.0, 0.0); vPartType = 1.0;
        vAlong = t; vAcross = s; vBloom = 1.0; vHeight01 = 0.5; vFlowerSeed = 0.5; vFogDist = 1.0; vBaseAo = 1.0;
        return;
    }
    if (uDebugMode > 3.5) {
        // Probe B (uDebugMode=4): raw aPart layout columns (0=BLUE, 1=GREEN, 2=CYAN, 3=YELLOW, 4=MAGENTA, 5=ORANGE)
        float px = (aPart.x - 2.5) * 0.22 + aPart.z * 0.06 + cos(aPart.w) * 0.04;
        float py = max(0.0, aPart.y) * 0.72 + 0.05;
        vec3 wp = uDebugPos + vec3(px, py, sin(aPart.w) * 0.04);
        gl_Position = uProj * uView * vec4(wp - uCamPos, 1.0);
        vWorldPos = wp; vNormal = vec3(0.0, 0.0, 1.0); vPartType = aPart.x;
        vAlong = aPart.y; vAcross = aPart.z; vBloom = 1.0; vHeight01 = 0.5; vFlowerSeed = 0.5; vFogDist = 1.0; vBaseAo = 1.0;
        return;
    }
    if (uDebugMode > 2.5) {
        // Plain 2-triangle quad using only gl_VertexID (no mesh attributes, no instancing)
        vec2 q[6] = vec2[6](
            vec2(-0.35, 0.0), vec2(0.35, 0.0), vec2(0.35, 0.70),
            vec2(-0.35, 0.0), vec2(0.35, 0.70), vec2(-0.35, 0.70)
        );
        vec2 c = q[gl_VertexID % 6];
        vec3 wp = uDebugPos + vec3(c.x, c.y, 0.0);
        gl_Position = uProj * uView * vec4(wp - uCamPos, 1.0);
        vWorldPos = wp;
        vNormal = vec3(0.0, 0.0, 1.0);
        vPartType = 9.0;
        vAlong = 0.5;
        vAcross = 0.0;
        vBloom = 1.0;
        vHeight01 = 0.5;
        vFlowerSeed = 0.5;
        vFogDist = 1.0;
        vBaseAo = 1.0;
        return;
    }

    bool forced = uDebugMode > 0.5;
    vec2 cellOrigin = floor(uCamPos.xz / uGridSpacing) * uGridSpacing;
    vec2 baseXZ = cellOrigin + aInst.xy;
    vec2 cellId = floor(baseXZ / uGridSpacing + 0.5);

    vec2 jit = hash22(cellId + vec2(uIsMid * 71.3, 19.7)) - 0.5;
    float clump = (vnoise2(cellId * 0.34 + 3.1) - 0.5) * 0.42;
    vec2 worldXZ = forced ? uDebugPos.xz : (baseXZ + (jit * 0.86 + vec2(clump, -clump) * 0.35) * uGridSpacing);

    float dist = length(worldXZ - uCamPos.xz);
    if (!forced && (dist > uRingRadius || (uInnerCut > 0.01 && dist < uInnerCut))) {
        cullVertex();
        return;
    }

    float keepHash = hash12(cellId * 1.37 + vec2(aInst.w * 13.0, 5.1));
    if (!forced && keepHash > uDensityKeep) {
        cullVertex();
        return;
    }

    vec2 hUv = (worldXZ - uHeightInfo.xy) * uHeightInfo.z;
    if (!forced && (hUv.x < 0.01 || hUv.x > 0.99 || hUv.y < 0.01 || hUv.y > 0.99)) {
        cullVertex();
        return;
    }
    float groundY = forced ? uDebugPos.y : texture(uHeightTex, hUv).r;
    if (!forced && (groundY < -500.0 || abs(groundY - uGroundY) > 15.0)) {
        cullVertex();
        return;
    }

    float outerFade = forced ? 1.0 : (1.0 - smoothstep(uRingRadius * 0.80, uRingRadius, dist));
    float innerFade = (!forced && uInnerCut > 0.01) ? smoothstep(uInnerCut, uInnerCut + 1.8, dist) : 1.0;
    float edgeScale = outerFade * innerFade;
    if (!forced && edgeScale <= 0.02) {
        cullVertex();
        return;
    }

    vec2 tUv = (worldXZ - uTrailInfo.xy) * uTrailInfo.z;
    vec4 trail = vec4(0.0);
    if (!forced && tUv.x > 0.005 && tUv.x < 0.995 && tUv.y > 0.005 && tUv.y < 0.995) {
        trail = texture(uTrailTex, tUv);
    }

    float fSeed = forced ? 0.35 : hash12(cellId + vec2(aInst.w * 17.3, 41.9));
    float fSeed2 = forced ? 0.55 : hash12(cellId * 2.13 + vec2(7.4, aInst.w * 29.1));
    float fSeed3 = forced ? 0.45 : hash12(cellId * 0.77 + vec2(83.2, 11.4));

    // Sparse poetic wild crimson islands amidst the icy-white sea (matching IMG_6045 mood)
    float patchN = vnoise2(worldXZ * 0.14 + vec2(12.3, 4.7)) * 0.65
                 + vnoise2(worldXZ * 0.37 + vec2(2.1, 21.4)) * 0.35;
    float wildBloom = smoothstep(0.65, 0.82, patchN) * smoothstep(0.14, 0.72, fSeed3);
    float colorBloom = forced ? 1.0 : clamp(max(trail.b, wildBloom), 0.0, 1.0);

    // Resting white lilies mix closed tulip buds with graceful half-opened blossoms;
    // walking through unfurls every single flower to 1.0 blazing curled crimson crown!
    float restOpen = mix(0.10, 0.82, fSeed2 * (0.65 + 0.35 * fSeed2));
    float shapeBloom = forced ? 1.0 : clamp(mix(restOpen, 1.0, smoothstep(0.04, 0.72, colorBloom)), 0.0, 1.0);

    float clumpH = forced ? 1.0 : (0.82 + 0.34 * vnoise2(worldXZ * 0.24 + 5.2));
    float stemH = (forced ? 0.62 : (mix(0.42, 0.78, fSeed) * clumpH * uHeightScale)) * edgeScale;
    float midWiden = mix(1.0, 1.38, uIsMid);
    float headScale = (forced ? 1.35 : (mix(0.95, 1.34, fSeed2) * mix(0.90, 1.08, uHeightScale * 0.5 + 0.5))) * edgeScale * midWiden;

    // Travelling meadow wind waves + subtle spring flutter after feet pass
    float windPhase = dot(worldXZ, uWindDir) * 0.42 - uTime * (1.25 + uWindStrength * 0.95);
    float wave1 = sin(windPhase + fSeed * 4.5);
    float wave2 = sin(windPhase * 2.15 + dot(worldXZ, vec2(-uWindDir.y, uWindDir.x)) * 0.65 - uTime * 1.9);
    float windAmt = (0.042 + 0.072 * uWindStrength) * (0.55 + 0.45 * wave1 + 0.28 * wave2);
    float excite = trail.a;
    float flutter = sin(uTime * 11.5 + fSeed * 42.0) * excite * 0.095;

    float leanAng = fSeed3 * 6.2831853;
    vec2 leanDir = vec2(cos(leanAng), sin(leanAng));
    float leanMag = mix(0.03, 0.13, fSeed2) * uHeightScale;
    vec2 pushXZ = trail.rg * (0.85 + 0.30 * fSeed);
    vec2 totalDisp = forced ? vec2(0.0) : (leanDir * leanMag
                   + uWindDir * (windAmt + flutter)
                   + vec2(-uWindDir.y, uWindDir.x) * (wave2 * 0.025 * (0.5 + uWindStrength))
                   + pushXZ);
    float dispLen = length(totalDisp);
    float maxDisp = max(0.05, stemH * 0.84);
    if (dispLen > maxDisp && dispLen > 0.0001) {
        totalDisp *= maxDisp / dispLen;
        dispLen = maxDisp;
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
        // 0: Hollow tapered stem (bold enough to remain crisp, never breaking into 1px dots)
        float t = uAlong;
        float rad = mix(0.019, 0.0125, t) * mix(1.0, 1.35, uIsMid);
        float cA = cos(rAng);
        float sA = sin(rAng);
        localOffset = vec3(cA * rad, t * stemH, sA * rad);
        localN = safeNorm(vec3(cA, 0.14, sA), vec3(1.0, 0.0, 0.0));
        hFactor = t * sqrt(max(t, 0.0001));
        baseAo = mix(0.56, 1.0, smoothstep(0.0, 0.35, t));
    } else if (partType < 2.5) {
        // 1: Main outer recurved ruffled ribbon petal (2 quads wide w/ V-crease midrib)
        // 2: Secondary inner staggered narrow petal (lush tangled Tokyo Ghoul umbel head)
        bool inner = partType > 1.5;
        float t = uAlong;
        float s = vAcross;
        float pLen = (inner ? mix(0.20, 0.26, mSeed) : mix(0.25, 0.34, mSeed)) * headScale;
        float archW = sin(clamp(sqrt(max(t, 0.0001)) * 3.14159, 0.0, 3.14159));
        float halfW = (inner ? 0.0235 : 0.034) * headScale
                    * (0.36 + 0.86 * archW)
                    * (1.0 - smoothstep(0.84, 1.0, t) * 0.62);

        float tierBias = inner ? 0.42 : (tier * 0.22);
        vec3 c0 = evalPetalCenter(t, shapeBloom, pLen, curlMul, tierBias, mSeed + fSeed);
        vec3 c1 = evalPetalCenter(min(1.0, t + 0.045), shapeBloom, pLen, curlMul, tierBias, mSeed + fSeed);
        vec3 tang = safeNorm(c1 - c0, vec3(1.0, 0.0, 0.0));
        vec3 side = vec3(0.0, 0.0, 1.0);
        vec3 upN = safeNorm(cross(side, tang), vec3(0.0, 1.0, 0.0));

        float ruffle = sin(t * 20.0 + mSeed * 15.0 + s * 1.4) * abs(s) * 0.013 * headScale * (0.28 + 0.72 * shapeBloom);
        float vCrease = (1.0 - abs(s)) * 0.009 * headScale;
        float floretR = mix(0.004, inner ? 0.009 : 0.014, shapeBloom) * headScale;
        float floretY = (inner ? 0.018 : 0.004) * headScale;
        vec3 p = c0 + vec3(floretR, floretY, 0.0)
               + side * (s * halfW)
               + upN * (ruffle + vCrease);

        float ca = cos(rAng);
        float sa = sin(rAng);
        localOffset = vec3(p.x * ca - p.z * sa, p.y + stemH, p.x * sa + p.z * ca);
        vec3 nP = safeNorm(upN - side * (s * 0.42), vec3(0.0, 1.0, 0.0));
        localN = vec3(nP.x * ca - nP.z * sa, nP.y, nP.x * sa + nP.z * ca);
        localOffset.y += (0.06 * sin(rAng + fSeed * 6.0)) * p.x;
        hFactor = 1.0 + 0.14 * t;
        baseAo = mix(0.68, 1.0, smoothstep(0.0, 0.45, t));
    } else if (partType < 3.5) {
        // 3: Long sweeping upward-arching whisker stamen
        float t = uAlong;
        float s = vAcross;
        float sLen = mix(0.36, 0.52, mSeed) * headScale;
        float halfW = mix(0.0068, 0.0038, t) * headScale * mix(1.0, 1.35, uIsMid);
        vec3 c0 = evalStamenCenter(t, shapeBloom, sLen, tier, mSeed + fSeed2);
        vec3 c1 = evalStamenCenter(min(1.0, t + 0.05), shapeBloom, sLen, tier, mSeed + fSeed2);
        vec3 tang = safeNorm(c1 - c0, vec3(1.0, 0.3, 0.0));
        float tw = t * 1.4 + mSeed * 6.0;
        vec3 side = safeNorm(vec3(-tang.y * sin(tw), tang.x * sin(tw), cos(tw)), vec3(0.0, 0.0, 1.0));
        vec3 upN = safeNorm(cross(side, tang), vec3(0.0, 1.0, 0.0));
        vec3 p = c0 + vec3(0.006 * headScale, 0.014 * headScale, 0.0) + side * (s * halfW);
        float ca = cos(rAng);
        float sa = sin(rAng);
        localOffset = vec3(p.x * ca - p.z * sa, p.y + stemH, p.x * sa + p.z * ca);
        localN = vec3(upN.x * ca - upN.z * sa, upN.y, upN.x * sa + upN.z * ca);
        hFactor = 1.0 + 0.22 * t;
        baseAo = mix(0.80, 1.0, t);
    } else if (partType < 4.5) {
        // 4: Pollen anther capsule pinned to each whisker tip
        float sLen = mix(0.36, 0.52, mSeed) * headScale;
        vec3 tip = evalStamenCenter(1.0, shapeBloom, sLen, tier, mSeed + fSeed2);
        vec3 prev = evalStamenCenter(0.94, shapeBloom, sLen, tier, mSeed + fSeed2);
        vec3 tang = safeNorm(tip - prev, vec3(0.5, 0.86, 0.0));
        vec3 side = vec3(0.0, 0.0, 1.0);
        vec3 upN = safeNorm(cross(side, tang), vec3(0.0, 1.0, 0.0));
        float aSize = 0.016 * headScale * mix(0.45, 1.0, shapeBloom);
        vec3 p = tip + vec3(0.006 * headScale, 0.014 * headScale, 0.0)
               + side * (vAcross * aSize * 0.72)
               + tang * (aPart.y * aSize * 1.55)
               + upN * (aMeta.z * aSize * 0.38);
        float ca = cos(rAng);
        float sa = sin(rAng);
        localOffset = vec3(p.x * ca - p.z * sa, p.y + stemH, p.x * sa + p.z * ca);
        localN = safeNorm(vec3(upN.x * ca - upN.z * sa, upN.y, upN.x * sa + upN.z * ca), vec3(0.0, 1.0, 0.0));
        hFactor = 1.24;
        baseAo = 1.0;
    } else {
        // 5: Sculpted upright-arching basal sword leaves framing the stem base (like IMG_6045 left)
        float t = uAlong;
        float s = vAcross;
        float bLen = mix(0.24, 0.42, mSeed) * uHeightScale * edgeScale;
        float halfW = 0.028 * (1.0 - t * 0.72) * (0.70 + 0.45 * sin(t * 2.3)) * mix(1.0, 1.25, uIsMid);
        float r = t * 0.56 * bLen + 0.015;
        float y = sin(t * 1.95) * 0.54 * bLen + 0.020;
        vec3 p = vec3(r, y, s * halfW);
        float ca = cos(rAng);
        float sa = sin(rAng);
        localOffset = vec3(p.x * ca - p.z * sa, p.y, p.x * sa + p.z * ca);
        localN = safeNorm(vec3(cos(rAng) * 0.55, 0.80, sin(rAng) * 0.55), vec3(0.0, 1.0, 0.0));
        hFactor = t * 0.34;
        baseAo = mix(0.55, 0.96, t);
    }

    localOffset.xz = rotYaw * localOffset.xz;
    localN.xz = rotYaw * localN.xz;

    vec2 bendXZ = totalDisp * hFactor;
    float bendAmt = min(max(0.01, stemH * 0.86), length(totalDisp));
    float droopY = (stemH - sqrt(max(0.0025, stemH * stemH - bendAmt * bendAmt))) * min(1.0, hFactor);
    vec3 wPos = vec3(worldXZ.x + bendXZ.x, groundY + localOffset.y - droopY, worldXZ.y + bendXZ.y);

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
    vFogDist = length(camRel);
    vBaseAo = baseAo;
}
