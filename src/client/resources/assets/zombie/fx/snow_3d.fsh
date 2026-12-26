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

    // Crisp real-world ice contrast: cool frosty shadow bevels -> bright diamond sunlit facets
    // Reads cleanly both over bright white winter snow AND against dark night skies
    vec3 coolCol = vTier > 0.5 ? vec3(0.58, 0.73, 0.93) : vec3(0.68, 0.79, 0.94);
    vec3 warmCol = vec3(1.00, 1.00, 1.00);
    float brightness = mix(0.68, 1.04, uDaylight);
    float lit = clamp(wrapLight * 0.92 + rim * 0.28 + vSeedW * 0.14 - 0.16, 0.0, 1.0);
    vec3 col = mix(coolCol, warmCol, lit) * brightness;
    col += vec3(0.95, 0.98, 1.00) * glint * (0.50 + 0.60 * uDaylight);
    // Forward-scatter sparkle: flakes flare warm-white when the camera looks toward the sun
    float fwd = pow(max(dot(viewDir, -uSunDir), 0.0), 3.0);
    col += vec3(1.0, 0.94, 0.82) * fwd * (0.10 + 0.20 * uDaylight) * (vTier > 0.5 ? 1.0 : 0.6);

    // Crisp delicate translucency (facets sparkle brightly while keeping true tiny winter feel)
    float dist = length(vCamRel);
    float distBoost = mix(1.0, 1.16, smoothstep(3.5, 10.0, dist));
    float baseAlpha = vTier > 0.5 ? (0.86 + 0.14 * rim + glint * 0.22) : (0.80 + 0.18 * vSeedW);
    float finalAlpha = clamp(a * baseAlpha * distBoost * (1.0 + uBlizzard * 0.08), 0.0, 0.96);

    fragColor = vec4(col, finalAlpha);
}
