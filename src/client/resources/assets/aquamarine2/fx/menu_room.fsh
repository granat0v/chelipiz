#version 330 core

// The dark smoky room behind the menu, rendered at a reduced resolution (it is all soft) into a float target.
// MenuShaders prepends menu_common.glsl.

in vec2 vUv;
out vec4 fragColor;

void main() {
    float aspect = uRes.x / uRes.y;
    vec2 ndc = vec2((vUv.x * 2.0 - 1.0) * aspect, vUv.y * 2.0 - 1.0);
    vec3 acc = lin(uAccent);
    vec3 acc2 = lin(uAccent2);
    fragColor = vec4(room(ndc, aspect, uTime, acc, acc2), 1.0);
}
