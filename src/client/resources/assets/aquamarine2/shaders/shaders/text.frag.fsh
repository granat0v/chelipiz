#version 330 core

uniform sampler2D u_Texture;

in vec2 v_TexCoord;
in vec4 v_Color;
in vec2 v_Pos;

layout (std140) uniform FrameData {
    vec2 u_Screen;
    float u_Time;
    float u_Pad;
    vec4 u_Scissor;
    float u_ScissorOn;
    float u_Pad2;
    float u_Pad3;
    float u_Pad4;
};

out vec4 fragColor;

void main() {
    float mask = texture(u_Texture, v_TexCoord).r;
    if (mask <= 0.003) discard;

    float alpha = v_Color.a * mask;
    if (u_ScissorOn > 0.5) {
        vec2 d = max(max(u_Scissor.xy - v_Pos, v_Pos - (u_Scissor.xy + u_Scissor.zw)), 0.0);
        alpha *= 1.0 - smoothstep(0.0, 1.0, length(d));
    }

    fragColor = vec4(v_Color.rgb, alpha);
}
