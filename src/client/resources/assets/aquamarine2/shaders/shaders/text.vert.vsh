#version 330 core

layout (location = 0) in vec2 a_Pos;
layout (location = 1) in vec2 a_TexCoord;
layout (location = 2) in vec4 a_Color;

layout (std140) uniform MeshData {
    mat4 u_Proj;
    mat4 u_ModelView;
};

layout (std140) uniform FrameData {
    vec2 u_Screen;
    float u_Time;
    float u_Pad;
    vec4 u_Scissor;
    float u_ScissorOn;
    float u_Pad2;
    float u_Pad3;
    float u_Pad4;
};

out vec2 v_TexCoord;
out vec4 v_Color;
out vec2 v_Pos;

void main() {
    gl_Position = u_Proj * u_ModelView * vec4(a_Pos, 0.0, 1.0);
    v_TexCoord = a_TexCoord;
    v_Color = a_Color;
    v_Pos = a_Pos;
}
