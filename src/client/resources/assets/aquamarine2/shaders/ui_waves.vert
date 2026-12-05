#version 330 core

layout (location = 0) in vec2 pos;
layout (location = 1) in vec4 rect;
layout (location = 2) in vec4 params;
layout (location = 3) in vec4 color;

layout (std140) uniform MeshData {
    mat4 u_Proj;
    mat4 u_ModelView;
    vec4 u_Frame;
};

out vec2 v_Pos;
out vec4 v_Rect;
out vec4 v_Params;
out vec4 v_Color;

void main() {
    gl_Position = u_Proj * u_ModelView * vec4(pos, 0.0, 1.0);

    v_Pos = pos;
    v_Rect = rect;
    v_Params = params;
    v_Color = color;
}
