#version 330 core

// Sky composite: where the saved (pre-clear) world depth is far, replace the
// pixel with the procedural dome; terrain pixels pass through untouched.
// Runs with SRC_ALPHA blending, alpha = dome mask, colour = dome pixel.

uniform sampler2D uSky;
uniform sampler2D uDepth;

in vec2 vUv;
out vec4 fragColor;

void main() {
    float d = texture(uDepth, vUv).r;
    float mask = smoothstep(0.9992, 0.99992, d);
    vec3 sky = texture(uSky, vUv).rgb;
    fragColor = vec4(sky, mask);
}
