#version 330

layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
};

uniform sampler2D Sampler0;

in vec2 texCoord0;
in vec4 vertexColor;

out vec4 fragColor;

void main() {
    float sdf = texture(Sampler0, texCoord0).a - 0.5;
    float aa = max(fwidth(sdf) * 0.78, 0.004);
    float alpha = smoothstep(-aa, aa, sdf);
    vec4 outCol = vec4(vertexColor.rgb, vertexColor.a * alpha) * ColorModulator;
    if (outCol.a <= 0.002) {
        discard;
    }
    fragColor = outCol;
}
