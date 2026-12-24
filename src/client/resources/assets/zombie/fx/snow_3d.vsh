#version 330 core

layout(location = 0) in vec3 aPos;
layout(location = 1) in vec3 aNormal;
layout(location = 2) in vec4 aSeed;   // xyz = normalized [0..1) box position, w = size/tint hash [0..1)
layout(location = 3) in vec4 aMotion; // x = speedK {0.75,1,1.25,1.5}, y = phase, z = tumble, w = driftM {0.75,1,1.25}

uniform mat4 uView;
uniform mat4 uProj;
uniform vec3 uBoxSize;
uniform vec3 uCamWrap;   // fract(camPos / uBoxSize) computed in double on CPU
uniform vec2 uWindOff;   // wrapped windAccum / uBoxSize.xz in [0, 4)
uniform float uFallOff;  // wrapped fallAccum / uBoxSize.y in [0, 4)
uniform float uTime;
uniform float uTier;     // 0 = tiny 3D faceted snow grain, 1 = true 3D dendritic hexagonal crystal
uniform float uSizeMin;
uniform float uSizeMax;
uniform float uBlizzard;
uniform float uSwayAmp;

out vec3 vNormal;
out vec3 vCamRel;
out float vAlpha;
out float vSeedW;
out float vTier;

void main() {
    float speedK = aMotion.x;
    float ph = aMotion.y;
    float tumble = aMotion.z;
    float driftM = aMotion.w;

    // Seamless infinite world-locked wrapping (LCM period = 4.0 matches quantized speedK & driftM)
    vec3 wrapped = fract(aSeed.xyz + vec3(uWindOff.x * driftM, -uFallOff * speedK, uWindOff.y * driftM) - uCamWrap) - 0.5;
    vec3 center = wrapped * uBoxSize;

    // Organic horizontal fluttering sway (crystals drift & glide more lazily than tiny pellets)
    float swayFreq = mix(1.55, 0.92, uTier);
    float swayAmp = uSwayAmp * (1.0 + uBlizzard * 0.45) * (0.75 + 0.50 * aSeed.w);
    float sx = (sin(uTime * swayFreq + ph) * 0.68 + sin(uTime * swayFreq * 0.43 + ph * 1.73) * 0.32) * swayAmp;
    float sz = (cos(uTime * swayFreq * 0.87 + ph * 1.31) * 0.68 + cos(uTime * swayFreq * 0.39 + ph * 0.83) * 0.32) * swayAmp;
    center.x += sx;
    center.z += sz;

    float dist = length(center);
    vec3 halfBox = uBoxSize * 0.5;

    // Soft box-edge fade + near-camera clip fade (prevents giant flakes flashing into eyeballs)
    vec3 edgeDist = halfBox - abs(wrapped * uBoxSize);
    float boxFade = smoothstep(0.15, 1.55, min(min(edgeDist.x, edgeDist.z), edgeDist.y * 1.25));
    float nearFade = uTier > 0.5 ? smoothstep(0.32, 0.78, dist) : smoothstep(0.18, 0.50, dist);
    float alpha = boxFade * nearFade;

    if (alpha <= 0.008) {
        gl_Position = vec4(2.0, 2.0, 2.0, 1.0);
        vNormal = vec3(0.0, 1.0, 0.0);
        vCamRel = vec3(0.0);
        vAlpha = 0.0;
        vSeedW = 0.0;
        vTier = uTier;
        return;
    }

    // Real 3D tumbling rotation around 3 independent axes
    float spin = uTime * mix(1.65, 0.78, uTier) * (0.55 + 0.90 * abs(tumble)) * (tumble < 0.0 ? -1.0 : 1.0);
    float ax = ph * 1.3 + spin * 0.82;
    float ay = ph * 2.1 + spin * 1.15;
    float az = ph * 0.7 + sin(uTime * 1.1 + ph) * mix(0.65, 0.85, uTier) + uBlizzard * 0.22;

    float cx = cos(ax), sxr = sin(ax);
    float cy = cos(ay), syr = sin(ay);
    float cz = cos(az), szr = sin(az);

    // Compact combined XYZ rotation matrix
    mat3 rot = mat3(
        cy * cz, sxr * syr * cz - cx * szr, cx * syr * cz + sxr * szr,
        cy * szr, sxr * syr * szr + cx * cz, cx * syr * szr - sxr * cz,
        -syr, sxr * cy, cx * cy
    );

    float szCurve = aSeed.w * aSeed.w;
    float scale = mix(uSizeMin, uSizeMax, szCurve);
    vec3 localPos = rot * (aPos * scale);
    vec3 camRel = center + localPos;

    gl_Position = uProj * uView * vec4(camRel, 1.0);
    vNormal = normalize(rot * aNormal);
    vCamRel = camRel;
    vAlpha = alpha;
    vSeedW = aSeed.w;
    vTier = uTier;
}
