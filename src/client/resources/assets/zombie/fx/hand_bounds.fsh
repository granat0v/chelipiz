#version 330 core

// HandChams: screen bounds of the hand (and of its flames / smoke), as (min u, min v, max u, max v); an empty
// region is (2, 2, -1, -1). The first pass reads the coverage (and the fluid) texel by texel, the next ones merge
// 4x4 blocks of bounds, down to a single texel that the composite's vertex shader reads to size its quad.
in vec2 vUv;
out vec4 fragColor;

uniform sampler2D uSource;   // first pass: the coverage mask; then: bounds of the previous level
uniform sampler2D uFluid;    // first pass only: flame heat / smoke density
uniform int uFirst;
uniform int uUseFluid;
uniform ivec2 uSourceSize;

void main() {
    ivec2 base = ivec2(gl_FragCoord.xy) * 4;
    vec4 b = vec4(2.0, 2.0, -1.0, -1.0);
    for (int y = 0; y < 4; y++) {
        for (int x = 0; x < 4; x++) {
            ivec2 c = base + ivec2(x, y);
            if (c.x >= uSourceSize.x || c.y >= uSourceSize.y) {
                continue;
            }
            if (uFirst == 1) {
                float cov = texelFetch(uSource, c, 0).r;
                bool on = (cov >= 0.0 && cov <= 10.0) && cov > 0.01;
                if (uUseFluid == 1 && !on) {
                    float fl = texelFetch(uFluid, c, 0).r;
                    on = (fl >= 0.0 && fl <= 10.0) && fl > 0.004;
                }
                if (on) {
                    vec2 lo = vec2(c) / vec2(uSourceSize);
                    vec2 hi = vec2(c + 1) / vec2(uSourceSize);
                    b = vec4(min(b.xy, lo), max(b.zw, hi));
                }
            } else {
                vec4 s = texelFetch(uSource, c, 0);
                if (s.x >= 0.0 && s.y >= 0.0 && s.z <= 1.0 && s.w <= 1.0 && s.z >= s.x && s.w >= s.y) {
                    b = vec4(min(b.xy, s.xy), max(b.zw, s.zw));
                }
            }
        }
    }
    fragColor = b;
}
