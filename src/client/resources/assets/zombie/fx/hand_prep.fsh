#version 330 core

// HandChams, step 1: the first-person hand as a small coverage mask.
//
// The depth buffer is cleared right before the hand is drawn, so after the hand pass every pixel with a depth
// below 1 belongs to the hand (arm and held items). This pass writes, at a reduced resolution:
//   r = coverage (4 depth taps per pixel, so edges are soft)
//   g = coverage * u, b = coverage * v   -> averaged down to one texel, this gives the hand's centre
//   a = coverage * brightness of the hand texture
in vec2 vUv;
out vec4 fragColor;

uniform sampler2D uDepth;
uniform sampler2D uHand;
uniform vec2 uLowTexel;   // texel of this (low resolution) target

float covered(vec2 uv) {
    return texture(uDepth, uv).r < 0.99999 ? 1.0 : 0.0;
}

void main() {
    vec2 q = uLowTexel * 0.25;
    float c = 0.25 * (covered(vUv + vec2(-q.x, -q.y)) + covered(vUv + vec2(q.x, -q.y))
                    + covered(vUv + vec2(-q.x, q.y)) + covered(vUv + vec2(q.x, q.y)));
    float luma = dot(texture(uHand, vUv).rgb, vec3(0.2126, 0.7152, 0.0722));
    fragColor = vec4(c, c * vUv.x, c * vUv.y, c * luma);
}
