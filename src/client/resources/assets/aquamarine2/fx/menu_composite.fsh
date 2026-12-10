#version 330 core

// Puts the menu together at full resolution: the room (reduced resolution), the hand and the phone (render scale of
// the quality setting), the halo of the lit display, and for the loading splash our logo with its progress line;
// then the filmic grade. MenuShaders prepends menu_common.glsl.

in vec2 vUv;
out vec4 fragColor;

uniform sampler2D uRoom;
uniform sampler2D uScene;
uniform sampler2D uLogo;      // r = signed distance of the logo, 0.5 on the edge, the texture spans [-1, 1]
uniform float uSceneOn;
uniform float uAlpha;         // opacity of the whole layer
// halo of the display: centre and the two half axes of the projected window (ndc, x scaled by the aspect)
uniform vec2 uHaloC;
uniform vec2 uHaloX;
uniform vec2 uHaloY;
uniform float uHalo;
// splash
uniform float uLogoOn;
uniform vec2 uLogoPos;        // ndc
uniform float uLogoSize;      // half size of the texture square in ndc units
uniform float uLogoGrow;      // 0..1 the mark grows out of its skeleton
uniform float uLogoAlpha;
uniform float uProgress;
uniform float uBarAlpha;

float logoDist(vec2 p) {
    // p in logo units (-1..1 across the texture)
    vec2 uv = p * 0.5 + 0.5;
    vec2 cuv = clamp(uv, vec2(0.0), vec2(1.0));
    float d = (texture(uLogo, cuv).r - 0.5) * 0.6;
    return d + length((uv - cuv) * 2.0);
}

void main() {
    float aspect = uRes.x / uRes.y;
    vec2 ndc = vec2((vUv.x * 2.0 - 1.0) * aspect, vUv.y * 2.0 - 1.0);
    vec3 acc = lin(uAccent);
    vec3 acc2 = lin(uAccent2);
    vec3 col = texture(uRoom, vUv).rgb;

    if (uHalo > 0.001) {
        // soft bloom around the lit window, in the colour of what it shows
        mat2 m = mat2(uHaloX, uHaloY);
        vec2 l = inverse(m) * (ndc - uHaloC);
        vec2 q = abs(l) - vec2(1.0);
        float d = length(max(q, vec2(0.0))) + min(max(q.x, q.y), 0.0);
        float size = length(uHaloY);
        // three soft falloffs: a close glow off the glass, a wide bloom and a very wide wash of light
        float dd = max(d, 0.0) * size;
        float g = exp(-dd * 7.0) * 0.26 + exp(-dd * 2.4) * 0.13 + exp(-dd * 0.9) * 0.045;
        col += mix(acc, vec3(0.9, 0.95, 1.0), 0.3) * g * uHalo * 0.22;
    }

    if (uSceneOn > 0.5) {
        vec4 s = texture(uScene, vUv);
        col = col * (1.0 - s.a) + s.rgb;
        if (uHalo > 0.001) {
            // a little of the bloom spills over the edges of the hand and the phone
            mat2 m = mat2(uHaloX, uHaloY);
            vec2 l = inverse(m) * (ndc - uHaloC);
            vec2 q = abs(l) - vec2(1.0);
            float d = length(max(q, vec2(0.0))) + min(max(q.x, q.y), 0.0);
            float size = length(uHaloY);
            col += mix(acc, vec3(1.0), 0.3) * exp(-max(d, 0.0) * size * 14.0) * s.a * uHalo * 0.035;
        }
    }

    if (uLogoOn > 0.5) {
        vec2 lp = (ndc - uLogoPos) / uLogoSize;
        float d = logoDist(lp);
        float px = 2.0 / uRes.y / uLogoSize * 1.2;
        // grows from inside: the threshold moves from deep inside the stroke to its edge
        float th = mix(-0.09, 0.0, uLogoGrow);
        float fill = smoothstep(px, -px, d - th);
        // the distance field saturates 0.3 away from the stroke: the near glow fades out before that, a round
        // halo carries the light further, so nothing ends on the square of the texture
        float dd = max(d - th, 0.0);
        float glow = (exp(-dd * 11.0) * 0.6 + exp(-dd * 5.0) * 0.18) * (1.0 - smoothstep(0.1, 0.28, dd))
                   + exp(-length(lp) * 1.6) * 0.16;
        float breathe = 0.85 + 0.15 * sin(uTime * 2.2);
        vec3 tint = mix(acc, acc2, saturate1(lp.x * 0.5 + 0.5));
        col += tint * glow * breathe * 0.35 * uLogoAlpha * uLogoGrow;
        vec3 face = mix(vec3(1.0), mix(acc, vec3(1.0), 0.6), saturate1(0.5 - lp.y * 0.4));
        col = mix(col, face * 1.15, fill * uLogoAlpha);

        // progress: a hairline under the mark, the filled part in the accent with a bright head
        float barW = 0.36;
        float barY = uLogoPos.y - uLogoSize * 1.35;
        float lx = (ndc.x - uLogoPos.x) / barW;
        float dy = abs(ndc.y - barY);
        float line = smoothstep(1.6 / uRes.y, 0.4 / uRes.y, dy) * step(abs(lx), 1.0);
        float edge = smoothstep(1.0, 0.85, abs(lx));
        float f = lx * 0.5 + 0.5;
        float on = step(f, uProgress);
        vec3 track = vec3(0.07, 0.075, 0.09);
        vec3 fillC = mix(acc, acc2, f) * 1.4;
        col = mix(col, mix(track, fillC, on), line * edge * uBarAlpha);
        float head = exp(-pow((f - uProgress) * barW * uRes.y * 0.25, 2.0)) * exp(-dy * uRes.y * 0.35);
        col += mix(acc, vec3(1.0), 0.5) * head * 0.9 * uBarAlpha * step(0.002, uProgress) * step(uProgress, 0.999);
    }

    fragColor = vec4(grade(col, vUv), uAlpha);
}
