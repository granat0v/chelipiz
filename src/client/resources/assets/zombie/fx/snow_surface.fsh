#version 330 core

// Unified high-performance season surface shader:
// - uSeasonMode == 1 (Autumn): instantly recolours grass, leaves, ferns & bushes into rich
//   natural patches of golden yellow, fiery orange, crimson maple and dry amber-brown while
//   preserving crisp native Minecraft texel shading (zero chunk reloads!).
// - uSeasonMode == 2 (Sakura): softly tints elevated tree canopies into pastel cherry-blossom
//   pink and refreshes ground grass into tender spring green.
// - uCover > 0 / uPrintCount > 0 (Winter): wind-carved 3D procedural snow blanket + up to 64
//   soft Minecraft-authentic square boot impressions (with fast dist < 26 early-out).

in vec2 vUv;
out vec4 fragColor;

uniform sampler2D uDepth;
uniform sampler2D uScene;
uniform sampler2D uBloodTrail;
uniform mat4 uInvProj;
uniform mat4 uInvView;
uniform vec3 uCamPos;
uniform float uTime;
uniform float uCover;          // 0..1 snow coverage strength on block tops
uniform float uSparkle;        // 0..1 micro crystal glint intensity
uniform float uFrost;          // 0..1 hoarfrost, icicle fringe & rim ice on shaded block edges
uniform float uRadius;         // world render-distance coverage edge (blocks)
uniform float uLodScale;       // 0.65 on lowPower, 1.0 normal (shrinks high-detail radii, keeps full world cover!)
uniform float uDepthScale;     // 0.3..1.8 3D footprint relief depth
uniform float uDaylight;       // 0.18..1.0 ambient sunlight brightness
uniform float uFlash;          // 0..1 lightning flash brightness
uniform vec3 uSunDir;          // normalized sun/moon direction
uniform int uSeasonMode;       // 0 none, 1 autumn, 2 sakura, 3 blood flowers undergrowth
uniform float uSeasonStrength; // 0..1 tint intensity
uniform float uGroundY;        // smoothed player/terrain ground Y (separates canopies from grass)
uniform vec4 uBloodTrailInfo;  // xy=worldMinXZ, z=invSize (1/32), w=active (0/1)
uniform int uPrintCount;       // active footprints (0..64)
uniform vec4 uPrintPos[64];    // xyz = world foot center, w = yaw radians
uniform vec4 uPrintMeta[64];   // x = age01, y = depth, z = side, w = scale
uniform int uExcludeCount;     // player + nearby entities excluded from surface shaders (0..24)
uniform vec4 uExcludeMin[24];  // xyz = world AABB min (lifted off ground so floor stays covered)
uniform vec4 uExcludeMax[24];  // xyz = world AABB max

bool isExcludedEntity(vec3 wp) {
    int count = min(uExcludeCount, 24);
    for (int i = 0; i < 24; i++) {
        if (i >= count) break;
        vec3 mn = uExcludeMin[i].xyz;
        vec3 mx = uExcludeMax[i].xyz;
        if (wp.x >= mn.x && wp.x <= mx.x
                && wp.y >= mn.y && wp.y <= mx.y
                && wp.z >= mn.z && wp.z <= mx.z) {
            return true;
        }
    }
    return false;
}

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

float squareBootSdf(vec2 q, float seed) {
    float warp = (vnoise2(q * 22.0 + vec2(seed * 7.3, seed * 3.1)) - 0.5) * 0.010;
    return sdBox(q, vec2(0.088, 0.112)) - 0.018 + warp;
}

float printHeight(vec2 q, float seed, float age, float depth, out float cavityMask, out float rimMask) {
    float d = squareBootSdf(q, seed);
    float refill = 1.0 - smoothstep(0.0, 1.0, age);
    float effD = d - (1.0 - refill) * 0.012;
    float slopeW = mix(0.058, 0.036, refill);
    float inside = smoothstep(slopeW * 0.45, -slopeW * 1.15, effD);
    float grain = (vnoise2(q * 34.0 + seed * 5.0) - 0.5) * 0.06;
    float ridge = exp(-pow((effD - 0.036) / 0.056, 2.0)) * 0.14 * refill;
    cavityMask = inside * refill;
    rimMask = ridge * depth;
    return (-inside * (0.72 + grain) * depth * refill + ridge * depth) * uDepthScale;
}

// Snow is ONE continuous blanket flowing over slopes and whole groups of blocks — never tiled
// per-block. This world-scale patch field decides where the blanket lives: deep inside a patch it
// is full and level, and only at the patch BORDER (spanning several blocks, scalloped by finer
// noise) does it thin out and spill downhill, exactly like real wind-packed snow on a slope.
float snowPatchField(vec2 w) {
    float macro = fbm2(w * 0.07);
    float mid = fbm2(w * 0.22 + vec2(13.1, 7.7));
    return macro * 0.72 + mid * 0.28;
}

// Snow amount slider moves the border: less snow -> the blanket retreats to deep drift cores only.
float snowCoverEdge() {
    return 1.02 - clamp(uCover, 0.0, 1.0) * 0.92;
}

float snowPatchMask(float patch) {
    float e = snowCoverEdge();
    return smoothstep(e - 0.10, e + 0.16, patch);
}

float snowHeight(vec2 wUv) {
    float macro = fbm2(wUv * 0.22);
    float ridge = fbm2(vec2(wUv.x * 0.88 + macro * 1.15, wUv.y * 0.34));
    float powder = vnoise2(wUv * 5.0);
    return macro * 0.58 + ridge * 0.30 + powder * 0.12;
}

// Compute Autumn / Sakura foliage & ground recolour keeping native Minecraft pixel lighting intact
vec4 evalSeasonTint(vec3 worldPos, float dist) {
    if (uSeasonMode <= 0 || uSeasonStrength <= 0.01) {
        return vec4(0.0);
    }
    float maxDist = max(uRadius, 128.0);
    float distFade = 1.0 - smoothstep(maxDist * 0.84, maxDist, dist);
    if (distFade <= 0.005) {
        return vec4(0.0);
    }
    vec3 src = texture(uScene, vUv).rgb;
    float maxRB = max(src.r, src.b);
    float greenness = src.g - maxRB * 0.85;
    float foliageMask = smoothstep(0.018, 0.105, greenness);
    if (foliageMask <= 0.01) {
        return vec4(0.0);
    }

    float lum = dot(src, vec3(0.299, 0.587, 0.114));
    // Relative shade preserves every pixel edge, shadow & torch pool from vanilla Minecraft!
    float shade = clamp(lum / 0.42, 0.18, 1.55);
    float fineEnd = 45.0 * uLodScale;
    float midEnd  = 90.0 * uLodScale;

    vec3 targetCol;
    float alphaK;
    if (uSeasonMode == 1) {
        // Rich Autumn palette patches with progressive distance degradation (full world cover)
        float p1 = vnoise2(worldPos.xz * 0.075 + vec2(worldPos.y * 0.04, 0.0));
        float p2 = dist < midEnd ? vnoise2(worldPos.xz * 0.21 + vec2(11.3, 4.7)) : p1;
        float h = clamp(p1 * 0.68 + p2 * 0.32, 0.0, 1.0);
        vec3 dryBrown = vec3(0.58, 0.39, 0.16);
        vec3 goldYellow = vec3(0.94, 0.68, 0.12);
        vec3 fieryOrange = vec3(0.90, 0.35, 0.08);
        vec3 crimsonRed = vec3(0.74, 0.16, 0.11);
        if (h < 0.30) {
            targetCol = mix(dryBrown, goldYellow, h / 0.30);
        } else if (h < 0.62) {
            targetCol = mix(goldYellow, fieryOrange, (h - 0.30) / 0.32);
        } else if (h < 0.85) {
            targetCol = mix(fieryOrange, crimsonRed, (h - 0.62) / 0.23);
        } else {
            targetCol = mix(crimsonRed, dryBrown, (h - 0.85) / 0.15);
        }
        float canopy = smoothstep(uGroundY + 1.4, uGroundY + 3.2, worldPos.y);
        if (dist < fineEnd) {
            float fleck = smoothstep(0.68, 0.90, vnoise2(worldPos.xz * 1.85 + 7.0)) * (1.0 - canopy);
            targetCol = mix(targetCol, mix(fieryOrange, goldYellow, p2), fleck * 0.42);
        }
        alphaK = mix(0.84, 0.94, canopy) * uSeasonStrength;
    } else {
        // Sakura season: pastel cherry-blossom pink on tree canopies, soft spring meadow green on ground
        float canopy = smoothstep(uGroundY + 1.4, uGroundY + 3.0, worldPos.y);
        float blossomN = dist < midEnd ? vnoise2(worldPos.xz * 0.14 + worldPos.y * 0.09) : 0.5;
        vec3 deepSakura = vec3(0.92, 0.56, 0.72);
        vec3 paleSakura = vec3(1.00, 0.84, 0.90);
        vec3 sakuraCol = mix(deepSakura, paleSakura, smoothstep(0.20, 0.80, blossomN));
        vec3 springGrass = mix(vec3(0.38, 0.68, 0.30), vec3(0.56, 0.74, 0.36), blossomN);
        float petalDust = dist < fineEnd
            ? smoothstep(0.76, 0.93, vnoise2(worldPos.xz * 2.4 + 3.1)) * (1.0 - canopy)
            : 0.0;
        vec3 groundCol = mix(springGrass, paleSakura, petalDust * 0.72);
        targetCol = mix(groundCol, sakuraCol, canopy);
        alphaK = mix(0.48 + petalDust * 0.34, 0.86, canopy) * uSeasonStrength;
    }

    vec3 outCol = clamp(targetCol * shade * (0.85 + 0.15 * uDaylight), 0.0, 1.0);
    return vec4(outCol, clamp(foliageMask * alphaK * distFade, 0.0, 0.92));
}

// Delicate winter hoarfrost, hanging icicle scallops & shaded-side crystalline rime on vertical block edges
vec4 evalFrostEdge(vec3 worldPos, vec3 relPos, vec3 n, float dist, float maxDist, float lightLevel, float frostEnd) {
    if (uFrost <= 0.01 || dist >= frostEnd) {
        return vec4(0.0);
    }
    float sideMask = (1.0 - smoothstep(0.30, 0.62, n.y)) * smoothstep(-0.35, -0.02, n.y);
    if (sideMask <= 0.01) {
        return vec4(0.0);
    }
    float fadeDist = (1.0 - smoothstep(frostEnd * 0.68, frostEnd, dist))
                   * (1.0 - smoothstep(maxDist * 0.84, maxDist, dist));
    if (fadeDist <= 0.01) {
        return vec4(0.0);
    }

    float edgeX = dot(worldPos.xz, abs(n.x) > abs(n.z) ? vec2(0.0, 1.0) : vec2(1.0, 0.0));
    float yInBlock = fract(worldPos.y);
    float blockHash = hash12(floor(worldPos.xz - n.xz * 0.08) + floor(worldPos.y) * 17.3);

    // Top-lip snow cornice + delicate jagged hanging icicle scallops (0.07..0.28 blocks down)
    float dripWave = abs(sin(edgeX * 18.5 + blockHash * 6.283));
    float dripTooth = smoothstep(0.35, 0.92, dripWave)
                    * (0.55 + 0.45 * vnoise2(vec2(edgeX * 9.5, floor(worldPos.y) * 3.1)));
    float patchF = snowPatchField(worldPos.xz);
    float edgeF = snowCoverEdge();
    // Snow spills deepest where the blanket border crosses a slope break (continuous band, many blocks wide)
    float spillBand = exp(-pow((patchF - edgeF) / 0.18, 2.0));
    float spillMask = smoothstep(edgeF - 0.12, edgeF + 0.20, patchF);
    float driftF = patchF;
    float lipLen = (0.08 + 0.26 * dripTooth * (0.35 + 0.65 * patchF)) * (0.70 + 0.80 * spillBand);
    float icicleMask = smoothstep(1.0 - lipLen, 1.0 - lipLen * 0.35, yInBlock)
                     * smoothstep(0.999, 0.96, yInBlock * 0.995);

    // Crystalline rime frost dusting along shaded / north-facing walls & bottom splash rim
    float shadeSide = 0.35 + 0.65 * smoothstep(0.20, -0.55, dot(n, uSunDir));
    float crystal1 = vnoise2(vec2(edgeX, worldPos.y) * 22.0 + blockHash * 7.0);
    float crystal2 = vnoise2(vec2(edgeX, worldPos.y) * 48.0 - 4.3);
    float rime = smoothstep(0.48, 0.84, crystal1 * 0.62 + crystal2 * 0.38) * shadeSide;
    float edgeBand = max(smoothstep(0.82, 0.99, yInBlock), smoothstep(0.16, 0.01, yInBlock) * 0.65);
    float frostAmt = max(icicleMask * 0.92 * spillMask * (0.55 + 0.55 * spillBand), rime * (0.28 + 0.58 * edgeBand));
    if (frostAmt <= 0.01) {
        return vec4(0.0);
    }

    vec3 viewDir = normalize(-relPos);
    vec3 halfV = normalize(uSunDir + viewDir);
    float sb = max(0.0, dot(n, halfV));
    float s2 = sb * sb;
    float iceSpec = s2 * s2 * s2 * s2 * 0.42;

    float lit = clamp(0.48 + 0.52 * max(0.0, (dot(n, uSunDir) + 0.35) / 1.35), 0.0, 1.0);
    vec3 iceShadow = vec3(0.60, 0.76, 0.96);
    vec3 iceBright = vec3(0.95, 0.985, 1.00);
    vec3 frostCol = mix(iceShadow, iceBright, clamp(lit * 0.78 + icicleMask * 0.30, 0.0, 1.0)) * lightLevel;
    frostCol += vec3(0.96, 0.99, 1.00) * iceSpec * (0.4 + 0.6 * uDaylight);

    float alpha = clamp(frostAmt * sideMask * fadeDist * uFrost * clamp(uCover * 1.35, 0.0, 1.0) * 0.78, 0.0, 0.82);
    return vec4(clamp(frostCol, 0.0, 1.0), alpha);
}

void main() {
    bool hasSnow = (uCover > 0.005 || uPrintCount > 0);
    bool hasSeason = (uSeasonMode > 0 && uSeasonStrength > 0.01);
    if (!hasSnow && !hasSeason) {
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
    float maxDist = max(uRadius, 128.0);
    if (dist > maxDist || dist < 0.35) {
        discard;
    }

    vec3 relPos = (uInvView * vec4(viewPos, 0.0)).xyz;
    vec3 worldPos = uCamPos + relPos;

    // Never paint snow, frost, icicles, blood-flower undergrowth or season tint onto the player or entities
    if (uExcludeCount > 0 && isExcludedEntity(worldPos)) {
        discard;
    }

    // Fast path: Autumn / Sakura foliage & ground recolouring (when winter snow & blood carpet are off)
    if (!hasSnow && uSeasonMode != 3) {
        vec4 st = evalSeasonTint(worldPos, dist);
        if (st.a <= 0.008) {
            discard;
        }
        fragColor = st;
        return;
    }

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

    // Dense Tokyo Ghoul spider-lily meadow bed (uSeasonMode == 3) across the ENTIRE loaded world
    // with 3-tier distance texture LOD: crisp petals/blades near -> 2-tap mid -> 1-tap coarse far.
    if (uSeasonMode == 3 && !hasSnow) {
        float topMaskB = smoothstep(0.50, 0.74, n.y);
        float distFadeB = 1.0 - smoothstep(maxDist * 0.84, maxDist, dist);
        if (topMaskB <= 0.01 || distFadeB <= 0.005) {
            discard;
        }
        float nearEnd = 30.0 * uLodScale;
        float midEnd  = 85.0 * uLodScale;
        float lightLv = clamp(uDaylight + uFlash * 0.65, 0.36, 1.05);
        vec2 uv = worldPos.xz;

        // Ultra-fast Far world carpet (zero uScene sample, 1 coarse noise tap -> covers whole horizon!)
        if (dist >= midEnd) {
            float farPatch = vnoise2(uv * 0.14 + vec2(12.3, 4.7));
            float farWild = smoothstep(0.66, 0.84, farPatch);
            vec3 farWhite = vec3(0.89, 0.93, 0.975);
            vec3 farRed   = vec3(0.82, 0.085, 0.135);
            vec3 farCol = mix(farWhite, farRed, farWild) * lightLv;
            float alpha = clamp(topMaskB * distFadeB * 0.995 * (0.88 + 0.12 * uSeasonStrength), 0.0, 1.0);
            fragColor = vec4(clamp(farCol, 0.0, 1.0), alpha);
            return;
        }

        float shadowPreserve = 1.0;
        float bladeLine = 0.52;
        float budDot = 0.32;
        float tuft = 0.5;
        float wildBloom = 0.0;

        if (dist < nearEnd) {
            // Near: full crisp 4-layer petal & blade carpet + scene shadow preservation + wake trail
            vec3 src = texture(uScene, vUv).rgb;
            float lum = dot(src, vec3(0.299, 0.587, 0.114));
            shadowPreserve = 0.88 + 0.12 * clamp(lum / 0.45, 0.45, 1.15);

            float macro = vnoise2(uv * 0.65 + vec2(3.1, 7.4));
            tuft = vnoise2(uv * 4.2 + macro * 1.1);
            float petals = vnoise2(uv * 11.5 - vec2(macro * 1.6, tuft * 1.3));
            float micro = vnoise2(uv * 24.0 + vec2(4.2, 9.7));
            bladeLine = smoothstep(0.32, 0.80, petals * 0.58 + micro * 0.42);
            budDot = smoothstep(0.58, 0.86, micro * 0.52 + tuft * 0.48);

            float patchN = vnoise2(uv * 0.14 + vec2(12.3, 4.7)) * 0.65
                         + vnoise2(uv * 0.37 + vec2(2.1, 21.4)) * 0.35;
            wildBloom = smoothstep(0.65, 0.82, patchN) * (0.55 + 0.45 * bladeLine);
        } else {
            // Mid: degraded 2-tap texture (skips uScene read, high-freq micro noise & wake trail)
            float macro = vnoise2(uv * 0.55 + vec2(3.1, 7.4));
            tuft = vnoise2(uv * 2.1 + macro * 0.8);
            bladeLine = smoothstep(0.28, 0.82, tuft);
            budDot = smoothstep(0.60, 0.88, macro * 0.5 + tuft * 0.5);
            float patchN = vnoise2(uv * 0.14 + vec2(12.3, 4.7)) * 0.65
                         + vnoise2(uv * 0.37 + vec2(2.1, 21.4)) * 0.35;
            wildBloom = smoothstep(0.65, 0.82, patchN) * (0.65 + 0.35 * tuft);
        }

        float trailBloom = 0.0;
        if (dist < nearEnd && uBloodTrailInfo.w > 0.5) {
            vec2 tUv = (uv - uBloodTrailInfo.xy) * uBloodTrailInfo.z;
            if (tUv.x > 0.005 && tUv.x < 0.995 && tUv.y > 0.005 && tUv.y < 0.995) {
                trailBloom = texture(uBloodTrail, tUv).b;
            }
        }
        float b = clamp(max(trailBloom, wildBloom), 0.0, 1.0);

        // Luminous icy porcelain-white mat matching IMG_6045.jpeg background silhouettes
        vec3 wBase  = vec3(0.66, 0.74, 0.84);  // soft icy sky-blue shadow
        vec3 wBlade = vec3(0.81, 0.86, 0.93);  // pale silver foliage
        vec3 wPetal = vec3(0.92, 0.95, 0.985); // porcelain petals
        vec3 wTip   = vec3(0.98, 0.99, 1.00);  // sunlit ivory tips
        vec3 whiteCarpet = mix(wBase, wBlade, smoothstep(0.15, 0.78, tuft));
        whiteCarpet = mix(whiteCarpet, wPetal, bladeLine * 0.78);
        whiteCarpet = mix(whiteCarpet, wTip, budDot * 0.62);

        // Rich velvety scarlet-crimson mat (no dark black smudge!)
        vec3 rBase  = vec3(0.46, 0.042, 0.075);// deep ruby fold shadow
        vec3 rBlade = vec3(0.68, 0.055, 0.098);// rich crimson undergrowth
        vec3 rPetal = vec3(0.87, 0.088, 0.140);// fallen Lycoris crimson petals
        vec3 rTip   = vec3(0.98, 0.195, 0.240);// sunlit scarlet tips
        vec3 bloodCarpet = mix(rBase, rBlade, smoothstep(0.15, 0.78, tuft));
        bloodCarpet = mix(bloodCarpet, rPetal, bladeLine * 0.84);
        bloodCarpet = mix(bloodCarpet, rTip, budDot * 0.60);

        vec3 carpet = mix(whiteCarpet, bloodCarpet, b);
        carpet *= (0.82 + 0.18 * shadowPreserve) * lightLv;
        if (dist < nearEnd) {
            carpet += (hash12(gl_FragCoord.xy) - 0.5) * (0.9 / 255.0);
        }
        if (any(isnan(carpet)) || any(isinf(carpet))) {
            discard;
        }
        // Fully opaque meadow bed so blocky 16x16 grass squares never bleed through
        float carpetAlpha = clamp(topMaskB * distFadeB * 0.995 * (0.88 + 0.12 * uSeasonStrength), 0.0, 1.0);
        fragColor = vec4(clamp(carpet, 0.0, 1.0), carpetAlpha);
        return;
    }

    float topMask = smoothstep(0.62, 0.82, n.y);
    float snowNearEarly = 26.0 * uLodScale;
    float lightEarly = clamp(uDaylight + uFlash * 0.70, 0.22, 1.02);
    if (topMask <= 0.01) {
        if (uCover > 0.005 && uFrost > 0.01) {
            vec4 fr = evalFrostEdge(worldPos, relPos, n, dist, maxDist, lightEarly, snowNearEarly * 1.45);
            if (fr.a > 0.008) {
                fragColor = fr;
                return;
            }
        }
        if (hasSeason) {
            vec4 st = evalSeasonTint(worldPos, dist);
            if (st.a > 0.008) {
                fragColor = st;
                return;
            }
        }
        discard;
    }
    float distFade = 1.0 - smoothstep(maxDist * 0.84, maxDist, dist);
    if (distFade <= 0.005) {
        discard;
    }

    float snowNear = 26.0 * uLodScale;
    float snowMid  = 72.0 * uLodScale;
    float lightLevel = clamp(uDaylight + uFlash * 0.70, 0.22, 1.02);
    vec3 deepShadow = vec3(0.58, 0.69, 0.85) * lightLevel;
    vec3 litSnow = vec3(0.86, 0.89, 0.94) * min(1.0, lightLevel + 0.04);
    float blanketMask = smoothstep(0.04, 0.42, uCover);

    // Ultra-fast Far world snow (covers ENTIRE loaded world with zero circle cutoff!)
    if (dist >= snowMid) {
        float hFar = vnoise2(worldPos.xz * 0.08);
        float wrapFar = max(0.0, (dot(n, uSunDir) + 0.38) / 1.38);
        vec3 farSnow = mix(deepShadow, litSnow, 0.34 + 0.66 * wrapFar) * (0.93 + 0.13 * hFar);
        float farAlpha = clamp(uCover * 1.40, 0.0, 0.995) * blanketMask * topMask * distFade
                * snowPatchMask(snowPatchField(worldPos.xz));
        if (farAlpha <= 0.01) discard;
        fragColor = vec4(clamp(farSnow, 0.0, 1.0), farAlpha);
        return;
    }

    // Mid-distance snow (degraded 2-tap texture: skips parallax, fbm2, footprints, sparkles, SSS & spec)
    if (dist >= snowNear) {
        float hM = vnoise2(worldPos.xz * 0.22) * 0.65 + vnoise2(worldPos.xz * 0.75 + 3.7) * 0.35;
        float wrapMid = max(0.0, (dot(n, uSunDir) + 0.38) / 1.38);
        vec3 midSnow = mix(deepShadow, litSnow, 0.32 + 0.68 * wrapMid) * (0.90 + 0.16 * hM);
        float midThick = 0.90 + 0.10 * smoothstep(0.15, 0.85, hM);
        float midAlpha = clamp(uCover * 1.34, 0.0, 0.995) * blanketMask * midThick * topMask * distFade;
        float patchM = snowPatchField(worldPos.xz);
        midAlpha *= snowPatchMask(patchM) * (0.80 + 0.35 * patchM);
        if (midAlpha <= 0.01) discard;
        fragColor = vec4(clamp(midSnow, 0.0, 1.0), midAlpha);
        return;
    }

    vec3 viewDir = normalize(-relPos);
    float patchN = snowPatchField(worldPos.xz);
    float patchMaskN = snowPatchMask(patchN);
    float hBase = snowHeight(worldPos.xz);
    vec2 parallaxDir = viewDir.xz / max(0.38, viewDir.y);
    float parallaxScale = 0.036 * uCover * clamp(1.0 - dist / snowNear, 0.0, 1.0) * (0.35 + 0.65 * patchMaskN);
    vec2 wUv = worldPos.xz - parallaxDir * (hBase - 0.45) * parallaxScale;

    float hC = snowHeight(wUv);
    float epsS = 0.07;
    float hX = snowHeight(wUv + vec2(epsS, 0.0));
    float hZ = snowHeight(wUv + vec2(0.0, epsS));
    vec3 surfN = normalize(vec3((hC - hX) * 4.2, 1.0, (hC - hZ) * 4.2));

    float printGradX = 0.0;
    float printGradZ = 0.0;
    float totalCavity = 0.0;
    float totalRim = 0.0;
    float totalDeep = 0.0;

    // 64-footprint 3D SDF loop runs ONLY in the Near zone (already guaranteed dist < snowNear <= 26!)
    if (uPrintCount > 0) {
        int count = min(uPrintCount, 64);
        for (int i = 0; i < 64; i++) {
            if (i >= count) break;
            vec4 pPos = uPrintPos[i];
            float dy = abs(worldPos.y - pPos.y);
            if (dy > 0.45) continue;

            vec2 delta = worldPos.xz - pPos.xz;
            if (dot(delta, delta) > 0.34) continue;

            vec4 meta = uPrintMeta[i];
            float scale = max(0.75, meta.w);
            float c = cos(pPos.w);
            float s = sin(pPos.w);
            vec2 local = vec2(delta.x * c + delta.y * s, -delta.x * s + delta.y * c) / scale;
            if (abs(local.x) > 0.28 || abs(local.y) > 0.30) continue;

            float seed = fract(pPos.x * 0.37 + pPos.z * 0.71);
            float cav, rim;
            printHeight(local, seed, meta.x, meta.y, cav, rim);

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
    }

    vec3 finalN = normalize(surfN + vec3(-printGradX * 0.30, 0.0, -printGradZ * 0.30));
    float wrapNdl = max(0.0, (dot(finalN, uSunDir) + 0.38) / 1.38);
    vec3 halfVec = normalize(uSunDir + viewDir);
    float spec = pow(max(0.0, dot(finalN, halfVec)), 58.0) * 0.075;
    float sss = pow(max(0.0, dot(viewDir, -uSunDir + finalN * 0.45)), 3.0) * (0.4 + 0.6 * hC) * 0.14;

    vec3 snowCol = mix(deepShadow, litSnow, 0.32 + 0.68 * wrapNdl);

    snowCol *= 0.88 + 0.18 * hC;
    // At the patch border the blanket descends: snow thins and reads slightly blue-shadowed as it spills away
    snowCol = mix(deepShadow * 0.94, snowCol, 0.55 + 0.45 * patchMaskN);
    snowCol += vec3(0.78, 0.89, 1.0) * sss * lightLevel;
    snowCol += vec3(0.95, 0.98, 1.0) * spec;

    if (uSparkle > 0.01 && dist < snowNear * 0.95) {
        float spMax = snowNear * 0.95;
        float spFade = (1.0 - dist / spMax) * uSparkle;
        // Dual-scale crystalline diamond-dust micro-glints (zero pow()!)
        vec3 spCell1 = floor(vec3(wUv.x, worldPos.y, wUv.y) * 19.0);
        float sh1 = hash13(spCell1);
        if (sh1 > 0.956) {
            vec3 jDir = normalize(vec3(hash13(spCell1 + 7.1) - 0.5, 0.88, hash13(spCell1 + 13.7) - 0.5));
            float g = max(0.0, dot(reflect(-viewDir, jDir), uSunDir));
            float g2 = g * g; float g4 = g2 * g2; float g8 = g4 * g4;
            float glint = g8 * g8;
            float tw = 0.60 + 0.40 * sin(uTime * 4.2 + sh1 * 86.0);
            vec3 spTint = mix(vec3(0.90, 0.96, 1.00), vec3(1.00, 0.95, 0.88), fract(sh1 * 19.3));
            snowCol += spTint * glint * tw * spFade * 1.35;
        }
        vec3 spCell2 = floor(vec3(wUv.x, worldPos.y, wUv.y) * 38.0);
        float sh2 = hash13(spCell2 + 4.7);
        if (sh2 > 0.942) {
            vec3 jDir2 = normalize(vec3(hash13(spCell2 + 3.3) - 0.5, 0.90, hash13(spCell2 + 11.1) - 0.5));
            float g = max(0.0, dot(reflect(-viewDir, jDir2), uSunDir));
            float g2 = g * g; float g4 = g2 * g2;
            float glint = g4 * g4 * g2;
            float tw = 0.55 + 0.45 * sin(uTime * 5.8 + sh2 * 112.0);
            snowCol += vec3(0.96, 0.99, 1.00) * glint * tw * spFade * 0.85;
        }
    }

    if (totalCavity > 0.005 || totalRim > 0.005) {
        float cav = clamp(totalCavity, 0.0, 1.0);
        vec3 aoMul = mix(vec3(1.0), mix(vec3(0.73, 0.81, 0.93), vec3(0.64, 0.72, 0.86), totalDeep * 0.5), cav * 0.78);
        snowCol *= aoMul;
        float gradLen = length(vec2(printGradX, printGradZ));
        if (gradLen > 0.01) {
            vec3 wallN = normalize(vec3(-printGradX, 0.55, -printGradZ));
            float wallLit = max(0.0, dot(wallN, uSunDir));
            float wallDark = max(0.0, dot(-wallN, uSunDir));
            snowCol += vec3(0.92, 0.95, 1.0) * clamp(totalRim * 0.16 + wallLit * cav * 0.06, 0.0, 0.11) * lightLevel;
            snowCol *= 1.0 - clamp(wallDark * cav * 0.12, 0.0, 0.12);
        }
    }

    float driftThickness = clamp((0.70 + 0.40 * patchN) * (0.45 + 0.55 * patchMaskN)
            + 0.14 * smoothstep(0.10, 0.85, hC) * patchMaskN, 0.30, 1.18);
    float coverAlpha = clamp(uCover * 1.28, 0.0, 0.98) * blanketMask * patchMaskN * driftThickness * topMask * distFade;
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
