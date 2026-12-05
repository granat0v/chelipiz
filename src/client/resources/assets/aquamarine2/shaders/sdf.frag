#version 330 core

in vec2 v_Uv;
in vec2 v_Pos;
in vec4 v_Color;
in vec4 v_Shape;
in vec4 v_Params;

layout (std140) uniform FrameData {
    vec2 u_Screen;
    float u_Time;
    float u_Pad;
    vec4 u_Scissor;
    float u_ScissorOn;
    float u_Pad2;
    float u_Pad3;
    float u_Pad4;
};

out vec4 fragColor;

const float PI = 3.14159265358979323846;
const float TAU = 6.28318530717958647692;

float sdRoundRect(vec2 p, vec2 halfSize, float r) {
    r = min(r, min(halfSize.x, halfSize.y));
    vec2 q = abs(p) - halfSize + r;
    return min(max(q.x, q.y), 0.0) + length(max(q, 0.0)) - r;
}

// Rounded-corner triangle SDF (p relative to center, clockwise points in local space are baked into uv)
float sdTriangle(vec2 p, vec2 a, vec2 b, vec2 c) {
    vec2 e0 = b - a, e1 = c - b, e2 = a - c;
    vec2 v0 = p - a, v1 = p - b, v2 = p - c;
    vec2 pq0 = v0 - e0 * clamp(dot(v0, e0) / dot(e0, e0), 0.0, 1.0);
    vec2 pq1 = v1 - e1 * clamp(dot(v1, e1) / dot(e1, e1), 0.0, 1.0);
    vec2 pq2 = v2 - e2 * clamp(dot(v2, e2) / dot(e2, e2), 0.0, 1.0);
    float s = sign(e0.x * e2.y - e0.y * e2.x);
    vec2 d = min(min(vec2(dot(pq0, pq0), s * (v0.x * e0.y - v0.y * e0.x)),
                     vec2(dot(pq1, pq1), s * (v1.x * e1.y - v1.y * e1.x))),
                     vec2(dot(pq2, pq2), s * (v2.x * e2.y - v2.y * e2.x)));
    return -sqrt(d.x) * sign(d.y);
}

// Perimeter parameter 0..1 around a rounded rect (for travelling waves)
float rectPerimeter(vec2 p, vec2 halfSize) {
    vec2 q = p / max(halfSize, vec2(0.001));
    float a = atan(q.y, q.x); // -PI..PI
    return (a + PI) / TAU;
}

void main() {
    float mode = v_Params.x;
    float glowSize = max(v_Params.y, 0.001);
    float phase = v_Params.z;
    float intensity = v_Params.w;

    vec2 shape = v_Shape.xy;   // width, height (of the logical rect)
    float radius = v_Shape.z;
    float stroke = v_Shape.w;

    vec2 halfSize = shape * 0.5;
    vec2 p = v_Uv - halfSize;  // local, origin at rect center

    // Screen-space derivative based anti-aliasing width
    float aa = max(fwidth(v_Uv.x), fwidth(v_Uv.y)) * 0.85;
    aa = clamp(aa, 0.6, 2.5);

    float alpha = 0.0;
    vec3 rgb = v_Color.rgb;

    if (mode < 0.5) {
        // 0: rounded rect fill
        float d = sdRoundRect(p, halfSize, radius);
        alpha = 1.0 - smoothstep(-aa, aa, d);
    } else if (mode < 1.5) {
        // 1: rounded rect stroke (stroke width centred on the edge)
        float d = sdRoundRect(p, halfSize, radius);
        float band = abs(d) - stroke * 0.5;
        alpha = 1.0 - smoothstep(-aa, aa, band);
    } else if (mode < 2.5) {
        // 2: soft outer glow / drop shadow
        float d = sdRoundRect(p, halfSize, radius);
        if (d <= 0.0) {
            alpha = 1.0;
        } else {
            float t = clamp(1.0 - d / glowSize, 0.0, 1.0);
            alpha = t * t * (3.0 - 2.0 * t); // smoothstep falloff
            alpha *= intensity;
        }
    } else if (mode < 3.5) {
        // 3: neon wave border (stroke + travelling highlight, no fill)
        float d = sdRoundRect(p, halfSize, radius);
        float band = abs(d) - stroke * 0.5;
        float edge = 1.0 - smoothstep(-aa, aa, band);

        float t = rectPerimeter(p, halfSize);
        float comet = sin((t - u_Time * 0.28 + phase) * TAU);
        comet = pow(max(comet, 0.0), 3.0);           // sharp head
        float shimmer = 0.5 + 0.5 * sin((t * 6.0 + u_Time * 0.9 + phase * 3.0) * TAU);
        float glow = 0.35 + 0.65 * comet + 0.10 * shimmer;

        alpha = edge * (0.28 + 0.72 * glow) * intensity;
        rgb *= 0.55 + 0.65 * glow;
    } else if (mode < 4.5) {
        // 4: circle fill (radius in shape.z, center at halfSize)
        float d = length(p) - radius;
        alpha = 1.0 - smoothstep(-aa, aa, d);
    } else if (mode < 5.5) {
        // 5: circle stroke
        float d = abs(length(p) - radius) - stroke * 0.5;
        alpha = 1.0 - smoothstep(-aa, aa, d);
    } else if (mode < 6.5) {
        // 6: capsule / pre-rotated segment (length = shape.x, half-thickness = radius)
        vec2 q = vec2(abs(p.x) - shape.x * 0.5, p.y);
        float d = length(max(q, 0.0)) + min(max(q.x, q.y), 0.0) - radius;
        alpha = 1.0 - smoothstep(-aa, aa, d);
    } else if (mode < 7.5) {
        // 7: triangle fill (canonical pointing down, rotated by phase)
        float ca = cos(phase);
        float sa = sin(phase);
        vec2 rp = mat2(ca, -sa, sa, ca) * p;
        vec2 a = vec2(-shape.x, shape.y) * 0.5;
        vec2 b = vec2( shape.x, shape.y) * 0.5;
        vec2 c = vec2(0.0, -shape.y) * 0.5;
        float d = sdTriangle(rp, a, b, c);
        alpha = 1.0 - smoothstep(-aa, aa, d);
    } else if (mode < 8.5) {
        // 8: plain square fill
        alpha = 1.0;
    } else {
        // 8: plain rect fill, no rounding
        vec2 d2 = abs(p) - halfSize;
        float d = length(max(d2, 0.0)) + min(max(d2.x, d2.y), 0.0);
        alpha = 1.0 - smoothstep(-aa, aa, d);
    }

    if (u_ScissorOn > 0.5) {
        vec2 d = max(max(u_Scissor.xy - v_Pos, v_Pos - (u_Scissor.xy + u_Scissor.zw)), 0.0);
        float outside = length(d);
        alpha *= 1.0 - smoothstep(0.0, 1.0, outside);
    }

    if (alpha <= 0.002) discard;
    fragColor = vec4(rgb, v_Color.a * alpha);
}
