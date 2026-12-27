#version 330 core

// Dual Kawase down-sample: centre tap weighted x4 plus four diagonal bilinear taps.
in vec2 vUv;
out vec4 fragColor;

uniform sampler2D uTexture;
uniform vec2 uHalfPixel;
uniform float uOffset;
uniform float uSaturation;

vec3 adjustSaturation(vec3 color, float saturation) {
    float luma = dot(color, vec3(0.2126, 0.7152, 0.0722));
    return mix(vec3(luma), color, saturation);
}

void main() {
    vec2 o = uHalfPixel * uOffset;
    vec3 sum = texture(uTexture, vUv).rgb * 4.0;
    sum += texture(uTexture, vUv - o).rgb;
    sum += texture(uTexture, vUv + o).rgb;
    sum += texture(uTexture, vUv + vec2(o.x, -o.y)).rgb;
    sum += texture(uTexture, vUv - vec2(o.x, -o.y)).rgb;
    fragColor = vec4(adjustSaturation(sum / 8.0, uSaturation), 1.0);
}
