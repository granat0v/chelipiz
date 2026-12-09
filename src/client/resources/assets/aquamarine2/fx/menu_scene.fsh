#version 330 core

// The hand holding the phone. Both are one rendered picture (a softly stylised 3D hand, the phone inked like a
// drawing), keyed to straight alpha and mipmapped. Its display was a flat green: that part is a mask, and the phone's
// display texture is mapped into it through the homography of its four corners, so the picture on it sits in the
// same slight perspective as the drawn glass. The home button gives a little when pressed.
//
// Phone space: units of half the phone's height, y up, origin in the middle of the phone. Output premultiplied.
// MenuShaders prepends menu_common.glsl.

in vec2 vUv;
out vec4 fragColor;

uniform sampler2D uHand;      // the picture: 966 x 698, top row first, straight alpha
uniform sampler2D uMask;      // where its display is, same size
uniform sampler2D uScreen;    // what the display shows, sRGB
uniform vec2 uRigPos;         // phone centre, ndc (x scaled by the aspect)
uniform float uRigScale;      // ndc per phone unit
uniform float uRigRot;        // radians, counter-clockwise
uniform float uPower;         // backlight 0..1.15
uniform vec3 uKeys;           // y: pressed amount of the home button
uniform vec3 uScreenTint;     // linear, rough colour of the display
uniform vec3 uHomo0;          // phone point -> display uv, rows of the homography
uniform vec3 uHomo1;
uniform vec3 uHomo2;

// picture: where the phone is (pixels), and how many pixels one phone unit is
const vec2 PHOTO = vec2(966.0, 698.0);
const vec2 PHOTO_C = vec2(176.0, 268.5);
const float PHOTO_U = 259.5;
// the forearm leaves the bottom edge of the picture going down and to the right
const float ARM_SLOPE = 1.47;
const vec2 HOME = vec2(0.0713, -0.8382);
const float HOME_R = 0.081;

vec2 screenUv(vec2 p) {
    vec3 q = vec3(p, 1.0);
    float w = dot(uHomo2, q);
    return vec2(dot(uHomo0, q), dot(uHomo1, q)) / w;
}

void main() {
    float aspect = uRes.x / uRes.y;
    vec2 ndc = vec2((vUv.x * 2.0 - 1.0) * aspect, vUv.y * 2.0 - 1.0);
    float cs = cos(uRigRot);
    float sn = sin(uRigRot);
    vec2 q = (ndc - uRigPos) / uRigScale;
    vec2 p = vec2(cs * q.x + sn * q.y, -sn * q.x + cs * q.y);

    vec2 pp = PHOTO_C + vec2(p.x, -p.y) * PHOTO_U;
    float below = pp.y - (PHOTO.y - 1.5);
    if (below > 0.0) {
        // past the bottom edge the arm carries on along its own direction
        pp = vec2(pp.x - below * ARM_SLOPE, PHOTO.y - 1.5);
    }
    vec2 huv = pp / PHOTO;
    if (huv.x < 0.0 || huv.x > 1.0 || huv.y < 0.0) {
        fragColor = vec4(0.0);
        return;
    }
    vec4 hand = texture(uHand, huv);
    if (hand.a < 0.002) {
        fragColor = vec4(0.0);
        return;
    }
    float mask = below > 0.0 ? 0.0 : texture(uMask, huv).r;
    vec3 col = lin(hand.rgb);

    // the drawn phone is paper white: into the dusk of the backdrop, without losing its ink
    float paper = smoothstep(0.55, 0.9, dot(hand.rgb, vec3(0.333))) * (1.0 - smoothstep(0.08, 0.2, abs(hand.r - hand.b)));
    col *= mix(vec3(0.86, 0.86, 0.9), vec3(0.74, 0.76, 0.82), paper);
    // the far forearm falls into the dark
    float far = clamp((p.x - 0.9) / 2.8, 0.0, 1.0) + clamp(-p.y - 1.2, 0.0, 1.5) * 0.25;
    col *= 1.0 - 0.5 * clamp(far, 0.0, 1.0);

    // home button: pressed in, it darkens and its ring sinks
    vec2 hd = p - HOME;
    float hb = smoothstep(HOME_R, HOME_R * 0.8, length(hd));
    col *= 1.0 - 0.35 * uKeys.y * hb;

    if (mask > 0.001) {
        vec2 suv = screenUv(p);
        vec3 img = lin(texture(uScreen, vec2(clamp(suv.x, 0.0, 1.0), 1.0 - clamp(suv.y, 0.0, 1.0))).rgb);
        vec3 shown = img * (0.95 * min(uPower, 1.15)) + vec3(0.003, 0.0032, 0.004);
        // the glass of a drawing: two clean diagonal glints and a faint rim of shade along the bezel
        float diag = suv.x * 0.8 + suv.y * 0.55;
        float glint = smoothstep(0.035, 0.0, abs(diag - 0.32)) * 0.7 + smoothstep(0.012, 0.0, abs(diag - 0.4)) * 0.5;
        glint *= smoothstep(0.75, 0.2, suv.y) * smoothstep(0.0, 0.15, suv.x);
        shown += vec3(0.05, 0.052, 0.058) * glint;
        vec2 e = min(suv, 1.0 - suv);
        shown *= 0.82 + 0.18 * smoothstep(0.0, 0.03, min(e.x, e.y * 0.56));
        col = mix(col, shown, mask);
    }

    // the display lights the thumb and the fingers next to it
    float skin = clamp((hand.r - hand.b) * 4.0, 0.0, 1.0);
    vec2 sc = screenUv(p);
    vec2 out2 = max(max(-sc, sc - vec2(1.0)), vec2(0.0));
    float near = exp(-length(out2) * 7.0) * (1.0 - mask);
    col += uScreenTint * near * skin * min(uPower, 1.15) * 0.06;

    fragColor = vec4(col * uFade * hand.a, hand.a);
}
