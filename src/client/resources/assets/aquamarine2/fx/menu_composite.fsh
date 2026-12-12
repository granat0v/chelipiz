#version 330 core

// Existing room backdrop plus the full-frame flower garden, composited through the same menu renderer.

in vec2 vUv;
out vec4 fragColor;

uniform sampler2D uRoom;
uniform sampler2D uScene;
uniform float uSceneOn;
uniform float uAlpha;

void main() {
    vec3 col = texture(uRoom, vUv).rgb;
    if (uSceneOn > 0.5) {
        vec4 garden = texture(uScene, vUv);
        col = mix(col, garden.rgb, garden.a);
    }
    fragColor = vec4(grade(col, vUv), uAlpha);
}
