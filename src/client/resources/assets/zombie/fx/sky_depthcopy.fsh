#version 330 core

// Depth snapshot copy: writes the (live, pre-clear) world depth into a plain
// colour texture so the late sky composite can mask terrain after Minecraft
// clears the main depth. Used instead of glBlitFramebuffer, whose depth
// format matching rules Mesa enforces strictly.

uniform sampler2D uDepth;

in vec2 vUv;
out vec4 fragColor;

void main() {
    fragColor = vec4(texture(uDepth, vUv).r, 0.0, 0.0, 1.0);
}
