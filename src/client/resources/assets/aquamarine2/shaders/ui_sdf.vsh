#version 330 core

layout(location = 0) in vec2 aPos;
layout(location = 1) in vec2 aLocal;
layout(location = 2) in vec2 aRectSize;
layout(location = 3) in vec4 aRadii;
layout(location = 4) in vec4 aColor1;
layout(location = 5) in vec4 aColor2;
layout(location = 6) in vec4 aParams;

uniform vec2 uScreenSize;

out vec2 vLocal;
out vec2 vRectSize;
out vec4 vRadii;
out vec4 vColor1;
out vec4 vColor2;
out vec4 vParams;
out vec2 vScreenUV;

void main() {
    vLocal = aLocal;
    vRectSize = aRectSize;
    vRadii = aRadii;
    vColor1 = aColor1;
    vColor2 = aColor2;
    vParams = aParams;
    // OpenGL FBO texture has (0,0) at bottom-left, while GUI has (0,0) at top-left
    vScreenUV = vec2(aPos.x / uScreenSize.x, 1.0 - (aPos.y / uScreenSize.y));
    vec2 ndc = (aPos / uScreenSize) * 2.0 - 1.0;
    gl_Position = vec4(ndc.x, -ndc.y, 0.0, 1.0);
}
