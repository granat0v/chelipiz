#version 330 core

// Realistic Tokyo Ghoul Lycoris radiata shading:
// - Resting flowers (vBloom=0): cool silver-blue shadows & porcelain-ivory petals matching IMG_6045.jpeg
// - Bloomed flowers (vBloom=1): deep ruby-wine inner folds, vivid blood-crimson petals & silky
//   subsurface backlit edges with ZERO neon/plastic AI-slop saturation.
// - Transition pulses organically upward through stem -> crown -> ruffled petal margins -> anthers.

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

void main() {
    vec3 viewDir = normalize(uCamPos - vWorldPos);
    vec3 N = normalize(gl_FrontFacing ? vNormal : -vNormal);

    float lightLevel = clamp(uDaylight + uFlash * 0.65, 0.20, 1.04);
    float wrapNdl = clamp((dot(N, uSunDir) + 0.44) / 1.44, 0.0, 1.0);
    float skyFill = 0.5 + 0.5 * N.y;

    // Travelling crimson bleed from stem base -> umbel core -> petal tips -> anthers
    float veinWave = sin(vAlong * 19.0 + vAcross * 5.0 + vFlowerSeed * 18.0) * 0.04;
    float edgePos;
    if (vPartType > 4.5) {
        edgePos = 0.18 + vAlong * 0.22;         // basal leaves stain early
    } else if (vPartType < 0.5) {
        edgePos = 0.08 + vAlong * 0.30;         // stem flushes crimson upward
    } else if (vPartType < 2.5) {
        edgePos = 0.26 + vAlong * 0.46 + veinWave; // veins bleed outward to curled petal tips
    } else if (vPartType < 3.5) {
        edgePos = 0.42 + vAlong * 0.34;         // soaring stamens ignite next
    } else {
        edgePos = 0.72;                         // pollen anthers glow last
    }
    float b = smoothstep(edgePos - 0.17, edgePos + 0.17, vBloom);

    vec3 baseCol;
    float specPow = 26.0;
    float specAmt = 0.08;
    float sssAmt = 0.22;

    if (vPartType > 4.5) {
        // Basal ground foliage straps rooting every stem firmly into the meadow
        vec3 whiteLeaf = mix(vec3(0.32, 0.40, 0.41), vec3(0.56, 0.65, 0.66), vAlong);
        vec3 bloodLeaf = mix(vec3(0.14, 0.025, 0.04), vec3(0.34, 0.055, 0.08), vAlong);
        baseCol = mix(whiteLeaf, bloodLeaf, b);
        specPow = 16.0;
        specAmt = 0.04;
        sssAmt = 0.06;
    } else if (vPartType < 0.5) {
        // Slender stem: pale silver-jade at rest -> deep glossy wine-crimson when bloomed
        vec3 whiteStem = mix(vec3(0.46, 0.54, 0.53), vec3(0.76, 0.81, 0.84), vAlong);
        vec3 bloodStem = mix(vec3(0.20, 0.020, 0.04), vec3(0.48, 0.048, 0.085), vAlong);
        baseCol = mix(whiteStem, bloodStem, b);
        specPow = 34.0;
        specAmt = 0.11;
        sssAmt = 0.05;
    } else if (vPartType < 2.5) {
        // Recurved ruffled petals: cool porcelain alabaster -> deep ruby-core/scarlet-tip crimson
        float midrib = 1.0 - smoothstep(0.0, 0.32, abs(vAcross));
        float fineVein = 0.94 + 0.06 * sin(vAcross * 18.0 + vAlong * 10.0);
        vec3 wShadow = vec3(0.60, 0.69, 0.80);   // exact cool silvery-blue shade in IMG_6045
        vec3 wLit    = vec3(0.95, 0.96, 0.985);  // porcelain ivory
        vec3 whitePet = mix(wShadow, wLit, 0.35 + 0.65 * vAlong) * fineVein;
        whitePet = mix(whitePet, vec3(0.99, 0.99, 1.0), midrib * 0.25);

        vec3 rCore   = vec3(0.38, 0.020, 0.050); // rich dark wine throat
        vec3 rMid    = vec3(0.79, 0.048, 0.105); // exact Lycoris radiata crimson
        vec3 rTip    = vec3(0.93, 0.125, 0.175); // crisp silky tip highlight
        vec3 bloodPet = mix(rCore, rMid, smoothstep(0.0, 0.45, vAlong));
        bloodPet = mix(bloodPet, rTip, smoothstep(0.45, 0.98, vAlong));
        bloodPet *= fineVein;
        bloodPet = mix(bloodPet, vec3(0.55, 0.03, 0.07), midrib * 0.22 * (1.0 - vAlong));

        // Slight individual hue richness variance so dense canopies look naturally organic
        float tintShift = 0.93 + 0.14 * vFlowerSeed;
        baseCol = mix(whitePet, bloodPet * tintShift, b);
        specPow = 30.0;
        specAmt = 0.14;
        sssAmt = 0.42;
    } else if (vPartType < 3.5) {
        // Long soaring whisker stamens
        vec3 whiteSt = mix(vec3(0.70, 0.77, 0.86), vec3(0.94, 0.95, 0.98), vAlong);
        vec3 bloodSt = mix(vec3(0.58, 0.035, 0.08), vec3(0.92, 0.16, 0.20), vAlong);
        baseCol = mix(whiteSt, bloodSt, b);
        specPow = 36.0;
        specAmt = 0.12;
        sssAmt = 0.36;
    } else {
        // Tiny dusty pollen anther capsule at tip of each whisker
        vec3 whiteAnt = vec3(0.84, 0.80, 0.67);
        vec3 bloodAnt = vec3(0.95, 0.62, 0.56);
        baseCol = mix(whiteAnt, bloodAnt, b);
        specPow = 18.0;
        specAmt = 0.06;
        sssAmt = 0.25;
    }

    // Physical lighting: wrapped diffuse + cool sky hemisphere + backlit petal translucency + satin specular
    vec3 skyTint = mix(vec3(0.68, 0.77, 0.90), vec3(0.90, 0.82, 0.86), b * 0.4);
    vec3 sunTint = vec3(1.00, 0.96, 0.91);
    vec3 lit = baseCol * (skyTint * (0.28 + 0.26 * skyFill) + sunTint * wrapNdl * 0.86) * lightLevel;

    // Backlit silky subsurface glow (dramatic red rim through paper-thin curled spider-lily petals!)
    float backDot = pow(max(0.0, dot(viewDir, -uSunDir + N * 0.35)), 2.8);
    vec3 sssTint = mix(vec3(0.82, 0.90, 1.0), vec3(1.0, 0.22, 0.20), b);
    lit += sssTint * baseCol * backDot * sssAmt * lightLevel * 1.15;

    // Soft satin petal/stem specular
    vec3 H = normalize(uSunDir + viewDir);
    float spec = pow(max(0.0, dot(N, H)), specPow) * specAmt * lightLevel;
    lit += mix(vec3(0.94, 0.96, 1.0), vec3(1.0, 0.78, 0.78), b * 0.65) * spec;

    // Height & inner-umbel contact ambient occlusion (prevents flat glowing blobs!)
    float ao = mix(0.42, 1.0, clamp(vBaseAo * (0.68 + 0.32 * vHeight01), 0.0, 1.0));
    lit *= ao;

    // Subtle distance atmospheric fade melting cleanly into AmbienceFogPass & meadow floor
    float fogT = smoothstep(uFogStart, uFogEnd, vFogDist);
    vec3 fogMixCol = uFogColor;
    vec3 outCol = mix(lit, fogMixCol, fogT * 0.78);

    // Subtle filmic shoulder so sunlit white petals never clip into harsh chalk
    outCol = outCol / (1.0 + outCol * 0.22);
    outCol += (hash12(gl_FragCoord.xy) - 0.5) * (0.8 / 255.0);

    if (any(isnan(outCol)) || any(isinf(outCol))) {
        discard;
    }
    fragColor = vec4(clamp(outCol, 0.0, 1.0), 1.0);
}
