#version 330 core

// Depth-masked composite for half-resolution AmbienceSkyPass:
// Keeps razor-sharp block silhouettes at horizon/trees while rendering expensive sky shaders at 1/4 pixel count.

in vec2 vUv;
out vec4 fragColor;

uniform sampler2D uSky;
uniform sampler2D uDepth;
uniform float uStrength;

void main() {
    float depth = texture(uDepth, vUv).r;
    if (depth < 0.99995) {
        discard;
    }
    vec4 sky = texture(uSky, vUv);
    if (sky.a <= 0.002) {
        discard;
    }
    fragColor = vec4(sky.rgb, clamp(uStrength, 0.0, 1.0));
}
