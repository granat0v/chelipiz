#version 330 core

// GPU-instanced 3D Tokyo Ghoul Lycoris radiata (White/Red Spider Lily / Higanbana)
// Single procedural botanical curve evaluation in the vertex shader lets every flower
// physically unfurl from a porcelain-white bud into a deeply recurved crimson spider lily,
// sway in travelling meadow wind waves, and part smoothly around the player's footsteps.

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

// Evaluates centerline point of a Lycoris radiata petal in crown-local space
// (radial axis = +X, up = +Y, width = Z). Smoothly morphs from cupped bud (b=0)
// to dramatic ~235 deg recurved spider-lily ribbon (b=1).
vec3 evalPetalCenter(float t, float b, float len, float curlMul, float tierBias, float pSeed) {
    float startAngle = mix(1.38, 0.36 + tierBias * 0.28, b);     // sleek upright bud -> flared umbel
    float curlTotal  = mix(-0.28, 3.85 * curlMul, pow(b, 0.85)); // graceful downward+inward hook
    float waveAmt    = mix(0.003, 0.022, b);
    // Integrate simple tangent along arc approximated with 3-term curve
    float segL = len * t;
    float aMid = startAngle - curlTotal * (t * t * 0.56);
    float aEnd = startAngle - curlTotal * (t * t * 0.92);
    // Radial reach + lift matching true Lycoris recurved profile
    float r = segL * (0.48 * cos(startAngle * (1.0 - t * 0.45)) + 0.52 * cos(aMid))
            + sin(t * 6.28318 * 1.15 + pSeed * 6.0) * waveAmt * (1.0 - abs(t - 0.5) * 1.4);
    float y = segL * (0.45 * sin(startAngle) + 0.55 * sin(mix(aMid, aEnd, 0.42)))
            - b * t * t * t * len * 0.26 * curlMul;
    // Slight lateral serpentine sweep so petals never feel rigid or mechanical
    float z = sin(t * 4.5 + pSeed * 9.0) * mix(0.003, 0.024, b) * t;
    return vec3(r, y, z);
}

// Evaluates centerline point of a long sweeping upward-arching stamen filament.
vec3 evalStamenCenter(float t, float b, float len, float archBias, float sSeed) {
    float reach = len * mix(0.28, 1.02, b);
    float flare = mix(0.22, 0.92 + archBias * 0.16, b);
    float r = reach * flare * pow(t, 0.78) * (1.0 + 0.12 * sin(t * 2.2));
    // First dips/sweeps outward, then soars gracefully skyward like Tokyo Ghoul whiskers
    float y = reach * mix(0.82 * t,
                          0.06 * sin(t * 3.14159) + (0.64 + archBias * 0.24) * pow(t, 1.85) - 0.14 * t,
                          b);
    float z = sin(t * 3.2 + sSeed * 11.0) * mix(0.004, 0.032, b) * t;
    return vec3(r, y, z);
}

void main() {
    // World-snapped grid keeps every plant locked tightly to world XZ with zero sliding/shimmer
    vec2 cellOrigin = floor(uCamPos.xz / uGridSpacing) * uGridSpacing;
    vec2 baseXZ = cellOrigin + aInst.xy;
    vec2 cellId = floor(baseXZ / uGridSpacing + 0.5);

    vec2 jit = hash22(cellId + vec2(uIsMid * 71.3, 19.7)) - 0.5;
    float clump = (vnoise2(cellId * 0.34 + 3.1) - 0.5) * 0.42;
    vec2 worldXZ = baseXZ + (jit * 0.86 + vec2(clump, -clump) * 0.35) * uGridSpacing;

    float dist = length(worldXZ - uCamPos.xz);
    if (dist > uRingRadius || (uInnerCut > 0.01 && dist < uInnerCut)) {
        cullVertex();
        return;
    }

    // Smooth density slider culling (deterministic per flower, never flickers)
    float keepHash = hash12(cellId * 1.37 + vec2(aInst.w * 13.0, 5.1));
    if (keepHash > uDensityKeep) {
        cullVertex();
        return;
    }

    // Exact ground height lookup (nearest texel so water/cliff sentinels never interpolate)
    vec2 hUv = (worldXZ - uHeightInfo.xy) * uHeightInfo.z;
    if (hUv.x < 0.01 || hUv.x > 0.99 || hUv.y < 0.01 || hUv.y > 0.99) {
        cullVertex();
        return;
    }
    float groundY = texture(uHeightTex, hUv).r;
    if (groundY < -500.0 || abs(groundY - uGroundY) > 15.0) {
        cullVertex();
        return;
    }

    // Smooth outer fade-down so plants never pop at ring border
    float outerFade = 1.0 - smoothstep(uRingRadius * 0.80, uRingRadius, dist);
    float innerFade = uInnerCut > 0.01 ? smoothstep(uInnerCut, uInnerCut + 1.8, dist) : 1.0;
    float edgeScale = outerFade * innerFade;
    if (edgeScale <= 0.02) {
        cullVertex();
        return;
    }

    // Sample dynamic player wake trail: rg=spring pushXZ, b=crimson bloom, a=excite ripple
    vec2 tUv = (worldXZ - uTrailInfo.xy) * uTrailInfo.z;
    vec4 trail = vec4(0.0);
    if (tUv.x > 0.005 && tUv.x < 0.995 && tUv.y > 0.005 && tUv.y < 0.995) {
        trail = texture(uTrailTex, tUv);
    }

    // Deterministic per-plant botanical variety
    float fSeed = hash12(cellId + vec2(aInst.w * 17.3, 41.9));
    float fSeed2 = hash12(cellId * 2.13 + vec2(7.4, aInst.w * 29.1));
    float fSeed3 = hash12(cellId * 0.77 + vec2(83.2, 11.4));

    // Wild poetic crimson clusters in the resting white sea (echoing IMG_6045 foreground/background mix)
    float patchN = vnoise2(worldXZ * 0.14 + vec2(12.3, 4.7)) * 0.65
                 + vnoise2(worldXZ * 0.37 + vec2(2.1, 21.4)) * 0.35;
    float wildBloom = smoothstep(0.66, 0.83, patchN) * smoothstep(0.18, 0.78, fSeed3);
    float colorBloom = clamp(max(trail.b, wildBloom), 0.0, 1.0);

    // Resting white lilies mix graceful upright closed buds with half-opened silver blossoms;
    // walking through them unfurls every single flower to 1.0 blazing curled crimson crown!
    float restOpen = mix(0.06, 0.72, pow(fSeed2, 1.15));
    float shapeBloom = clamp(mix(restOpen, 1.0, smoothstep(0.04, 0.78, colorBloom)), 0.0, 1.0);

    // Slight clustering height boost makes dense patches read as lush waves instead of flat crew-cut
    float clumpH = 0.82 + 0.32 * vnoise2(worldXZ * 0.24 + 5.2);
    float stemH = mix(0.46, 0.86, fSeed) * clumpH * uHeightScale * edgeScale;
    float midWiden = mix(1.0, 1.32, uIsMid);
    float headScale = mix(0.84, 1.24, fSeed2) * mix(0.88, 1.08, uHeightScale * 0.5 + 0.5) * edgeScale * midWiden;

    // Travelling organic meadow wind waves + subtle spring flutter after feet pass
    float windPhase = dot(worldXZ, uWindDir) * 0.42 - uTime * (1.25 + uWindStrength * 0.95);
    float wave1 = sin(windPhase + fSeed * 4.5);
    float wave2 = sin(windPhase * 2.15 + dot(worldXZ, vec2(-uWindDir.y, uWindDir.x)) * 0.65 - uTime * 1.9);
    float windAmt = (0.042 + 0.068 * uWindStrength) * (0.55 + 0.45 * wave1 + 0.28 * wave2);
    float excite = trail.a;
    float flutter = sin(uTime * 11.5 + fSeed * 42.0) * excite * 0.095;

    // Natural resting lean + wind + player repulsion push (with arc-length height droop!)
    float leanAng = fSeed3 * 6.2831853;
    vec2 leanDir = vec2(cos(leanAng), sin(leanAng));
    float leanMag = mix(0.03, 0.14, fSeed2) * uHeightScale;
    vec2 pushXZ = trail.rg * (0.85 + 0.30 * fSeed);
    vec2 totalDisp = leanDir * leanMag
                   + uWindDir * (windAmt + flutter)
                   + vec2(-uWindDir.y, uWindDir.x) * (wave2 * 0.025 * (0.5 + uWindStrength))
                   + pushXZ;
    // Clamp extreme bend so stems never invert into the earth
    float dispLen = length(totalDisp);
    float maxDisp = stemH * 0.86;
    if (dispLen > maxDisp && dispLen > 1e-4) {
        totalDisp *= maxDisp / dispLen;
        dispLen = maxDisp;
    }

    // Whole-flower yaw rotation
    float yaw = fSeed * 6.2831853 + fSeed2 * 2.1;
    float cy = cos(yaw);
    float sy = sin(yaw);
    mat2 rotYaw = mat2(cy, -sy, sy, cy);

    float partType = aPart.x;
    float uAlong = aPart.y;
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
        // 0: Hollow curved tapered stem
        float t = uAlong;
        float rad = mix(0.014, 0.0085, t) * mix(1.0, 1.35, uIsMid);
        float cA = cos(rAng);
        float sA = sin(rAng);
        localOffset = vec3(cA * rad, t * stemH, sA * rad);
        localN = normalize(vec3(cA, 0.12, sA));
        hFactor = pow(t, 1.55);
        baseAo = mix(0.46, 1.0, smoothstep(0.0, 0.35, t));
    } else if (partType < 2.5) {
        // 1: Main outer recurved ruffled ribbon petal (2 quads wide w/ V-crease midrib)
        // 2: Secondary inner staggered narrow petal (lush tangled umbel silhouette)
        bool inner = partType > 1.5;
        float t = uAlong;
        float s = vAcross;
        float pLen = (inner ? mix(0.175, 0.225, mSeed) : mix(0.225, 0.295, mSeed)) * headScale;
        float halfW = (inner ? 0.0175 : 0.0255) * headScale
                    * (0.34 + 0.88 * sin(pow(t, 0.72) * 3.14159))
                    * (1.0 - smoothstep(0.84, 1.0, t) * 0.65);

        float tierBias = inner ? 0.42 : (tier * 0.22);
        vec3 c0 = evalPetalCenter(t, shapeBloom, pLen, curlMul, tierBias, mSeed + fSeed);
        vec3 c1 = evalPetalCenter(min(1.0, t + 0.04), shapeBloom, pLen, curlMul, tierBias, mSeed + fSeed);
        vec3 tang = normalize(c1 - c0 + vec3(1e-5, 0.0, 0.0));
        vec3 side = vec3(0.0, 0.0, 1.0);
        vec3 upN = normalize(cross(side, tang));

        // Authentic Tokyo Ghoul spider-lily margin ruffle along curled ribbon edges
        float ruffle = sin(t * 20.0 + mSeed * 15.0 + s * 1.4) * abs(s) * 0.0115 * headScale * (0.28 + 0.72 * shapeBloom);
        float vCrease = (1.0 - abs(s)) * 0.0085 * headScale;
        // Keep petal bases snugly attached to stem crown umbel (zero floating gaps!)
        float floretR = mix(0.004, inner ? 0.008 : 0.013, shapeBloom) * headScale;
        float floretY = (inner ? 0.018 : 0.004) * headScale;
        vec3 p = c0 + vec3(floretR, floretY, 0.0)
               + side * (s * halfW)
               + upN * (ruffle + vCrease);

        // Rotate petal radially around stem crown
        float ca = cos(rAng);
        float sa = sin(rAng);
        localOffset = vec3(p.x * ca - p.z * sa, p.y + stemH, p.x * sa + p.z * ca);
        vec3 nP = normalize(upN - side * (s * 0.42));
        localN = vec3(nP.x * ca - nP.z * sa, nP.y, nP.x * sa + nP.z * ca);
        // Subtle crown tilt from petal's radial position
        float crownTilt = 0.06 * sin(rAng + fSeed * 6.0);
        localOffset.y += crownTilt * p.x;
        hFactor = 1.0 + 0.14 * t;
        baseAo = mix(0.62, 1.0, smoothstep(0.0, 0.48, t));
    } else if (partType < 3.5) {
        // 3: Long sweeping upward-arching whisker stamen
        float t = uAlong;
        float s = vAcross;
        float sLen = mix(0.32, 0.45, mSeed) * headScale;
        float halfW = mix(0.0038, 0.0022, t) * headScale * mix(1.0, 1.35, uIsMid);
        vec3 c0 = evalStamenCenter(t, shapeBloom, sLen, tier, mSeed + fSeed2);
        vec3 c1 = evalStamenCenter(min(1.0, t + 0.05), shapeBloom, sLen, tier, mSeed + fSeed2);
        vec3 tang = normalize(c1 - c0 + vec3(1e-5, 0.0, 0.0));
        // Slight ribbon twist so filaments remain visible at every grazing camera angle
        float tw = t * 1.4 + mSeed * 6.0;
        vec3 side = normalize(vec3(-tang.y * sin(tw), tang.x * sin(tw), cos(tw)));
        vec3 upN = normalize(cross(side, tang));
        vec3 p = c0 + vec3(0.006 * headScale, 0.015 * headScale, 0.0) + side * (s * halfW);
        float ca = cos(rAng);
        float sa = sin(rAng);
        localOffset = vec3(p.x * ca - p.z * sa, p.y + stemH, p.x * sa + p.z * ca);
        localN = vec3(upN.x * ca - upN.z * sa, upN.y, upN.x * sa + upN.z * ca);
        hFactor = 1.0 + 0.22 * t;
        baseAo = mix(0.75, 1.0, t);
    } else if (partType < 4.5) {
        // 4: Tiny pollen anther capsule pinned cleanly to each stamen tip
        float sLen = mix(0.32, 0.45, mSeed) * headScale;
        vec3 tip = evalStamenCenter(1.0, shapeBloom, sLen, tier, mSeed + fSeed2);
        vec3 prev = evalStamenCenter(0.94, shapeBloom, sLen, tier, mSeed + fSeed2);
        vec3 tang = normalize(tip - prev + vec3(1e-5, 0.0, 0.0));
        vec3 side = vec3(0.0, 0.0, 1.0);
        vec3 upN = normalize(cross(side, tang));
        float aSize = 0.0115 * headScale * mix(0.45, 1.0, shapeBloom);
        vec3 p = tip + vec3(0.006 * headScale, 0.015 * headScale, 0.0)
               + side * (vAcross * aSize * 0.65)
               + tang * (uAlong * aSize * 1.45)
               + upN * (aMeta.z * aSize * 0.35);
        float ca = cos(rAng);
        float sa = sin(rAng);
        localOffset = vec3(p.x * ca - p.z * sa, p.y + stemH, p.x * sa + p.z * ca);
        localN = normalize(vec3(upN.x * ca - upN.z * sa, upN.y, upN.x * sa + upN.z * ca));
        hFactor = 1.24;
        baseAo = 1.0;
    } else {
        // 5: Basal ground foliage strap hugging the carpet around stem base
        float t = uAlong;
        float s = vAcross;
        float bLen = mix(0.18, 0.29, mSeed) * uHeightScale * edgeScale;
        float halfW = 0.024 * (1.0 - t * 0.68) * (0.65 + 0.55 * sin(t * 2.4)) * mix(1.0, 1.25, uIsMid);
        float r = t * bLen;
        float y = sin(t * 2.35) * 0.075 * bLen + 0.012;
        vec3 p = vec3(r, y, s * halfW);
        float ca = cos(rAng);
        float sa = sin(rAng);
        localOffset = vec3(p.x * ca - p.z * sa, p.y, p.x * sa + p.z * ca);
        localN = normalize(vec3(cos(rAng) * 0.18, 0.96, sin(rAng) * 0.18));
        hFactor = t * 0.18;
        baseAo = mix(0.40, 0.85, t);
    }

    // Apply whole-flower yaw rotation
    localOffset.xz = rotYaw * localOffset.xz;
    localN.xz = rotYaw * localN.xz;

    // Bend entire stem + head + basal straps smoothly with wind + player repulsion push
    vec2 bendXZ = totalDisp * hFactor;
    float bendAmt = min(stemH * 0.88, length(totalDisp));
    float droopY = (stemH - sqrt(max(0.01, stemH * stemH - bendAmt * bendAmt))) * min(1.0, hFactor);
    vec3 wPos = vec3(worldXZ.x + bendXZ.x, groundY + localOffset.y - droopY, worldXZ.y + bendXZ.y);

    // Tilt normal slightly along stem deflection for physically convincing canopy sheen
    vec3 bentN = normalize(localN + vec3(totalDisp.x * 0.85, 0.0, totalDisp.y * 0.85) * min(1.0, hFactor));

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
