#version 330 core

// Depth snapshot copy: writes the (live, pre-clear) world depth into a plain
// colour texture so later passes (ScreenPost sun glare / god rays, which run
// after Minecraft clears the main depth for the hand) can still depth-test
// against the terrain of THIS frame. Shader copy instead of
// glBlitFramebuffer, whose format matching Mesa enforces strictly.

uniform sampler2D uDepth;

in vec2 vUv;
out vec4 fragColor;

void main() {
    fragColor = vec4(texture(uDepth, vUv).r, 0.0, 0.0, 1.0);
}
