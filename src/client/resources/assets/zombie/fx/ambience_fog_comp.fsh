#version 330 core

in vec2 vUv;
out vec4 fragColor;

uniform sampler2D uFog;

void main() {
    vec4 c = texture(uFog, vUv);
    if (c.a <= 0.004) {
        discard;
    }
    fragColor = c;
}
