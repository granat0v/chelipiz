#version 330 core

// Chams, step 1: coverage of the players at half resolution, for the glow around them.
//   r = coverage of every player pixel (visible or behind a wall, when walls are on)
//   g = coverage of the visible pixels only
in vec2 vUv;
out vec4 fragColor;

uniform sampler2D uDepth;      // the world's depth
uniform sampler2D uMaskDepth;  // depth of the players drawn alone
uniform float uWalls;          // 1 = show players behind walls
uniform mat4 uInvProj;

float viewDistance(float d) {
    float z = d * 2.0 - 1.0;
    return -(uInvProj[2].z * z + uInvProj[3].z) / (uInvProj[2].w * z + uInvProj[3].w);
}

void main() {
    vec2 px = 0.5 / vec2(textureSize(uMaskDepth, 0));
    float r = 0.0;
    float g = 0.0;
    for (int i = 0; i < 4; i++) {
        vec2 o = vec2((i & 1) == 0 ? -px.x : px.x, (i & 2) == 0 ? -px.y : px.y);
        float m = texture(uMaskDepth, vUv + o).r;
        if (m < 0.99999) {
            float d = texture(uDepth, vUv + o).r;
            float visible = viewDistance(m) <= viewDistance(d) * 1.003 + 0.03 ? 1.0 : 0.0;
            g += visible;
            r += max(visible, uWalls);
        }
    }
    fragColor = vec4(r * 0.25, g * 0.25, 0.0, 1.0);
}
