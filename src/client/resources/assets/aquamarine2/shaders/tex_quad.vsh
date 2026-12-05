#version 330 core

layout(location = 0) in vec2 aPos;
layout(location = 1) in vec2 aUV;
layout(location = 2) in vec4 aColor;
layout(location = 3) in vec2 aExtra;

uniform vec2 uScreenSize;

out vec2 vUV;
out vec4 vColor;
out vec2 vExtra;
out vec2 vPosPx;

void main() {
    vUV = aUV;
    vColor = aColor;
    vExtra = aExtra;
    vPosPx = aPos;
    vec2 ndc = (aPos / uScreenSize) * 2.0 - 1.0;
    gl_Position = vec4(ndc.x, -ndc.y, 0.0, 1.0);
}
