#version 330 core

// HandChams, flame and smoke: one step of a tiny screen-space fluid.
//
// The previous frame's field is carried upward along a turbulent (curl noise) velocity field, spread a little,
// faded with time, and the hand's silhouette is written in again as the source. Because the old field stays
// where it was on screen while the hand moves, flames and smoke trail behind every swing and step, and they
// always start from the hand's current shape.
in vec2 vUv;
out vec4 fragColor;

uniform sampler2D uPrev;     // previous field (r = heat / density)
uniform sampler2D uPrep;     // hand coverage (r)
uniform vec2 uTexel;         // texel of the field
uniform float uAspect;
uniform float uTime;
uniform float uDt;
uniform float uRise;         // screen heights per second
uniform float uLife;         // seconds until the field has faded to ~37 %
uniform float uTurb;         // turbulence 0..1
uniform float uSpread;       // spreading radius in texels
uniform float uEmit;         // source strength
uniform int uMode;           // 0 flame, 1 smoke

float hash12(vec2 p) {
    vec3 p3 = fract(vec3(p.xyx) * 0.1031);
    p3 += dot(p3, p3.yzx + 33.33);
    return fract((p3.x + p3.y) * p3.z);
}

float vnoise(vec2 p) {
    vec2 i = floor(p);
    vec2 f = fract(p);
    vec2 u = f * f * (3.0 - 2.0 * f);
    float a = hash12(i);
    float b = hash12(i + vec2(1.0, 0.0));
    float c = hash12(i + vec2(0.0, 1.0));
    float d = hash12(i + vec2(1.0, 1.0));
    return mix(mix(a, b, u.x), mix(c, d, u.x), u.y);
}

float fbm(vec2 p) {
    float v = 0.0;
    float a = 0.5;
    for (int i = 0; i < 3; i++) {
        v += a * vnoise(p);
        p = p * 2.03 + vec2(17.1, 9.2);
        a *= 0.5;
    }
    return v;
}

vec2 curl(vec2 p) {
    float e = 0.05;
    float n1 = fbm(p + vec2(0.0, e));
    float n2 = fbm(p - vec2(0.0, e));
    float n3 = fbm(p + vec2(e, 0.0));
    float n4 = fbm(p - vec2(e, 0.0));
    return vec2(n1 - n2, n4 - n3) / (2.0 * e);
}

float safeR(sampler2D tex, vec2 uv) {
    float v = texture(tex, clamp(uv, 0.0, 1.0)).r;
    return (v >= 0.0 && v <= 10.0) ? v : 0.0;
}

void main() {
    vec2 aspect = vec2(uAspect, 1.0);
    float slow = uMode == 1 ? 0.35 : 1.0;
    vec2 p = vUv * aspect * (uMode == 1 ? 3.0 : 5.0) + vec2(0.0, -uTime * uRise * 2.5);
    vec2 swirl = curl(p + vec2(uTime * 0.07 * slow, 0.0)) / aspect;
    vec2 velocity = vec2(0.0, uRise) + swirl * uTurb * (uMode == 1 ? 0.22 : 0.12);

    vec2 from = vUv - velocity * uDt;
    vec2 r = uTexel * uSpread;
    float carried = safeR(uPrev, from) * 0.4
                  + safeR(uPrev, from + vec2(r.x, 0.0)) * 0.15
                  + safeR(uPrev, from - vec2(r.x, 0.0)) * 0.15
                  + safeR(uPrev, from + vec2(0.0, r.y)) * 0.1
                  + safeR(uPrev, from - vec2(0.0, r.y)) * 0.2;
    carried *= exp(-uDt / max(uLife, 0.01));

    float cover = safeR(uPrep, vUv);
    float flicker = uMode == 1
            ? 0.55 + 0.45 * fbm(vUv * aspect * 7.0 + vec2(uTime * 0.3, -uTime * 0.5))
            : 0.45 + 0.75 * fbm(vUv * aspect * vec2(14.0, 8.0) + vec2(0.0, -uTime * 3.0));
    float source = cover * flicker * uEmit;

    fragColor = vec4(clamp(max(carried, source), 0.0, 1.5), 0.0, 0.0, 1.0);
}
