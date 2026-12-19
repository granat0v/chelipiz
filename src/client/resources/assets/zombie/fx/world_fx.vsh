#version 330 core

// Batched world effects: positions are relative to the camera (or to a mesh origin, moved by uOffset), the view
// matrix is the camera rotation.
layout(location = 0) in vec3 aPos;
layout(location = 1) in vec4 aColor;
layout(location = 2) in vec3 aUvShape;
layout(location = 3) in vec3 aParam;

uniform mat4 uView;
uniform mat4 uProj;
uniform vec3 uOffset;

out vec4 vColor;
out vec2 vUv;
out vec3 vParam;
out vec3 vRel;
flat out int vShape;

void main() {
    vec3 rel = aPos + uOffset;
    gl_Position = uProj * (uView * vec4(rel, 1.0));
    vColor = aColor;
    vUv = aUvShape.xy;
    vShape = int(aUvShape.z + 0.5);
    vParam = aParam;
    vRel = rel;
}
