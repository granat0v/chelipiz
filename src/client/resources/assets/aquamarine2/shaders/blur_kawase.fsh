#version 330 core

in vec2 vUV;

uniform sampler2D uTex;
uniform vec2 uTexelSize;
uniform float uOffset;
uniform int uPassType; // 0 = downsample, 1 = upsample

out vec4 fragColor;

void main() {
    vec2 halfPixel = uTexelSize * 0.5 * uOffset;
    if (uPassType == 0) {
        // Dual-Kawase 5-tap Downsample
        vec4 sum = texture(uTex, vUV) * 4.0;
        sum += texture(uTex, clamp(vUV - halfPixel, vec2(0.001), vec2(0.999)));
        sum += texture(uTex, clamp(vUV + halfPixel, vec2(0.001), vec2(0.999)));
        sum += texture(uTex, clamp(vUV + vec2(halfPixel.x, -halfPixel.y), vec2(0.001), vec2(0.999)));
        sum += texture(uTex, clamp(vUV - vec2(halfPixel.x, -halfPixel.y), vec2(0.001), vec2(0.999)));
        fragColor = vec4((sum / 8.0).rgb, 1.0);
    } else {
        // Dual-Kawase 8-tap Tent Upsample (silky isotropic blur, zero blocky artifacts)
        vec4 sum = vec4(0.0);
        sum += texture(uTex, clamp(vUV + vec2(-halfPixel.x * 2.0, 0.0), vec2(0.001), vec2(0.999)));
        sum += texture(uTex, clamp(vUV + vec2(-halfPixel.x, halfPixel.y), vec2(0.001), vec2(0.999))) * 2.0;
        sum += texture(uTex, clamp(vUV + vec2(0.0, halfPixel.y * 2.0), vec2(0.001), vec2(0.999)));
        sum += texture(uTex, clamp(vUV + vec2(halfPixel.x, halfPixel.y), vec2(0.001), vec2(0.999))) * 2.0;
        sum += texture(uTex, clamp(vUV + vec2(halfPixel.x * 2.0, 0.0), vec2(0.001), vec2(0.999)));
        sum += texture(uTex, clamp(vUV + vec2(halfPixel.x, -halfPixel.y), vec2(0.001), vec2(0.999))) * 2.0;
        sum += texture(uTex, clamp(vUV + vec2(0.0, -halfPixel.y * 2.0), vec2(0.001), vec2(0.999)));
        sum += texture(uTex, clamp(vUV + vec2(-halfPixel.x, -halfPixel.y), vec2(0.001), vec2(0.999))) * 2.0;
        fragColor = vec4((sum / 12.0).rgb, 1.0);
    }
}
