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
out vec4 vColor;
out vec2 vSize;
out float vParam;
flat out int vParamRaw;
flat out int vMode;
out float vRadius;

void main() {
    gl_Position = ProjMat * ModelViewMat * vec4(Position, 1.0);
    vLocalPos = UV0;
    vColor = Color;
    vSize = vec2(UV1) / 16.0;
    vParam = float(UV2.x) / 64.0;
    vParamRaw = UV2.x;
    vMode = UV2.y;
    vRadius = LineWidth;
}
