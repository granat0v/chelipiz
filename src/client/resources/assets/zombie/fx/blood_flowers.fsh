#version 330 core

// Realistic Tokyo Ghoul Lycoris radiata shading (NaN-free):
// - Resting (vBloom=0): luminous porcelain-white petals & cool sky-blue-silver shadows (IMG_6045.jpeg)
// - Bloomed (vBloom=1): deep ruby throat, vivid scarlet-crimson petals & silky backlit edges
// - Transition bleeds smoothly upward through stem -> umbel core -> petal veins -> soaring stamens.

in vec3 vWorldPos;
in vec3 vNormal;
in float vPartType;
in float vAlong;
in float vAcross;
in float vBloom;
in float vHeight01;
in float vFlowerSeed;
in float vFogDist;
in float vBaseAo;

uniform vec3 uCamPos;
uniform vec3 uSunDir;
uniform float uDaylight;
uniform float uFlash;
uniform vec3 uFogColor;
uniform float uFogStart;
uniform float uFogEnd;

out vec4 fragColor;

float hash12(vec2 p) {
    vec3 p3 = fract(vec3(p.xyx) * 0.1031);
    p3 += dot(p3, p3.yzx + 33.33);
    return fract((p3.x + p3.y) * p3.z);
}

vec3 safeNorm(vec3 v, vec3 fb) {
    float l = length(v);
    return l > 0.00001 ? (v / l) : fb;
}

void main() {
    // TEMPORARY diagnostic coloring per partType to pinpoint missing petals/stamens
    if (vPartType > 8.5) { fragColor = vec4(1.0, 0.0, 1.0, 1.0); return; }
    if (vPartType < 0.5) { fragColor = vec4(0.1, 0.25, 1.0, 1.0); return; }
    if (vPartType < 1.5) { fragColor = vec4(0.0, 1.0, 0.0, 1.0); return; }
    if (vPartType < 2.5) { fragColor = vec4(0.0, 1.0, 1.0, 1.0); return; }
    if (vPartType < 3.5) { fragColor = vec4(1.0, 1.0, 0.0, 1.0); return; }
    if (vPartType < 4.5) { fragColor = vec4(1.0, 0.0, 0.8, 1.0); return; }
    fragColor = vec4(1.0, 0.5, 0.0, 1.0);
    return;
    vec3 viewDir = safeNorm(uCamPos - vWorldPos, vec3(0.0, 0.0, 1.0));
    vec3 N = safeNorm(vNormal, vec3(0.0, 1.0, 0.0));
    if (!gl_FrontFacing) N = -N;

    float lightLevel = clamp(uDaylight + uFlash * 0.65, 0.34, 1.08);
    float wrapNdl = clamp((dot(N, uSunDir) + 0.52) / 1.52, 0.0, 1.0);
    float skyFill = 0.5 + 0.5 * N.y;

    float veinWave = sin(vAlong * 19.0 + vAcross * 5.0 + vFlowerSeed * 18.0) * 0.04;
    float edgePos;
    if (vPartType > 4.5) {
        edgePos = 0.18 + vAlong * 0.22;
    } else if (vPartType < 0.5) {
        edgePos = 0.08 + vAlong * 0.30;
    } else if (vPartType < 2.5) {
        edgePos = 0.24 + vAlong * 0.44 + veinWave;
    } else if (vPartType < 3.5) {
        edgePos = 0.38 + vAlong * 0.34;
    } else {
        edgePos = 0.66;
    }
    float b = smoothstep(edgePos - 0.17, edgePos + 0.17, vBloom);

    vec3 baseCol;
    float specPow = 24.0;
    float specAmt = 0.08;
    float sssAmt = 0.26;

    if (vPartType > 4.5) {
        // Sculpted icy-blue-silver leaves (IMG_6045 left) -> dark wine-crimson when bloomed
        vec3 whiteLeaf = mix(vec3(0.62, 0.72, 0.84), vec3(0.86, 0.91, 0.97), vAlong);
        vec3 bloodLeaf = mix(vec3(0.30, 0.04, 0.07), vec3(0.58, 0.075, 0.11), vAlong);
        baseCol = mix(whiteLeaf, bloodLeaf, b);
        specPow = 16.0;
        specAmt = 0.05;
        sssAmt = 0.10;
    } else if (vPartType < 0.5) {
        // Slender stem: pale silver-blue-ivory -> rich deep wine-crimson
        vec3 whiteStem = mix(vec3(0.66, 0.75, 0.85), vec3(0.88, 0.92, 0.97), vAlong);
        vec3 bloodStem = mix(vec3(0.32, 0.025, 0.05), vec3(0.66, 0.055, 0.095), vAlong);
        baseCol = mix(whiteStem, bloodStem, b);
        specPow = 32.0;
        specAmt = 0.11;
        sssAmt = 0.06;
    } else if (vPartType < 2.5) {
        // Recurved ruffled petals: porcelain alabaster & sky-blue fold -> vivid Lycoris radiata crimson
        float midrib = 1.0 - smoothstep(0.0, 0.34, abs(vAcross));
        float fineVein = 0.94 + 0.06 * sin(vAcross * 18.0 + vAlong * 10.0);
        vec3 wShadow = vec3(0.70, 0.79, 0.90);
        vec3 wLit    = vec3(0.97, 0.985, 1.00);
        vec3 whitePet = mix(wShadow, wLit, 0.32 + 0.68 * vAlong) * fineVein;
        whitePet = mix(whitePet, vec3(1.0), midrib * 0.25);

        vec3 rCore = vec3(0.46, 0.025, 0.055);
        vec3 rMid  = vec3(0.85, 0.048, 0.105);
        vec3 rTip  = vec3(0.97, 0.135, 0.185);
        vec3 bloodPet = mix(rCore, rMid, smoothstep(0.0, 0.42, vAlong));
        bloodPet = mix(bloodPet, rTip, smoothstep(0.42, 0.98, vAlong));
        bloodPet *= fineVein;
        bloodPet = mix(bloodPet, vec3(0.62, 0.03, 0.065), midrib * 0.20 * (1.0 - vAlong));

        float tintShift = 0.94 + 0.12 * vFlowerSeed;
        baseCol = mix(whitePet, bloodPet * tintShift, b);
        specPow = 28.0;
        specAmt = 0.14;
        sssAmt = 0.46;
    } else if (vPartType < 3.5) {
        // Soaring whisker stamens
        vec3 whiteSt = mix(vec3(0.76, 0.84, 0.93), vec3(0.96, 0.98, 1.00), vAlong);
        vec3 bloodSt = mix(vec3(0.72, 0.04, 0.09), vec3(0.98, 0.18, 0.22), vAlong);
        baseCol = mix(whiteSt, bloodSt, b);
        specPow = 34.0;
        specAmt = 0.12;
        sssAmt = 0.40;
    } else {
        // Pollen anthers
        vec3 whiteAnt = vec3(0.90, 0.86, 0.72);
        vec3 bloodAnt = vec3(0.98, 0.64, 0.56);
        baseCol = mix(whiteAnt, bloodAnt, b);
        specPow = 18.0;
        specAmt = 0.06;
        sssAmt = 0.28;
    }

    vec3 skyTint = mix(vec3(0.80, 0.88, 0.98), vec3(0.96, 0.86, 0.88), b * 0.45);
    vec3 sunTint = vec3(1.00, 0.97, 0.94);
    vec3 lit = baseCol * (skyTint * (0.40 + 0.28 * skyFill) + sunTint * wrapNdl * 0.74) * lightLevel;

    // Backlit silky petal translucency
    float backRaw = max(0.0001, dot(viewDir, -uSunDir + N * 0.35));
    float backDot = pow(backRaw, 2.8);
    vec3 sssTint = mix(vec3(0.86, 0.93, 1.0), vec3(1.0, 0.24, 0.22), b);
    lit += sssTint * baseCol * backDot * sssAmt * lightLevel * 1.1;

    vec3 H = safeNorm(uSunDir + viewDir, uSunDir);
    float specRaw = max(0.0001, dot(N, H));
    float spec = pow(specRaw, specPow) * specAmt * lightLevel;
    lit += mix(vec3(0.96, 0.98, 1.0), vec3(1.0, 0.82, 0.82), b * 0.65) * spec;

    float ao = mix(0.58, 1.0, clamp(vBaseAo * (0.72 + 0.28 * vHeight01), 0.0, 1.0));
    lit *= ao;

    // Blend cleanly into misty porcelain horizon fog (never muddies red into grey close up)
    float fogT = smoothstep(uFogStart, uFogEnd, vFogDist);
    vec3 outCol = mix(lit, uFogColor, fogT * 0.72);
    outCol = outCol / (1.0 + outCol * 0.16);
    outCol += (hash12(gl_FragCoord.xy) - 0.5) * (0.8 / 255.0);

    fragColor = vec4(clamp(outCol, 0.0, 1.0), 1.0);
}
