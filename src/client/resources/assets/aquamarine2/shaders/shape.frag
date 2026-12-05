#version 150

in vec4 vColor;
in vec4 vColor2;
in vec4 vData;    // w, h, radius, type
in vec4 vMeta;    // strokeW, waveAmp, wavePhase, rot
in vec2 vUv;
in vec2 vCenter;  // shape centre in pixel space
in vec2 vPos;     // fragment pixel position (top-left origin)

uniform sampler2D uTex;

out vec4 fragColor;

float sdRoundBox(vec2 p, vec2 b, float r) {
    vec2 q = abs(p) - b + r;
    return length(max(q, 0.0)) + min(max(q.x, q.y), 0.0) - r;
}

vec2 rot2(vec2 p, float a) {
    float c = cos(a), s = sin(a);
    return vec2(c * p.x - s * p.y, s * p.x + c * p.y);
}

void main() {
    float type = vData.w;
    vec4 color = vColor;

    if (type > 2.5) {
        // textured quad (font atlas / logo / captured blur)
        vec4 tex = texture(uTex, vUv);
        fragColor = vec4(color.rgb, color.a * tex.a);
        return;
    }

    vec2 size = vData.xy;
    float radius = min(vData.z, min(size.x, size.y) * 0.5);
    float strokeW = vMeta.x;
    float waveAmp = vMeta.y;
    float wavePhase = vMeta.z;
    float rot = vMeta.w;

    vec2 local = rot2(vPos - vCenter, -rot);
    float d = sdRoundBox(local, size * 0.5, radius);
    float a = 0.0;

    if (type < 0.5) {
        // fill (optional vertical gradient via vColor2)
        a = 1.0 - smoothstep(-0.75, 0.75, d);
        float t = clamp(local.y / max(size.y, 0.001) + 0.5, 0.0, 1.0);
        color = mix(vColor, vColor2, t);
    } else if (type < 1.5) {
        // border stroke, optionally modulated by a travelling neon wave
        float outer = 1.0 - smoothstep(-1.0, 0.0, d);
        float inner = 1.0 - smoothstep(-strokeW - 1.0, -strokeW, d);
        a = clamp(outer - inner, 0.0, 1.0);
        if (waveAmp > 0.001) {
            float ang = atan(local.y, local.x);
            float wave = 0.5 + 0.5 * sin(ang * 3.0 + wavePhase);
            a *= mix(1.0, wave, waveAmp);
        }
        color = vColor2;
    } else {
        // soft outer shadow; strokeW carries the spread distance
        float spread = max(strokeW, 1.0);
        a = d < 0.0 ? 1.0 : 1.0 - smoothstep(0.0, spread, d);
    }

    fragColor = vec4(color.rgb, color.a * a);
}
