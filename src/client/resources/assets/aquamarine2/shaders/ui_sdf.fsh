#version 330 core

in vec2 vLocal;
in vec2 vRectSize;
in vec4 vRadii;
in vec4 vColor1;
in vec4 vColor2;
in vec4 vParams;
in vec2 vScreenUV;

uniform sampler2D uBlurTex;
uniform float uPixelRatio;

out vec4 fragColor;

float sdRoundedBox(vec2 p, vec2 b, vec4 r) {
    float rad = (p.x > 0.0)
        ? ((p.y > 0.0) ? r.z : r.y)
        : ((p.y > 0.0) ? r.w : r.x);
    rad = min(rad, min(b.x, b.y));
    vec2 q = abs(p) - b + vec2(rad);
    return min(max(q.x, q.y), 0.0) + length(max(q, 0.0)) - rad;
}

vec2 erf2(vec2 x) {
    vec2 s = sign(x);
    vec2 a = abs(x);
    vec2 t = 1.0 + (0.278393 + (0.230389 + 0.078108 * (a * a)) * a) * a;
    t *= t;
    return s - s / (t * t);
}

float boxShadowIntegralX(float x, float y, float sigma, float corner, vec2 halfSize) {
    float delta = min(halfSize.y - corner - abs(y), 0.0);
    float curved = halfSize.x - corner + sqrt(max(0.0, corner * corner - delta * delta));
    vec2 integral = 0.5 + 0.5 * erf2((x + vec2(-curved, curved)) * (0.70710678 / sigma));
    return integral.y - integral.x;
}

float roundedBoxGaussianShadow(vec2 p, vec2 halfSize, float cornerR, float sigma) {
    float low = p.y - halfSize.y;
    float high = p.y + halfSize.y;
    float start = clamp(-3.0 * sigma, low, high);
    float end = clamp(3.0 * sigma, low, high);
    if (end <= start) {
        return 0.0;
    }
    float stepSize = (end - start) * 0.25;
    float y = start + stepSize * 0.5;
    float acc = 0.0;
    for (int i = 0; i < 4; i++) {
        acc += boxShadowIntegralX(p.x, p.y - y, sigma, cornerR, halfSize)
             * exp(-(y * y) / (2.0 * sigma * sigma));
        y += stepSize;
    }
    return acc * stepSize * (0.39894228 / sigma);
}

void main() {
    int mode = int(vParams.x + 0.5);
    float aa = max(0.55 / max(uPixelRatio, 1.0), 0.35);
    vec2 halfSize = vRectSize * 0.5;
    vec2 p = vLocal - halfSize;

    if (mode == 0) {
        // Mode 0: Crisp SDF Rounded Rect + Optional Analytical Inner Hairline Border
        float d = sdRoundedBox(p, halfSize, vRadii);
        float fillMask = 1.0 - smoothstep(-aa, aa, d);
        if (fillMask <= 0.001) discard;

        float gradT = clamp(vLocal.y / max(vRectSize.y, 1.0), 0.0, 1.0);
        vec4 baseCol = vColor1;
        float borderW = vParams.y;
        float extraMix = vParams.z;
        if (extraMix > 0.001) {
            baseCol = mix(vColor1, vColor2, gradT * extraMix);
        }

        if (borderW > 0.01 && extraMix <= 0.001) {
            float innerMask = 1.0 - smoothstep(-aa, aa, d + borderW);
            float borderFactor = clamp(fillMask - innerMask, 0.0, 1.0);
            vec3 rgb = mix(baseCol.rgb, vColor2.rgb, borderFactor * vColor2.a);
            float outA = mix(baseCol.a, max(baseCol.a, vColor2.a), borderFactor) * fillMask;
            fragColor = vec4(rgb, outA);
        } else {
            fragColor = vec4(baseCol.rgb, baseCol.a * fillMask);
        }
    } else if (mode == 1) {
        // Mode 1: Frosted Glass Panel (samples live Dual-Kawase blurred world, NO noise!)
        float d = sdRoundedBox(p, halfSize, vRadii);
        float fillMask = 1.0 - smoothstep(-aa, aa, d);
        if (fillMask <= 0.001) discard;

        vec3 blurredWorld = texture(uBlurTex, clamp(vScreenUV, vec2(0.001), vec2(0.999))).rgb;
        float glassAlpha = vColor1.a;
        float blurMix = clamp(vParams.z, 0.0, 1.0);

        // Blend blurred world with tinted neutral surface
        vec3 surfaceRgb = mix(blurredWorld, vColor1.rgb, glassAlpha);
        // Subtle top-edge specular sheen for physical glass weight (unslop: subtle, calm)
        float topSheen = (1.0 - smoothstep(0.0, 18.0, vLocal.y)) * vParams.w;
        surfaceRgb += vec3(topSheen);

        float borderW = vParams.y;
        float outAlpha = mix(glassAlpha, 1.0, blurMix);
        if (borderW > 0.01 && vColor2.a > 0.001) {
            float innerMask = 1.0 - smoothstep(-aa, aa, d + borderW);
            float borderFactor = clamp(fillMask - innerMask, 0.0, 1.0);
            surfaceRgb = mix(surfaceRgb, vColor2.rgb, borderFactor * vColor2.a);
            outAlpha = max(outAlpha, borderFactor * vColor2.a);
        }
        fragColor = vec4(surfaceRgb, outAlpha * fillMask);
    } else if (mode == 2) {
        // Mode 2: Analytical Gaussian Soft Drop Shadow with Translucent Interior Cutout
        float sigma = max(0.75, vParams.y * 0.5);
        float spread = vParams.z;
        float cutoutInterior = vParams.w;
        float offsetY = vColor2.x;

        vec2 pShadow = (vLocal - vec2(0.0, offsetY)) - halfSize;
        vec2 shadowHalf = max(vec2(1.0), halfSize + vec2(spread));
        float avgCorner = clamp((vRadii.x + vRadii.y + vRadii.z + vRadii.w) * 0.25 + spread, 0.0, min(shadowHalf.x, shadowHalf.y));

        float shadowVal = roundedBoxGaussianShadow(pShadow, shadowHalf, avgCorner, sigma);

        if (cutoutInterior > 0.5) {
            float dPanel = sdRoundedBox(p, halfSize, vRadii);
            float outsidePanel = smoothstep(-aa, aa, dPanel);
            shadowVal *= outsidePanel;
        }

        float finalA = vColor1.a * clamp(shadowVal, 0.0, 1.0);
        if (finalA <= 0.001) discard;
        fragColor = vec4(vColor1.rgb, finalA);
    } else if (mode == 3) {
        // Mode 3: Dock Circular Icon Button Radial Halo & Rim Glow
        float btnRadius = vParams.y;
        float glowReach = max(1.0, vParams.z);
        float rimStrength = vParams.w;
        float dist = length(p) - btnRadius;

        float halo = exp(-max(dist, 0.0) / (glowReach * 0.42));
        float outerFade = 1.0 - smoothstep(0.0, glowReach, max(dist, 0.0));
        float insideMask = smoothstep(-btnRadius, 0.0, dist) * 0.35 + smoothstep(-2.0, 0.5, dist) * 0.65;
        float rim = exp(-abs(dist) * 1.15) * rimStrength;

        vec3 col = mix(vColor1.rgb, vColor2.rgb, clamp(rim, 0.0, 1.0));
        float alpha = clamp((halo * outerFade * insideMask * vColor1.a) + (rim * vColor2.a), 0.0, 1.0);
        if (alpha <= 0.001) discard;
        fragColor = vec4(col, alpha);
    } else {
        // Mode 4: Crisp Analytical SDF Circle / Ring
        float radius = min(halfSize.x, halfSize.y);
        float d = length(p) - radius;
        float fillMask = 1.0 - smoothstep(-aa, aa, d);
        if (fillMask <= 0.001) discard;

        float ringThickness = vParams.y;
        if (ringThickness > 0.01) {
            float inner = 1.0 - smoothstep(-aa, aa, d + ringThickness);
            float ring = clamp(fillMask - inner, 0.0, 1.0);
            vec3 rgb = mix(vColor1.rgb, vColor2.rgb, ring * vColor2.a);
            float outA = mix(vColor1.a, max(vColor1.a, vColor2.a), ring) * fillMask;
            fragColor = vec4(rgb, outA);
        } else {
            fragColor = vec4(vColor1.rgb, vColor1.a * fillMask);
        }
    }
}
