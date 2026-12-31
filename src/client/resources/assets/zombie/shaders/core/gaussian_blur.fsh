#version 330

uniform sampler2D InSampler;

layout(std140) uniform BlurParams {
    vec2 StepDir;
    float Radius;
    float Padding;
};

in vec2 texCoord;
out vec4 fragColor;

void main() {
    float r = clamp(Radius, 0.0, 32.0);
    if (r < 0.25) {
        fragColor = texture(InSampler, texCoord);
        return;
    }

    float sigma = max(r * 0.52, 0.65);
    float invTwoSigmaSq = 0.5 / (sigma * sigma);

    vec4 acc = texture(InSampler, texCoord);
    float totalWeight = 1.0;

    // Hardware bilinear pair sampling: 2 texels per texture() fetch up to radius
    int maxSteps = int(ceil(r));
    for (int i = 1; i <= 28; i += 2) {
        if (i > maxSteps) break;
        float fi0 = float(i);
        float fi1 = float(i + 1);
        float w0 = exp(-fi0 * fi0 * invTwoSigmaSq);
        float w1 = (i + 1 <= maxSteps) ? exp(-fi1 * fi1 * invTwoSigmaSq) : 0.0;
        float wPair = w0 + w1;
        if (wPair > 0.0001) {
            float offset = fi0 + (w1 / wPair);
            vec2 delta = StepDir * offset;
            acc += texture(InSampler, clamp(texCoord + delta, vec2(0.001), vec2(0.999))) * wPair;
            acc += texture(InSampler, clamp(texCoord - delta, vec2(0.001), vec2(0.999))) * wPair;
            totalWeight += 2.0 * wPair;
        }
    }

    fragColor = vec4((acc / totalWeight).rgb, 1.0);
}
