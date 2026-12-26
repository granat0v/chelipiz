#version 330 core

// Chams, step 2: the frame as it would look without the visible players. Where a player is visible the copy
// taken before the entities were drawn is used, everywhere else the finished frame (it has the other mobs).
in vec2 vUv;
out vec4 fragColor;

uniform sampler2D uScene;      // the frame now
uniform sampler2D uBefore;     // the frame before the entities
uniform sampler2D uPrep;       // half-resolution coverage: g = visible player

void main() {
    float visible = texture(uPrep, vUv).g;
    fragColor = vec4(mix(texture(uScene, vUv).rgb, texture(uBefore, vUv).rgb, smoothstep(0.0, 0.5, visible)), 1.0);
}
