#version 330
uniform sampler2D Sampler0;
in vec4 tint;
in vec2 texCoord;
out vec4 fragColor;
void main() {
    float coverage = texture(Sampler0, texCoord).a;
    fragColor = vec4(tint.rgb, tint.a * coverage);
}
