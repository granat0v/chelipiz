#version 330
uniform sampler2D InSampler;
in vec2 texCoord;
out vec4 fragColor;
void main() {
    vec2 stepSize = vec2(1.0 / float(textureSize(InSampler, 0).x), 0.0);
    vec4 sum = texture(InSampler, texCoord) * 0.227027;
    sum += (texture(InSampler, texCoord + stepSize * 1.384615) + texture(InSampler, texCoord - stepSize * 1.384615)) * 0.316216;
    sum += (texture(InSampler, texCoord + stepSize * 3.230769) + texture(InSampler, texCoord - stepSize * 3.230769)) * 0.070270;
    fragColor = sum;
}
