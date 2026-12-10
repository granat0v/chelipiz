#version 330 core

// Screen post-processing for the BetterMinecraft module: saturation, contrast and a light unsharp-mask
// sharpen, applied in one pass over the framebuffer so the world, the HUD and the menus get the same
// treatment. The luminance is preserved through the saturation matrix, contrast works around the
// mid-grey and the sharpen is a small kernel, so nothing turns harsh on high settings.

in vec2 vUv;
out vec4 outColor;

uniform sampler2D uScene;
uniform vec2 uTexel;        // 1 / framebuffer size, for the sharpen
uniform float uSaturation;  // 0..1+ (1 = unchanged)
uniform float uContrast;    // 0..1 (0 = unchanged)
uniform float uSharpen;     // 0..1

// luma weights (Rec. 601)
const vec3 LUMA = vec3(0.299, 0.587, 0.114);

vec3 sat(vec3 c, float s) {
    float l = dot(c, LUMA);
    return mix(vec3(l), c, s);
}

void main() {
    vec3 c = texture(uScene, vUv).rgb;

    c = sat(c, uSaturation);

    if (uContrast > 0.001) {
        float k = 1.0 + uContrast * 0.9;
        c = (c - 0.5) * k + 0.5;
    }

    if (uSharpen > 0.001) {
        // 3x3 box blur for the unsharp mask
        vec3 blur = vec3(0.0);
        for (int y = -1; y <= 1; y++) {
            for (int x = -1; x <= 1; x++) {
                blur += texture(uScene, vUv + vec2(float(x), float(y)) * uTexel).rgb;
            }
        }
        c += (c - blur / 9.0) * uSharpen * 0.5;
    }

    outColor = vec4(clamp(c, 0.0, 1.0), 1.0);
}
