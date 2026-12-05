#version 330 core

precision lowp float;

in vec2 uv;
out vec4 fragColor;

uniform sampler2D u_Texture;

layout (std140) uniform BlitData {
    float u_Alpha;
    float u_Pad0;
    float u_Pad1;
    float u_Pad2;
};

void main() {
    vec4 c = texture(u_Texture, uv);
    fragColor = vec4(c.rgb, c.a * u_Alpha);
}
