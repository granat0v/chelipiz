#version 330 core

// HandChams: the colour of the held item and the hand, as weighted samples to be averaged down to one texel.
// Vivid texels weigh much more than grey or dark ones, so a diamond sword gives cyan rather than the grey of its
// handle, and an empty hand gives the skin colour.
in vec2 vUv;
out vec4 fragColor;

uniform sampler2D uDepth;
uniform sampler2D uHand;

void main() {
    if (texture(uDepth, vUv).r >= 0.99999) {
        fragColor = vec4(0.0);
        return;
    }
    vec3 c = texture(uHand, vUv).rgb;
    float hi = max(c.r, max(c.g, c.b));
    float lo = min(c.r, min(c.g, c.b));
    float saturation = hi > 0.001 ? (hi - lo) / hi : 0.0;
    float w = (0.04 + saturation * saturation * 4.0) * smoothstep(0.04, 0.2, hi);
    fragColor = vec4(c * w, w);
}
