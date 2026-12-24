#version 330 core

in vec3 vNormal;
in vec3 vCamRel;
in float vAlpha;
in float vSeedW;
in float vTier;

uniform vec3 uSunDir;
uniform float uDaylight;
uniform float uOutdoor;
uniform float uBlizzard;

out vec4 fragColor;

void main() {
    float a = vAlpha * uOutdoor;
    if (a <= 0.008) {
        discard;
    }

    // Crisp real ice-crystal facet normal blended with vertex normal (safe against sub-pixel degeneracy)
    vec3 dx = dFdx(vCamRel);
    vec3 dy = dFdy(vCamRel);
    vec3 cr = cross(dx, dy);
    float crLen2 = dot(cr, cr);
    vec3 n = normalize(vNormal);
    if (crLen2 > 1e-12) {
        vec3 flatN = cr * inversesqrt(crLen2);
        n = normalize(mix(n, flatN, vTier > 0.5 ? 0.62 : 0.72));
    }

    vec3 viewDir = normalize(-vCamRel);
    // Double-sided translucent ice scattering so thin 3D arms gleam evenly as they tumble
    float ndl = abs(dot(n, uSunDir));
    float rim = 1.0 - abs(dot(n, viewDir));
    float wrapLight = 0.54 + 0.46 * ndl;

    // Sharp sparkling glint when a rotating crystal bevel flashes sunlight toward the camera
    vec3 halfV = normalize(uSunDir + viewDir);
    float specBase = abs(dot(n, halfV));
    float s2 = specBase * specBase;
    float s4 = s2 * s2;
    float glint = s4 * s4 * mix(0.28, 0.72, vTier);

    // Subtle real-world snow palette: cool sky-shadow blue -> diamond white
    vec3 coolCol = vec3(0.74, 0.85, 0.98);
    vec3 warmCol = vec3(0.99, 0.995, 1.00);
    float brightness = mix(0.62, 1.0, uDaylight);
    vec3 col = mix(coolCol, warmCol, clamp(wrapLight + rim * 0.25 + vSeedW * 0.14, 0.0, 1.0)) * brightness;
    col += vec3(0.95, 0.98, 1.00) * glint * (0.45 + 0.55 * uDaylight);

    // Tiny delicate translucency (crystals feel icy & glassy, snow grains slightly softer & fuller)
    float dist = length(vCamRel);
    float distBoost = mix(1.0, 1.18, smoothstep(4.0, 13.0, dist));
    float baseAlpha = vTier > 0.5 ? (0.72 + 0.20 * rim + glint * 0.24) : (0.68 + 0.18 * vSeedW);
    float finalAlpha = clamp(a * baseAlpha * distBoost * (1.0 + uBlizzard * 0.08), 0.0, 0.94);

    fragColor = vec4(col, finalAlpha);
}
