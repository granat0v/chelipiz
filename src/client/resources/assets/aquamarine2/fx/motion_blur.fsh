#version 330 core

// Camera motion blur: reproject this pixel with the previous camera, smear along the screen-space path.
in vec2 vUv;
out vec4 fragColor;

uniform sampler2D uScene;
uniform sampler2D uDepth;
uniform mat4 uInvProj;
uniform mat4 uInvView;
uniform mat4 uPrevViewProj;
uniform vec3 uCamDelta;     // current camera - previous camera (blocks)
uniform float uScale;
uniform float uMaxLen;      // fraction of the screen width
#ifdef SAMPLES
const int uSamples = SAMPLES;   // compiled per quality: a fixed loop the compiler can unroll
#define LOOP_MAX SAMPLES
#else
uniform int uSamples;
#define LOOP_MAX 18
#endif
uniform float uAspect;

void main() {
    vec3 here = texture(uScene, vUv).rgb;
    float d = texture(uDepth, vUv).r;
    if (!(d >= 0.0 && d <= 1.0)) {
        fragColor = vec4(here, 1.0);
        return;
    }
    bool sky = d >= 0.99999;
    vec4 v = uInvProj * vec4(vUv * 2.0 - 1.0, (sky ? 0.9999 : d) * 2.0 - 1.0, 1.0);
    if (!(abs(v.w) > 1.0e-6)) {
        fragColor = vec4(here, 1.0);
        return;
    }
    v /= v.w;
    vec3 rel = (uInvView * vec4(v.xyz, sky ? 0.0 : 1.0)).xyz;
    vec4 prev;
    if (sky) {
        prev = uPrevViewProj * vec4(rel, 0.0);
    } else {
        // relative to the previous camera
        prev = uPrevViewProj * vec4(rel + uCamDelta, 1.0);
    }
    // negated comparisons also reject NaN in GLSL 3.30
    if (!(prev.w > 1.0e-4)) {
        fragColor = vec4(here, 1.0);
        return;
    }
    vec2 prevUv = prev.xy / prev.w * 0.5 + 0.5;
    if (!(abs(prevUv.x) < 1.0e4 && abs(prevUv.y) < 1.0e4)) {
        fragColor = vec4(here, 1.0);
        return;
    }
    vec2 vel = (vUv - prevUv) * uScale;
    float aspect = max(uAspect, 1.0e-4);
    // clamp the length (in aspect-correct units)
    float len = length(vec2(vel.x * aspect, vel.y));
    if (!(len >= 0.0 && len < 1.0e3)) {
        fragColor = vec4(here, 1.0);
        return;
    }
    float maxLen = uMaxLen * aspect;
    if (len > maxLen) {
        vel *= maxLen / len;
    }
    if (length(vel * vec2(textureSize(uScene, 0))) < 0.5) {
        fragColor = vec4(here, 1.0);
        return;
    }
    float jitter = fract(52.9829189 * fract(dot(gl_FragCoord.xy, vec2(0.06711056, 0.00583715))));
    vec3 sum = vec3(0.0);
    float wsum = 0.0;
    for (int i = 0; i < LOOP_MAX; i++) {
        if (i >= uSamples) {
            break;
        }
        float t = (float(i) + jitter) / float(uSamples) - 0.5;
        // gentle triangle weight: the centre counts more, the ends fade out (no hard ghost edges)
        float w = 1.0 - abs(t) * 1.2;
        sum += texture(uScene, clamp(vUv + vel * t, vec2(0.001), vec2(0.999))).rgb * w;
        wsum += w;
    }
    fragColor = vec4(wsum > 1.0e-4 ? sum / wsum : here, 1.0);
}
