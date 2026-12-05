#version 330
in vec4 tint;
in vec2 localPosition;
flat in vec2 halfSize;
flat in float cornerRadius;
flat in int effect;
flat in float effectValue;
out vec4 fragColor;

float roundedDistance(vec2 p, vec2 halfExtent, float radius) {
    vec2 q = abs(p) - halfExtent + radius;
    return length(max(q, 0.0)) + min(max(q.x, q.y), 0.0) - radius;
}
void main() {
    float distanceToEdge = roundedDistance(localPosition, halfSize, cornerRadius);
    float alpha;
    if (effect == 1) {
        float spread = max(effectValue / 16.0, 0.1);
        float outside = max(distanceToEdge, 0.0);
        alpha = exp(-0.5 * outside * outside / (spread * spread));
    } else if (effect == 2) {
        float time = effectValue * (6.28318530718 / 8192.0);
        float amount = 0.0;
        for (int i = 0; i < 3; ++i) {
            float phase = float(i) * 1.7;
            float wave = sin(localPosition.x * 0.035 + time * 7.0 + phase) * 5.0
                       + sin(localPosition.x * 0.014 - time * 4.0 + phase) * 3.0;
            float d = abs(localPosition.y - wave);
            amount += 1.0 - smoothstep(0.2, 1.2, d);
        }
        float clip = 1.0 - smoothstep(-fwidth(distanceToEdge), fwidth(distanceToEdge), distanceToEdge);
        alpha = min(amount, 1.0) * clip;
    } else {
        float aa = max(fwidth(distanceToEdge), 0.001);
        alpha = 1.0 - smoothstep(-aa, aa, distanceToEdge);
    }
    fragColor = vec4(tint.rgb, tint.a * alpha);
}
