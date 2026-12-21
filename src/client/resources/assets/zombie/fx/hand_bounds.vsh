#version 330 core

// HandChams composite: instead of a fullscreen triangle, a quad around the hand's screen bounds (read from the
// 1x1 bounds texture, padded by how far the mode's glow / outline reaches). Everything outside it would only copy
// the frame onto itself, so it is not drawn at all.
out vec2 vUv;

uniform sampler2D uBounds;
uniform vec2 uPad;     // padding in uv units

void main() {
    vec4 b = texelFetch(uBounds, ivec2(0, 0), 0);
    bool valid = b.x >= 0.0 && b.y >= 0.0 && b.z <= 1.0 && b.w <= 1.0 && b.z >= b.x && b.w >= b.y;
    vec2 lo = valid ? clamp(b.xy - uPad, 0.0, 1.0) : vec2(0.0);
    vec2 hi = valid ? clamp(b.zw + uPad, 0.0, 1.0) : vec2(0.0);
    // two triangles: 0 1 2, 2 1 3 over the corners lo/hi
    int i = gl_VertexID;
    int corner = i < 3 ? i : (i == 3 ? 2 : (i == 4 ? 1 : 3));
    vec2 uv = vec2((corner & 1) == 1 ? hi.x : lo.x, (corner & 2) == 2 ? hi.y : lo.y);
    vUv = uv;
    gl_Position = vec4(uv * 2.0 - 1.0, 0.0, 1.0);
}
