#version 330 core

// Adds the blurred glow over the frame: a tight halo for the shape plus a wide soft one. A gentle tone curve keeps
// stacked glows from clipping to flat white.
in vec2 vUv;
out vec4 fragColor;

uniform sampler2D uTight;
uniform sampler2D uWide;

void main() {
    vec3 tight = texture(uTight, vUv).rgb;
    vec3 wide = texture(uWide, vUv).rgb;
    vec3 glow = tight * 0.9 + wide * 1.25;
    glow = glow / (1.0 + max(max(glow.r, glow.g), glow.b) * 0.35);
    // tiny noise against banding in the soft falloff
    float n = fract(sin(dot(gl_FragCoord.xy, vec2(12.9898, 78.233))) * 43758.5453) - 0.5;
    fragColor = vec4(max(glow + n / 255.0, 0.0), 0.0);
}
