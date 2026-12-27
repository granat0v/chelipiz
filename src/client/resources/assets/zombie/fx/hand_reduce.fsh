#version 330 core

// HandChams: averages 4x4 texels of the source (four bilinear taps), used to shrink the coverage mask down to a
// single texel holding the hand's average coverage and centre.
in vec2 vUv;
out vec4 fragColor;

uniform sampler2D uSource;
uniform vec2 uSourceTexel;

void main() {
    vec2 o = uSourceTexel;
    fragColor = 0.25 * (texture(uSource, vUv + vec2(-o.x, -o.y)) + texture(uSource, vUv + vec2(o.x, -o.y))
                      + texture(uSource, vUv + vec2(-o.x, o.y)) + texture(uSource, vUv + vec2(o.x, o.y)));
}
