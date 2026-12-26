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
uniform int uMode;            // 0 ESP: the hidden parts; 1 ghost: the visible parts, as a hologram

const float NONE = 0.99999;

const vec2 RING8[8] = vec2[8](
    vec2(1.0, 0.0), vec2(0.70710678, 0.70710678), vec2(0.0, 1.0), vec2(-0.70710678, 0.70710678),
    vec2(-1.0, 0.0), vec2(-0.70710678, -0.70710678), vec2(0.0, -1.0), vec2(0.70710678, -0.70710678)
);

const vec2 RING12[12] = vec2[12](
    vec2(1.0, 0.0), vec2(0.8660254, 0.5), vec2(0.5, 0.8660254), vec2(0.0, 1.0),
    vec2(-0.5, 0.8660254), vec2(-0.8660254, 0.5), vec2(-1.0, 0.0), vec2(-0.8660254, -0.5),
    vec2(-0.5, -0.8660254), vec2(0.0, -1.0), vec2(0.5, -0.8660254), vec2(0.8660254, -0.5)
);

float viewDistance(float d) {
    float z = d * 2.0 - 1.0;
    return -(uInvProj[2].z * z + uInvProj[3].z) / (uInvProj[2].w * z + uInvProj[3].w);
}

/** ESP: 1 where a masked entity is hidden behind the world. Ghost: 1 where it is in front of the world. */
float hidden(vec2 uv) {
    float m = texture(uMaskDepth, uv).r;
    if (m >= NONE) {
        return 0.0;
    }
    float d = texture(uDepth, uv).r;
    bool behind = viewDistance(m) > viewDistance(d) * 1.003 + 0.03;
    return (uMode == 1 ? !behind : behind) ? 1.0 : 0.0;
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
            edge += 1.0 - hidden(vUv + RING8[i] * uTexel * 2.0);
        }
        edge = clamp(edge / 3.0, 0.0, 1.0);
        tinted += uColor * edge * 0.45;
        float k = uOpacity;
        if (uMode == 1) {
            // hologram: fine scan lines drifting up and a faint flicker
            float line = 0.75 + 0.25 * sin(gl_FragCoord.y * 1.4 - uTime * 6.0);
            k *= line * (0.94 + 0.06 * sin(uTime * 23.0));
            tinted += uColor * 0.12;
        }
        col = mix(col, tinted, k);
    } else if (uOutline > 0.0 && texture(uMaskDepth, vUv).r >= NONE) {
        // no outline drawn over the visible part of the same entity (checked before the 24-tap loop)
        float o = 0.0;
        for (int i = 0; i < 12; i++) {
            vec2 d = RING12[i] * uTexel * uOutline;
            o = max(o, hidden(vUv + d));
            o = max(o, hidden(vUv + d * 0.5));
        }
        col = mix(col, mix(uColor, vec3(1.0), 0.3), o * 0.95);
    }
    if (uHasGlow == 1) {
        vec4 g = texture(uGlow, vUv);
        float halo = (uMode == 1 ? g.g : max(g.r - g.g, 0.0)) * (1.0 - h);
        vec3 light = uColor * halo * uGlowAmount * 1.8;
        col = 1.0 - (1.0 - col) * (1.0 - clamp(light / (1.0 + light * 0.4), 0.0, 1.0));
    }
    fragColor = vec4(col, 1.0);
}
