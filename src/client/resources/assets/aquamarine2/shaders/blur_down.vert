#version 150
#extension GL_ARB_explicit_attrib_location : enable

layout(location = 0) in vec2 aPos;   // NDC quad
out vec2 vUv;

void main() {
    vUv = aPos * 0.5 + 0.5;
    vUv.y = 1.0 - vUv.y;
    gl_Position = vec4(aPos, 0.0, 1.0);
}
