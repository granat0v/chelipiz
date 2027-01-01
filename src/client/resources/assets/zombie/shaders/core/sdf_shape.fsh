#version 330

layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
};

in vec2 vLocalPos;
in vec4 vColor;
in vec2 vSize;
in float vParam;
flat in int vParamRaw;
flat in int vMode;
in float vRadius;

out vec4 fragColor;

float sdRoundBox(vec2 p, vec2 b, float r) {
    vec2 q = abs(p) - b + vec2(r);
    return min(max(q.x, q.y), 0.0) + length(max(q, 0.0)) - r;
}

float sdTriangle(vec2 p, vec2 p0, vec2 p1, vec2 p2) {
    vec2 e0 = p1 - p0, e1 = p2 - p1, e2 = p0 - p2;
    vec2 v0 = p - p0, v1 = p - p1, v2 = p - p2;
    vec2 pq0 = v0 - e0 * clamp(dot(v0, e0) / dot(e0, e0), 0.0, 1.0);
    vec2 pq1 = v1 - e1 * clamp(dot(v1, e1) / dot(e1, e1), 0.0, 1.0);
    vec2 pq2 = v2 - e2 * clamp(dot(v2, e2) / dot(e2, e2), 0.0, 1.0);
    float s = sign(e0.x * e2.y - e0.y * e2.x);
    vec2 d = min(min(
        vec2(dot(pq0, pq0), s * (v0.x * e0.y - v0.y * e0.x)),
        vec2(dot(pq1, pq1), s * (v1.x * e1.y - v1.y * e1.x))),
        vec2(dot(pq2, pq2), s * (v2.x * e2.y - v2.y * e2.x)));
    return -sqrt(d.x) * sign(d.y);
}

float sdHudPanel(vec2 localPos, vec2 size, float rBody, int packedRaw) {
    float tabW = float(packedRaw >> 6) * 0.5;
    float tabH = float(packedRaw & 63) * 0.5;
    if (tabH <= 0.08 || tabW <= 2.0) {
        vec2 hs = size * 0.5;
        return sdRoundBox(localPos - hs, hs, clamp(rBody, 0.0, min(hs.x, hs.y)));
    }

    float maxBodyR = min(size.x, max(size.y - tabH, 2.0)) * 0.5;
    float rb = clamp(rBody, 0.0, maxBodyR);

    vec2 bodyHalf = vec2(size.x * 0.5, max(1.0, (size.y - tabH) * 0.5));
    vec2 bodyCenter = vec2(size.x * 0.5, tabH + bodyHalf.y);
    float dBody = sdRoundBox(localPos - bodyCenter, bodyHalf, rb);

    float safeTabW = min(tabW, max(12.0, size.x - rb * 1.5 - 6.0));
    float filletK = min(8.5, min(tabH * 0.52, max(1.0, (size.x - safeTabW) * 0.35)));
    float rTab = min(clamp(rb * 0.76, 0.0, 8.5), min(safeTabW * 0.45, tabH * 0.48));
    float tabBottom = min(size.y - 1.5, tabH + rb + filletK);
    vec2 tabHalf = vec2(safeTabW * 0.5, max(1.0, tabBottom * 0.5));
    vec2 tabCenter = vec2(size.x * 0.5, tabHalf.y);
    float dTab = sdRoundBox(localPos - tabCenter, tabHalf, rTab);

    float h = clamp(0.5 + 0.5 * (dTab - dBody) / max(filletK, 0.001), 0.0, 1.0);
    return mix(dTab, dBody, h) - filletK * h * (1.0 - h);
}

vec3 hsv2rgb(vec3 c) {
    vec4 K = vec4(1.0, 2.0 / 3.0, 1.0 / 3.0, 3.0);
    vec3 p = abs(fract(c.xxx + K.xyz) * 6.0 - K.www);
    return c.z * mix(K.xxx, clamp(p - K.xxx, 0.0, 1.0), c.y);
}

// Computes stylish corner-weighted specular gradient mask that vanishes to 0.0 at edge midpoints
void computeGradientRim(vec2 localPos, vec2 size, float extraTabMask, out vec3 rimRgb, out float rimFade) {
    vec2 n = (localPos / max(size, vec2(1.0))) * 2.0 - 1.0;
    float ax = abs(n.x);
    float ay = abs(n.y);
    float cornerFade = smoothstep(0.10, 0.94, min(ax, ay));

    // Asymmetric diagonal glass highlight (top-left & bottom-right primary specular, opposite corners softer)
    float tlBr = pow(clamp(0.5 + 0.5 * abs(n.x * 0.7071 + n.y * 0.7071), 0.0, 1.0), 1.4);
    float specTopLeft = clamp((-n.x - n.y) * 0.5, 0.0, 1.0);

    rimFade = max(cornerFade * (0.58 + 0.62 * tlBr), extraTabMask);
    rimRgb = mix(vColor.rgb, vec3(1.0), 0.22 * specTopLeft * rimFade);
}

float hash21(vec2 p) {
    p = fract(p * vec2(123.34, 456.21));
    p += dot(p, p + 45.32);
    return fract(p.x * p.y);
}

float vnoise(vec2 p) {
    vec2 i = floor(p);
    vec2 f = fract(p);
    f = f * f * (3.0 - 2.0 * f);
    float a = hash21(i);
    float b = hash21(i + vec2(1.0, 0.0));
    float c = hash21(i + vec2(0.0, 1.0));
    float d = hash21(i + vec2(1.0, 1.0));
    return mix(mix(a, b, f.x), mix(c, d, f.x), f.y);
}

float fbm(vec2 p) {
    float v = 0.0;
    float amp = 0.5;
    for (int i = 0; i < 4; i++) {
        v += amp * vnoise(p);
        p = p * 2.03 + vec2(17.3, 9.1);
        amp *= 0.5;
    }
    return v;
}

// Pale, desaturated lift of a panel colour: the fog that glow dissolves into.
vec3 fogColorOf(vec3 base) {
    float lum = dot(base, vec3(0.299, 0.587, 0.114));
    vec3 lifted = clamp(base * 1.85 + vec3(0.20), 0.0, 1.0);
    return mix(lifted, vec3(lum * 2.2 + 0.37), 0.38);
}

void main() {
    vec2 halfSize = vSize * 0.5;
    vec2 centerPos = vLocalPos - halfSize;
    float r = clamp(vRadius, 0.0, min(halfSize.x, halfSize.y));

    if (vMode == 0) {
        float d = sdRoundBox(centerPos, halfSize, r);
        float aa = max(fwidth(d) * 0.78, 0.001);
        float alpha = smoothstep(aa, -aa, d);
        vec4 outCol = vec4(vColor.rgb, vColor.a * alpha) * ColorModulator;
        if (outCol.a <= 0.001) discard;
        fragColor = outCol;
    } else if (vMode == 1) {
        // Stylish gradient border: luminous around corners, fading to invisible at edge midpoints
        float thickness = max(vParam, 0.5);
        float dOuter = sdRoundBox(centerPos, halfSize, r);
        float dRing = abs(dOuter + thickness * 0.5) - thickness * 0.5;
        float aa = max(fwidth(dOuter) * 0.78, 0.001);
        float ringAlpha = smoothstep(aa, -aa, dRing);

        // Tiny controls (< 14px, e.g. picker cursors) keep full ring visibility; panels/buttons get gradient fade
        vec3 rimRgb = vColor.rgb;
        float rimFade = 1.0;
        if (max(vSize.x, vSize.y) > 14.5) {
            computeGradientRim(vLocalPos, vSize, 0.0, rimRgb, rimFade);
        }

        vec4 outCol = vec4(rimRgb, clamp(vColor.a * 1.28, 0.0, 1.0) * ringAlpha * rimFade) * ColorModulator;
        if (outCol.a <= 0.001) discard;
        fragColor = outCol;
    } else if (vMode == 2) {
        // Seamless outer drop shadow: extends 1.8px inward past d=0 so ZERO slit/gap exists between shadow and panel
        float spread = max(vParam, 1.0);
        float d = sdRoundBox(centerPos, halfSize, r);
        float aa = max(fwidth(d) * 0.85, 0.001);
        float outsideMask = smoothstep(-2.1 - aa, -0.42, d);
        float distOut = max(d, 0.0) / spread;
        float falloff = exp(-2.35 * distOut * distOut);
        float alpha = outsideMask * falloff;
        vec4 outCol = vec4(vColor.rgb, vColor.a * alpha) * ColorModulator;
        if (outCol.a <= 0.001) discard;
        fragColor = outCol;
    } else if (vMode == 3) {
        float s = min(vSize.x, vSize.y);
        float rt = clamp(vRadius, 0.4, s * 0.16);
        vec2 p0 = vec2(vSize.x - rt, rt * 2.42);
        vec2 p1 = vec2(vSize.x - rt, vSize.y - rt);
        vec2 p2 = vec2(rt * 2.42, vSize.y - rt);
        float d = sdTriangle(vLocalPos, p0, p1, p2) - rt;
        float aa = max(fwidth(d) * 0.78, 0.001);
        float alpha = smoothstep(aa, -aa, d);
        vec4 outCol = vec4(vColor.rgb, vColor.a * alpha) * ColorModulator;
        if (outCol.a <= 0.001) discard;
        fragColor = outCol;
    } else if (vMode == 4) {
        float d = sdRoundBox(centerPos, halfSize, r);
        float aa = max(fwidth(d) * 0.78, 0.001);
        float alpha = smoothstep(aa, -aa, d);
        if (alpha <= 0.001) discard;
        float hue = clamp(vParam / 360.0, 0.0, 1.0);
        float sat = clamp(vLocalPos.x / max(vSize.x, 1.0), 0.0, 1.0);
        float bri = clamp(1.0 - (vLocalPos.y / max(vSize.y, 1.0)), 0.0, 1.0);
        vec3 rgb = hsv2rgb(vec3(hue, sat, bri));
        fragColor = vec4(rgb, vColor.a * alpha) * ColorModulator;
    } else if (vMode == 5) {
        float d = sdRoundBox(centerPos, halfSize, r);
        float aa = max(fwidth(d) * 0.78, 0.001);
        float alpha = smoothstep(aa, -aa, d);
        if (alpha <= 0.001) discard;
        float hue = clamp(vLocalPos.x / max(vSize.x, 1.0), 0.0, 1.0);
        vec3 rgb = hsv2rgb(vec3(hue, 0.90, 0.96));
        fragColor = vec4(rgb, vColor.a * alpha) * ColorModulator;
    } else if (vMode == 6) {
        float d = sdRoundBox(centerPos, halfSize, r);
        float aa = max(fwidth(d) * 0.78, 0.001);
        float alpha = smoothstep(aa, -aa, d);
        if (alpha <= 0.001) discard;
        vec2 cell = floor(vLocalPos / 3.5);
        float checker = mod(cell.x + cell.y, 2.0);
        vec3 bg = mix(vec3(0.14, 0.16, 0.20), vec3(0.24, 0.27, 0.33), checker);
        float ramp = clamp(vLocalPos.x / max(vSize.x, 1.0), 0.0, 1.0);
        vec3 composited = mix(bg, vColor.rgb, ramp);
        fragColor = vec4(composited, vColor.a * alpha) * ColorModulator;
    } else if (vMode == 7) {
        // Wrapped centered-header HUD panel fill
        float d = sdHudPanel(vLocalPos, vSize, vRadius, vParamRaw);
        float aa = max(fwidth(d) * 0.78, 0.001);
        float alpha = smoothstep(aa, -aa, d);
        vec4 outCol = vec4(vColor.rgb, vColor.a * alpha) * ColorModulator;
        if (outCol.a <= 0.001) discard;
        fragColor = outCol;
    } else if (vMode == 8) {
        // Wrapped centered-header HUD panel stylish mid-fading gradient outline
        float dOuter = sdHudPanel(vLocalPos, vSize, vRadius, vParamRaw);
        float dRing = abs(dOuter + 0.5) - 0.5;
        float aa = max(fwidth(dOuter) * 0.78, 0.001);
        float ringAlpha = smoothstep(aa, -aa, dRing);

        float tabW = float(vParamRaw >> 6) * 0.5;
        float tabH = float(vParamRaw & 63) * 0.5;
        float tabCornerMask = 0.0;
        if (tabH > 0.5 && vLocalPos.y <= tabH + 3.5) {
            float tx = abs(vLocalPos.x - vSize.x * 0.5) / max(tabW * 0.5, 1.0);
            tabCornerMask = smoothstep(0.22, 0.95, clamp(tx, 0.0, 1.15)) * 0.88;
        }

        vec2 bodySize = vec2(vSize.x, max(1.0, vSize.y - tabH));
        vec2 bodyPos = vec2(vLocalPos.x, max(0.0, vLocalPos.y - tabH));
        vec3 rimRgb;
        float rimFade;
        computeGradientRim(bodyPos, bodySize, tabCornerMask, rimRgb, rimFade);

        vec4 outCol = vec4(rimRgb, clamp(vColor.a * 1.32, 0.0, 1.0) * ringAlpha * rimFade) * ColorModulator;
        if (outCol.a <= 0.001) discard;
        fragColor = outCol;
    } else if (vMode == 10) {
        // Animated haze fill: drifting fog lightens the panel, thicker towards the border.
        // Packed param: bits 0..10 = phase (wraps every 240 s), bits 11..14 = seed.
        float d = sdRoundBox(centerPos, halfSize, r);
        float aa = max(fwidth(d) * 0.78, 0.001);
        float inside = smoothstep(aa, -aa, d);
        if (inside <= 0.001) discard;
        int hazePacked = vParamRaw;
        float phase = float(hazePacked & 2047) / 2047.0;
        float seed = float((hazePacked >> 11) & 15);
        float ang = phase * 6.28318530718;
        vec2 drift = vec2(cos(ang), sin(ang)) * 23.0 + vec2(seed * 19.19, seed * 7.77);
        vec2 np = (vLocalPos + drift) * 0.009;
        float fogN = fbm(np) * 0.78 + fbm(np * 2.9 + 11.3) * 0.24;
        float fogMask = smoothstep(0.24, 0.94, fogN);
        float edgeBoost = mix(1.22, 0.90, smoothstep(2.0, 30.0, -d));
        float fogAmt = clamp(fogMask * edgeBoost, 0.0, 1.0) * 0.40;
        vec3 fogRgb = fogColorOf(vColor.rgb);
        vec3 rgb = mix(vColor.rgb, fogRgb, fogAmt);
        // Soft meniscus light right at the border where the fog gathers.
        rgb = mix(rgb, fogRgb, smoothstep(5.0, 0.0, -d) * 0.18);
        fragColor = vec4(rgb, vColor.a * inside) * ColorModulator;
    } else if (vMode == 11) {
        // Outer glow under haze: starts in the given colour at the border and
        // dissolves into pale fog colour as it fades out over vParam pixels.
        float d = sdRoundBox(centerPos, halfSize, r);
        if (d <= 0.0) discard;
        float range = max(vParam, 1.0);
        float t = clamp(d / range, 0.0, 1.0);
        float fall = exp(-2.4 * t * t) * (1.0 - smoothstep(0.82, 1.0, t));
        vec3 fogRgb = fogColorOf(vColor.rgb);
        vec3 rgb = mix(vColor.rgb, fogRgb, smoothstep(0.12, 1.0, t));
        float alpha = vColor.a * fall;
        if (alpha <= 0.001) discard;
        fragColor = vec4(rgb, alpha) * ColorModulator;
    } else {
        // Mode 9: Wrapped centered-header HUD panel seamless outer shadow (zero gap at d=0)
        float spread = 9.0;
        float d = sdHudPanel(vLocalPos, vSize, vRadius, vParamRaw);
        float aa = max(fwidth(d) * 0.85, 0.001);
        float outsideMask = smoothstep(-2.1 - aa, -0.42, d);
        float distOut = max(d, 0.0) / spread;
        float falloff = exp(-2.35 * distOut * distOut);
        float alpha = outsideMask * falloff;
        vec4 outCol = vec4(vColor.rgb, vColor.a * alpha) * ColorModulator;
        if (outCol.a <= 0.001) discard;
        fragColor = outCol;
    }
}
