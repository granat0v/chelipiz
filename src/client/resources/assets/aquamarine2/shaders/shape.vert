#version 150
#extension GL_ARB_explicit_attrib_location : enable

layout(location = 0) in vec2 aPos;
layout(location = 1) in vec4 aColor;
layout(location = 2) in vec4 aData;   // w, h, radius, type
layout(location = 3) in vec4 aMeta;   // strokeW, waveAmp, wavePhase, rot
layout(location = 4) in vec4 aColor2;
layout(location = 5) in vec4 aUv;     // uv.xy = tex uv, uv.zw = shape centre (px)

uniform vec2 uViewport;

out vec4 vColor;
out vec4 vColor2;
out vec4 vData;
out vec4 vMeta;
out vec2 vUv;
out vec2 vCenter;
out vec2 vPos;

void main() {
    vec2 clip = vec2(aPos.x / uViewport.x * 2.0 - 1.0,
                     1.0 - aPos.y / uViewport.y * 2.0);
    gl_Position = vec4(clip, 0.0, 1.0);
    vColor = aColor;
    vColor2 = aColor2;
    vData = aData;
    vMeta = aMeta;
    vUv = aUv.xy;
    vCenter = aUv.zw;
    vPos = aPos;
}
