#version 330 core

// Depth snapshot copy: writes the (live, pre-clear) world depth into a plain
// colour texture so later passes (ScreenPost sun glare / god rays, which run
// after Minecraft clears the main depth for the hand) can still depth-test
// against the terrain of THIS frame. Depth is packed into RG as a 16-bit
// fixed-point value — an 8-bit copy cannot tell far terrain from sky near
// the far plane (1/255 steps), which made distant ground glow like sky.
// Shader copy instead of glBlitFramebuffer, whose format matching Mesa
// enforces strictly. Decode: d = rg.r + rg.g / 255.0.

uniform sampler2D uDepth;

in vec2 vUv;
out vec4 fragColor;

void main() {
    float v = texture(uDepth, vUv).r * 255.0;
    vec2 e = vec2(floor(v), floor(fract(v) * 255.0)) / 255.0;
    fragColor = vec4(e, 0.0, 1.0);
}
