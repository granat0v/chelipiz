#version 330 core

layout (location = 0) in vec2 a_Pos;
layout (location = 1) in vec2 a_Uv;
layout (location = 2) in vec4 a_Color;
layout (location = 3) in vec4 a_Shape;
layout (location = 4) in vec4 a_Params;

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

out vec2 v_Uv;
out vec2 v_Pos;
out vec4 v_Color;
out vec4 v_Shape;
out vec4 v_Params;

void main() {
    gl_Position = u_Proj * u_ModelView * vec4(a_Pos, 0.0, 1.0);
    v_Uv = a_Uv;
    v_Pos = a_Pos;
    v_Color = a_Color;
    v_Shape = a_Shape;
    v_Params = a_Params;
}
