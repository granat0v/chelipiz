#version 330 core

// AmbienceSkyPass v2: photorealistic procedural 3D sky dome strictly on sky pixels (depth >= 0.99995).
// Uses inverse projection/view for exact per-pixel world rays, ACES Filmic tonemapping,
// filamentary ridged fBM for nebulae/plasma, cloud-occluded crepuscular rays, and screen dithering.
//
// Sky modes:
//   0 = None (vanilla sky)
//   1 = Black Hole (Gargantua: compact shadow, razor photon ring, crisp dual lensed arches, wide horizontal disk)
//   2 = Sandstorm (multi-layer blowing dust fronts, muted amber sun, diagonal sand streaks)
//   3 = Blizzard (dark slate winter storm ceiling, pale veiled sun, high-contrast blowing whiteout bank)
//   4 = Morning Dawn (physical sunrise, deep cobalt->coral->gold horizon, backlit clouds, natural rays)
//   5 = Aurora Borealis (real Norwegian green-bottom vertical curtains over dark arctic starfield)
//   6 = Blood Eclipse (dark crimson totality, jagged fiery corona & prominences, diamond ring, ash clouds)
//   7 = Sakura Dawn (rich pastel rose-apricot spring clouds, glowing low sun)
//   8 = Tokyo Rain (dark moody indigo clouds lit from below by cyan/magenta neon city haze)
//   9 = Amber Sunset (crimson-gold horizon, sculpted dark storm decks with blazing gold silver-lining)
//  10 = Supernova (JWST-style filamentary expanding shell, subtle bipolar jets, crisp pulsar core — zero blowout)

in vec2 vUv;
out vec4 fragColor;

uniform sampler2D uDepth;
uniform mat4 uInvProj;
uniform mat4 uInvView;
uniform float uTime;
uniform int uMode;
uniform float uStrength;
uniform float uYaw;
uniform vec3 uFogColor;
uniform float uFlash;

// ------------------------------------------------------------------ utilities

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

vec3 hash33(vec3 p) {
    p = vec3(dot(p, vec3(127.1, 311.7, 74.7)),
             dot(p, vec3(269.5, 183.3, 246.1)),
             dot(p, vec3(113.5, 271.9, 124.6)));
    return fract(sin(p) * 43758.5453123);
}

float vnoise2(vec2 p) {
    vec2 i = floor(p);
    vec2 f = fract(p);
    f = f * f * (3.0 - 2.0 * f);
    return mix(mix(hash12(i), hash12(i + vec2(1.0, 0.0)), f.x),
               mix(hash12(i + vec2(0.0, 1.0)), hash12(i + vec2(1.0, 1.0)), f.x), f.y);
}

float vnoise3(vec3 p) {
    vec3 i = floor(p);
    vec3 f = fract(p);
    f = f * f * (3.0 - 2.0 * f);
    return mix(mix(mix(hash13(i), hash13(i + vec3(1, 0, 0)), f.x),
                   mix(hash13(i + vec3(0, 1, 0)), hash13(i + vec3(1, 1, 0)), f.x), f.y),
               mix(mix(hash13(i + vec3(0, 0, 1)), hash13(i + vec3(1, 0, 1)), f.x),
                   mix(hash13(i + vec3(0, 1, 1)), hash13(i + vec3(1, 1, 1)), f.x), f.y), f.z);
}

float fbm2(vec2 p) {
    float v = 0.0;
    float a = 0.52;
    mat2 rot = mat2(0.80, 0.60, -0.60, 0.80);
    for (int i = 0; i < 4; i++) {
        v += a * vnoise2(p);
        p = rot * p * 2.04 + vec2(7.3, 4.1);
        a *= 0.5;
    }
    return v;
}

float ridged2(vec2 p) {
    float v = 0.0;
    float a = 0.55;
    mat2 rot = mat2(0.80, 0.60, -0.60, 0.80);
    for (int i = 0; i < 4; i++) {
        float n = 1.0 - abs(vnoise2(p) * 2.0 - 1.0);
        v += a * n * n;
        p = rot * p * 2.15 + vec2(5.1, 2.7);
        a *= 0.5;
    }
    return v;
}

float fbm3(vec3 p) {
    float v = 0.0;
    float a = 0.5;
    for (int i = 0; i < 4; i++) {
        v += a * vnoise3(p);
        p = p * 2.06 + vec3(3.1, 1.7, 5.3);
        a *= 0.5;
    }
    return v;
}

vec3 rotY(vec3 v, float a) {
    float c = cos(a), s = sin(a);
    return vec3(v.x * c + v.z * s, v.y, -v.x * s + v.z * c);
}

vec3 aces(vec3 x) {
    const float a = 2.51, b = 0.03, c = 2.43, d = 0.59, e = 0.14;
    return clamp((x * (a * x + b)) / (x * (c * x + d) + e), 0.0, 1.0);
}

vec3 starField(vec3 dir, float density, float brightness) {
    vec3 col = vec3(0.0);
    for (int layer = 0; layer < 2; layer++) {
        float scale = (layer == 0) ? 145.0 : 270.0;
        float thresh = 1.0 - (layer == 0 ? 0.08 : 0.14) * density;
        vec3 p = dir * scale;
        vec3 cell = floor(p);
        float h = hash13(cell + float(layer) * 19.7);
        if (h > thresh) {
            vec3 sd = normalize(cell + 0.25 + 0.5 * hash33(cell));
            float d = length(dir - sd) * scale;
            float k = (h - thresh) / max(0.0001, 1.0 - thresh);
            float sz = (layer == 0 ? 0.115 : 0.09) * (0.6 + 0.75 * k);
            float core = exp(-d * d / (sz * sz));
            float tw = 0.80 + 0.20 * sin(uTime * (1.2 + 2.5 * fract(h * 31.0)) + h * 90.0);
            float temp = fract(h * 17.3);
            vec3 tint = temp < 0.30 ? vec3(0.70, 0.84, 1.0)
                      : temp < 0.78 ? vec3(1.0, 0.98, 0.96)
                      : vec3(1.0, 0.80, 0.58);
            col += tint * core * (0.35 + 0.65 * k) * tw * (layer == 0 ? 1.4 : 0.75);
        }
    }
    return col * brightness;
}

float cloudPlane(vec3 dir, float scale, vec2 drift, float coverage) {
    float elev = max(dir.y, 0.05);
    vec2 uv = dir.xz / (elev + 0.16) * scale + drift;
    float c = fbm2(uv);
    float d = fbm2(uv * 2.5 - drift * 0.55);
    float shape = c * 0.74 + d * 0.26;
    return smoothstep(1.0 - coverage, 1.0 - coverage + 0.32, shape);
}

// Fast 3-octave billowing noise for Atmospheric Clouds 2.0 volumetric raymarch
float fbmCloud(vec2 p) {
    float v = 0.0;
    float a = 0.54;
    mat2 rot = mat2(0.80, 0.60, -0.60, 0.80);
    for (int i = 0; i < 3; i++) {
        v += a * vnoise2(p);
        p = rot * p * 2.08 + vec2(4.7, 2.3);
        a *= 0.48;
    }
    return v;
}

float evalCloudShape(vec2 pUv, float coverage) {
    float base = fbmCloud(pUv);
    float billow = 1.0 - abs(vnoise2(pUv * 2.15 + vec2(1.9, 5.1)) * 2.0 - 1.0);
    float shape = base * 0.74 + billow * billow * 0.26;
    return smoothstep(1.0 - coverage, 1.0 - coverage + 0.34, shape);
}

// Atmospheric Clouds 2.0: 6-step volumetric cumulus shell (vertical billowing profile,
// 1-tap directional Beer-Lambert self-shadowing, powder brightening, silver-lining forward
// scattering) layered seamlessly in front of a high-altitude windswept cirrus veil.
vec4 evalVolClouds(vec3 dir, vec3 sunDir, vec2 wind, float scale, float coverage,
                   vec3 shadowCol, vec3 litCol, vec3 rimCol,
                   float cirrusAmt, float silverGain, float maxAlpha) {
    if (dir.y <= 0.005) {
        return vec4(0.0);
    }
    float sunDot = max(0.0, dot(dir, sunDir));
    float elev = max(dir.y, 0.048);
    vec2 baseUv = dir.xz / (elev + 0.165) * scale;
    vec2 sunHor = vec2(sunDir.x, sunDir.z);
    float sunLen = length(sunHor);
    vec2 sunStep = (sunLen > 1e-4 ? sunHor / sunLen : vec2(0.0, -1.0)) * (0.11 * scale);

    float trans = 1.0;
    vec3 accum = vec3(0.0);
    float hg = pow(sunDot, 5.0);

    for (int i = 0; i < 6; i++) {
        float h = (float(i) + 0.5) / 6.0;
        vec2 pUv = baseUv * mix(1.07, 0.84, h) + wind * (1.0 + h * 0.22);
        float profile = smoothstep(0.0, 0.22, h) * (1.0 - smoothstep(0.56, 1.0, h));
        float d = evalCloudShape(pUv, coverage) * profile;
        if (d > 0.01) {
            float sD = evalCloudShape(pUv + sunStep * (0.95 + h * 0.55), coverage);
            float beer = exp(-sD * 2.55);
            float powder = 1.0 - exp(-d * 3.5);
            float light = clamp(beer * (0.58 + 0.42 * h) * (0.64 + 0.36 * powder) + 0.14 * h, 0.0, 1.0);
            float silver = hg * exp(-d * 1.65) * silverGain * (0.45 + 0.55 * h);
            vec3 stepCol = mix(shadowCol, litCol, light) + rimCol * silver;
            float stepA = clamp(d * 0.62, 0.0, 0.86);
            accum += trans * stepCol * stepA;
            trans *= (1.0 - stepA);
            if (trans < 0.04) {
                break;
            }
        }
    }

    float horFade = smoothstep(0.005, 0.135, dir.y);
    float cirrus = 0.0;
    vec3 cirrusCol = litCol;
    if (cirrusAmt > 0.01) {
        vec2 cUv = dir.xz / (dir.y + 0.23) * (scale * 0.92) + wind * 0.32;
        float streak = ridged2(vec2(cUv.x * 1.55, cUv.y * 0.62) + vec2(uTime * 0.004, 0.0));
        float wisp = fbmCloud(cUv * 2.1 - wind * 0.16);
        cirrus = smoothstep(0.46, 0.86, streak * 0.62 + wisp * 0.38) * cirrusAmt * horFade * 0.55;
        cirrusCol = mix(litCol, rimCol, 0.28 + 0.45 * hg);
    }

    float cumA = (1.0 - trans) * horFade;
    float alpha = clamp((cumA + cirrus * trans) * maxAlpha, 0.0, maxAlpha);
    if (alpha <= 0.004) {
        return vec4(0.0);
    }
    vec3 premul = (accum * horFade + cirrusCol * (cirrus * trans)) * maxAlpha;
    return vec4(clamp(premul / alpha, 0.0, 4.0), alpha);
}

// ------------------------------------------------------------------ hero sky scenes

vec3 renderBlackHole(vec3 dir) {
    // Deep velvety cosmic darkness — sparse, crisp stars + true Schwarzschild gravitational lensing
    vec3 bhDir = normalize(vec3(0.0, 0.35, -0.937));
    vec3 right = normalize(cross(bhDir, vec3(0.0, 1.0, 0.0)));
    vec3 up = cross(right, bhDir);
    // Subtle Interstellar cinematic roll (~11.5 deg)
    float tilt = -0.20;
    float ct = cos(tilt), st = sin(tilt);
    vec3 rx = right * ct + up * st;
    vec3 ry = -right * st + up * ct;

    // Camera distance in units of Schwarzschild radius rs (horizon = 1.0, photon sphere = 1.5)
    float camDist = 20.5;
    float incl = 0.135; // ~7.7 deg above equatorial disk — iconic Interstellar double-arch Gargantua
    float ci = cos(incl), si = sin(incl);

    // Orthonormal disk-frame basis: disk lies in XZ, disk normal is +Y.
    // dir == bhDir -> vel == (0, -si, -ci), shooting straight through (0,0,0) from pos = (0, +R*si, +R*ci)
    vec3 bZ = normalize(bhDir * ci + ry * si);
    vec3 bY = normalize(-bhDir * si + ry * ci);
    vec3 bX = rx;

    vec3 pos = vec3(0.0, camDist * si, camDist * ci);
    vec3 vel = normalize(vec3(dot(dir, bX), dot(dir, bY), -dot(dir, bZ)));

    float fwd = dot(dir, bhDir);
    float angularR = length(vec2(dot(dir, rx), dot(dir, ry))) / max(0.28, fwd);

    vec3 accCol = vec3(0.0);
    float transmittance = 1.0;
    bool captured = false;
    float minR = 100.0;
    vec3 exitDir = dir;

    if (fwd > 0.02 && angularR < 0.85) {
        // Exact Schwarzschild null geodesic: d^2 r / dl^2 = -1.5 * rs * |L|^2 * r / |r|^5
        vec3 L = cross(pos, vel);
        float h2 = dot(L, L);
        float rIn = 2.60;
        float rOut = 10.2;

        for (int i = 0; i < 52; i++) {
            float r2 = dot(pos, pos);
            float r = sqrt(r2);
            minR = min(minR, r);
            if (r <= 1.02) {
                captured = true;
                break;
            }
            if (r > 27.0 && i > 3) {
                break;
            }

            // Adaptive step: crisp near photon sphere & disk plane, fast across empty space
            float dt = clamp(max(r * 0.17, (r - 6.0) * 0.29), 0.09, 2.15);
            if (r < 11.2) {
                dt = min(dt, max(0.09, 0.20 + abs(pos.y) * 0.38));
            }

            float invR5 = 1.0 / (r2 * r2 * r);
            vec3 acc = (-1.5 * h2 * invR5) * pos;
            vec3 prevPos = pos;
            vel = normalize(vel + acc * dt);
            pos = prevPos + vel * dt;

            // Exact equatorial plane crossing (renders primary front disk + full lensed upper/lower arches!)
            if (prevPos.y * pos.y <= 0.0) {
                float tHit = abs(prevPos.y) / max(1e-5, abs(prevPos.y - pos.y));
                vec3 hit = mix(prevPos, pos, tHit);
                float hr = length(hit.xz);
                if (hr > rIn && hr < rOut) {
                    float phi = atan(hit.z, hit.x);
                    // Keplerian differential shear (inner orbits whip around faster than outer rings)
                    float omega = 1.85 / pow(hr, 1.35);
                    float uLog = log(hr);
                    float spinPhi = phi + uTime * omega * 0.55 - uLog * 5.8;

                    // Crisp high-contrast spiral plasma filaments & silky dust lanes (zero periodic sine striping!)
                    float f1 = fbm2(vec2(uLog * 4.8, spinPhi * 1.6));
                    float f2 = fbm2(vec2(uLog * 11.5 - uTime * 0.04, spinPhi * 3.1 + f1 * 2.1));
                    float f3 = ridged2(vec2(uLog * 7.8, spinPhi * 2.3 + 2.7));
                    float gaps = smoothstep(0.16, 0.90, f1 * 0.50 + f2 * 0.30 + f3 * 0.25);
                    float density = smoothstep(rIn, rIn + 0.78, hr)
                                  * smoothstep(rOut, rOut - 3.6, hr)
                                  * (0.14 + 0.96 * gaps)
                                  * exp(-(hr - rIn) * 0.25);

                    // Relativistic Doppler beaming + gravitational redshift (left wing approaches -> brighter & whiter)
                    vec3 tangent = normalize(vec3(hit.z, 0.0, -hit.x));
                    float beta = clamp(sqrt(0.42 / max(1.5, hr)), 0.0, 0.48);
                    float gamma = inversesqrt(1.0 - beta * beta);
                    float doppler = 1.0 / max(0.36, gamma * (1.0 - beta * dot(tangent, -vel)));
                    float gravShift = sqrt(max(0.20, 1.0 - 1.0 / hr));
                    float g = clamp(doppler * gravShift, 0.30, 1.56);

                    // Physical blackbody ramp: deep smoked crimson outer haze -> warm amber -> glowing ivory ISCO
                    float tempT = clamp(exp(-(hr - rIn) * 0.34) * (0.58 + 0.56 * f1) * g, 0.0, 1.32);
                    vec3 outerRed = vec3(0.28, 0.052, 0.016);
                    vec3 midAmber = vec3(0.95, 0.41, 0.10);
                    vec3 hotCore  = vec3(1.00, 0.90, 0.72);
                    vec3 bCol = mix(outerRed, mix(midAmber, hotCore, smoothstep(0.58, 1.22, tempT)),
                                    smoothstep(0.06, 0.62, tempT));

                    float alphaD = clamp(density * 0.86, 0.0, 0.95);
                    float beamBoost = pow(g, 1.52);
                    accCol += transmittance * bCol * alphaD * beamBoost * 1.08;
                    transmittance *= (1.0 - alphaD * 0.84);
                }
            }

            // Delicate volumetric plasma corona hugging the disk (natural cinematic glow into dark vacuum)
            float nr = length(pos.xz);
            if (nr > rIn * 0.92 && nr < rOut * 0.96) {
                float hScale = 0.08 + 0.065 * (nr - rIn);
                float vFade = exp(-pos.y * pos.y / (hScale * hScale));
                if (vFade > 0.01) {
                    float radEnv = smoothstep(rIn * 0.92, rIn + 0.85, nr) * smoothstep(rOut * 0.96, rOut - 3.2, nr);
                    float phiV = atan(pos.z, pos.x);
                    float puff = fbm2(vec2(log(nr) * 4.0, phiV * 1.6 + uTime * 0.08 - log(nr) * 4.6));
                    vec3 tV = normalize(vec3(pos.z, 0.0, -pos.x));
                    float gV = clamp(1.0 + 0.34 * dot(tV, -vel), 0.56, 1.36);
                    vec3 hCol = mix(vec3(0.62, 0.17, 0.04), vec3(1.0, 0.72, 0.38), exp(-(nr - rIn) * 0.44) * gV);
                    float w = vFade * radEnv * (0.28 + 0.72 * puff) * dt * 0.38;
                    accCol += transmittance * hCol * w * gV;
                }
            }

            if (transmittance < 0.015) {
                break;
            }
        }

        // Convert the gravitationally bent exit ray back to world space and blend seamlessly with outer deflection
        vec3 geoExit = normalize(vel.x * bX + vel.y * bY - vel.z * bZ);
        vec3 toBh = normalize(bhDir - dir * fwd);
        float farBend = 0.092 / max(0.24, angularR);
        vec3 anaExit = normalize(dir + toBh * farBend);
        float blendOut = smoothstep(0.50, 0.85, angularR);
        exitDir = normalize(mix(geoExit, anaExit, blendOut));
    } else if (fwd > -0.32) {
        // Seamless analytical Einstein deflection across the rest of the sky (warps stars & Milky Way)
        vec3 toBh = normalize(bhDir - dir * fwd);
        float bend = 0.092 / max(0.24, angularR);
        exitDir = normalize(dir + toBh * bend * smoothstep(-0.32, 0.32, fwd));
    }

    // Razor-thin golden photon ring grazing the event-horizon silhouette (only on truly escaped rays!)
    if (!captured && minR < 2.25) {
        float ring = exp(-pow((minR - 1.50) / 0.060, 2.0));
        accCol += transmittance * vec3(1.0, 0.84, 0.60) * ring * 0.62;
    }

    // Ultra-sparse, crisp starfield warped into smooth Einstein arcs around the black hole
    vec3 bg = vec3(0.0);
    if (!captured) {
        // Near-pitch-black cosmic backdrop
        bg = mix(vec3(0.006, 0.008, 0.016), vec3(0.001, 0.002, 0.005), smoothstep(-0.05, 0.55, exitDir.y));
        // Subtle gravitationally curved Milky Way dust band
        float band = exp(-pow(dot(exitDir, normalize(vec3(0.58, 0.24, 0.78))) * 4.4, 2.0));
        float mw = fbm3(exitDir * 3.8);
        float mwFine = fbm3(exitDir * 9.5 + 3.1);
        vec3 mwTint = mix(vec3(0.055, 0.085, 0.20), vec3(0.19, 0.15, 0.30), smoothstep(0.38, 0.76, mwFine));
        bg += mwTint * band * smoothstep(0.40, 0.88, mw) * 0.34;

        // VERY SPARSE stars with soft cell-safe padding (smooth curved Einstein arcs, zero cut edges!)
        vec3 p0 = exitDir * 78.0;
        vec3 c0 = floor(p0);
        float h0 = hash13(c0 + 3.7);
        if (h0 > 0.986) {
            vec3 sd = normalize(c0 + 0.34 + 0.32 * hash33(c0));
            float d = length(exitDir - sd) * 78.0;
            float k = (h0 - 0.986) / 0.014;
            float sz = 0.092 + 0.075 * k;
            float cellFade = smoothstep(0.48, 0.22, length(fract(p0) - 0.5));
            float core = exp(-d * d / (sz * sz)) * cellFade;
            float tw = 0.86 + 0.14 * sin(uTime * (0.9 + 1.8 * fract(h0 * 29.0)) + h0 * 70.0);
            float temp = fract(h0 * 17.3);
            vec3 tint = temp < 0.34 ? vec3(0.72, 0.85, 1.0)
                      : temp < 0.80 ? vec3(1.0, 0.98, 0.95)
                      : vec3(1.0, 0.80, 0.60);
            bg += tint * core * (0.44 + 0.56 * k) * tw * 1.18;
        }
        // Subtle tertiary faint stars
        vec3 p1 = exitDir * 175.0;
        vec3 c1 = floor(p1);
        float h1 = hash13(c1 + 19.3);
        if (h1 > 0.993) {
            vec3 sd = normalize(c1 + 0.35 + 0.30 * hash33(c1));
            float d = length(exitDir - sd) * 175.0;
            float cellFade = smoothstep(0.48, 0.22, length(fract(p1) - 0.5));
            float core = exp(-d * d / 0.009) * cellFade;
            bg += vec3(0.84, 0.90, 1.0) * core * 0.40;
        }
    }

    // Soft warm scattered lens halo diffusing into the vacuum (subtle, cinematic)
    vec3 bloom = vec3(0.0);
    if (fwd > 0.08) {
        vec2 bp = vec2(dot(dir, rx), dot(dir, ry)) / max(0.30, fwd);
        float br = length(bp);
        bloom += vec3(1.0, 0.48, 0.18) * exp(-br * 4.4) * 0.22 * (captured ? 0.08 : 1.0);
        // Subtle horizontal anamorphic lens flare sweeping off the hot left wing
        bloom += vec3(1.0, 0.68, 0.34) * exp(-abs(bp.y) * 34.0) * exp(-abs(bp.x) * 3.0) * 0.10;
    }

    vec3 col = bg * transmittance + accCol + bloom;
    col = mix(vec3(0.012, 0.013, 0.022), col, smoothstep(-0.03, 0.14, dir.y));
    return aces(col * 1.06);
}

vec3 renderSandstorm(vec3 dir) {
    vec3 sunDir = normalize(vec3(0.24, 0.24, -0.94));
    float sunDot = max(0.0001, dot(dir, sunDir));
    float elev = clamp(dir.y, -0.1, 1.0);

    vec3 horizonCol = vec3(0.76, 0.42, 0.18);
    vec3 midCol = vec3(0.56, 0.28, 0.12);
    vec3 zenithCol = vec3(0.22, 0.11, 0.06);
    vec3 col = mix(horizonCol, midCol, smoothstep(0.0, 0.30, elev));
    col = mix(col, zenithCol, smoothstep(0.28, 0.86, elev));

    // Shrouded glowing sun behind thick Sahara haze
    col += vec3(1.0, 0.62, 0.26) * pow(sunDot, 5.0) * 0.62;
    col += vec3(1.0, 0.84, 0.52) * pow(sunDot, 48.0) * 0.95;
    col += vec3(1.0, 0.92, 0.72) * smoothstep(0.9968, 0.9990, sunDot) * 1.15;

    // Dramatic diagonal racing dust fronts
    float w1 = fbm2(vec2(dir.x * 3.4 + dir.z * 2.1 + uTime * 0.55, elev * 4.2 - uTime * 0.08));
    float w2 = ridged2(vec2(dir.x * 5.8 - dir.z * 2.8 + uTime * 0.95, elev * 7.5 + 1.7));
    float streaks = fbm2(vec2(dir.x * 2.4 + uTime * 1.35, elev * 16.0));
    float wall = smoothstep(0.52, -0.02, elev);
    vec3 darkDust = vec3(0.32, 0.14, 0.06);
    vec3 brightDust = vec3(0.86, 0.54, 0.26);
    col = mix(col, mix(darkDust, brightDust, w1 * 0.58 + w2 * 0.28 + pow(sunDot, 3.0) * 0.32),
              clamp(wall * (0.48 + 0.44 * w1), 0.0, 0.88));
    col = mix(col, vec3(0.88, 0.58, 0.30), smoothstep(0.45, 0.82, streaks) * wall * 0.32);

    return aces(col * 1.04);
}

vec3 renderBlizzard(vec3 dir) {
    vec3 sunDir = normalize(vec3(-0.20, 0.38, -0.90));
    float sunDot = max(0.0001, dot(dir, sunDir));
    float elev = clamp(dir.y, -0.1, 1.0);

    // Rich high-contrast stormy slate-blue overhead so bright white snow pops dramatically
    vec3 horizonCol = vec3(0.68, 0.76, 0.86);
    vec3 zenithCol = vec3(0.11, 0.17, 0.29);
    vec3 col = mix(horizonCol, zenithCol, smoothstep(0.04, 0.65, elev));

    // Volumetric brooding winter storm clouds (Clouds 2.0) moving fast with wind
    vec4 cl = evalVolClouds(dir, sunDir, vec2(uTime * 0.14, uTime * 0.05), 1.32, 0.80,
                            vec3(0.09, 0.14, 0.24), vec3(0.60, 0.70, 0.82), vec3(0.84, 0.91, 1.0),
                            0.35, 0.45, 0.90);
    col = mix(col, cl.rgb, cl.a);

    // Muted icy glow through storm ceiling
    col += vec3(0.76, 0.88, 1.0) * pow(sunDot, 14.0) * 0.48;
    col += vec3(0.92, 0.96, 1.0) * pow(sunDot, 95.0) * 0.35;

    // Whiteout wind-driven snow bank hugging the horizon
    float bank = smoothstep(0.28, -0.04, elev);
    float gust = fbm2(vec2(dir.x * 4.8 + uTime * 0.85, elev * 6.5));
    col = mix(col, vec3(0.78, 0.85, 0.94), bank * (0.50 + 0.38 * gust));

    return aces(col * 1.04);
}

vec3 renderMorningDawn(vec3 dir) {
    vec3 sunDir = normalize(vec3(0.04, 0.175, -0.984));
    float sunDot = max(0.0001, dot(dir, sunDir));
    float elev = clamp(dir.y, -0.1, 1.0);

    // Deep, crisp National-Geographic sunrise gradient (never washed out white)
    vec3 zenithCol = vec3(0.05, 0.17, 0.48);
    vec3 midBlue = vec3(0.22, 0.36, 0.68);
    vec3 coral = vec3(0.92, 0.44, 0.36);
    vec3 gold = vec3(1.0, 0.74, 0.38);

    vec3 col = mix(coral, midBlue, smoothstep(0.05, 0.36, elev));
    col = mix(col, zenithCol, smoothstep(0.32, 0.88, elev));
    float sunAz = pow(max(0.0001, dot(normalize(vec3(dir.x, 0.0, dir.z)),
                                      normalize(vec3(sunDir.x, 0.0, sunDir.z)))), 2.8);
    col = mix(col, gold, exp(-max(0.0, elev) * 7.8) * (0.38 + 0.62 * sunAz));

    // Layered cloud-gap check so crepuscular rays emerge organically from cloud breaks
    float cloudSample = cloudPlane(normalize(mix(dir, sunDir, 0.42)), 1.15, vec2(uTime * 0.008, -uTime * 0.003), 0.56);
    float gap = 1.0 - smoothstep(0.25, 0.85, cloudSample);

    // Soft organic golden light shafts piercing breaks in the clouds
    col += vec3(1.0, 0.76, 0.44) * gap * pow(sunDot, 5.5) * smoothstep(-0.02, 0.16, elev) * 0.48;

    // Warm golden solar glow + crisp sun disc
    col += vec3(1.0, 0.58, 0.24) * pow(sunDot, 14.0) * 0.58;
    col += vec3(1.0, 0.82, 0.50) * pow(sunDot, 95.0) * 0.90;
    col += vec3(1.0, 0.94, 0.80) * smoothstep(0.9988, 0.9995, sunDot) * 2.8;

    // Volumetric morning clouds (Clouds 2.0) with deep indigo bases, coral-gold rims & silver lining
    vec4 cl = evalVolClouds(dir, sunDir, vec2(uTime * 0.010, -uTime * 0.004), 1.12, 0.58,
                            vec3(0.20, 0.18, 0.36),
                            mix(vec3(0.95, 0.48, 0.34), vec3(1.0, 0.86, 0.54), pow(sunDot, 2.0)),
                            vec3(1.0, 0.86, 0.56),
                            0.48, 0.78, 0.88);
    col = mix(col, cl.rgb, cl.a);

    col += starField(dir, 0.50, 0.30 * smoothstep(0.42, 0.88, elev));
    return aces(col);
}

vec3 renderAurora(vec3 dir) {
    // Crisp dark arctic night sky so glowing green curtains command the frame
    vec3 horizonCol = vec3(0.020, 0.070, 0.105);
    vec3 zenithCol = vec3(0.006, 0.012, 0.036);
    vec3 col = mix(horizonCol, zenithCol, smoothstep(0.0, 0.55, dir.y));
    col += starField(dir, 1.5, 1.25 * smoothstep(0.0, 0.18, dir.y));

    if (dir.y > 0.02) {
        vec3 aur = vec3(0.0);
        // Three crisp sinuous vertical aurora ribbons framed straight ahead across the sky
        for (int i = 0; i < 3; i++) {
            float fi = float(i);
            vec2 p = dir.xz / (dir.y + 0.24);
            float wave = sin(p.x * (0.95 + fi * 0.22) + uTime * (0.14 + fi * 0.04) + fi * 2.1) * 0.58
                       + cos(p.x * 1.9 - uTime * 0.10 + fi) * 0.26;
            // Center the ribbons along the forward view (-Z) at ~14..32 degrees elevation
            float arcDist = abs((p.y + 2.05 - fi * 0.45) - wave);
            float ribbonMask = exp(-arcDist * (1.85 + fi * 0.35));

            // Sharp vertical magnetic-field ray striations
            float rayCoord = p.x * 14.0 + wave * 3.8 + fi * 7.3;
            float rays = 0.28 + 0.72 * pow(max(0.0, vnoise2(vec2(rayCoord, uTime * 0.14 + fi))), 1.3);
            float fineRays = 0.45 + 0.55 * vnoise2(vec2(rayCoord * 2.8 + uTime * 0.22, dir.y * 1.4));

            float baseY = 0.11 + fi * 0.055 + 0.045 * sin(dir.x * 2.8 + fi * 1.9 + uTime * 0.12);
            float alt = (dir.y - baseY) / (0.30 + fi * 0.05);
            float vertEnv = smoothstep(-0.04, 0.07, alt) * exp(-max(0.0, alt) * 1.85);
            vec3 cBase = vec3(0.10, 1.0, 0.50);    // electric emerald lower edge
            vec3 cMid  = vec3(0.06, 0.84, 0.76);   // crisp arctic cyan
            vec3 cTip  = vec3(0.58, 0.16, 0.78);   // delicate upper nitrogen violet
            vec3 tint = mix(cBase, mix(cMid, cTip, smoothstep(0.45, 1.15, alt)), smoothstep(0.08, 0.56, alt));

            aur += tint * ribbonMask * vertEnv * rays * fineRays * (1.35 - fi * 0.20);
        }
        col += aur * smoothstep(0.02, 0.13, dir.y) * 1.25;
        col += vec3(0.03, 0.22, 0.16) * exp(-max(0.0, dir.y) * 7.0) * 0.52;
    }

    return aces(col * 1.08);
}

vec3 renderBloodEclipse(vec3 dir) {
    vec3 sunDir = normalize(vec3(0.0, 0.32, -0.947));
    float sunDot = max(0.0001, dot(dir, sunDir));
    float elev = clamp(dir.y, -0.1, 1.0);

    vec3 horizonCol = vec3(0.32, 0.032, 0.028);
    vec3 midCol = vec3(0.09, 0.012, 0.020);
    vec3 zenithCol = vec3(0.014, 0.004, 0.010);
    vec3 col = mix(horizonCol, midCol, smoothstep(0.0, 0.26, elev));
    col = mix(col, zenithCol, smoothstep(0.22, 0.72, elev));
    col += starField(dir, 0.95, 0.55 * smoothstep(0.18, 0.62, elev));

    vec3 right = normalize(cross(vec3(0.0, 1.0, 0.0), sunDir));
    vec3 up = cross(sunDir, right);
    float fwd = dot(dir, sunDir);
    if (fwd > 0.05) {
        vec2 p = vec2(dot(dir, right), dot(dir, up)) / max(0.28, fwd);
        float r = length(p);
        float ang = atan(p.y, p.x);
        float moonR = 0.130;

        // Controlled deep crimson halo (keeps dark sky rich!)
        col += vec3(0.80, 0.07, 0.03) * exp(-r * 5.2) * 0.46;

        // Jagged solar streamers & fiery prominences
        float cn = ridged2(vec2(ang * 4.5 + uTime * 0.08, r * 9.0 - uTime * 0.25));
        float spikes = pow(0.5 + 0.5 * sin(ang * 7.0 + cn * 3.8), 3.0);
        float corona = exp(-max(0.0, r - moonR) * 14.5) * (0.40 + 0.95 * cn + 0.65 * spikes);
        col += mix(vec3(0.90, 0.08, 0.03), vec3(1.0, 0.52, 0.14), exp(-max(0.0, r - moonR) * 32.0)) * corona * 1.18;

        // Diamond-ring flash on upper-left rim
        vec2 dPos = p - vec2(-moonR * 0.70, moonR * 0.71);
        float diamond = exp(-dot(dPos, dPos) * 620.0);
        col += vec3(1.0, 0.76, 0.42) * diamond * 3.4;

        // Thin razor fire ring + pitch-black lunar occlusion
        float rim = exp(-pow((r - moonR) * 105.0, 2.0));
        float occ = smoothstep(moonR * 0.96, moonR * 1.005, r);
        col = col * occ + vec3(1.0, 0.28, 0.08) * rim * 2.4;
    }

    // Dark torn ash clouds rim-lit crimson from below
    float c1 = cloudPlane(dir, 1.45, vec2(uTime * 0.018, uTime * 0.005), 0.54);
    vec3 cCol = mix(vec3(0.03, 0.006, 0.010), vec3(0.62, 0.08, 0.04), pow(sunDot, 2.5) * 0.85 + exp(-max(0.0, elev) * 6.0) * 0.45);
    col = mix(col, cCol, c1 * smoothstep(0.0, 0.14, dir.y) * 0.68 * (1.0 - smoothstep(0.975, 0.990, sunDot) * 0.88));

    return aces(col * 1.10);
}

vec3 renderSakuraDawn(vec3 dir) {
    vec3 sunDir = normalize(vec3(-0.10, 0.22, -0.97));
    float sunDot = max(0.0001, dot(dir, sunDir));
    float elev = clamp(dir.y, -0.1, 1.0);

    vec3 horizonCol = vec3(1.0, 0.64, 0.70);
    vec3 midCol = vec3(0.84, 0.50, 0.74);
    vec3 zenithCol = vec3(0.20, 0.30, 0.64);
    vec3 col = mix(horizonCol, midCol, smoothstep(0.04, 0.34, elev));
    col = mix(col, zenithCol, smoothstep(0.30, 0.90, elev));

    col += vec3(1.0, 0.78, 0.68) * pow(sunDot, 9.0) * 0.55;
    col += vec3(1.0, 0.92, 0.82) * pow(sunDot, 90.0) * 0.80;
    col += vec3(1.0, 0.96, 0.90) * smoothstep(0.9986, 0.9994, sunDot) * 2.2;

    // Volumetric pastel rose-apricot spring cumulus + airy pink cirrus (Clouds 2.0)
    vec4 cl = evalVolClouds(dir, sunDir, vec2(uTime * 0.010, uTime * 0.004), 1.08, 0.62,
                            vec3(0.42, 0.30, 0.56),
                            mix(vec3(1.0, 0.68, 0.76), vec3(1.0, 0.90, 0.82), pow(sunDot, 2.0)),
                            vec3(1.0, 0.92, 0.86),
                            0.44, 0.62, 0.88);
    col = mix(col, cl.rgb, cl.a);

    return aces(col);
}

vec3 renderTokyoRain(vec3 dir) {
    float elev = clamp(dir.y, -0.1, 1.0);
    vec3 zenithCol = vec3(0.016, 0.018, 0.068);
    vec3 midCol = vec3(0.05, 0.038, 0.15);
    vec3 col = mix(midCol, zenithCol, smoothstep(0.05, 0.70, elev));

    float lr = smoothstep(-0.55, 0.55, dir.x);
    vec3 cityGlow = mix(vec3(0.06, 0.80, 1.0), vec3(0.98, 0.18, 0.72), lr);
    col += cityGlow * exp(-max(0.0, elev) * 5.2) * 0.72;

    float c1 = cloudPlane(dir, 1.45, vec2(uTime * 0.055, uTime * 0.022), 0.76);
    float cDetail = fbm2(dir.xz / (max(dir.y, 0.06) + 0.16) * 3.4 + vec2(uTime * 0.08, 0.0));
    vec3 cDark = vec3(0.025, 0.025, 0.08);
    vec3 cLit = mix(cDark, cityGlow * 0.72, (1.0 - smoothstep(0.0, 0.62, elev)) * (0.4 + 0.6 * (1.0 - cDetail)));
    col = mix(col, cLit, c1 * smoothstep(-0.01, 0.12, dir.y) * 0.88);
    col += starField(dir, 0.9, (1.0 - c1) * 0.55 * smoothstep(0.32, 0.75, elev));

    return aces(col * 1.12);
}

vec3 renderAmberSunset(vec3 dir) {
    vec3 sunDir = normalize(vec3(0.0, 0.115, -0.993));
    float sunDot = max(0.0001, dot(dir, sunDir));
    float elev = clamp(dir.y, -0.1, 1.0);

    vec3 horizonCol = vec3(1.0, 0.36, 0.10);
    vec3 midCol = vec3(0.76, 0.24, 0.22);
    vec3 zenithCol = vec3(0.07, 0.08, 0.26);
    vec3 col = mix(horizonCol, midCol, smoothstep(0.04, 0.30, elev));
    col = mix(col, zenithCol, smoothstep(0.26, 0.84, elev));

    col += vec3(1.0, 0.46, 0.12) * pow(sunDot, 7.5) * 0.85;
    col += vec3(1.0, 0.78, 0.34) * pow(sunDot, 75.0) * 1.10;
    col += vec3(1.0, 0.92, 0.70) * smoothstep(0.9982, 0.9992, sunDot) * 3.0;

    // Volumetric sunset storm decks with blazing gold-crimson silver lining (Clouds 2.0)
    vec4 cl = evalVolClouds(dir, sunDir, vec2(uTime * 0.014, uTime * 0.005), 1.24, 0.62,
                            vec3(0.11, 0.04, 0.09),
                            mix(vec3(0.84, 0.34, 0.16), vec3(1.0, 0.62, 0.22), pow(sunDot, 1.8)),
                            vec3(1.0, 0.80, 0.38),
                            0.42, 0.92, 0.90);
    col = mix(col, cl.rgb, cl.a);

    return aces(col * 1.04);
}

vec3 renderSupernova(vec3 dir) {
    // JWST-inspired Crab/Veil nebula remnant: deep space + crisp filamentary shells (ZERO white blowout!)
    vec3 col = vec3(0.005, 0.005, 0.016);
    col += starField(dir, 1.45, 1.15);

    vec3 snDir = normalize(vec3(0.0, 0.34, -0.94));
    vec3 right = normalize(cross(vec3(0.0, 1.0, 0.0), snDir));
    vec3 up = cross(snDir, right);
    float fwd = dot(dir, snDir);
    if (fwd > 0.05) {
        vec2 p = vec2(dot(dir, right), dot(dir, up)) / max(0.32, fwd);
        float r = length(p);
        float ang = atan(p.y, p.x);

        // Web of glowing supernova shock filaments
        float web1 = ridged2(vec2(ang * 4.0 + r * 3.2, r * 7.5 - uTime * 0.08));
        float web2 = ridged2(p * 8.5 + vec2(uTime * 0.04, -uTime * 0.03));
        float outerEnv = exp(-pow((r - 0.30) * 4.6, 2.0));
        float innerEnv = exp(-pow((r - 0.14) * 9.5, 2.0));

        vec3 outerTint = mix(vec3(0.08, 0.72, 0.92), vec3(0.86, 0.14, 0.62), smoothstep(0.25, 0.78, web2));
        vec3 innerTint = mix(vec3(1.0, 0.56, 0.16), vec3(0.20, 0.88, 1.0), smoothstep(0.20, 0.80, web1));
        col += outerTint * outerEnv * pow(web1, 1.6) * 0.85;
        col += innerTint * innerEnv * pow(web2, 1.5) * 0.72;

        // Faint dusty interior cavity glow
        col += vec3(0.18, 0.08, 0.26) * exp(-r * 3.2) * 0.35;

        // Razor-thin tilted bipolar pulsar jets
        vec2 jp = vec2(p.x * 0.84 - p.y * 0.54, p.x * 0.54 + p.y * 0.84);
        float jet = exp(-abs(jp.x) * 68.0) * exp(-abs(jp.y) * 3.2)
                  * (0.55 + 0.45 * sin(abs(jp.y) * 26.0 - uTime * 3.5));
        col += vec3(0.42, 0.84, 1.0) * jet * 0.95;

        // Crisp small pulsar core + delicate diffraction spikes
        float core = exp(-r * 38.0);
        float spike = (exp(-abs(p.x) * 145.0) + exp(-abs(p.y) * 145.0)) * exp(-r * 5.8);
        col += vec3(0.95, 0.97, 1.0) * core * 1.9 + vec3(0.62, 0.86, 1.0) * spike * 0.52;
    }

    col = mix(vec3(0.025, 0.018, 0.050), col, smoothstep(-0.02, 0.14, dir.y));
    return aces(col);
}

// ------------------------------------------------------------------ 11: Thunderstorm
vec3 renderThunderstorm(vec3 dir) {
    float up = clamp(dir.y, 0.0, 1.0);
    // Deep dramatic storm slate with subtle silver-cyan breaks beneath towering rain decks
    vec3 horizonBreak = vec3(0.14, 0.19, 0.28);
    vec3 midStorm = vec3(0.048, 0.064, 0.105);
    vec3 zenithCol = vec3(0.015, 0.022, 0.042);
    vec3 col = mix(horizonBreak, midStorm, smoothstep(0.0, 0.20, up));
    col = mix(col, zenithCol, smoothstep(0.16, 0.72, up));

    if (dir.y > -0.06) {
        vec3 stormSun = normalize(vec3(-0.18, 0.32, -0.93));
        vec4 volStorm = evalVolClouds(dir, stormSun, vec2(uTime * 0.042, -uTime * 0.018), 1.05, 0.78,
                                      vec3(0.018, 0.024, 0.044), vec3(0.11, 0.14, 0.21), vec3(0.30, 0.38, 0.52),
                                      0.18, 0.48, 0.94);
        float pulseCycle = 0.5 + 0.5 * sin(uTime * 1.15 + dir.x * 3.5);
        float sheetGate = smoothstep(0.92, 0.99, pulseCycle) * 0.45 + uFlash * 1.35;
        vec2 uv = dir.xz / (max(0.05, dir.y) + 0.14);
        float pocket = smoothstep(0.36, 0.82, fbmCloud(uv * 0.82 + vec2(floor(uTime * 1.6) * 2.3, 1.9)));
        vec3 stormCol = volStorm.rgb + vec3(0.58, 0.74, 1.0) * (pocket * 1.65 + 0.20) * sheetGate * volStorm.a;
        col = mix(col, stormCol, volStorm.a);

        // Distant slanting rain curtains falling smoothly from cloud base into horizon haze
        float curtain = fbmCloud(vec2(dir.x * 7.5 + dir.z * 3.8 + dir.y * 2.2 + uTime * 0.18, dir.y * 1.4));
        float rainBand = smoothstep(0.24, -0.02, dir.y) * smoothstep(-0.08, 0.04, dir.y);
        col = mix(col, vec3(0.11, 0.15, 0.22), rainBand * (0.35 + 0.55 * curtain) * 0.65);
    }

    col += vec3(0.38, 0.54, 0.90) * uFlash * 0.28;
    return aces(col * 1.10);
}

// ------------------------------------------------------------------ 12: Deep Space (Photorealistic Milky Way)
vec3 renderDeepSpace(vec3 dir) {
    vec3 col = vec3(0.003, 0.004, 0.012);
    // Dense multi-layer crisp astronomical starfield (blue giants, ivory, pale gold)
    col += starField(dir, 1.75, 1.30);

    // Diagonal Milky Way galactic plane rising cleanly right across the forward (-Z) sky
    vec3 mwN = normalize(vec3(-0.72, 0.66, 0.20));
    float planeDist = dot(dir, mwN);
    float wideBand = exp(-planeDist * planeDist * 8.5);
    float tightBand = exp(-planeDist * planeDist * 30.0);
    if (wideBand > 0.004) {
        vec3 p = dir * 3.4 + vec3(0.0, 0.0, uTime * 0.002);
        float c1 = fbm3(p);
        float c2 = fbm3(p * 2.4 + vec3(2.9, -1.7, 4.1));
        float c3 = fbm3(p * 4.8 + vec3(-1.3, 3.2, 1.7));

        vec3 coreDir = normalize(vec3(-0.10, 0.26, -0.96));
        float coreGlow = pow(max(0.0, dot(dir, coreDir)), 5.0);

        vec3 outerIndigo = vec3(0.08, 0.14, 0.34);
        vec3 silverBlue = vec3(0.28, 0.36, 0.56);
        vec3 goldCore = vec3(1.0, 0.76, 0.48);
        vec3 mwCol = mix(outerIndigo, silverBlue, smoothstep(0.26, 0.76, c1 * 0.62 + c2 * 0.38));
        mwCol = mix(mwCol, goldCore, clamp(coreGlow * (0.48 + 0.52 * c2), 0.0, 0.90));

        // Delicate faint rose H-II knots nestled along the plane (natural astrophotography palette)
        float hii = smoothstep(0.62, 0.84, c3) * smoothstep(0.34, 0.74, c1) * tightBand;
        col += mwCol * wideBand * (0.26 + 0.82 * c1) * 0.68;
        col += vec3(0.95, 0.74, 0.48) * coreGlow * tightBand * (0.45 + 0.55 * c2) * 0.52;
        col += vec3(0.58, 0.26, 0.40) * hii * 0.42;

        // Great Rift dark interstellar dust lanes carving authentic photographic depth
        float dust = smoothstep(0.42, 0.74, fbm3(dir * 5.2 + vec3(1.1, 3.7, 0.4))) * tightBand;
        col *= 1.0 - 0.74 * dust;
    }

    // Subtle deep-horizon airglow
    col += vec3(0.014, 0.024, 0.052) * exp(-max(0.0, dir.y) * 9.0) * 0.45;
    return aces(col * 1.10);
}

// ------------------------------------------------------------------ 13: Golden Autumn
vec3 renderGoldenAutumn(vec3 dir) {
    vec3 sunDir = normalize(vec3(0.08, 0.21, -0.974));
    float sunDot = max(0.0001, dot(dir, sunDir));
    float up = clamp(dir.y, 0.0, 1.0);

    // Crisp October cobalt zenith grading into rich honey-copper horizon
    vec3 zenith = vec3(0.10, 0.22, 0.52);
    vec3 midSky = vec3(0.38, 0.42, 0.56);
    vec3 horizon = vec3(0.96, 0.58, 0.28);
    vec3 col = mix(horizon, midSky, smoothstep(0.03, 0.34, up));
    col = mix(col, zenith, smoothstep(0.28, 0.86, up));

    float sunAz = pow(max(0.0001, dot(normalize(vec3(dir.x, 0.0, dir.z)),
                                      normalize(vec3(sunDir.x, 0.0, sunDir.z)))), 2.4);
    col = mix(col, vec3(1.0, 0.68, 0.30), exp(-up * 6.8) * (0.30 + 0.60 * sunAz));

    // Cloud-occluded golden autumn crepuscular rays
    float cSun = cloudPlane(normalize(mix(dir, sunDir, 0.45)), 1.15, vec2(uTime * 0.012, -uTime * 0.004), 0.58);
    float gap = 1.0 - smoothstep(0.25, 0.82, cSun);
    col += vec3(1.0, 0.72, 0.36) * gap * pow(sunDot, 5.2) * smoothstep(-0.02, 0.16, up) * 0.46;

    // Warm crisp low sun
    col += vec3(1.0, 0.62, 0.22) * pow(sunDot, 12.0) * 0.56;
    col += vec3(1.0, 0.86, 0.56) * pow(sunDot, 90.0) * 0.90;
    col += vec3(1.0, 0.95, 0.82) * smoothstep(0.9984, 0.9994, sunDot) * 2.7;

    // Volumetric copper-rimmed autumn clouds + wispy cirrus veil (Clouds 2.0)
    vec4 cl = evalVolClouds(dir, sunDir, vec2(uTime * 0.012, -uTime * 0.005), 1.12, 0.58,
                            vec3(0.24, 0.18, 0.26),
                            mix(vec3(0.90, 0.48, 0.24), vec3(1.0, 0.82, 0.48), pow(sunDot, 1.9)),
                            vec3(1.0, 0.82, 0.48),
                            0.45, 0.72, 0.88);
    col = mix(col, cl.rgb, cl.a);

    return aces(col * 1.04);
}

// ------------------------------------------------------------------ 14: Winter Frost (22° ice halo, sun dogs & pillar)
vec3 renderWinterFrost(vec3 dir) {
    float up = clamp(dir.y, 0.0, 1.0);
    // Crisp high-altitude arctic blue sky with sharp diamond-dust warmth near horizon
    vec3 horizonCol = vec3(0.76, 0.86, 0.96);
    vec3 midCol = vec3(0.32, 0.52, 0.82);
    vec3 zenithCol = vec3(0.09, 0.22, 0.54);
    vec3 col = mix(horizonCol, midCol, smoothstep(0.04, 0.38, up));
    col = mix(col, zenithCol, smoothstep(0.34, 0.90, up));

    vec3 sunDir = normalize(vec3(0.0, 0.29, -0.957));
    vec3 right = normalize(cross(vec3(0.0, 1.0, 0.0), sunDir));
    vec3 upA = cross(sunDir, right);
    float sd = dot(dir, sunDir);
    float ang = acos(clamp(sd, -1.0, 1.0));

    // Vertical solar pillar from hexagonal ice plates
    if (sd > 0.0) {
        float px = dot(dir, right);
        float py = dot(dir, upA);
        float pillar = exp(-px * px * 950.0) * exp(-abs(py) * 4.2);
        col += vec3(1.0, 0.88, 0.74) * pillar * 0.42;
    }

    // Crisp sun core & diamond corona
    col += vec3(1.0, 0.97, 0.94) * smoothstep(0.9982, 0.9994, sd) * 2.8;
    col += vec3(0.84, 0.93, 1.0) * exp(-pow(ang * 3.8, 2.0)) * 0.36;

    // 22-degree spectral ice-crystal halo (red inner edge -> crisp cyan outer edge)
    float halo = exp(-pow((ang - 0.384) / 0.022, 2.0));
    vec3 haloCol = mix(vec3(1.0, 0.68, 0.44), vec3(0.56, 0.86, 1.0), smoothstep(0.366, 0.402, ang));
    col += haloCol * halo * 0.56;

    // Parhelia (bright left/right sun dogs) + delicate upper tangent arc
    float dy = abs(dir.y - sunDir.y);
    float dog = exp(-pow((ang - 0.384) / 0.030, 2.0)) * exp(-dy * dy * 175.0);
    col += mix(vec3(1.0, 0.74, 0.48), vec3(0.92, 0.97, 1.0), smoothstep(0.37, 0.41, ang)) * dog * 0.95;
    float topArc = exp(-pow((ang - 0.384) / 0.024, 2.0)) * smoothstep(sunDir.y + 0.25, sunDir.y + 0.38, dir.y);
    col += vec3(0.96, 0.92, 1.0) * topArc * 0.45;

    // Sweeping arctic ice cumulus + delicate high-altitude windswept cirrus (Clouds 2.0)
    vec4 cl = evalVolClouds(dir, sunDir, vec2(uTime * 0.014, 0.006 * uTime), 1.08, 0.44,
                            vec3(0.46, 0.60, 0.78),
                            vec3(0.90, 0.95, 1.00),
                            vec3(1.00, 0.98, 0.96),
                            0.72, 0.55, 0.66);
    col = mix(col, cl.rgb, cl.a);
    return aces(col * 1.03);
}

// ------------------------------------------------------------------ 15: Synthwave Sunset
vec3 renderSynthwave(vec3 dir) {
    float up = clamp(dir.y, 0.0, 1.0);
    vec3 col = mix(vec3(0.98, 0.22, 0.56), vec3(0.24, 0.06, 0.40), smoothstep(0.0, 0.30, up));
    col = mix(col, vec3(0.035, 0.015, 0.13), smoothstep(0.24, 0.78, up));
    if (up > 0.18) {
        col += starField(dir, 1.05, 1.0) * smoothstep(0.18, 0.52, up);
    }

    vec3 sunDir = normalize(vec3(0.0, 0.155, -0.988));
    vec3 right = normalize(cross(vec3(0.0, 1.0, 0.0), sunDir));
    vec3 upA = cross(sunDir, right);
    float fwd = dot(dir, sunDir);
    if (fwd > 0.05) {
        vec2 sp = vec2(dot(dir, right), dot(dir, upA)) / max(0.32, fwd);
        float sr = length(sp);
        float disc = smoothstep(0.215, 0.206, sr);
        float grad = clamp((sp.y + 0.21) / 0.42, 0.0, 1.0);
        // Classic outrun horizontal slice cutouts on lower half of sun
        float stripes = 1.0;
        if (sp.y < 0.05) {
            float wave = fract((sp.y + 0.22) * 26.0);
            float cut = mix(0.62, 0.10, clamp((sp.y + 0.21) / 0.26, 0.0, 1.0));
            stripes = smoothstep(cut, cut + 0.07, wave);
        }
        vec3 sunCol = mix(vec3(1.0, 0.14, 0.58), vec3(1.0, 0.96, 0.32), grad);
        col = mix(col, sunCol * 1.48, disc * stripes);
        col += vec3(1.0, 0.22, 0.62) * exp(-sr * 4.2) * 0.52;
        col += vec3(1.0, 0.72, 0.24) * exp(-sr * 8.5) * 0.25;
    }

    // Layered dark retro synth clouds rim-lit magenta & electric cyan from below
    if (dir.y > 0.01) {
        float c1 = cloudPlane(dir, 1.35, vec2(uTime * 0.018, 0.0), 0.54);
        float lr = smoothstep(-0.6, 0.6, dir.x);
        vec3 rimTint = mix(vec3(0.08, 0.88, 1.0), vec3(1.0, 0.16, 0.68), lr);
        vec3 darkBand = vec3(0.05, 0.02, 0.14);
        float edge = (1.0 - c1 * 0.62) * (0.35 + 0.65 * exp(-dir.y * 4.8));
        col = mix(col, mix(darkBand, rimTint, clamp(edge, 0.0, 1.0)), c1 * smoothstep(0.01, 0.12, dir.y) * 0.76);
    }

    // Soft glowing horizon mist (cyan/magenta blend — no harsh thin line)
    vec3 horGlow = mix(vec3(0.08, 0.82, 1.0), vec3(1.0, 0.20, 0.66), smoothstep(-0.5, 0.5, dir.x));
    col += horGlow * exp(-max(0.0, dir.y) * 11.0) * 0.55;
    return aces(col * 1.06);
}

// ------------------------------------------------------------------ 16: Toxic Haze (cinematic sulfur smog)
vec3 renderToxicHaze(vec3 dir) {
    float up = clamp(dir.y, 0.0, 1.0);
    // Moody charcoal-olive industrial sky grading into dense ochre-sulfur ground smog
    vec3 horizonCol = vec3(0.32, 0.34, 0.14);
    vec3 midCol = vec3(0.11, 0.14, 0.08);
    vec3 zenithCol = vec3(0.032, 0.044, 0.032);
    vec3 col = mix(horizonCol, midCol, smoothstep(0.0, 0.30, up));
    col = mix(col, zenithCol, smoothstep(0.24, 0.80, up));

    vec3 sunDir = normalize(vec3(0.06, 0.22, -0.97));
    float sd = max(0.0, dot(dir, sunDir));
    // Muted amber-sulfur sun obscured behind layered drifting smoke banks
    col += vec3(0.66, 0.72, 0.24) * pow(sd, 6.5) * 0.42;
    col += vec3(0.90, 0.92, 0.56) * smoothstep(0.996, 0.9992, sd) * 1.45;

    if (dir.y > -0.05) {
        vec2 uv = dir.xz / (max(0.05, dir.y) + 0.16);
        float w1 = fbm2(uv * 0.78 + vec2(uTime * 0.028, -uTime * 0.015));
        float w2 = fbm2(uv * 1.75 + vec2(w1 * 0.85, -w1 * 0.55) - vec2(uTime * 0.020, 0.0));
        float smog = smoothstep(0.22, 0.82, w1 * 0.58 + w2 * 0.42);
        vec3 heavySmoke = vec3(0.045, 0.058, 0.038);
        vec3 sulfurGlow = mix(vec3(0.26, 0.36, 0.14), vec3(0.74, 0.76, 0.28), pow(sd, 1.8) * 0.75 + 0.20 * (1.0 - w2));
        float edge = clamp((1.0 - w2 * 0.6) * (0.35 + 0.65 * pow(sd, 1.4)), 0.0, 1.0);
        col = mix(col, mix(heavySmoke, sulfurGlow, edge), smog * smoothstep(-0.05, 0.14, dir.y) * 0.88);
    }
    return aces(col * 1.04);
}

// ------------------------------------------------------------------ 17: Emerald Mist
vec3 renderEmeraldMist(vec3 dir) {
    float up = clamp(dir.y, 0.0, 1.0);
    vec3 horizonCol = vec3(0.32, 0.64, 0.56);
    vec3 midCol = vec3(0.11, 0.32, 0.34);
    vec3 zenithCol = vec3(0.03, 0.10, 0.16);
    vec3 col = mix(horizonCol, midCol, smoothstep(0.02, 0.32, up));
    col = mix(col, zenithCol, smoothstep(0.28, 0.84, up));

    vec3 sunDir = normalize(vec3(-0.06, 0.23, -0.97));
    float s = max(0.0, dot(dir, sunDir));
    float cSun = cloudPlane(normalize(mix(dir, sunDir, 0.42)), 1.12, vec2(uTime * 0.016, -uTime * 0.006), 0.64);
    float gap = 1.0 - smoothstep(0.25, 0.80, cSun);

    col += vec3(0.66, 0.98, 0.84) * gap * pow(s, 5.5) * 0.52;
    col += vec3(0.92, 1.0, 0.96) * smoothstep(0.997, 0.9994, s) * 2.1;

    // Volumetric mint-lit emerald cumulus decks (Clouds 2.0)
    vec4 cl = evalVolClouds(dir, sunDir, vec2(uTime * 0.015, -uTime * 0.006), 1.10, 0.64,
                            vec3(0.05, 0.14, 0.18),
                            mix(vec3(0.38, 0.74, 0.66), vec3(0.84, 1.0, 0.92), pow(s, 2.0)),
                            vec3(0.84, 1.0, 0.92),
                            0.40, 0.65, 0.82);
    col = mix(col, cl.rgb, cl.a);
    return aces(col * 1.04);
}

uniform vec2 uTexel;

void main() {
    if (uMode == 0 || uStrength <= 0.001) {
        fragColor = vec4(0.0);
        return;
    }
    // Check 5-tap neighborhood at half-res texel spacing so bilinear composite never bleeds black on edges
    float dMax = texture(uDepth, vUv).r;
    dMax = max(dMax, texture(uDepth, vUv + vec2(uTexel.x, 0.0)).r);
    dMax = max(dMax, texture(uDepth, vUv - vec2(uTexel.x, 0.0)).r);
    dMax = max(dMax, texture(uDepth, vUv + vec2(0.0, uTexel.y)).r);
    dMax = max(dMax, texture(uDepth, vUv - vec2(0.0, uTexel.y)).r);
    if (dMax < 0.99995) {
        fragColor = vec4(0.0);
        return;
    }

    vec4 v = uInvProj * vec4(vUv * 2.0 - 1.0, 1.0, 1.0);
    vec3 rawDir = normalize((uInvView * vec4(normalize(v.xyz / v.w), 0.0)).xyz);
    vec3 dir = rotY(rawDir, uYaw);

    vec3 col;
    if (uMode == 1)       col = renderBlackHole(dir);
    else if (uMode == 2)  col = renderSandstorm(dir);
    else if (uMode == 3)  col = renderBlizzard(dir);
    else if (uMode == 4)  col = renderMorningDawn(dir);
    else if (uMode == 5)  col = renderAurora(dir);
    else if (uMode == 6)  col = renderBloodEclipse(dir);
    else if (uMode == 7)  col = renderSakuraDawn(dir);
    else if (uMode == 8)  col = renderTokyoRain(dir);
    else if (uMode == 9)  col = renderAmberSunset(dir);
    else if (uMode == 10) col = renderSupernova(dir);
    else if (uMode == 11) col = renderThunderstorm(dir);
    else if (uMode == 12) col = renderDeepSpace(dir);
    else if (uMode == 13) col = renderGoldenAutumn(dir);
    else if (uMode == 14) col = renderWinterFrost(dir);
    else if (uMode == 15) col = renderSynthwave(dir);
    else if (uMode == 16) col = renderToxicHaze(dir);
    else                  col = renderEmeraldMist(dir);

    if (any(isnan(col)) || any(isinf(col))) {
        col = uFogColor;
    }
    if (uFlash > 0.001 && uMode != 1 && uMode != 11) {
        col += vec3(0.55, 0.70, 1.0) * uFlash * 0.35;
    }
    // Each sky blends naturally into its OWN horizon atmosphere — NEVER raw mismatched vanilla grey-blue fog!
    vec3 naturalHor = uMode == 1  ? vec3(0.004, 0.005, 0.010)
                    : uMode == 2  ? vec3(0.72, 0.40, 0.18)
                    : uMode == 3  ? vec3(0.66, 0.75, 0.86)
                    : uMode == 4  ? vec3(0.86, 0.56, 0.40)
                    : uMode == 5  ? vec3(0.018, 0.068, 0.105)
                    : uMode == 6  ? vec3(0.24, 0.032, 0.028)
                    : uMode == 7  ? vec3(0.92, 0.62, 0.70)
                    : uMode == 8  ? vec3(0.06, 0.08, 0.22)
                    : uMode == 9  ? vec3(0.84, 0.34, 0.14)
                    : uMode == 10 ? vec3(0.018, 0.014, 0.042)
                    : uMode == 11 ? vec3(0.08, 0.11, 0.17)
                    : uMode == 12 ? vec3(0.006, 0.009, 0.022)
                    : uMode == 13 ? vec3(0.84, 0.52, 0.26)
                    : uMode == 14 ? vec3(0.72, 0.84, 0.94)
                    : uMode == 15 ? vec3(0.45, 0.14, 0.42)
                    : uMode == 16 ? vec3(0.24, 0.26, 0.12)
                    :               vec3(0.24, 0.52, 0.48);

    if (uMode == 1) {
        // Keep Black Hole deep cosmic sky solid black all the way to the horizon — zero pale vanilla sky bleed!
        col = mix(naturalHor, col, smoothstep(-0.08, 0.05, rawDir.y));
        col += (hash12(gl_FragCoord.xy) - 0.5) * (1.0 / 255.0);
        fragColor = vec4(clamp(col, 0.0, 1.0), clamp(uStrength, 0.0, 1.0));
        return;
    }
    col = mix(naturalHor, col, smoothstep(-0.08, 0.07, rawDir.y));
    col += (hash12(gl_FragCoord.xy) - 0.5) * (1.0 / 255.0);

    // Solid alpha across sky dome eliminates the pale chunk-edge seam at the flat horizon
    float alpha = clamp(uStrength, 0.0, 1.0);
    fragColor = vec4(clamp(col, 0.0, 1.0), alpha);
}
