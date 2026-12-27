#version 330

layout(std140) uniform AquaFrame {
    mat4 ProjMat;
    vec4 ScreenSize;
    vec4 FrameParams;
};

in vec3 Position;
in vec2 UV0;
in vec4 Color;
in vec4 Shape;
in vec4 Radius;
in vec4 Merge;
in vec4 Extra;
in vec4 Clip;

out vec2 vLocal;
out vec2 vScreen;
out vec4 vColor;
flat out vec4 vShape;
flat out vec4 vRadius;
flat out vec4 vMerge;
flat out vec4 vExtra;
flat out vec4 vClip;

void main() {
    gl_Position = ProjMat * vec4(Position, 1.0);
    vLocal = UV0;
    vScreen = Position.xy;
    vColor = Color;
    vShape = Shape;
    vRadius = Radius;
    vMerge = Merge;
    vExtra = Extra;
    vClip = Clip;
}
