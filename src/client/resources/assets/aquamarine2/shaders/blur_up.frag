#version 150

in vec2 vUv;
uniform sampler2D uTex;
uniform vec2 uTexel;   // 1 / source size
out vec4 fragColor;

void main() {
    vec2 o = uTexel;
    vec4 c = texture(uTex, vUv + vec2(-2.0 * o.x, 0.0));
    c += texture(uTex, vUv + vec2( 0.0, -2.0 * o.y));
    c += texture(uTex, vUv + vec2( 2.0 * o.x, 0.0));
    c += texture(uTex, vUv + vec2( 0.0,  2.0 * o.y));
    c += (texture(uTex, vUv + vec2(-o.x, -o.y))
        + texture(uTex, vUv + vec2( o.x, -o.y))
        + texture(uTex, vUv + vec2(-o.x,  o.y))
        + texture(uTex, vUv + vec2( o.x,  o.y))) * 2.0;
    c += texture(uTex, vUv) * 4.0;
    fragColor = c / 12.0;
}
