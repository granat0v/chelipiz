#version 330 core

// The hand holding the phone. The hand is a photograph (keyed, straight alpha, mipmapped); the phone it holds is
// drawn here, in the space of the photo, so the fingers wrap it exactly as they did in the picture: the photo keeps
// the fingers over the left edge and the thumb over the face, the phone fills the hole between them. The shading the
// phone had in the photo (the shadow of the thumb, the darkening near the fingers) comes along as an occlusion map.
//
// Phone space: units of half the phone's height, y up, origin in the middle of the phone. Output premultiplied.
// MenuShaders prepends menu_common.glsl.

in vec2 vUv;
out vec4 fragColor;

uniform sampler2D uHand;      // the photo: 1008 x 678, top row first
uniform sampler2D uAO;        // occlusion of the phone in the photo: 205 x 466, top row first
uniform sampler2D uScreen;    // what the display shows, sRGB
uniform vec2 uRigPos;         // phone centre, ndc (x scaled by the aspect)
uniform float uRigScale;      // ndc per phone unit
uniform float uRigRot;        // radians, counter-clockwise
uniform float uPower;         // backlight 0..1.15
uniform vec3 uKeys;           // pressed amount of the left, middle and right key
uniform vec3 uScreenTint;     // linear, rough colour of the display

const float PW = 0.442;       // half width of the phone
const float PR = 0.095;       // corner radius
const vec2 SCR_C = vec2(0.0, 0.47);
const vec2 SCR_H = vec2(0.33, 0.41);
const float KEY_Y = -0.07;

// photo: where the phone was (pixels), and how many pixels one phone unit is
const vec2 PHOTO = vec2(1008.0, 678.0);
const vec2 PHOTO_C = vec2(174.5, 249.0);
const float PHOTO_U = 233.0;

float sdBox(vec2 p, vec2 h, float r) {
    vec2 q = abs(p) - h + vec2(r);
    return length(max(q, vec2(0.0))) + min(max(q.x, q.y), 0.0) - r;
}

float aa(float d, float px) {
    return clamp(0.5 - d / px, 0.0, 1.0);
}

// a round key: a dark cap in a thin bright ring; returns colour, w = coverage
vec4 roundKey(vec2 p, vec2 c, float r, vec3 ringC, float press, float px) {
    vec2 d = p - c;
    float dist = length(d);
    float cover = aa(dist - r, px);
    if (cover <= 0.0) {
        return vec4(0.0);
    }
    float ringW = r * 0.16;
    float ring = aa(abs(dist - r + ringW) - ringW * 0.5, px);
    // the cap: a gentle dome, lit from the upper right, darker when pressed
    vec2 n2 = d / max(r, 1e-4);
    float dome = sqrt(max(0.0, 1.0 - dot(n2, n2)));
    float lit = clamp(dot(normalize(vec3(n2 * 0.6, dome + 0.2)), normalize(vec3(0.55, 0.7, 0.6))), 0.0, 1.0);
    vec3 cap = vec3(0.006) + vec3(0.03) * pow(lit, 6.0) * (1.0 - press * 0.7);
    // the ring catches the light along its upper right
    float catchL = 0.55 + 0.45 * clamp(dot(normalize(d + vec2(1e-5)), normalize(vec2(0.6, 0.8))), 0.0, 1.0);
    vec3 ringCol = ringC * catchL * (1.0 - press * 0.35);
    vec3 col = mix(cap, ringCol, ring);
    // the gap around the key
    col *= 1.0 - 0.6 * aa(abs(dist - r) - px * 0.6, px);
    return vec4(col, cover);
}

float bar(vec2 p, vec2 c, vec2 h, float px) {
    return aa(sdBox(p - c, h, h.y), px);
}

vec4 phone(vec2 p, float px) {
    float d = sdBox(p, vec2(PW, 1.0), PR);
    float cover = aa(d, px);
    if (cover <= 0.0) {
        return vec4(0.0);
    }
    // body: glossy black plastic
    vec3 col = vec3(0.0032, 0.0034, 0.004);
    // a soft sheen across the upper face, as if from the window up on the right
    float sheen = smoothstep(0.32, 0.0, abs(p.x * 0.85 + p.y * 0.45 - 0.7));
    col += vec3(0.007, 0.0075, 0.0085) * sheen;
    // the rounded edge: lit on the top and the right, its far side in shadow
    float e = 1.0 - smoothstep(0.0, 0.035, -d);
    vec2 g = vec2(sdBox(p + vec2(0.002, 0.0), vec2(PW, 1.0), PR) - sdBox(p - vec2(0.002, 0.0), vec2(PW, 1.0), PR),
                  sdBox(p + vec2(0.0, 0.002), vec2(PW, 1.0), PR) - sdBox(p - vec2(0.0, 0.002), vec2(PW, 1.0), PR));
    vec2 n = normalize(-g + vec2(1e-6));
    float rim = clamp(dot(n, normalize(vec2(0.55, 0.85))), 0.0, 1.0);
    col += vec3(0.11, 0.115, 0.125) * e * pow(rim, 2.0);
    col += vec3(0.012) * e;
    // a crisp specular line just inside the edge on the top right
    float line = aa(abs(d + 0.012) - 0.0025, px) * pow(rim, 4.0);
    col += vec3(0.16, 0.17, 0.19) * line;

    // the display: a window in the glass
    float ds = sdBox(p - SCR_C, SCR_H, 0.025);
    float scr = aa(ds, px);
    // bezel shading around the window
    col *= 1.0 - 0.45 * smoothstep(0.035, 0.0, ds) * (1.0 - scr);
    if (scr > 0.0) {
        vec2 suv = (p - SCR_C) / SCR_H * 0.5 + 0.5;
        vec3 img = lin(texture(uScreen, suv).rgb);
        // a hint of the pixel grid and the glass in front of it
        vec3 shown = img * (0.92 * min(uPower, 1.15));
        shown += vec3(0.004, 0.0045, 0.006);
        // inner shadow of the bezel over the panel
        shown *= 0.75 + 0.25 * smoothstep(-0.03, -0.004, -(-ds));
        shown *= 1.0 - 0.35 * smoothstep(-0.03, 0.0, ds);
        col = mix(col, shown, scr);
    }
    // glass reflections over everything on the face: a soft diagonal band and the window as a blurred highlight
    float band = smoothstep(0.12, 0.0, abs(p.x * 0.9 - p.y * 0.42 + 0.05)) * 0.5
               + smoothstep(0.03, 0.0, abs(p.x * 0.9 - p.y * 0.42 - 0.22)) * 0.35;
    band *= smoothstep(-0.6, 0.4, p.y);
    col += vec3(0.012, 0.013, 0.015) * band * smoothstep(0.0, -0.06, d);

    // earpiece
    float ear = bar(p, vec2(0.0, 0.945), vec2(0.065, 0.009), px);
    col = mix(col, vec3(0.002), ear);
    col += vec3(0.05) * bar(p, vec2(0.0, 0.952), vec2(0.06, 0.0025), px) * 0.6;

    // the three round keys
    vec4 k = roundKey(p, vec2(-0.255, KEY_Y), 0.062, vec3(0.62, 0.64, 0.68), uKeys.x, px);
    col = mix(col, k.rgb, k.w);
    k = roundKey(p, vec2(0.0, KEY_Y), 0.088, vec3(0.78, 0.80, 0.84), uKeys.y, px);
    col = mix(col, k.rgb, k.w);
    k = roundKey(p, vec2(0.255, KEY_Y), 0.062, vec3(0.78, 0.50, 0.54), uKeys.z, px);
    col = mix(col, k.rgb, k.w);

    // the small bar keys below
    for (int i = 0; i < 4; i++) {
        vec2 c = i < 2 ? vec2(i == 0 ? -0.235 : 0.235, -0.78) : vec2(i == 2 ? -0.11 : 0.11, -0.9);
        vec2 h = i < 2 ? vec2(0.085, 0.013) : vec2(0.07, 0.013);
        float b = bar(p, c, h, px);
        float top = bar(p, c + vec2(0.0, 0.006), h - vec2(0.006, 0.008), px);
        col = mix(col, vec3(0.012), b);
        col += vec3(0.07, 0.072, 0.08) * top * 0.6;
    }

    // occlusion from the photo: the thumb's shadow, the darkening near the fingers
    vec2 auv = vec2(p.x / PW * 0.5 + 0.5, 0.5 - p.y * 0.5);
    float ao = texture(uAO, auv).r * 1.15;
    col *= mix(0.25, 1.0, clamp(ao, 0.0, 1.0)) * (0.85 + 0.15 * clamp(ao, 0.0, 1.15));
    return vec4(col, cover);
}

void main() {
    float aspect = uRes.x / uRes.y;
    vec2 ndc = vec2((vUv.x * 2.0 - 1.0) * aspect, vUv.y * 2.0 - 1.0);
    float cs = cos(uRigRot);
    float sn = sin(uRigRot);
    vec2 q = (ndc - uRigPos) / uRigScale;
    vec2 p = vec2(cs * q.x + sn * q.y, -sn * q.x + cs * q.y);
    float px = 2.0 / uRes.y / uRigScale;

    // the photo; past its right and bottom edges the forearm carries on out of the frame
    vec2 pp = PHOTO_C + vec2(p.x, -p.y) * PHOTO_U;
    vec2 huv = pp / PHOTO;
    if (huv.x > 1.0) {
        huv.y -= (huv.x - 1.0) * 0.12;
    }
    vec4 hand = vec4(0.0);
    if (huv.x >= 0.0 && huv.y >= 0.0 && huv.y <= 1.0) {
        hand = texture(uHand, vec2(min(huv.x, 0.999), huv.y));
    } else if (huv.y > 1.0 && huv.x > 0.55) {
        hand = texture(uHand, vec2(min(huv.x, 0.999), 0.999));
    }

    vec4 ph = phone(p, px);
    vec3 col = ph.rgb * ph.a;
    float a = ph.a;

    if (hand.a > 0.001) {
        vec3 skin = lin(hand.rgb);
        // into the light of the room: dimmer, a touch cooler, the far forearm falling into the dark
        float far = clamp((p.x - 1.0) / 2.6, 0.0, 1.0);
        skin *= vec3(0.80, 0.80, 0.84) * (1.0 - 0.45 * far);
        // the display lights the thumb and the fingers next to it
        float ds = sdBox(p - SCR_C, SCR_H, 0.025);
        float near = exp(-max(ds, 0.0) * 5.0) * smoothstep(-0.2, 0.3, p.y + 0.35);
        skin += uScreenTint * near * min(uPower, 1.15) * 0.05 * (0.6 + 0.4 * dot(skin, vec3(0.33)) * 3.0);
        col = col * (1.0 - hand.a) + skin * hand.a;
        a = a + hand.a * (1.0 - a);
    }
    fragColor = vec4(col * uFade, a);
}
