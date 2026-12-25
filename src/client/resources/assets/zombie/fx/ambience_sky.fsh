#version 330 core

// AmbienceSkyPass v2: photorealistic procedural 3D sky dome strictly on sky pixels (depth >= 0.99995).
// Uses inverse projection/view for exact per-pixel world rays, ACES Filmic tonemapping,
// filamentary ridged fBM for nebulae/plasma, cloud-occluded crepuscular rays, and screen dithering.
//
// Sky modes:
//   0 = None (vanilla sky)
//  1 = Black Hole (Gargantua: high-precision Schwarzschild lensing, n=1/n=2 photon ring, turbulent shear disk)
//  2 = Sandstorm (multi-layer blowing dust fronts, muted amber sun, diagonal sand streaks)
//  3 = Blizzard (dark slate winter storm ceiling, pale veiled sun, high-contrast blowing whiteout bank)
//  4 = Morning Dawn (physical sunrise, deep cobalt->coral->gold horizon, backlit clouds, natural rays)
//  5 = Aurora Borealis (real Norwegian green-bottom vertical curtains over dark arctic starfield)
//  6 = Blood Eclipse (realistic lunar limb relief, magnetic coronal loops, prominences, volumetric ash clouds)
//  7 = Sakura Dawn (rich pastel rose-apricot spring clouds, glowing low sun)
//  8 = Tokyo Rain (dark moody indigo clouds lit from below by cyan/magenta neon city haze)
//  9 = Amber Sunset (crimson-gold horizon, sculpted dark storm decks with blazing gold silver-lining)
// 10 = Supernova (JWST-style filamentary expanding shell, ejecta knots, helical pulsar jets, 6-spike core)
// 18 = Cosmic Web (morphing 3D Voronoi/Worley web where strands emerge, merge & breathe inside each other)
// 19 = Radiant White (bright luminous pearlescent dynamic white sky with silk light waves & 3D white clouds)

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
uniform vec3 uSunDir;        // unified-clock sun direction (Realistic Sky)
uniform float uDayPhase;     // 0 dawn, 0.25 noon, 0.5 sunset, 0.75 midnight
uniform float uCloudCover;   // 0 clear .. 1 overcast/thunderstorm
uniform float uGlareStrength;// sun halo/glare strength (0 disables the extra halo)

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
    // Deep velvety cosmic vacuum + high-precision Schwarzschild null-geodesic raytracer (Gargantua / EHT)
    vec3 bhDir = normalize(vec3(0.0, 0.35, -0.937));
    vec3 right = normalize(cross(bhDir, vec3(0.0, 1.0, 0.0)));
    vec3 up = cross(right, bhDir);
    // Subtle Interstellar cinematic roll (~11.5 deg)
    float tilt = -0.20;
    float ct = cos(tilt), st = sin(tilt);
    vec3 rx = right * ct + up * st;
    vec3 ry = -right * st + up * ct;

    // Camera distance in Schwarzschild radii rs (horizon = 1.0, photon sphere = 1.5)
    float camDist = 20.5;
    float incl = 0.135; // ~7.7 deg above equatorial disk — dramatic dual lensed arches
    float ci = cos(incl), si = sin(incl);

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
    int diskHits = 0;
    vec3 exitDir = dir;

    if (fwd > 0.02 && angularR < 0.88) {
        vec3 L = cross(pos, vel);
        float h2 = dot(L, L);
        float rIn = 2.45;
        float rOut = 10.6;

        for (int i = 0; i < 64; i++) {
            float r2 = dot(pos, pos);
            float r = sqrt(r2);
            minR = min(minR, r);
            if (r <= 1.015) {
                captured = true;
                break;
            }
            if (r > 27.5 && i > 3) {
                break;
            }

            // Tighter step near photon sphere & equatorial plane for razor-clean n=1 & n=2 arches
            float dt = clamp(max(r * 0.145, (r - 5.5) * 0.25), 0.070, 1.95);
            if (r < 11.6) {
                dt = min(dt, max(0.068, 0.16 + abs(pos.y) * 0.34));
            }
            if (r < 2.6) {
                dt = min(dt, 0.075);
            }

            float invR5 = 1.0 / (r2 * r2 * r);
            vec3 acc = (-1.5 * h2 * invR5) * pos;
            vec3 prevPos = pos;
            vel = normalize(vel + acc * dt);
            pos = prevPos + vel * dt;

            // Exact equatorial plane crossing (primary front disk + crisp lensed upper/lower & secondary arches)
            if (prevPos.y * pos.y <= 0.0) {
                float tHit = abs(prevPos.y) / max(1e-5, abs(prevPos.y - pos.y));
                vec3 hit = mix(prevPos, pos, tHit);
                float hr = length(hit.xz);
                if (hr > rIn && hr < rOut) {
                    diskHits++;
                    float phi = atan(hit.z, hit.x);
                    // Keplerian differential shear (inner orbits whip rapidly around the ISCO)
                    float omega = 1.95 / pow(hr, 1.38);
                    float uLog = log(hr);
                    float spinPhi = phi + uTime * omega * 0.52 - uLog * 6.4;

                    // Multi-scale turbulent magneto-rotational shear filaments & dark absorption dust lanes
                    float warp = fbm2(vec2(uLog * 3.4, spinPhi * 1.15)) * 1.65;
                    float f1 = fbm2(vec2(uLog * 5.2 + warp * 0.28, spinPhi * 1.7 + warp * 0.35));
                    float f2 = fbm2(vec2(uLog * 12.8 - uTime * 0.045, spinPhi * 3.4 + f1 * 2.2));
                    float f3 = ridged2(vec2(uLog * 8.6 + warp * 0.18, spinPhi * 2.5 + 2.7));
                    float ringMod = 0.72 + 0.28 * sin(uLog * 14.5 + f1 * 2.6 - uTime * 0.18);
                    float dustLane = smoothstep(0.28, 0.72, fbm2(vec2(uLog * 9.5, spinPhi * 2.0 + 4.1)));
                    float gaps = smoothstep(0.14, 0.88, (f1 * 0.44 + f2 * 0.28 + f3 * 0.34) * ringMod);
                    float density = smoothstep(rIn, rIn + 0.65, hr)
                                  * smoothstep(rOut, rOut - 3.9, hr)
                                  * (0.12 + 0.98 * gaps)
                                  * (1.0 - 0.32 * dustLane * smoothstep(rIn + 1.4, rOut - 2.0, hr))
                                  * exp(-(hr - rIn) * 0.24);

                    // Relativistic Doppler beaming + gravitational redshift
                    vec3 tangent = normalize(vec3(hit.z, 0.0, -hit.x));
                    float beta = clamp(sqrt(0.45 / max(1.45, hr)), 0.0, 0.50);
                    float gamma = inversesqrt(1.0 - beta * beta);
                    float doppler = 1.0 / max(0.32, gamma * (1.0 - beta * dot(tangent, -vel)));
                    float gravShift = sqrt(max(0.18, 1.0 - 1.0 / hr));
                    float g = clamp(doppler * gravShift, 0.28, 1.62);

                    // Physical blackbody ramp: smoked crimson dust -> molten amber -> blue-ivory ISCO plasma
                    float tempT = clamp(exp(-(hr - rIn) * 0.33) * (0.56 + 0.58 * f1 + 0.16 * f3) * g, 0.0, 1.42);
                    vec3 outerRed = vec3(0.24, 0.042, 0.015);
                    vec3 midAmber = vec3(0.96, 0.40, 0.095);
                    vec3 hotIvory = vec3(1.00, 0.90, 0.72);
                    vec3 blueIsco = vec3(0.92, 0.96, 1.00);
                    vec3 bCol = mix(outerRed, mix(midAmber, hotIvory, smoothstep(0.55, 1.15, tempT)),
                                    smoothstep(0.05, 0.58, tempT));
                    bCol = mix(bCol, blueIsco, smoothstep(1.16, 1.40, tempT) * smoothstep(1.18, 1.58, g) * 0.55);

                    float alphaD = clamp(density * (diskHits > 1 ? 0.92 : 0.88), 0.0, 0.96);
                    float beamBoost = pow(g, 1.58);
                    // Slight attenuation on deep secondary crossings prevents neon over-brightness
                    float orderGain = diskHits == 1 ? 1.10 : (diskHits == 2 ? 0.92 : 0.74);
                    accCol += transmittance * bCol * alphaD * beamBoost * orderGain;
                    transmittance *= (1.0 - alphaD * 0.86);
                }
            }

            // Volumetric ionized plasma corona hugging the disk + delicate vertical wisps
            float nr = length(pos.xz);
            if (nr > rIn * 0.88 && nr < rOut * 0.96) {
                float hScale = 0.075 + 0.068 * (nr - rIn);
                float vFade = exp(-pos.y * pos.y / (hScale * hScale));
                if (vFade > 0.01) {
                    float radEnv = smoothstep(rIn * 0.88, rIn + 0.82, nr) * smoothstep(rOut * 0.96, rOut - 3.4, nr);
                    float phiV = atan(pos.z, pos.x);
                    float puff = fbm2(vec2(log(nr) * 4.4, phiV * 1.8 + uTime * 0.09 - log(nr) * 5.0));
                    vec3 tV = normalize(vec3(pos.z, 0.0, -pos.x));
                    float gV = clamp(1.0 + 0.36 * dot(tV, -vel), 0.54, 1.40);
                    vec3 hCol = mix(vec3(0.58, 0.14, 0.038), vec3(1.0, 0.74, 0.42), exp(-(nr - rIn) * 0.44) * gV);
                    float w = vFade * radEnv * (0.24 + 0.76 * puff) * dt * 0.36;
                    accCol += transmittance * hCol * w * gV;
                }
            }

            if (transmittance < 0.012) {
                break;
            }
        }

        vec3 geoExit = normalize(vel.x * bX + vel.y * bY - vel.z * bZ);
        vec3 toBh = normalize(bhDir - dir * fwd);
        float farBend = 0.094 / max(0.24, angularR);
        vec3 anaExit = normalize(dir + toBh * farBend);
        float blendOut = smoothstep(0.52, 0.88, angularR);
        exitDir = normalize(mix(geoExit, anaExit, blendOut));
    } else if (fwd > -0.34) {
        vec3 toBh = normalize(bhDir - dir * fwd);
        float bend = 0.094 / max(0.24, angularR);
        exitDir = normalize(dir + toBh * bend * smoothstep(-0.34, 0.32, fwd));
    }

    // Razor-thin golden photon ring (n=1 + whisper-fine n=2 inner edge) grazing the shadow silhouette
    if (!captured && minR < 2.25) {
        float ring1 = exp(-pow((minR - 1.505) / 0.044, 2.0));
        float ring2 = exp(-pow((minR - 1.460) / 0.016, 2.0));
        accCol += transmittance * (vec3(1.0, 0.86, 0.62) * ring1 * 0.72 + vec3(1.0, 0.96, 0.88) * ring2 * 0.55);
    }

    // Deep pitch-black cosmic backdrop warped into silky Einstein arcs
    vec3 bg = vec3(0.0);
    if (!captured) {
        bg = mix(vec3(0.005, 0.007, 0.014), vec3(0.001, 0.0015, 0.004), smoothstep(-0.05, 0.55, exitDir.y));
        float band = exp(-pow(dot(exitDir, normalize(vec3(0.58, 0.24, 0.78))) * 4.5, 2.0));
        float mw = fbm3(exitDir * 4.0);
        float mwFine = fbm3(exitDir * 10.5 + 3.1);
        float dust = smoothstep(0.45, 0.78, mwFine) * band;
        vec3 mwTint = mix(vec3(0.05, 0.085, 0.20), vec3(0.21, 0.14, 0.28), smoothstep(0.36, 0.76, mwFine));
        bg += mwTint * band * smoothstep(0.38, 0.88, mw) * (1.0 - 0.55 * dust) * 0.36;

        // Crisp sparse stars warping naturally into curved Einstein arcs near the photon ring
        vec3 p0 = exitDir * 82.0;
        vec3 c0 = floor(p0);
        float h0 = hash13(c0 + 3.7);
        if (h0 > 0.985) {
            vec3 sd = normalize(c0 + 0.34 + 0.32 * hash33(c0));
            float d = length(exitDir - sd) * 82.0;
            float k = (h0 - 0.985) / 0.015;
            float sz = 0.085 + 0.072 * k;
            float cellFade = smoothstep(0.48, 0.22, length(fract(p0) - 0.5));
            float core = exp(-d * d / (sz * sz)) * cellFade;
            float tw = 0.88 + 0.12 * sin(uTime * (0.9 + 1.8 * fract(h0 * 29.0)) + h0 * 70.0);
            float temp = fract(h0 * 17.3);
            vec3 tint = temp < 0.32 ? vec3(0.70, 0.84, 1.0)
                      : temp < 0.80 ? vec3(1.0, 0.98, 0.95)
                      : vec3(1.0, 0.78, 0.56);
            bg += tint * core * (0.42 + 0.58 * k) * tw * 1.24;
        }
        vec3 p1 = exitDir * 185.0;
        vec3 c1 = floor(p1);
        float h1 = hash13(c1 + 19.3);
        if (h1 > 0.992) {
            vec3 sd = normalize(c1 + 0.35 + 0.30 * hash33(c1));
            float d = length(exitDir - sd) * 185.0;
            float cellFade = smoothstep(0.48, 0.22, length(fract(p1) - 0.5));
            float core = exp(-d * d / 0.0085) * cellFade;
            bg += vec3(0.84, 0.90, 1.0) * core * 0.44;
        }
    }

    // Subtle cinema lens scatter + horizontal anamorphic streak from the Doppler-bright approaching wing
    vec3 bloom = vec3(0.0);
    if (fwd > 0.08) {
        vec2 bp = vec2(dot(dir, rx), dot(dir, ry)) / max(0.30, fwd);
        float br = length(bp);
        bloom += vec3(1.0, 0.46, 0.16) * exp(-br * 4.5) * 0.21 * (captured ? 0.06 : 1.0);
        // Slightly offset flare peak toward the approaching left side
        vec2 leftPeak = bp - vec2(-0.14, 0.0);
        bloom += vec3(1.0, 0.72, 0.40) * exp(-abs(leftPeak.y) * 38.0) * exp(-abs(leftPeak.x) * 2.8) * 0.12;
        bloom += vec3(0.68, 0.80, 1.0) * exp(-abs(bp.y) * 54.0) * exp(-abs(bp.x) * 3.8) * 0.04;
    }

    vec3 col = bg * transmittance + accCol + bloom;
    col = mix(vec3(0.010, 0.011, 0.019), col, smoothstep(-0.03, 0.14, dir.y));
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

    // Photographic totality gradient: smoldering ember horizon -> smoked maroon -> obsidian zenith
    vec3 horizonCol = vec3(0.36, 0.036, 0.028);
    vec3 midCol = vec3(0.085, 0.010, 0.018);
    vec3 zenithCol = vec3(0.011, 0.003, 0.009);
    vec3 col = mix(horizonCol, midCol, smoothstep(0.0, 0.28, elev));
    col = mix(col, zenithCol, smoothstep(0.24, 0.76, elev));
    col += starField(dir, 1.15, 0.68 * smoothstep(0.16, 0.64, elev));

    // Faint warm ember dust band along horizon
    float ashBand = exp(-max(0.0, elev) * 9.0) * (0.45 + 0.55 * fbm2(vec2(dir.x * 3.8 + uTime * 0.035, dir.z * 2.2)));
    col += vec3(0.42, 0.055, 0.025) * ashBand * 0.42;

    vec3 right = normalize(cross(vec3(0.0, 1.0, 0.0), sunDir));
    vec3 up = cross(sunDir, right);
    float fwd = dot(dir, sunDir);
    if (fwd > 0.05) {
        vec2 p = vec2(dot(dir, right), dot(dir, up)) / max(0.28, fwd);
        float r = length(p);
        float ang = atan(p.y, p.x);
        float baseR = 0.130;
        // Subtle real lunar-limb mountain relief for authentic Baily's beads edge
        float limbNoise = (vnoise2(vec2(ang * 14.0, 3.1)) - 0.5) * 0.0022
                        + (vnoise2(vec2(ang * 32.0, 8.7)) - 0.5) * 0.0010;
        float moonR = baseR + limbNoise;
        float dr = max(0.0, r - moonR);

        // Deep atmospheric crimson scattering halo (rich, controlled, zero blowout)
        col += vec3(0.84, 0.075, 0.028) * exp(-r * 5.0) * 0.50;
        col += vec3(0.42, 0.025, 0.018) * exp(-r * 2.3) * 0.24;

        // Asymmetric helmet streamers + curved magnetic polar plumes (real eclipse photography)
        vec2 pTilt = vec2(p.x * 0.94 - p.y * 0.34, p.x * 0.34 + p.y * 0.94);
        float tAng = atan(pTilt.y, pTilt.x);
        float eqBias = pow(abs(cos(tAng)), 1.75);
        float polarBrush = ridged2(vec2(tAng * 10.0 + uTime * 0.03, r * 6.5 - uTime * 0.10)) * (1.0 - eqBias);
        float streamerN = ridged2(vec2(tAng * 4.2 - uTime * 0.04, r * 5.2 - uTime * 0.18));
        float fineFil = fbm2(vec2(tAng * 16.0 + streamerN * 1.4, r * 11.0 - uTime * 0.22));
        float streamerFalloff = exp(-dr * mix(16.0, 6.2, eqBias)) * (0.28 + 0.95 * streamerN * (0.55 + 0.45 * fineFil));
        float brushFalloff = exp(-dr * 15.0) * polarBrush * 0.55;
        vec3 streamerTint = mix(vec3(0.82, 0.07, 0.025), vec3(1.0, 0.46, 0.14), exp(-dr * 26.0));
        col += streamerTint * (streamerFalloff + brushFalloff) * 1.24;

        // Fiery chromospheric prominences / solar loops hugging the lunar limb
        float promMask = pow(max(0.0, vnoise2(vec2(ang * 8.5 + 1.3, uTime * 0.16))), 2.6);
        float prom = exp(-dr * 52.0) * promMask * 1.85;
        col += vec3(1.0, 0.26, 0.08) * prom;

        // Diamond-ring optical burst on upper-left rim + delicate 6-point diffraction flare
        vec2 dPos = p - vec2(-baseR * 0.70, baseR * 0.71);
        float dLen = length(dPos);
        float diamond = exp(-dot(dPos, dPos) * 720.0);
        float spikeA = exp(-abs(dPos.y) * 210.0) * exp(-abs(dPos.x) * 8.5);
        float spikeB = exp(-abs(dPos.x * 0.5 + dPos.y * 0.866) * 220.0) * exp(-dLen * 9.5);
        float spikeC = exp(-abs(dPos.x * 0.5 - dPos.y * 0.866) * 220.0) * exp(-dLen * 9.5);
        col += vec3(1.0, 0.78, 0.46) * diamond * 3.5;
        col += vec3(1.0, 0.46, 0.20) * (spikeA + spikeB * 0.65 + spikeC * 0.65) * 0.52;

        // Razor chromosphere rim + faint crimson earthshine silhouette inside occluded disc
        float rim = exp(-pow((r - moonR) * 115.0, 2.0));
        float occ = smoothstep(moonR * 0.965, moonR * 1.004, r);
        vec3 moonDark = vec3(0.018, 0.0025, 0.004) * smoothstep(0.02, moonR, r) * (0.45 + 0.55 * vnoise2(p * 24.0));
        col = mix(moonDark, col, occ) + vec3(1.0, 0.30, 0.085) * rim * 2.55;
    }

    // Volumetric dark ash storm decks rim-lit molten crimson from below (Clouds 2.0)
    vec4 ashCl = evalVolClouds(dir, sunDir, vec2(uTime * 0.018, uTime * 0.006), 1.38, 0.56,
                               vec3(0.020, 0.004, 0.007),
                               vec3(0.46, 0.065, 0.032),
                               vec3(1.0, 0.32, 0.10),
                               0.40, 0.86, 0.82);
    float eclipseClear = 1.0 - smoothstep(0.968, 0.992, sunDot) * 0.86;
    col = mix(col, ashCl.rgb, ashCl.a * eclipseClear);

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
    // JWST Cassiopeia A / Crab / Veil remnant astrophotography: multi-shell shock filaments,
    // clumpy ejecta knots, helical bipolar pulsar jets & authentic 6-spike diffraction core
    vec3 col = vec3(0.004, 0.0045, 0.014);
    col += starField(dir, 1.65, 1.22);

    vec3 snDir = normalize(vec3(0.0, 0.34, -0.94));
    vec3 right = normalize(cross(vec3(0.0, 1.0, 0.0), snDir));
    vec3 up = cross(snDir, right);
    float fwd = dot(dir, snDir);
    if (fwd > 0.05) {
        vec2 p = vec2(dot(dir, right), dot(dir, up)) / max(0.32, fwd);
        float r = length(p);
        float ang = atan(p.y, p.x);

        // Domain-warped organic shock radius (non-circular exploding remnant like Cas A)
        float radiusWarp = (fbm2(vec2(cos(ang) * 1.8, sin(ang) * 1.8) + 2.3) - 0.5) * 0.085;
        float rw = r + radiusWarp;

        // Multi-scale lacy plasma filaments & dense clumpy ejecta knots
        vec2 flow = vec2(fbm2(p * 4.2 + vec2(uTime * 0.025, -uTime * 0.018)),
                         fbm2(p * 4.2 - vec2(uTime * 0.018, uTime * 0.022) + 5.7)) - 0.5;
        vec2 pw = p + flow * 0.08;
        float webOuter = ridged2(vec2(ang * 5.2 + rw * 3.8, rw * 8.2 - uTime * 0.075));
        float webFine  = ridged2(pw * 10.5 + vec2(uTime * 0.035, -uTime * 0.028));
        float knots    = pow(max(0.0, fbm2(pw * 14.0 + 3.4)), 2.2);

        // Outer O-III ionized teal/cyan shock front bow wave
        float bowRim   = exp(-pow((rw - 0.34) * 11.5, 2.0));
        float outerEnv = exp(-pow((rw - 0.285) * 5.2, 2.0));
        // Mid H-alpha / S-II tangled coral-crimson & magenta ejecta shell
        float innerEnv = exp(-pow((rw - 0.165) * 7.8, 2.0));

        vec3 oiiiShock = mix(vec3(0.05, 0.58, 0.88), vec3(0.24, 0.94, 0.98), smoothstep(0.30, 0.86, webFine));
        vec3 haShell   = mix(vec3(0.84, 0.14, 0.44), vec3(1.0, 0.46, 0.16), smoothstep(0.28, 0.78, webOuter));
        vec3 synchCol  = mix(vec3(0.14, 0.24, 0.62), vec3(0.32, 0.09, 0.44), smoothstep(-0.2, 0.2, p.y));

        // Subtle synchrotron interior cavity glow carved by dark dusty pillars
        float dustCarve = smoothstep(0.46, 0.80, fbm2(pw * 7.5 + 1.9));
        col += synchCol * exp(-rw * 3.6) * (0.30 + 0.32 * (1.0 - dustCarve));
        col += oiiiShock * (outerEnv * pow(webOuter, 1.55) * 0.82 + bowRim * pow(webFine, 1.35) * 0.58);
        col += haShell * (innerEnv * pow(webFine, 1.45) * 0.80 + outerEnv * knots * 0.65);

        // Bright shock-front bow knots glowing at the rim
        col += vec3(1.0, 0.84, 0.64) * bowRim * smoothstep(0.28, 0.72, knots) * 0.55;

        // Relativistic twisted helical bipolar pulsar jets with Doppler-asymmetric traveling knots
        vec2 jp = vec2(p.x * 0.84 - p.y * 0.54, p.x * 0.54 + p.y * 0.84);
        float wobble = sin(jp.y * 18.0 - uTime * 2.2) * 0.008 * clamp(abs(jp.y) * 3.5, 0.0, 1.0);
        float jetWidth = 0.011 + abs(jp.y) * 0.048;
        float jetEnv = exp(-pow((jp.x - wobble) / jetWidth, 2.0)) * exp(-abs(jp.y) * 3.4);
        float knotWave = pow(0.5 + 0.5 * sin(abs(jp.y) * 28.0 - uTime * 4.0 + vnoise2(jp * 12.0) * 1.8), 2.0);
        float dopplerJet = jp.y >= 0.0 ? 1.15 : 0.72; // approaching upper jet glows brighter
        col += mix(vec3(0.32, 0.66, 1.0), vec3(0.76, 0.94, 1.0), knotWave) * jetEnv * (0.45 + 0.75 * knotWave) * dopplerJet * 0.92;

        // Crisp neutron star pulsar core + authentic JWST 6-point hexagonal diffraction spikes
        float core = exp(-r * 44.0);
        float h1 = exp(-abs(p.y) * 175.0) * exp(-abs(p.x) * 5.2);
        float h2 = exp(-abs(p.x * 0.866 + p.y * 0.5) * 175.0) * exp(-r * 5.8);
        float h3 = exp(-abs(p.x * 0.866 - p.y * 0.5) * 175.0) * exp(-r * 5.8);
        float hSoft = exp(-abs(p.x) * 220.0) * exp(-r * 9.5) * 0.35;
        vec3 spikeTint = mix(vec3(0.95, 0.98, 1.0), vec3(0.46, 0.82, 1.0), smoothstep(0.04, 0.24, r));
        col += vec3(0.98, 0.99, 1.0) * core * 2.1 + spikeTint * (h1 + h2 + h3 + hSoft) * 0.44;
    }

    col = mix(vec3(0.018, 0.015, 0.040), col, smoothstep(-0.02, 0.14, dir.y));
    return aces(col * 1.05);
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

// ------------------------------------------------------------------ 12: Deep Space (Bortle-1 Astrophotography)
vec3 renderDeepSpace(vec3 dir) {
    vec3 col = vec3(0.0025, 0.0035, 0.011);
    // Crisp multi-temperature 3-layer astronomical starfield
    col += starField(dir, 1.95, 1.38);

    // Subtle atmospheric horizon scintillation sparkle band
    float lowBand = exp(-max(0.0, dir.y) * 14.0) * smoothstep(-0.02, 0.06, dir.y);

    // Diagonal Milky Way galactic plane rising cleanly across the forward (-Z) sky
    vec3 mwN = normalize(vec3(-0.72, 0.66, 0.20));
    float planeDist = dot(dir, mwN);
    float wideBand = exp(-planeDist * planeDist * 8.2);
    float tightBand = exp(-planeDist * planeDist * 30.0);
    if (wideBand > 0.004) {
        vec3 p = dir * 3.5 + vec3(0.0, 0.0, uTime * 0.0018);
        float c1 = fbm3(p);
        float c2 = fbm3(p * 2.6 + vec3(2.9, -1.7, 4.1));
        float c3 = fbm3(p * 5.2 + vec3(-1.3, 3.2, 1.7));
        float fineCloud = fbm3(p * 9.5 + vec3(4.2, -2.8, 1.1));

        vec3 coreDir = normalize(vec3(-0.10, 0.26, -0.96));
        float coreGlow = pow(max(0.0, dot(dir, coreDir)), 4.6);

        vec3 outerIndigo = vec3(0.075, 0.13, 0.34);
        vec3 silverBlue  = vec3(0.28, 0.37, 0.58);
        vec3 goldBulge   = vec3(1.0, 0.78, 0.50);
        vec3 mwCol = mix(outerIndigo, silverBlue, smoothstep(0.26, 0.76, c1 * 0.58 + c2 * 0.42));
        mwCol = mix(mwCol, goldBulge, clamp(coreGlow * (0.50 + 0.50 * c2), 0.0, 0.92));

        // Realistic H-II emission knots & subtle glowing star-cloud clumps
        float hii = smoothstep(0.60, 0.82, c3) * smoothstep(0.32, 0.74, c1) * tightBand;
        float clumps = smoothstep(0.45, 0.86, fineCloud) * wideBand;
        col += mwCol * wideBand * (0.24 + 0.84 * c1 + 0.22 * clumps) * 0.70;
        col += vec3(0.98, 0.76, 0.50) * coreGlow * tightBand * (0.45 + 0.55 * c2) * 0.56;
        col += vec3(0.64, 0.24, 0.42) * hii * 0.48;

        // Great Rift dark molecular dust lanes with translucent warm-brown dust edges
        float dustField = fbm3(dir * 5.4 + vec3(1.1, 3.7, 0.4));
        float dust = smoothstep(0.42, 0.74, dustField) * tightBand;
        float dustEdge = smoothstep(0.36, 0.48, dustField) * (1.0 - smoothstep(0.48, 0.62, dustField)) * tightBand;
        col += vec3(0.24, 0.14, 0.09) * dustEdge * 0.28;
        col *= 1.0 - 0.78 * dust;
    }

    // Distant faint spiral galaxy (Andromeda-inspired) tucked quietly off-axis
    vec3 galDir = normalize(vec3(0.46, 0.44, -0.77));
    vec3 gRight = normalize(cross(vec3(0.0, 1.0, 0.0), galDir));
    vec3 gUp = cross(galDir, gRight);
    float gFwd = dot(dir, galDir);
    if (gFwd > 0.25) {
        vec2 gp = vec2(dot(dir, gRight), dot(dir, gUp)) / max(0.35, gFwd);
        vec2 gr = vec2(gp.x * 0.82 + gp.y * 0.57, (-gp.x * 0.57 + gp.y * 0.82) * 2.8);
        float gd = length(gr);
        if (gd < 0.26) {
            float gAng = atan(gr.y, gr.x);
            float arm = 0.55 + 0.45 * sin(gAng * 2.0 - gd * 38.0 + fbm2(gr * 18.0) * 2.4);
            float gDisc = exp(-gd * 18.0) * arm;
            float gCore = exp(-gd * 42.0);
            col += vec3(0.38, 0.52, 0.82) * gDisc * 0.34 + vec3(1.0, 0.86, 0.64) * gCore * 0.65;
        }
    }

    // Occasional faint high-altitude ionized meteor streak
    float mCycle = uTime * 0.14;
    float mId = floor(mCycle);
    float mAge = fract(mCycle) * 7.1;
    if (mAge < 0.75) {
        vec3 rM = hash33(vec3(mId, 3.1, 11.7));
        vec3 mStart = normalize(vec3((rM.x - 0.5) * 1.4, 0.38 + 0.45 * rM.y, -0.92 + (rM.z - 0.5) * 0.6));
        vec3 mDir = normalize(vec3(0.65, -0.45, 0.12));
        float prog = mAge / 0.75;
        vec3 head = normalize(mStart + mDir * (0.34 * prog));
        vec3 tail = normalize(mStart + mDir * (0.34 * max(0.0, prog - 0.18)));
        vec3 seg = head - tail;
        float q = clamp(dot(dir - tail, seg) / max(dot(seg, seg), 1e-6), 0.0, 1.0);
        float md = length(dir - (tail + seg * q));
        float mAlpha = smoothstep(0.0022, 0.0, md) * q * q * sin(prog * 3.14159);
        col += mix(vec3(0.35, 0.95, 0.72), vec3(1.0, 0.98, 0.95), q) * mAlpha * 1.45;
    }

    // Authentic subtle green-teal atmospheric oxygen airglow hugging the horizon
    col += vec3(0.018, 0.044, 0.048) * lowBand * 0.68;
    col += vec3(0.012, 0.022, 0.050) * exp(-max(0.0, dir.y) * 9.0) * 0.42;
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

// ------------------------------------------------------------------ 15: Synthwave Sunset (Atmospheric Realism)
vec3 renderSynthwave(vec3 dir) {
    float up = clamp(dir.y, 0.0, 1.0);
    vec3 sunDir = normalize(vec3(0.0, 0.155, -0.988));
    float sunDot = max(0.0001, dot(dir, sunDir));
    float sunAz = pow(max(0.0001, dot(normalize(vec3(dir.x, 0.0, dir.z)),
                                      normalize(vec3(sunDir.x, 0.0, sunDir.z)))), 2.4);

    // Real Rayleigh-to-neon twilight curve
    vec3 horCol = mix(vec3(0.54, 0.16, 0.48), vec3(1.0, 0.28, 0.56), sunAz);
    vec3 midCol = vec3(0.20, 0.055, 0.36);
    vec3 zenithCol = vec3(0.022, 0.012, 0.105);
    vec3 col = mix(horCol, midCol, smoothstep(0.0, 0.32, up));
    col = mix(col, zenithCol, smoothstep(0.26, 0.80, up));
    if (up > 0.16) {
        col += starField(dir, 1.25, 1.05) * smoothstep(0.16, 0.50, up);
    }

    // Cloud-occluded crepuscular violet-gold rays fanning across twilight haze
    float cRay = cloudPlane(normalize(mix(dir, sunDir, 0.45)), 1.18, vec2(uTime * 0.014, 0.0), 0.56);
    float rayGap = 1.0 - smoothstep(0.22, 0.80, cRay);
    col += vec3(1.0, 0.46, 0.62) * rayGap * pow(sunDot, 5.0) * smoothstep(-0.02, 0.18, up) * 0.38;

    vec3 right = normalize(cross(vec3(0.0, 1.0, 0.0), sunDir));
    vec3 upA = cross(sunDir, right);
    float fwd = dot(dir, sunDir);
    if (fwd > 0.05) {
        vec2 sp = vec2(dot(dir, right), dot(dir, upA)) / max(0.32, fwd);
        // Subtle heat-mirage shimmer across the lower slice edges
        float mirage = sin(sp.y * 85.0 + uTime * 2.2) * 0.0024 * smoothstep(0.04, -0.20, sp.y);
        vec2 spM = vec2(sp.x + mirage, sp.y);
        float sr = length(spM);
        float disc = smoothstep(0.215, 0.206, sr);
        float limb = sqrt(max(0.0, 1.0 - clamp(sr / 0.215, 0.0, 1.0)));
        float grad = clamp((sp.y + 0.21) / 0.42, 0.0, 1.0);
        // Classic outrun horizontal slice cutouts on lower half of sun
        float stripes = 1.0;
        if (sp.y < 0.05) {
            float wave = fract((sp.y + 0.22) * 26.0);
            float cut = mix(0.62, 0.10, clamp((sp.y + 0.21) / 0.26, 0.0, 1.0));
            stripes = smoothstep(cut, cut + 0.07, wave);
        }
        vec3 sunCol = mix(vec3(1.0, 0.16, 0.56), vec3(1.0, 0.94, 0.38), grad) * (0.76 + 0.34 * limb);
        col = mix(col, sunCol * 1.42, disc * stripes);
        col += vec3(1.0, 0.22, 0.62) * exp(-sr * 4.2) * 0.50;
        col += vec3(1.0, 0.72, 0.26) * exp(-sr * 8.5) * 0.24;
        // Subtle anamorphic horizon lens flare
        col += vec3(1.0, 0.34, 0.68) * exp(-abs(sp.y) * 32.0) * exp(-abs(sp.x) * 2.4) * 0.22;
    }

    // Volumetric rim-lit storm clouds (Clouds 2.0) backlit by magenta & cyan twilight scatter
    float lr = smoothstep(-0.65, 0.65, dir.x);
    vec3 rimTint = mix(vec3(0.14, 0.88, 1.0), vec3(1.0, 0.20, 0.68), lr);
    vec4 cl = evalVolClouds(dir, sunDir, vec2(uTime * 0.018, 0.004 * uTime), 1.26, 0.58,
                            vec3(0.045, 0.020, 0.115),
                            mix(vec3(0.28, 0.09, 0.30), rimTint, 0.58 * exp(-max(0.0, dir.y) * 3.8) + 0.22),
                            mix(rimTint, vec3(1.0, 0.82, 0.48), pow(sunDot, 2.5)),
                            0.44, 0.86, 0.84);
    float sunClear = 1.0 - smoothstep(0.968, 0.992, sunDot) * 0.78;
    col = mix(col, cl.rgb, cl.a * sunClear);

    // Atmospheric twilight horizon mist
    vec3 horGlow = mix(vec3(0.08, 0.82, 1.0), vec3(1.0, 0.22, 0.66), smoothstep(-0.5, 0.5, dir.x));
    col += horGlow * exp(-max(0.0, dir.y) * 10.5) * 0.52;
    return aces(col * 1.05);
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

// ------------------------------------------------------------------ 18: Cosmic Web (interlocking morphing 3D web)
// 3D animated Worley/Voronoi cellular membrane: returns vec4(f1, f2 - f1, tripleJunctionGlow, cellHash)
vec4 worleyWeb3(vec3 p, float t) {
    vec3 n = floor(p);
    vec3 f = fract(p);
    float f1 = 8.0;
    float f2 = 8.0;
    float f3 = 8.0;
    float bestHash = 0.0;
    for (int z = -1; z <= 1; z++) {
        for (int y = -1; y <= 1; y++) {
            for (int x = -1; x <= 1; x++) {
                vec3 g = vec3(float(x), float(y), float(z));
                vec3 rnd = hash33(n + g);
                vec3 orbit = 0.5 + 0.34 * sin(t * (0.45 + 0.55 * rnd) + 6.28318 * rnd.yzx);
                vec3 r = g + orbit - f;
                float d = sqrt(dot(r, r) + 1e-5);
                if (d < f1) {
                    f3 = f2;
                    f2 = f1;
                    f1 = d;
                    bestHash = rnd.x;
                } else if (d < f2) {
                    f3 = f2;
                    f2 = d;
                } else if (d < f3) {
                    f3 = d;
                }
            }
        }
    }
    float edge = f2 - f1;
    float junction = exp(-(edge * 11.5 + (f3 - f2) * 9.5));
    return vec4(f1, edge, junction, bestHash);
}

vec3 renderCosmicWeb(vec3 dir) {
    // Deep obsidian-indigo void with subtle twinkling stars behind breathing interlocking webs
    vec3 col = mix(vec3(0.012, 0.016, 0.032), vec3(0.004, 0.005, 0.014), smoothstep(-0.05, 0.65, dir.y));
    col += starField(dir, 0.95, 0.58 * smoothstep(-0.02, 0.25, dir.y));

    float t = uTime * 0.62;
    // Smooth spherical domain warp so filaments continuously flex, emerge & pass into one another
    vec3 wFlow = vec3(
        fbm3(dir * 2.3 + vec3(t * 0.09, -t * 0.06, 1.4)),
        fbm3(dir * 2.3 + vec3(-t * 0.07, t * 0.08, 4.9)),
        fbm3(dir * 2.3 + vec3(2.8, t * 0.05, -t * 0.09))
    ) - 0.5;
    float breathe = 0.5 + 0.5 * sin(t * 0.55);

    // Layer 1: deep inner gossamer web (smaller scale, counter-rotating drift)
    vec3 dInner = rotY(dir, -uTime * 0.016);
    vec4 web2 = worleyWeb3(dInner * 7.2 - wFlow * 0.85, t * 0.88 + 3.1);
    float strand2 = exp(-web2.y * 24.0);
    float halo2 = exp(-web2.y * 7.5);
    float pulse2 = 0.45 + 0.55 * sin(web2.x * 16.0 - t * 2.6 + web2.w * 20.0);
    vec3 tint2 = mix(vec3(0.24, 0.48, 0.82), vec3(0.62, 0.42, 0.88), web2.w);
    col += tint2 * (strand2 * (0.45 + 0.55 * pulse2) * 0.52 + halo2 * 0.10);
    col += vec3(0.76, 0.88, 1.0) * web2.z * (0.45 + 0.55 * pulse2) * 0.58;

    // Layer 2: hero foreground luminous web (strands pinch, fuse into bright hubs, split & re-merge!)
    vec3 dHero = rotY(dir, uTime * 0.012);
    float warpAmt = 0.52 + 0.28 * breathe;
    vec4 web1 = worleyWeb3(dHero * 3.9 + wFlow * warpAmt, t);
    float strandCore = exp(-web1.y * 34.0);
    float strandSilk = exp(-web1.y * 12.0);
    float membrane   = exp(-web1.y * 3.6) * smoothstep(0.18, 0.72, fbm3(dHero * 5.0 + wFlow * 1.4));
    float travel = pow(0.5 + 0.5 * sin(web1.x * 14.0 - t * 3.4 + web1.w * 18.0), 2.0);
    float mergeGlow = web1.z * (0.65 + 0.65 * travel);

    // Subtle pearlescent silver-cyan filament palette with warm-violet junction iridescence
    vec3 rimHue = mix(vec3(0.32, 0.74, 1.0), vec3(0.78, 0.56, 1.0), 0.5 + 0.5 * sin(web1.w * 6.283 + uTime * 0.22));
    vec3 heroWhite = vec3(0.96, 0.98, 1.0);

    // Interpenetration glint where foreground and inner webs cross paths
    float crossSpark = smoothstep(0.28, 0.85, strandSilk * (strand2 + web2.z));
    col += rimHue * (membrane * 0.22 + strandSilk * (0.34 + 0.36 * travel));
    col += heroWhite * (strandCore * (0.95 + 0.65 * travel) + mergeGlow * 1.35 + crossSpark * 1.15);

    // Soft cool abyssal horizon veil
    col = mix(vec3(0.012, 0.018, 0.036), col, smoothstep(-0.04, 0.14, dir.y));
    return aces(col * 1.08);
}

// ------------------------------------------------------------------ 19: Radiant White (luminous dynamic pearlescent white)
vec3 renderRadiantWhite(vec3 dir) {
    float up = clamp(dir.y, 0.0, 1.0);
    // Gently breathing solar radiance overhead
    float driftX = sin(uTime * 0.09) * 0.24 + 0.08;
    float driftY = 0.42 + sin(uTime * 0.12) * 0.05;
    vec3 sunDir = normalize(vec3(driftX, driftY, -0.90));
    float sd = max(0.0, dot(dir, sunDir));
    float ang = acos(clamp(sd, -1.0, 1.0));

    // Luminous airy pearl-white sky curve (bright everywhere, sculpted depth — NEVER flat #FFFFFF)
    vec3 horizonCol = vec3(1.16, 1.13, 1.08);
    vec3 midCol     = vec3(0.94, 0.96, 1.01);
    vec3 zenithCol  = vec3(0.70, 0.80, 0.95);
    vec3 col = mix(horizonCol, midCol, smoothstep(0.0, 0.34, up));
    col = mix(col, zenithCol, smoothstep(0.30, 0.92, up));

    // Flowing mother-of-pearl silk light waves gliding dynamically across the bright dome
    vec2 skyUv = dir.xz / (max(0.08, dir.y) + 0.28);
    vec2 flow1 = vec2(uTime * 0.036, -uTime * 0.022);
    vec2 flow2 = vec2(-uTime * 0.028, uTime * 0.030);
    float warp = fbm2(skyUv * 0.95 + flow1);
    float silk1 = ridged2(skyUv * 1.35 + vec2(warp * 0.9, -warp * 0.6) + flow2);
    float silk2 = fbm2(skyUv * 2.15 - flow1 * 1.3 + vec2(silk1 * 0.55));
    float ribbon = smoothstep(0.28, 0.88, silk1 * 0.64 + silk2 * 0.36) * smoothstep(0.02, 0.28, up);
    // Subtle pearlescent iridescence shifting between warm champagne pearl, diamond-white & ice-lilac
    float iri = 0.5 + 0.5 * sin(warp * 5.2 + dir.x * 2.6 + uTime * 0.26);
    vec3 pearlTint = mix(vec3(1.16, 1.10, 1.02), vec3(0.96, 1.04, 1.18), iri);
    col = mix(col, pearlTint * 1.08, ribbon * 0.42);

    // Dynamic sweeping crepuscular light shafts through moving bright haze
    float rayMask = 0.55 + 0.45 * sin(atan(dir.x - sunDir.x, dir.y + 0.18) * 11.0 + uTime * 0.28 + warp * 2.2);
    col += vec3(1.24, 1.22, 1.16) * pow(sd, 5.5) * rayMask * smoothstep(-0.02, 0.18, up) * 0.34;

    // Bright soft solar glow + ultra-delicate opalescent 22-degree ice-pearl halo
    col += vec3(1.32, 1.29, 1.22) * exp(-pow(ang * 3.0, 2.0)) * 0.46;
    col += vec3(1.45, 1.44, 1.40) * smoothstep(0.9965, 0.9994, sd) * 1.15;
    float halo = exp(-pow((ang - 0.384) / 0.036, 2.0));
    vec3 haloCol = mix(vec3(1.14, 0.98, 0.94), vec3(0.92, 1.06, 1.20), smoothstep(0.355, 0.415, ang));
    col += haloCol * halo * 0.22;

    // Volumetric sculpted bright white Clouds 2.0 (crisp sunlit alabaster crests, cool silver undersides)
    vec4 cl = evalVolClouds(dir, sunDir, vec2(uTime * 0.026, -uTime * 0.012), 1.06, 0.56,
                            vec3(0.66, 0.73, 0.85),
                            vec3(1.18, 1.17, 1.15),
                            vec3(1.34, 1.32, 1.26),
                            0.62, 0.82, 0.84);
    col = mix(col, cl.rgb, cl.a);

    // Subtle shimmering sunlit diamond-dust glints drifting slowly overhead
    vec3 sp = dir * 92.0 + vec3(uTime * 0.18, -uTime * 0.09, uTime * 0.12);
    vec3 sc = floor(sp);
    float sh = hash13(sc + 7.3);
    if (sh > 0.988) {
        vec3 dVec = fract(sp) - (0.3 + 0.4 * hash33(sc));
        float glint = exp(-dot(dVec, dVec) * 42.0);
        float tw = pow(0.5 + 0.5 * sin(uTime * (1.8 + 2.8 * fract(sh * 19.0)) + sh * 80.0), 3.0);
        col += vec3(1.35, 1.34, 1.30) * glint * tw * smoothstep(0.06, 0.30, up) * 0.65;
    }

    // Tone-mapped bright & crisp (never clips dead flat white, keeps lively luminance depth!)
    vec3 mapped = aces(col * 1.12);
    // Gentle lift toward clean luminous pearl so shadowed cloud folds stay airy rather than muddy
    mapped = mix(mapped, pow(max(vec3(0.0), mapped), vec3(0.86)), 0.35);
    return clamp(mapped, 0.0, 1.0);
}


// ------------------------------------------------------------------ Unified Realistic Sky (mode 20)
// ONE dome driven purely by the clock (uDayPhase) + weather (uCloudCover): the sun arcs dawn->noon->
// sunset, colours keyframe night/dawn/day/dusk, stars & moon own the night, sculpted clouds are lit
// by the same sun, and uSunDir (from Ambience) keeps fog scatter, snow glints & screen glare aligned.
vec3 renderRealisticSky(vec3 dir) {
    vec3 sdir = normalize(uSunDir);
    float e = sdir.y;
    float dayK = smoothstep(-0.10, 0.28, e);
    float duskK = exp(-pow(e / 0.20, 2.0));
    float nightK = 1.0 - smoothstep(-0.22, 0.02, e);
    vec2 dirAz = normalize(dir.xz + vec2(1e-5, 0.0));
    vec2 sunAz = normalize(sdir.xz + vec2(1e-5, 0.0));
    float azSun = pow(max(dot(dirAz, sunAz), 0.0), 2.0);
    float cloud = clamp(uCloudCover, 0.0, 1.0);

    vec3 zen = mix(vec3(0.008, 0.016, 0.045), vec3(0.13, 0.32, 0.72), dayK);
    vec3 hor = mix(vec3(0.035, 0.060, 0.110), vec3(0.62, 0.76, 0.92), dayK);
    vec3 duskHor = mix(vec3(0.42, 0.24, 0.38), vec3(1.05, 0.42, 0.16), azSun);
    hor = mix(hor, duskHor, duskK * 0.85);
    zen = mix(zen, vec3(0.26, 0.20, 0.42), duskK * 0.30);
    vec3 col = mix(hor, zen, pow(clamp(dir.y, 0.0, 1.0), 0.55));
    col = mix(col, hor * vec3(0.82, 0.88, 1.0), smoothstep(0.02, -0.08, dir.y));

    // Night: stars + faint Milky Way band, erased by cloud cover
    float nightStarK = nightK * (1.0 - cloud * 0.92) * smoothstep(0.0, 0.25, dir.y);
    col += starField(dir, 1.0, 1.15) * nightStarK;
    float mw = exp(-pow(dot(dir, normalize(vec3(0.45, 0.75, 0.35))), 2.0) * 10.0);
    col += vec3(0.55, 0.65, 0.85) * mw * nightStarK * (0.25 + 0.35 * fbm3(dir * 3.0)) * 0.35;

    // Sun disc + halo + glare (dims & reddens through cloud / near the horizon)
    float sd = max(dot(dir, sdir), 0.0);
    vec3 sunCol = mix(vec3(1.0, 0.55, 0.30), vec3(1.0, 0.92, 0.78), clamp(e * 2.2 + 0.35, 0.0, 1.0));
    float sunGate = smoothstep(-0.05, 0.02, e);
    float disc = smoothstep(0.9993, 0.99975, sd);
    float halo = pow(sd, 350.0) * 1.2 + pow(sd, 24.0) * 0.30 + pow(sd, 4.0) * 0.10;
    col += sunCol * (disc * 1.6 * (1.0 - cloud * 0.80)
            + halo * (0.35 + 0.65 * clamp(uGlareStrength, 0.0, 2.0)) * (1.0 - cloud * 0.55)) * sunGate;

    // Moon opposite the sun: bright disc with soft halo, faded by cloud
    vec3 moonDir = normalize(-sdir);
    float md = max(dot(dir, moonDir), 0.0);
    float moonDisc = smoothstep(0.9990, 0.9996, md);
    float moonPhase = 0.55 + 0.45 * clamp(dot(dirAz, sunAz) * 0.5 + 0.5, 0.0, 1.0);
    col += vec3(0.82, 0.88, 1.0) * moonDisc * nightK * (1.0 - cloud * 0.90) * (0.5 + 0.5 * moonPhase) * 1.1;
    col += vec3(0.82, 0.88, 1.0) * pow(md, 180.0) * 0.18 * nightK * (1.0 - cloud * 0.70);

    // Sculpted volumetric clouds lit by the same sun (dusk decks burn toward the sun azimuth)
    vec3 cloudShadow = mix(vec3(0.10, 0.13, 0.22), vec3(0.62, 0.70, 0.82), dayK);
    cloudShadow = mix(cloudShadow, vec3(0.36, 0.24, 0.30), duskK * 0.55);
    vec3 cloudLit = mix(vec3(0.30, 0.36, 0.50), vec3(1.02, 1.00, 0.98), dayK);
    cloudLit = mix(cloudLit, vec3(1.05, 0.55, 0.32), clamp(duskK * azSun * 0.9 + duskK * 0.25, 0.0, 1.0));
    vec3 cloudRim = mix(vec3(0.45, 0.55, 0.80), vec3(1.0, 0.85, 0.62), dayK);
    cloudRim = mix(cloudRim, vec3(1.1, 0.5, 0.25), duskK * 0.8);
    float coverage = clamp(0.34 + cloud * 0.62, 0.0, 0.95);
    vec4 cl = evalVolClouds(dir, sdir, vec2(uTime * 0.014, uTime * 0.005), 1.15, coverage,
                            cloudShadow, cloudLit, cloudRim, 0.35, 0.9, 0.96);
    cl.a *= mix(0.45, 1.0, clamp(dayK + duskK * 0.7, 0.0, 1.0));
    col = mix(col, cl.rgb, clamp(cl.a, 0.0, 1.0));

    // Horizon haze melts into the active fog colour; last warm forward-scatter kiss at dusk
    float haze = exp(-max(dir.y, 0.0) * 5.5);
    col = mix(col, uFogColor, haze * 0.38 * (1.0 - cloud * 0.3));
    col += sunCol * pow(sd, 8.0) * 0.10 * duskK * (0.4 + 0.6 * clamp(uGlareStrength, 0.0, 2.0));
    col += vec3(0.55, 0.70, 1.0) * uFlash * 0.30;
    return clamp(aces(col * 1.05), 0.0, 1.0);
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
    else if (uMode == 17) col = renderEmeraldMist(dir);
    else if (uMode == 18) col = renderCosmicWeb(dir);
    else if (uMode == 19) col = renderRadiantWhite(dir);
    else                  col = renderRealisticSky(dir);

    if (any(isnan(col)) || any(isinf(col))) {
        col = uFogColor;
    }
    if (uFlash > 0.001 && uMode != 1 && uMode != 11 && uMode != 18 && uMode != 19) {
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
                    : uMode == 17 ? vec3(0.24, 0.52, 0.48)
                    : uMode == 18 ? vec3(0.010, 0.016, 0.034)
                    :               vec3(0.91, 0.92, 0.94);

    if (uMode == 20) {
        // Realistic dome melts into the live fog colour at the horizon (no mismatched vanilla seam)
        float _day20 = smoothstep(-0.08, 0.30, uSunDir.y);
        vec3 _hor20 = mix(vec3(0.03, 0.05, 0.09), vec3(0.62, 0.74, 0.88), _day20);
        naturalHor = mix(_hor20, uFogColor, 0.45);
    }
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
