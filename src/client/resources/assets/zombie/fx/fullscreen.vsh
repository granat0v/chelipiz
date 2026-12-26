#version 330 core

// Attribute-less fullscreen triangle: vertices 0,1,2 -> (0,0) (2,0) (0,2) in UV space.
out vec2 vUv;

void main() {
    vec2 uv = vec2(float((gl_VertexID << 1) & 2), float(gl_VertexID & 2));
    vUv = uv;
    gl_Position = vec4(uv * 2.0 - 1.0, 0.0, 1.0);
}
