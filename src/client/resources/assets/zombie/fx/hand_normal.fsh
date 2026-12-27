#version 330 core

// HandChams: smooth view-space normals of the hand at a reduced resolution.
//
// Per-pixel depth differences are noisy: the depth buffer is quantised, so on a slanted face the steps between
// depth values show up as stripes along the lines of equal depth. Instead, 1/z (which is linear across a flat
// face in screen space) is fitted with least squares over a 5x5 window. Samples that do not lie on the centre's
// plane (other faces, the background) are left out, so faces stay flat and only their borders get a slight bevel
// from the bilinear filtering of this small texture.
in vec2 vUv;
out vec4 fragColor;

uniform sampler2D uDepth;
uniform vec2 uLowTexel;
uniform vec2 uTanHalf;

const float NEAR = 0.05;
const float FAR = 100.0;

float invZ(vec2 uv, out bool covered) {
    float d = texture(uDepth, uv).r;
    covered = d < 0.99999;
    float ndc = d * 2.0 - 1.0;
    return (FAR + NEAR - ndc * (FAR - NEAR)) / (2.0 * NEAR * FAR);
}

void main() {
    bool c0;
    float w0 = invZ(vUv, c0);
    if (!c0) {
        fragColor = vec4(0.0);
        return;
    }
    // screen position in units of tan(fov) so the gradient maps straight to the normal
    vec2 step = uLowTexel * 2.0 * uTanHalf;

    // first guess: one-sided differences towards the closer neighbour
    bool cr;
    bool cl;
    bool cu;
    bool cd;
    float wr = invZ(vUv + vec2(uLowTexel.x, 0.0), cr);
    float wl = invZ(vUv - vec2(uLowTexel.x, 0.0), cl);
    float wu = invZ(vUv + vec2(0.0, uLowTexel.y), cu);
    float wd = invZ(vUv - vec2(0.0, uLowTexel.y), cd);
    float gx = (cr && (!cl || abs(wr - w0) < abs(w0 - wl))) ? wr - w0 : (cl ? w0 - wl : 0.0);
    float gy = (cu && (!cd || abs(wu - w0) < abs(w0 - wd))) ? wu - w0 : (cd ? w0 - wd : 0.0);
    vec2 g = vec2(gx, gy) / step;

    // least squares over the samples that agree with that plane
    float sxx = 0.0;
    float sxy = 0.0;
    float syy = 0.0;
    float sxw = 0.0;
    float syw = 0.0;
    float tolerance = w0 * 0.03 + length(g * step) * 1.5;
    for (int j = -2; j <= 2; j++) {
        for (int i = -2; i <= 2; i++) {
            if (i == 0 && j == 0) {
                continue;
            }
            vec2 o = vec2(float(i), float(j));
            bool c;
            float w = invZ(vUv + o * uLowTexel, c);
            vec2 delta = o * step;
            float dw = w - w0;
            if (c && abs(dw - dot(g, delta)) < tolerance) {
                sxx += delta.x * delta.x;
                sxy += delta.x * delta.y;
                syy += delta.y * delta.y;
                sxw += delta.x * dw;
                syw += delta.y * dw;
            }
        }
    }
    float det = sxx * syy - sxy * sxy;
    if (det > 1e-12) {
        g = vec2(syy * sxw - sxy * syw, sxx * syw - sxy * sxw) / det;
    }

    vec2 s = (vUv * 2.0 - 1.0) * uTanHalf;
    vec3 n = normalize(vec3(g, dot(g, s) - w0));
    // Turn it towards the viewer. Not by the sign of z: a face seen at a grazing angle near the side of the screen
    // has z close to 0, and flipping by its sign made neighbouring pixels point in opposite directions (stripes).
    vec3 toEye = vec3(-s, 1.0);
    if (dot(n, toEye) < 0.0) {
        n = -n;
    }
    fragColor = vec4(n, 1.0);
}
