#version 330 core

// ESP "Model": entities hidden behind blocks are shown with their own model (from our mask), shaded by the mask's
// own colours, tinted toward the ESP colour, with a crisp outline and a soft halo blurred from the hidden coverage.
in vec2 vUv;
out vec4 fragColor;

uniform sampler2D uScene;
uniform sampler2D uDepth;
uniform sampler2D uMask;
uniform sampler2D uMaskDepth;
uniform sampler2D uGlow;      // r = all coverage, g = visible coverage (blurred)
uniform int uHasGlow;
uniform vec2 uTexel;
uniform float uOpacity;
uniform float uTint;
uniform float uGlowAmount;
uniform float uOutline;
uniform float uTime;
uniform vec3 uColor;
uniform mat4 uInvProj;

const float NONE = 0.99999;

float viewDistance(float d) {
    vec4 v = uInvProj * vec4(0.0, 0.0, d * 2.0 - 1.0, 1.0);
    return -v.z / v.w;
}

/** 1 where a masked entity is hidden behind the world, else 0. */
float hidden(vec2 uv) {
    float m = texture(uMaskDepth, uv).r;
    if (m >= NONE) {
        return 0.0;
    }
    float d = texture(uDepth, uv).r;
    return viewDistance(m) <= viewDistance(d) * 1.003 + 0.03 ? 0.0 : 1.0;
}

void main() {
    vec3 col = texture(uScene, vUv).rgb;
    float h = hidden(vUv);
    if (h > 0.0) {
        vec3 model = texture(uMask, vUv).rgb;
        float l = dot(model, vec3(0.2126, 0.7152, 0.0722));
        // tint keeps the model's shading: the light and dark of the skin drive the ESP colour
        vec3 tinted = mix(model, uColor * (0.35 + l * 1.25), uTint);
        // inner rim: pixels near the hidden silhouette edge get a touch of light
        float edge = 0.0;
        for (int i = 0; i < 8; i++) {
            float a = float(i) * 0.785398;
            edge += 1.0 - hidden(vUv + vec2(cos(a), sin(a)) * uTexel * 2.0);
        }
        edge = clamp(edge / 3.0, 0.0, 1.0);
        tinted += uColor * edge * 0.45;
        col = mix(col, tinted, uOpacity);
    } else if (uOutline > 0.0) {
        float o = 0.0;
        for (int i = 0; i < 12; i++) {
            float a = float(i) * 0.5235988;
            vec2 d = vec2(cos(a), sin(a)) * uTexel * uOutline;
            o = max(o, hidden(vUv + d));
            o = max(o, hidden(vUv + d * 0.5));
        }
        // no outline drawn over the visible part of the same entity
        if (texture(uMaskDepth, vUv).r < NONE) {
            o = 0.0;
        }
        col = mix(col, mix(uColor, vec3(1.0), 0.3), o * 0.95);
    }
    if (uHasGlow == 1) {
        vec4 g = texture(uGlow, vUv);
        float halo = max(g.r - g.g, 0.0) * (1.0 - h);
        vec3 light = uColor * halo * uGlowAmount * 1.8;
        col = 1.0 - (1.0 - col) * (1.0 - clamp(light / (1.0 + light * 0.4), 0.0, 1.0));
    }
    fragColor = vec4(col, 1.0);
}
