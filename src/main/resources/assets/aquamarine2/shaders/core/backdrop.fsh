#version 330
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
in vec4 tint;
in vec2 localPosition;
flat in vec2 halfSize;
flat in float cornerRadius;
out vec4 fragColor;
void main() {
    vec2 q = abs(localPosition) - halfSize + cornerRadius;
    float d = length(max(q, 0.0)) + min(max(q.x, q.y), 0.0) - cornerRadius;
    float aa = max(fwidth(d), 0.001);
    float alpha = 1.0 - smoothstep(-aa, aa, d);
    vec3 blurred = texture(Sampler0, gl_FragCoord.xy / ScreenSize).rgb;
    fragColor = vec4(blurred * tint.rgb, alpha * tint.a);
}
