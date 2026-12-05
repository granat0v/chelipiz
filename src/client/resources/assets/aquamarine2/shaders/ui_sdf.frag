#version 330 core

in vec2 v_Pos;
in vec4 v_Rect;
in vec4 v_Params;
in vec4 v_Color;

out vec4 color;

float roundedBox(vec2 p, vec2 b, float r) {
    vec2 q = abs(p) - b + r;
    return length(max(q, 0.0)) + min(max(q.x, q.y), 0.0) - r;
}

void main() {
    vec2 pc = v_Pos - v_Rect.xy;
    vec2 b = v_Rect.zw;
    float r = max(v_Params.x, 0.0);
    float mode = v_Params.y;
    float e1 = v_Params.z;
    float e2 = v_Params.w;

    float aa = 0.75;
    float d = roundedBox(pc, b, r);

    if (mode < 0.5) {
        // Fill
        float a = 1.0 - smoothstep(-aa, aa, d);
        color = vec4(v_Color.rgb, v_Color.a * a);
    } else if (mode < 1.5) {
        // Inside border, e1 = width
        float fill = 1.0 - smoothstep(-aa, aa, d);
        float band = 1.0 - smoothstep(e1 - aa, e1 + aa, -d);
        color = vec4(v_Color.rgb, v_Color.a * fill * band);
    } else if (mode < 2.5) {
        // Soft shadow: e1 = sigma, e2 = 2*sigma^2.
        // The SDF rect is inflated by 4*sigma, so distance from the true
        // panel edge is d + 4*e1 (peak alpha at the panel edge).
        float dist = max(d + 4.0 * e1, 0.0);
        float a = exp(-dist * dist / max(e2, 0.001));
        color = vec4(v_Color.rgb, v_Color.a * a);
    } else {
        // Outer glow: e1 = inflate of the SDF rect, e2 = falloff factor.
        float dist = max(d + e1, 0.0);
        float a = exp(-dist * dist * e2);
        color = vec4(v_Color.rgb, v_Color.a * a);
    }
}
