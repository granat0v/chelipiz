#version 330 core

in vec2 vUV;

uniform vec2 uRectSize;
uniform vec4 uRadii;
uniform vec4 uHeaderTint;
uniform vec4 uAccent1;
uniform vec4 uAccent2;
uniform float uTime;
uniform float uPixelRatio;
uniform float uIntensity;
uniform float uSpeed;
uniform float uStrands;
uniform float uHarmonics;
uniform float uShimmer;
uniform float uSeed;

out vec4 fragColor;

float sdRoundedBox(vec2 p, vec2 b, vec4 r) {
    float rad = (p.x > 0.0)
        ? ((p.y > 0.0) ? r.z : r.y)
        : ((p.y > 0.0) ? r.w : r.x);
    rad = min(rad, min(b.x, b.y));
    vec2 q = abs(p) - b + vec2(rad);
    return min(max(q.x, q.y), 0.0) + length(max(q, 0.0)) - rad;
}

// Evaluates y(x) and dy/dx for calligraphic constant-thickness ribbon waves (no fill!)
vec2 evalStrand(float xNorm, float idx, float t, float aspect) {
    float phase = idx * 1.37 + uSeed * 2.13;
    float speedDir = (mod(idx, 2.0) < 0.5) ? 1.0 : -0.78;
    float freq1 = (2.2 + idx * 0.55) * 3.14159265;
    float freq2 = (4.6 + idx * 0.85) * 3.14159265;
    float freq3 = (8.2 - idx * 0.35) * 3.14159265;

    float a1 = 0.20 - idx * 0.018;
    float a2 = (0.095 + idx * 0.012) * uHarmonics;
    float a3 = 0.042 * uHarmonics;

    float p1 = xNorm * freq1 + t * speedDir * 1.15 + phase;
    float p2 = xNorm * freq2 - t * speedDir * 0.82 + phase * 1.7;
    float p3 = xNorm * freq3 + t * 1.55 - phase * 0.9;

    float y = 0.50
            + a1 * sin(p1)
            + a2 * sin(p2)
            + a3 * cos(p3);

    float dyDxNorm = a1 * freq1 * cos(p1)
                   + a2 * freq2 * cos(p2)
                   - a3 * freq3 * sin(p3);
    // Convert slope to pixel-space derivative dy/dx = dyDxNorm * (H / W)
    float slopePx = dyDxNorm / max(aspect, 1.0);
    return vec2(y, slopePx);
}

void main() {
    vec2 localPx = vUV * uRectSize;
    vec2 halfSize = uRectSize * 0.5;
    float aa = max(0.55 / max(uPixelRatio, 1.0), 0.35);

    float dBox = sdRoundedBox(localPx - halfSize, halfSize, uRadii);
    float boxMask = 1.0 - smoothstep(-aa, aa, dBox);
    if (boxMask <= 0.001) discard;

    // Base toned header surface (no solid wave fill - pure translucent header tint)
    vec3 col = uHeaderTint.rgb;
    float alpha = uHeaderTint.a;

    if (uIntensity > 0.005) {
        float aspect = uRectSize.x / max(uRectSize.y, 1.0);
        float t = uTime * uSpeed;
        int strandCount = clamp(int(uStrands + 0.5), 2, 6);

        // Gentle horizontal vignette near far edges so waves breathe naturally
        float edgeEase = smoothstep(0.0, 0.06, vUV.x) * smoothstep(1.0, 0.94, vUV.x);

        vec3 waveLight = vec3(0.0);
        float waveAlphaBoost = 0.0;
        float prevDistPx = 1000.0;

        for (int i = 0; i < 6; i++) {
            if (i >= strandCount) break;
            float fi = float(i);
            vec2 wy = evalStrand(vUV.x, fi, t, aspect);
            float yPx = wy.x * uRectSize.y;
            // Constant perpendicular pixel distance to curve
            float distPx = abs(localPx.y - yPx) / sqrt(1.0 + wy.y * wy.y);

            float layerDepth = 1.0 - (fi / float(max(strandCount, 1))) * 0.48;
            float coreWidth = mix(0.62, 1.05, layerDepth);

            // Crisp core filament (no fill below curve!)
            float core = smoothstep(coreWidth + aa, max(0.0, coreWidth - aa), distPx);
            // Soft neon corona falloff
            float corona = exp(-distPx * mix(0.42, 0.24, layerDepth)) * 0.34;

            // Travelling light pulse gliding along the filament
            float pulseWave = 0.5 + 0.5 * sin(vUV.x * 7.5 - t * (1.8 + fi * 0.25) + fi * 2.1);
            float shimmerPulse = mix(1.0, 0.65 + 0.70 * pow(pulseWave, 3.0), uShimmer);

            float colorMix = clamp(0.5 + 0.5 * sin(vUV.x * 3.6 + fi * 0.95 - t * 0.45), 0.0, 1.0);
            vec3 strandRgb = mix(uAccent1.rgb, uAccent2.rgb, colorMix);
            // Pearlescent highlight at core center
            vec3 coreRgb = mix(strandRgb, vec3(1.0), 0.32 * core * shimmerPulse);

            // Harmonic interference node bloom where two strands cross closely
            float crossing = exp(-(distPx + prevDistPx) * 0.55) * uShimmer * 0.42;
            prevDistPx = min(prevDistPx, distPx);

            float strength = (core * 0.88 + corona + crossing) * layerDepth * shimmerPulse * edgeEase * uIntensity;
            waveLight += coreRgb * strength;
            waveAlphaBoost += strength * 0.55;
        }

        // Subtle micro-caustic bokeh glints along centerplane when shimmer > 0
        if (uShimmer > 0.05) {
            float glintX = fract(vUV.x * 14.0 + sin(t * 0.35) * 0.5);
            float glintY = 0.5 + 0.22 * sin(floor(vUV.x * 14.0) * 2.7 + t * 0.9 + uSeed);
            vec2 glintDelta = vec2((glintX - 0.5) * (uRectSize.x / 14.0), localPx.y - glintY * uRectSize.y);
            float glintD = length(glintDelta);
            float glint = exp(-glintD * 0.65) * uShimmer * uIntensity * 0.22 * edgeEase;
            waveLight += mix(uAccent1.rgb, vec3(1.0), 0.45) * glint;
            waveAlphaBoost += glint * 0.4;
        }

        // Soft additive-screen blend that never blows out to harsh eye-searing white
        vec3 combinedWave = 1.0 - exp(-waveLight * 1.15);
        col = col + combinedWave * (1.0 - col * 0.35);
        alpha = clamp(alpha + waveAlphaBoost * (1.0 - alpha), 0.0, 1.0);
    }

    // Subtle 1px bottom separator hairline inside header
    float bottomLine = 1.0 - smoothstep(0.0, 1.1, abs(uRectSize.y - localPx.y - 0.5));
    vec3 borderCol = mix(uAccent1.rgb, vec3(1.0), 0.55);
    col = mix(col, borderCol, bottomLine * 0.10);
    alpha = max(alpha, bottomLine * 0.12);

    fragColor = vec4(clamp(col, 0.0, 1.0), alpha * boxMask);
}
