#version 330 core

// Dual Kawase up-sample: 8-tap tent filter (4 edge taps x1, 4 diagonal taps x2).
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
    vec3 sum = texture(uTexture, vUv + vec2(-o.x * 2.0, 0.0)).rgb;
    sum += texture(uTexture, vUv + vec2(-o.x, o.y)).rgb * 2.0;
    sum += texture(uTexture, vUv + vec2(0.0, o.y * 2.0)).rgb;
    sum += texture(uTexture, vUv + vec2(o.x, o.y)).rgb * 2.0;
    sum += texture(uTexture, vUv + vec2(o.x * 2.0, 0.0)).rgb;
    sum += texture(uTexture, vUv + vec2(o.x, -o.y)).rgb * 2.0;
    sum += texture(uTexture, vUv + vec2(0.0, -o.y * 2.0)).rgb;
    sum += texture(uTexture, vUv + vec2(-o.x, -o.y)).rgb * 2.0;
    fragColor = vec4(adjustSaturation(sum / 12.0, uSaturation), 1.0);
}
