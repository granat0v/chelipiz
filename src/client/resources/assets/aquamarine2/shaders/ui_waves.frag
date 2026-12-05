#version 330 core

in vec2 v_Pos;
in vec4 v_Rect;
in vec4 v_Params;
in vec4 v_Color;

layout (std140) uniform MeshData {
    mat4 u_Proj;
    mat4 u_ModelView;
    vec4 u_Frame;
};

out vec4 color;

float roundedBox(vec2 p, vec2 b, float r) {
    vec2 q = abs(p) - b + r;
    return length(max(q, 0.0)) + min(max(q.x, q.y), 0.0) - r;
}

void main() {
    vec2 pc = v_Pos - v_Rect.xy;
    vec2 b = v_Rect.zw;

    float r = max(v_Params.x, 0.0);
    float count = clamp(v_Params.y, 1.0, 8.0);
    float speed = v_Params.z;
    float amp = v_Params.w;

    // Clip to the panel shape
    float d = roundedBox(pc, b, r);
    float mask = 1.0 - smoothstep(-0.8, 0.8, d);
    if (mask <= 0.0) discard;

    float t = u_Frame.x * speed;
    float xn = pc.x / max(b.x, 1.0);
    float yn = pc.y / max(b.y, 1.0);

    float acc = 0.0;
    for (int i = 0; i < 8; i++) {
        if (float(i) >= count) break;

        float fi = float(i);
        float base = -0.75 + 1.5 * (fi + 0.5) / count;

        float off = sin(xn * 2.4 + t + fi * 1.93) * amp
                  + sin(xn * 4.7 - t * 0.62 + fi * 0.71) * amp * 0.5
                  + cos(xn * 1.15 + t * 0.33 + fi * 0.5) * amp * 0.35;

        float dy = yn - (base + off);

        // Tight neon core + soft halo
        acc += exp(-dy * dy * 300.0);
        acc += exp(-dy * dy * 42.0) * 0.16;
    }

    acc = min(acc, 1.55);
    color = vec4(v_Color.rgb, v_Color.a * acc * mask);
}
