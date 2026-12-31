#version 330

layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
};

layout(std140) uniform Globals {
    ivec3 CameraBlockPos;
    vec3 CameraOffset;
    vec2 ScreenSize;
    float GlintAlpha;
    float GameTime;
    int MenuBlurRadius;
    int UseRgss;
};

uniform sampler2D Sampler0;

in vec2 vLocalPos;
in vec4 vTint;
in vec2 vSize;
flat in int vParamRaw;
flat in int vMode;
in float vRadius;

out vec4 fragColor;

float sdRoundBox(vec2 p, vec2 b, float r) {
    vec2 q = abs(p) - b + vec2(r);
    return min(max(q.x, q.y), 0.0) + length(max(q, 0.0)) - r;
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

void main() {
    float d;
    if (vMode == 7) {
        d = sdHudPanel(vLocalPos, vSize, vRadius, vParamRaw);
    } else {
        vec2 halfSize = vSize * 0.5;
        float r = clamp(vRadius, 0.0, min(halfSize.x, halfSize.y));
        d = sdRoundBox(vLocalPos - halfSize, halfSize, r);
    }

    float aa = max(fwidth(d) * 0.78, 0.001);
    float mask = smoothstep(aa, -aa, d);
    if (mask <= 0.001) {
        discard;
    }

    vec2 screenUV = clamp(gl_FragCoord.xy / max(ScreenSize, vec2(1.0)), vec2(0.001), vec2(0.999));
    vec3 blurredScene = texture(Sampler0, screenUV).rgb;

    float luma = dot(blurredScene, vec3(0.2126, 0.7152, 0.0722));
    vec3 frosted = mix(vec3(luma), blurredScene, 1.08);
    vec3 finalRgb = mix(frosted, vTint.rgb, vTint.a);

    fragColor = vec4(finalRgb, mask) * ColorModulator;
}
