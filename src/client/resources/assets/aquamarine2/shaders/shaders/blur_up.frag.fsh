#version 330 core

precision lowp float;

in vec2 uv;
out vec4 fragColor;

uniform sampler2D u_Texture;

layout (std140) uniform BlurData {
    vec2 u_HalfTexelSize;
    float u_Offset;
    float u_Pad;
};

void main() {
    vec4 c = (
        texture(u_Texture, uv + vec2(-u_HalfTexelSize.x * 2.0, 0.0) * u_Offset) +
        texture(u_Texture, uv + vec2(-u_HalfTexelSize.x, u_HalfTexelSize.y) * u_Offset) * 2.0 +
        texture(u_Texture, uv + vec2(0.0, u_HalfTexelSize.y * 2.0) * u_Offset) +
        texture(u_Texture, uv + u_HalfTexelSize * u_Offset) * 2.0 +
        texture(u_Texture, uv + vec2(u_HalfTexelSize.x * 2.0, 0.0) * u_Offset) +
        texture(u_Texture, uv + vec2(u_HalfTexelSize.x, -u_HalfTexelSize.y) * u_Offset) * 2.0 +
        texture(u_Texture, uv + vec2(0.0, -u_HalfTexelSize.y * 2.0) * u_Offset) +
        texture(u_Texture, uv - u_HalfTexelSize * u_Offset) * 2.0
    ) / 12.0;
    c.a = 1.0;
    fragColor = c;
}
