#version 330 core

// TargetESP "Scan": a band of light sweeping over the target's real model (drawn alone into our mask: colour + depth).
//   uPass 0: the band on the visible model at half resolution (r), blurred afterwards into the glow;
//   uPass 1: the light added onto the frame (blend ONE, ONE): a bright core line, a wash trailing behind it that
//            lights up the skin's pixel rows and follows the model's own shading, a rim on the silhouette that
//            flares where the band passes, and the blurred glow around it all (one blur, so no seams).
// Heights are in blocks above the feet; uScan / uScan2 are band centres as parts of the height.
in vec2 vUv;
out vec4 fragColor;

uniform sampler2D uDepth;
uniform sampler2D uMask;
uniform sampler2D uMaskDepth;
uniform sampler2D uGlow;
uniform int uHasGlow;
uniform int uPass;
uniform int uBands;            // 1 or 2 (the second runs the other way)
uniform float uScan;
uniform float uScan2;
uniform float uDir;            // +1 rising, -1 falling
uniform float uMotion;         // 0..1, how fast the band moves right now (the wash fades at the turns)
uniform float uThick;          // core half width, blocks
uniform float uAlpha;
uniform float uGlowAmount;
uniform float uHeight;
uniform vec2 uTexel;
uniform vec3 uColor;
uniform vec3 uColor2;
uniform vec3 uBase;            // the feet, relative to the camera
uniform mat4 uInvProj;
uniform mat4 uInvView;

const float NONE = 0.99999;

vec3 viewPos(vec2 uv, float d) {
    vec4 v = uInvProj * vec4(uv * 2.0 - 1.0, d * 2.0 - 1.0, 1.0);
    return v.xyz / v.w;
}

/** The model at this pixel, in front of the world. */
bool covered(vec2 uv, out float depth) {
    depth = texture(uMaskDepth, uv).r;
    if (depth >= NONE) {
        return false;
    }
    float d = texture(uDepth, uv).r;
    return -viewPos(uv, depth).z <= -viewPos(uv, d).z * 1.003 + 0.03;
}

float heightAt(vec2 uv, float depth) {
    vec3 world = (uInvView * vec4(viewPos(uv, depth), 1.0)).xyz;
    return world.y - uBase.y;
}

/** Core line and the wash behind one band centred at c (part of the height), moving in direction dir. */
vec2 band(float y, float c, float dir) {
    float d = y - c * uHeight;
    float core = exp(-d * d / (uThick * uThick));
    float behind = -d * dir;
    float len = 0.30 * max(uHeight, 0.6);
    float wash = behind > 0.0 ? exp(-behind / len) * smoothstep(0.0, uThick * 1.2, behind) : 0.0;
    return vec2(core, wash * uMotion);
}

vec2 bands(float y) {
    vec2 b = band(y, uScan, uDir);
    if (uBands > 1) {
        vec2 b2 = band(y, uScan2, -uDir);
        b = max(b, b2) + min(b, b2) * 0.5;
    }
    return b;
}

void main() {
    if (uPass == 0) {
        vec2 px = 0.5 / vec2(textureSize(uMaskDepth, 0));
        float sum = 0.0;
        for (int i = 0; i < 4; i++) {
            vec2 o = vec2((i & 1) == 0 ? -px.x : px.x, (i & 2) == 0 ? -px.y : px.y);
            float depth;
            if (covered(vUv + o, depth)) {
                vec2 b = bands(heightAt(vUv + o, depth));
                sum += b.x + b.y * 0.3;
            }
        }
        fragColor = vec4(sum * 0.25, 0.0, 0.0, 1.0);
        return;
    }

    vec3 light = vec3(0.0);
    float depth;
    if (covered(vUv, depth)) {
        vec3 world = (uInvView * vec4(viewPos(vUv, depth), 1.0)).xyz - uBase;
        float y = world.y;
        vec2 b = bands(y);
        vec3 col = mix(uColor, uColor2, clamp(y / max(uHeight, 0.1), 0.0, 1.0));
        vec3 model = texture(uMask, vUv).rgb;
        float lum = dot(model, vec3(0.299, 0.587, 0.114));
        // the skin's pixel rows (16 per block): thin lines where one row meets the next
        float row = abs(fract(y * 16.0) - 0.5);
        float rowWidth = fwidth(y * 16.0);
        float lines = smoothstep(0.5 - rowWidth * 1.5, 0.5, row);
        // silhouette rim: an empty neighbour two pixels away
        float edge = 0.0;
        for (int i = 0; i < 4; i++) {
            vec2 o = vec2(i == 0 ? 2.0 : i == 1 ? -2.0 : 0.0, i == 2 ? 2.0 : i == 3 ? -2.0 : 0.0) * uTexel;
            edge += texture(uMaskDepth, vUv + o).r >= NONE ? 0.25 : 0.0;
        }
        float near = b.x + b.y * 0.7;
        light += col * b.x * (1.25 + 0.75 * lum);
        light += col * b.y * (0.10 + 0.32 * lum + 0.55 * lines);
        light += col * edge * (0.10 + 1.1 * near);
    }
    if (uHasGlow == 1) {
        float g = texture(uGlow, vUv).r;
        light += mix(uColor, uColor2, clamp(uScan, 0.0, 1.0)) * g * uGlowAmount * 1.6;
    }
    fragColor = vec4(light * uAlpha, 0.0);
}
