#version 330 core

// Screen post-processing for BetterMinecraft: saturation only, applied in one fast pass over the
// framebuffer so the world and HUD stay crisp and responsive.

in vec2 vUv;
out vec4 outColor;

uniform sampler2D uScene;
uniform float uSaturation;  // 0..2+ (1 = unchanged, 0 = grayscale)

// luma weights (Rec. 601)
const vec3 LUMA = vec3(0.299, 0.587, 0.114);

void main() {
    vec3 raw = texture(uScene, vUv).rgb;
    float l = dot(raw, LUMA);
    vec3 c = mix(vec3(l), raw, uSaturation);
    if (any(isnan(c)) || any(isinf(c))) {
        c = raw;
    }
    outColor = vec4(clamp(c, 0.0, 1.0), 1.0);
}
