#version 330 core

// Screen post-processing for the BetterMinecraft module: saturation, contrast and a light unsharp-mask
// sharpen, applied in one pass over the framebuffer so the world, the HUD and the menus get the same
// treatment. The luminance is preserved through the saturation matrix, contrast works around the
// mid-grey and the sharpen is a small kernel, so nothing turns harsh on high settings.

in vec2 vUv;
out vec4 outColor;

uniform sampler2D uScene;
uniform vec2 uTexel;        // 1 / framebuffer size, for the sharpen
uniform float uSaturation;  // 0..2+ (1 = unchanged, 0 = grayscale)
uniform float uContrast;    // -0.5..0.8 (0 = unchanged)
uniform float uSharpen;     // 0..1

// luma weights (Rec. 601)
const vec3 LUMA = vec3(0.299, 0.587, 0.114);

vec3 sat(vec3 c, float s) {
    float l = dot(c, LUMA);
    return mix(vec3(l), c, s);
}

void main() {
    vec3 raw = texture(uScene, vUv).rgb;
    vec3 c = sat(raw, uSaturation);

    if (abs(uContrast) > 0.001) {
        float k = 1.0 + uContrast * 0.9;
        c = (c - 0.5) * k + 0.5;
    }

    if (uSharpen > 0.001) {
        // 5-tap cross sharpen (4 neighbor fetches + center already sampled);
        // sat/contrast are linear/affine so cross-sharpening after matches sharpening before
        vec3 n = texture(uScene, vUv + vec2(0.0, uTexel.y)).rgb;
        vec3 s = texture(uScene, vUv - vec2(0.0, uTexel.y)).rgb;
        vec3 e = texture(uScene, vUv + vec2(uTexel.x, 0.0)).rgb;
        vec3 w = texture(uScene, vUv - vec2(uTexel.x, 0.0)).rgb;
        vec3 blur = sat((n + s + e + w) * 0.25, uSaturation);
        if (abs(uContrast) > 0.001) {
            float k = 1.0 + uContrast * 0.9;
            blur = (blur - 0.5) * k + 0.5;
        }
        c += (c - blur) * uSharpen * 0.5;
    }

    if (any(isnan(c)) || any(isinf(c))) {
        c = raw;
    }
    outColor = vec4(clamp(c, 0.0, 1.0), 1.0);
}
