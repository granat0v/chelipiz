#version 330 core

precision lowp float;

in vec2 uv;
out vec4 color;

uniform sampler2D u_Texture;

layout (std140) uniform BlurData {
    vec2 u_HalfTexelSize;
    float u_Offset;
    float u_AlphaMul;
};

void main() {
    vec4 tex = texture(u_Texture, uv);
    color = vec4(tex.rgb, tex.a * u_AlphaMul);
}
