#version 330

layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
};

layout(std140) uniform Projection {
    mat4 ProjMat;
};

in vec3 Position;
in vec2 UV0;
in vec4 Color;
in ivec2 UV1;
in ivec2 UV2;
in float LineWidth;

out vec2 vLocalPos;
out vec4 vTint;
out vec2 vSize;
flat out int vParamRaw;
flat out int vMode;
out float vRadius;

void main() {
    gl_Position = ProjMat * ModelViewMat * vec4(Position, 1.0);
    vLocalPos = UV0;
    vTint = Color;
    vSize = vec2(UV1) / 16.0;
    vParamRaw = UV2.x;
    vMode = UV2.y;
    vRadius = LineWidth;
}
