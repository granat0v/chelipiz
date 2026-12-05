#version 330
layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
};
layout(std140) uniform Projection { mat4 ProjMat; };
in vec3 Position;
in vec4 Color;
in vec2 UV0;
in ivec2 UV1;
in ivec2 UV2;
out vec4 tint;
out vec2 localPosition;
flat out vec2 halfSize;
flat out float cornerRadius;
flat out int effect;
flat out float effectValue;
void main() {
    gl_Position = ProjMat * ModelViewMat * vec4(Position, 1.0);
    tint = Color * ColorModulator;
    localPosition = UV0;
    halfSize = vec2(UV1) / 8.0;
    cornerRadius = float(UV2.x) / 8.0;
    effect = UV2.y / 8192;
    effectValue = float(UV2.y - effect * 8192);
}
