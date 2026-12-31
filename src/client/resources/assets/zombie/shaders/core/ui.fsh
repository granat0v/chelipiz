#version 330

// Zombie UI uber-shader. Every primitive is a quad; the kind (Shape.z)
// selects how the fragment is evaluated. Geometry is described analytically
// (signed distance fields), so edges stay sharp at any scale.

layout(std140) uniform AquaFrame {
    mat4 ProjMat;
    vec4 ScreenSize;
    vec4 FrameParams;
};

uniform sampler2D FontSampler;
uniform sampler2D BlurSampler;
uniform sampler2D SceneSampler;
uniform sampler2D SpriteSampler;
uniform sampler2D ArtSampler;

in vec2 vLocal;
in vec2 vScreen;
in vec4 vColor;
flat in vec4 vShape;   // half width, half height, kind, kind parameter
flat in vec4 vRadius;  // corner radii: top-left, top-right, bottom-right, bottom-left
flat in vec4 vMerge;   // merged shape: center offset xy, half size zw (z <= 0 disables)
flat in vec4 vExtra;   // merged radius, smoothing, extra values
flat in vec4 vClip;    // clip rectangle in screen pixels

out vec4 fragColor;

float sdRoundBox(vec2 p, vec2 b, vec4 r) {
    float rr = p.x > 0.0 ? (p.y > 0.0 ? r.z : r.y) : (p.y > 0.0 ? r.w : r.x);
    vec2 q = abs(p) - b + rr;
    return min(max(q.x, q.y), 0.0) + length(max(q, 0.0)) - rr;
}

float smoothUnion(float a, float b, float k) {
    if (k <= 0.0) {
        return min(a, b);
    }
    float h = max(k - abs(a - b), 0.0) / k;
    return min(a, b) - h * h * k * 0.25;
}

// Union with a circular fillet of radius r: where the two outlines meet they are joined by an
// arc that touches both, so a pill growing out of a wider one gets a plain rounded inner corner.
float roundUnion(float a, float b, float r) {
    vec2 u = max(vec2(r - a, r - b), vec2(0.0));
    return max(r, min(a, b)) - length(u);
}

// vExtra.y > 0: liquid smooth union of that width, < 0: circular fillet of radius -vExtra.y
float shapeDistance(vec2 p) {
    float d = sdRoundBox(p, vShape.xy, vRadius);
    if (vMerge.z > 0.0) {
        float m = sdRoundBox(p - vMerge.xy, vMerge.zw, vec4(vExtra.x));
        d = vExtra.y < 0.0 ? roundUnion(d, m, -vExtra.y) : smoothUnion(d, m, vExtra.y);
    }
    return d;
}

float sdTriangle(vec2 p, vec2 p0, vec2 p1, vec2 p2) {
    vec2 e0 = p1 - p0;
    vec2 e1 = p2 - p1;
    vec2 e2 = p0 - p2;
    vec2 v0 = p - p0;
    vec2 v1 = p - p1;
    vec2 v2 = p - p2;
    vec2 pq0 = v0 - e0 * clamp(dot(v0, e0) / dot(e0, e0), 0.0, 1.0);
    vec2 pq1 = v1 - e1 * clamp(dot(v1, e1) / dot(e1, e1), 0.0, 1.0);
    vec2 pq2 = v2 - e2 * clamp(dot(v2, e2) / dot(e2, e2), 0.0, 1.0);
    float s = sign(e0.x * e2.y - e0.y * e2.x);
    vec2 d = min(min(vec2(dot(pq0, pq0), s * (v0.x * e0.y - v0.y * e0.x)),
                     vec2(dot(pq1, pq1), s * (v1.x * e1.y - v1.y * e1.x))),
                     vec2(dot(pq2, pq2), s * (v2.x * e2.y - v2.y * e2.x)));
    return -sqrt(d.x) * sign(d.y);
}

float erfApprox(float x) {
    float s = sign(x);
    float a = abs(x);
    float t = 1.0 + (0.278393 + (0.230389 + 0.078108 * (a * a)) * a) * a;
    t *= t;
    return s - s / (t * t);
}

vec3 hsv2rgb(vec3 c) {
    vec3 p = abs(fract(c.xxx + vec3(1.0, 2.0 / 3.0, 1.0 / 3.0)) * 6.0 - 3.0);
    return c.z * mix(vec3(1.0), clamp(p - 1.0, 0.0, 1.0), c.y);
}

float clipMask() {
    vec2 c = clamp(min(vScreen - vClip.xy, vClip.zw - vScreen) + 0.5, 0.0, 1.0);
    return c.x * c.y;
}

float coverage(float d) {
    return clamp(0.5 - d, 0.0, 1.0);
}

// Strict liquid glass. Combines a crisp subpixel scene capture (SceneSampler) with the dual Kawase
// blur (BlurSampler): the curved meniscus bends the rim only, dispersion is a hairline, and the
// interior is one calm frosted sheet — no prism caustics, no dome bulge, no cartoon sparkle.
//   vColor      tint (rgb) and tint amount (a)
//   vShape.w    bevel width in px
//   vExtra.z    group alpha, vExtra.w refraction in px
// The Fresnel specular rim is drawn as a second primitive (kind 10) in the theme highlight colour.

vec2 outwardNormal(vec2 p) {
    vec2 n = vec2(shapeDistance(p + vec2(1.0, 0.0)) - shapeDistance(p - vec2(1.0, 0.0)),
                  shapeDistance(p + vec2(0.0, 1.0)) - shapeDistance(p - vec2(0.0, 1.0)));
    return length(n) > 1.0e-4 ? normalize(n) : vec2(0.0, -1.0);
}

vec2 safeUv(vec2 uv) {
    return clamp(uv, vec2(0.001), vec2(0.999));
}

vec4 liquidGlass(vec2 p) {
    float d = shapeDistance(p);
    float cov = coverage(d);
    if (cov <= 0.0) {
        return vec4(0.0);
    }
    vec2 halfSize = max(vShape.xy, vec2(1.0));
    float halfMin = min(halfSize.x, halfSize.y);
    float bevel = clamp(vShape.w, 2.0, halfMin * 0.90);
    vec2 uv = gl_FragCoord.xy * ScreenSize.zw;
    vec2 n = outwardNormal(p);

    // meniscus factor: 0 inside the flat body, 1 right at the glass edge
    float x = clamp(1.0 + d / bevel, 0.0, 1.0);
    float slope = x * x * (2.2 - 1.2 * x);
    float rimCurve = x * x * x;

    // pull outside geometry inward along the curved edge + a whisper of lens magnification inside;
    // kept deliberately flat: strict glass bends the rim only, it does not bulge like a bubble
    vec2 lensPull = n * vExtra.w * (slope * 0.30 + rimCurve * 0.55);
    vec2 mag = -(p / halfSize) * (vExtra.w * 0.05) * (1.0 - x * 0.45);
    vec2 offset = lensPull + mag;
    vec2 shift = vec2(offset.x, -offset.y) * ScreenSize.zw; // framebuffer textures are y up

    // chromatic dispersion along the curved rim (5-tap spectral split), restrained to a hairline
    float disp = (0.05 * slope + 0.15 * rimCurve) * clamp(vExtra.w / 15.0, 0.4, 1.7);
    vec3 sharp;
    if (disp > 0.008) {
        vec2 uvR = safeUv(uv + shift * (1.0 + disp));
        vec2 uvY = safeUv(uv + shift * (1.0 + disp * 0.48));
        vec2 uvG = safeUv(uv + shift);
        vec2 uvC = safeUv(uv + shift * (1.0 - disp * 0.48));
        vec2 uvB = safeUv(uv + shift * (1.0 - disp));
        float r = texture(SceneSampler, uvR).r;
        float y = dot(texture(SceneSampler, uvY).rg, vec2(0.5));
        float g = texture(SceneSampler, uvG).g;
        float c = dot(texture(SceneSampler, uvC).gb, vec2(0.5));
        float b = texture(SceneSampler, uvB).b;
        sharp = vec3(mix(r, y, 0.22), (g * 0.68 + y * 0.16 + c * 0.16), mix(b, c, 0.22));
    } else {
        sharp = texture(SceneSampler, safeUv(uv + shift)).rgb;
    }

    // even, quiet frosting: the pane is mostly one calm blurred sheet, clearer only right at the rim
    vec3 blurred = texture(BlurSampler, safeUv(uv + shift * 0.28)).rgb;
    float frost = mix(0.58, 0.16, pow(x, 1.35));
    vec3 back = mix(sharp, blurred, frost);

    // a touch of vibrance so the blurred world does not go muddy grey — kept neutral and strict
    float luma = dot(back, vec3(0.2126, 0.7152, 0.0722));
    back = clamp(mix(vec3(luma), back, 1.06), 0.0, 1.0);

    // adaptive sky contrast: dark glass deepens slightly over bright skies/clouds while staying clear on rims
    float bgLuma = dot(blurred, vec3(0.2126, 0.7152, 0.0722));
    float tintLuma = dot(vColor.rgb, vec3(0.2126, 0.7152, 0.0722));
    float adaptive = tintLuma < 0.5
            ? smoothstep(0.22, 0.78, bgLuma) * 0.34
            : (1.0 - smoothstep(0.22, 0.78, bgLuma)) * 0.22;
    float tintAmt = clamp(vColor.a + adaptive * (1.0 - x * 0.80), 0.0, 0.72);

    // strict glass: no prismatic caustics, no dome — only a faint neutral lift toward the top edge
    vec2 lightDir = normalize(vec2(-0.56, -0.83));
    float tir = rimCurve * (0.016 + 0.026 * max(dot(n, lightDir), 0.0));
    vec2 uvn = p / halfSize;
    float dome = clamp(1.0 - (uvn.y * 0.5 + 0.5), 0.0, 1.0);
    vec3 tinted = mix(back, vColor.rgb, tintAmt) + vec3(tir + dome * dome * 0.008);

    // delicate dark micro-edge inside the outermost pixel gives physical depth against bright skies
    float lip = smoothstep(-1.3, -0.1, d) * (1.0 - smoothstep(-0.1, 0.4, d));
    tinted *= 1.0 - lip * 0.05;

    return vec4(clamp(tinted, 0.0, 1.0), cov * vExtra.z);
}

// Dual Fresnel specular rim of an iOS liquid glass pane: crisp top-left arc, bright opposite
// caustic bounce, continuous hairline silhouette and soft inner thickness sheen.
float glassRim(vec2 p) {
    float d = shapeDistance(p);
    float bevel = max(vShape.w, 1.0);
    if (d > 0.6 || d < -bevel) {
        return 0.0;
    }
    vec2 n = outwardNormal(p);
    vec2 lightDir = normalize(vec2(-0.56, -0.83));
    float topL = pow(max(dot(n, lightDir), 0.0), 2.4);
    float botR = pow(max(dot(n, -lightDir), 0.0), 3.0);
    float rimLine = smoothstep(1.18, 0.0, -d) * coverage(d);
    float innerBand = pow(clamp(1.0 + d / min(bevel, 10.0), 0.0, 1.0), 3.8) * coverage(d);
    float rim = rimLine * (0.16 + 0.55 * topL + 0.22 * botR)
              + innerBand * (0.07 * topL + 0.03 * botR + 0.01);
    return clamp(rim, 0.0, 1.0);
}

// ---- ClickGui wallpapers (kind 20): cheap value noise, a few octaves at most

float wpHash(vec2 p) {
    p = fract(p * vec2(123.34, 456.21));
    p += dot(p, p + 45.32);
    return fract(p.x * p.y);
}

float wpNoise(vec2 p) {
    vec2 i = floor(p);
    vec2 f = fract(p);
    f = f * f * (3.0 - 2.0 * f);
    float a = wpHash(i);
    float b = wpHash(i + vec2(1.0, 0.0));
    float c = wpHash(i + vec2(0.0, 1.0));
    float d = wpHash(i + vec2(1.0, 1.0));
    return mix(mix(a, b, f.x), mix(c, d, f.x), f.y);
}

float wpFbm(vec2 p) {
    float v = 0.0;
    float a = 0.5;
    for (int i = 0; i < 4; i++) {
        v += a * wpNoise(p);
        p = p * 2.03 + vec2(1.7, 9.2);
        a *= 0.5;
    }
    return v;
}

// northern lights: three curtains with a sharp lower edge and rays fading upward, faint stars behind
vec3 wpAurora(vec2 uv, float t, vec3 a, vec3 b, vec3 base) {
    vec3 col = base + mix(a, b, 0.5) * 0.035 * (1.0 - uv.y);
    for (int i = 0; i < 3; i++) {
        float fi = float(i);
        float x = uv.x * (1.1 + fi * 0.3) + t * (0.025 + fi * 0.01) + fi * 1.7;
        float centre = 0.42 + 0.11 * fi + 0.07 * sin(x * 2.1 + t * 0.13 + fi)
                     + 0.08 * (wpFbm(vec2(x * 1.2, t * 0.04 + fi * 3.0)) - 0.5);
        float d = uv.y - centre;
        float hang = d < 0.0 ? exp(d * (5.0 + fi * 2.0)) : exp(-d * 45.0);
        float rays = 0.45 + 0.55 * wpNoise(vec2(x * 16.0, t * 0.25 + fi * 5.0));
        float k = hang * rays * (0.5 - fi * 0.11);
        vec3 c = mix(a, b, clamp(0.5 + 0.5 * sin(x * 0.8 + fi * 1.3 + t * 0.05), 0.0, 1.0));
        col += c * k;
    }
    vec2 g = uv * 85.0;
    vec2 id = floor(g);
    float h = wpHash(id);
    float star = step(0.984, h) * smoothstep(0.32, 0.0, length(fract(g) - 0.5))
               * (0.55 + 0.45 * sin(t * 1.7 + h * 40.0));
    col += vec3(star) * 0.45 * (1.0 - uv.y * 0.7);
    return col;
}

// liquid metal: a domain-warped height field shaded as banded chrome, tinted by the theme
vec3 wpLiquid(vec2 uv, float t, vec3 a, vec3 b, vec3 base) {
    vec2 q = uv * 1.9;
    float tt = t * 0.09;
    vec2 w = vec2(wpFbm(q + vec2(tt, -tt * 0.7)), wpFbm(q + vec2(5.2 - tt * 0.8, 1.3 + tt)));
    float h = wpFbm(q + 2.2 * w + vec2(tt * 0.5, 0.0));
    float bands = 0.5 + 0.5 * cos(h * 13.0 + tt * 1.5);
    vec3 tint = mix(a, b, smoothstep(0.3, 0.7, w.x));
    vec3 metal = mix(base * 2.5 + vec3(0.03), tint * 0.55 + vec3(0.07), pow(bands, 2.2));
    metal += vec3(0.85, 0.9, 1.0) * pow(bands, 28.0) * 0.55;
    metal += tint * pow(1.0 - bands, 10.0) * 0.12;
    return metal;
}

// drifting particles: three depth layers of soft glowing dots rising slowly
vec3 wpParticles(vec2 uv, float t, vec3 a, vec3 b, vec3 base) {
    vec3 col = base + mix(a, b, uv.x) * 0.045 * (1.0 - uv.y);
    for (int layer = 0; layer < 3; layer++) {
        float fl = float(layer);
        float scale = 6.0 + fl * 5.0;
        vec2 g = uv * scale + vec2(t * 0.015 * (fl + 1.0), t * (0.04 + fl * 0.025));
        vec2 id = floor(g);
        vec2 f = fract(g) - 0.5;
        float h = wpHash(id + fl * 17.0);
        vec2 off = (vec2(wpHash(id + 3.1), wpHash(id + 7.7)) - 0.5) * 0.55;
        off += 0.08 * vec2(sin(t * 0.5 + h * 6.28), cos(t * 0.4 + h * 6.28));
        float d = length(f - off);
        float size = (0.035 + 0.045 * h) / (1.0 + fl * 0.35);
        float core = smoothstep(size, 0.0, d);
        float glow = exp(-d * d / (size * size * 7.0)) * 0.3;
        float tw = 0.6 + 0.4 * sin(t * (0.8 + h * 1.5) + h * 30.0);
        col += mix(a, b, h) * (core + glow) * tw * (0.85 - fl * 0.22) * step(0.4, h);
    }
    return col;
}


// ---- ClickGui burn (kind 23): a sheet of the theme colour is eaten away by a noisy ember front.
// The sheet is drawn over the finished panel; where it has burnt away the panel shows through, so the
// reveal is a real shader effect over every pixel of the content, not a coded fade.
// heat 0..1 turns the scorch line into a live, bright fire line.
vec3 burnFront(vec3 accent, float heat) {
    vec3 hot = mix(accent, vec3(1.0), 0.42);
    vec3 fire = mix(accent, vec3(1.0, 0.95, 0.84), 0.86);
    float luma = dot(accent, vec3(0.2126, 0.7152, 0.0722));
    vec3 dim = mix(accent, accent * (0.55 + 0.45 * luma), 0.6);
    vec3 a = mix(dim, hot, clamp(heat * 2.0, 0.0, 1.0));
    vec3 b = mix(hot, fire, clamp(heat * 2.0 - 1.0, 0.0, 1.0));
    return mix(a, b, smoothstep(0.45, 0.55, heat));
}

// One slice of the burn. u runs from 0 at the leading edge to 1 at the far side; the front is the
// iso-line u = t, bent by two octaves of value noise so it wanders like fire. Returns the colour of
// the sheet and the alpha of the part that is still covered (1 = covered, 0 = burnt away).
vec4 burnSheet(vec2 q, float u, float t, float heat, vec3 accent, vec3 sheet) {
    // two octaves: broad tongues that wander plus a fine grain that breaks the front into embers
    float n = wpFbm(q * 2.9 + vec2(7.3, 2.1)) * 0.68 + wpFbm(q * 8.5 - vec2(1.9, 5.7)) * 0.32;
    float field = u + (n - 0.46) * 0.92;
    // the front sweeps past both ends of the field, so the first pixels go early and the last late
    float front = t * 2.25 - 0.62;
    float delta = field - front;          // > 0: still covered, < 0: already burnt away
    float covered = smoothstep(-0.014, 0.020, delta);
    vec3 glow = burnFront(accent, heat);
    // scorch trail: the sheet just behind the front is blackened before it finally lets go
    float scorch = clamp(1.0 - abs(delta + 0.055) / 0.10, 0.0, 1.0);
    scorch *= clamp(1.0 - abs(delta + 0.055) / 0.10, 0.0, 1.0);
    vec3 rgb = mix(sheet, sheet * 0.26, scorch * 0.85);
    // ember halo ahead of the front (the cover glows before it catches) and the bright core line on it
    float ahead = clamp(delta, 0.0, 1.0);
    float halo = delta > 0.0 ? exp(-ahead * ahead / 0.006) * heat : 0.0;
    float core = exp(-pow(delta + 0.006, 2.0) / 0.00055);
    rgb += glow * (halo * 0.30 + core * (0.35 + 0.85 * heat));
    // sparks: sparse hot cells just ahead of the front, crawling with it as it moves
    vec2 cell = floor(q * 17.0 + vec2(3.7, 9.1));
    float h = wpHash(cell);
    float spark = step(0.94, h) * (1.0 - smoothstep(0.0, 0.10, ahead)) * step(0.001, ahead);
    rgb += mix(glow, vec3(1.0, 0.93, 0.78), 0.45) * spark * (0.4 + 0.9 * heat);
    // the bright parts spill over the burnt side, the already-revealed panel is lit by the passing front
    float spill = exp(-pow(delta + 0.03, 2.0) / 0.004);
    rgb += glow * spill * 0.18 * heat;
    float alpha = max(covered, clamp(core * 0.5 + halo * 0.45 + spark * 0.7 + spill * 0.25, 0.0, 1.0));
    // the last of the sheet goes out completely, so nothing lingers once the burn is done
    alpha *= 1.0 - smoothstep(0.90, 1.0, t);
    return vec4(rgb, clamp(alpha, 0.0, 1.0));
}

void main() {
    int kind = int(vShape.z + 0.5);
    vec2 p = vLocal;
    vec3 rgb = vColor.rgb;
    float alpha = vColor.a;

    if (kind == 0) {
        alpha *= coverage(shapeDistance(p));
    } else if (kind == 1) {
        float w = vShape.w;
        float d = shapeDistance(p);
        alpha *= coverage(abs(d + w * 0.5) - w * 0.5);
    } else if (kind == 2) {
        float sigma = max(vShape.w, 0.5);
        float d = shapeDistance(p);
        alpha *= 0.5 - 0.5 * erfApprox(d / (sigma * 1.41421356));
        if (vExtra.z > 0.5) {
            alpha *= clamp(d + 0.5, 0.0, 1.0);
        }
    } else if (kind == 3) {
        vec3 blurred = texture(BlurSampler, gl_FragCoord.xy * ScreenSize.zw).rgb;
        rgb = mix(blurred, vColor.rgb, vColor.a);
        alpha = coverage(shapeDistance(p)) * vExtra.z;
    } else if (kind == 4) {
        float s = texture(FontSampler, p).r;
        float d = (s - 0.50196) * vShape.w + vExtra.z;
        alpha *= clamp(d + 0.5, 0.0, 1.0);
        if (vExtra.w > 99.5) {
            // soft text glow with gradient (200+: looping cosine wave, 100+: linear)
            // clamp soft band inside the SDF atlas spread and fade cleanly to 0 at quad borders
            bool loop = vExtra.w > 199.5;
            float reqSoft = max(vExtra.w - (loop ? 200.0 : 100.0), 0.4);
            float soft = min(reqSoft, max(vShape.w * 0.42, 0.55));
            float rawT = dot(vScreen - vMerge.xy, vMerge.zw);
            float t = loop ? (0.5 - 0.5 * cos(6.2831853 * rawT)) : clamp(rawT, 0.0, 1.0);
            if (!loop) {
                t = t * t * (3.0 - 2.0 * t);
            }
            rgb = mix(vColor.rgb, vRadius.rgb, t);
            float edgeFade = smoothstep(0.03, 0.28, s);
            float gAlpha = smoothstep(-soft, soft * 0.25, d) * edgeFade;
            alpha = min(vColor.a * gAlpha * (loop ? 1.0 : mix(1.0, vRadius.a, t)), 1.0);
        } else if (vExtra.w > 9.5) {
            // soft text (a glow): keep the falloff strictly inside the glyph SDF margin so no box edge shows
            float reqSoft = max(vExtra.w - 10.0, 0.4);
            float soft = min(reqSoft, max(vShape.w * 0.42, 0.55));
            float edgeFade = smoothstep(0.03, 0.28, s);
            alpha = vColor.a * smoothstep(-soft, soft * 0.25, d) * edgeFade;
        } else if (vExtra.w > 1.5) {
            // looping gradient: one full cosine wave there and back per span, the origin travels with time
            float t = dot(vScreen - vMerge.xy, vMerge.zw);
            rgb = mix(vColor.rgb, vRadius.rgb, 0.5 - 0.5 * cos(6.2831853 * t));
        } else if (vExtra.w > 0.5) {
            // linear gradient: origin in vMerge.xy, direction pre-divided by its squared length in vMerge.zw
            float t = clamp(dot(vScreen - vMerge.xy, vMerge.zw), 0.0, 1.0);
            t = t * t * (3.0 - 2.0 * t);
            rgb = mix(vColor.rgb, vRadius.rgb, t);
            alpha = min(alpha * mix(1.0, vRadius.a, t), 1.0);
        }
    } else if (kind == 5) {
        vec2 uv = clamp(p / (vShape.xy * 2.0) + 0.5, 0.0, 1.0);
        rgb = mix(vec3(1.0), vColor.rgb, uv.x) * (1.0 - uv.y);
        alpha *= coverage(shapeDistance(p));
    } else if (kind == 6) {
        vec2 uv = clamp(p / (vShape.xy * 2.0) + 0.5, 0.0, 1.0);
        rgb = hsv2rgb(vec3(uv.x, 1.0, 1.0));
        alpha *= coverage(shapeDistance(p));
    } else if (kind == 7) {
        vec2 uv = clamp(p / (vShape.xy * 2.0) + 0.5, 0.0, 1.0);
        vec2 cell = floor((p + vShape.xy) / max(vShape.w, 1.0));
        float checker = mod(cell.x + cell.y, 2.0) < 0.5 ? 0.82 : 0.56;
        rgb = mix(vec3(checker), vColor.rgb, uv.x);
        alpha *= coverage(shapeDistance(p));
    } else if (kind == 9) {
        vec4 glass = liquidGlass(p);
        rgb = glass.rgb;
        alpha = glass.a;
    } else if (kind == 10) {
        alpha *= glassRim(p);
    } else if (kind == 11) {
        // pixel art from the GUI atlas: nearest texels with a one-pixel linear seam, crisp at any scale
        vec2 size = vRadius.xy;
        vec2 texel = p * size;
        vec2 seam = floor(texel + 0.5);
        vec2 dudv = max(fwidth(texel), vec2(1.0e-4));
        texel = seam + clamp((texel - seam) / dudv, -0.5, 0.5);
        texel = clamp(texel, vMerge.xy * size + 0.5, vMerge.zw * size - 0.5);
        vec4 t = texture(SpriteSampler, texel / size);
        rgb = t.rgb * vColor.rgb;
        alpha *= t.a;
    } else if (kind == 12) {
        // dashed outline marching clockwise: the dash coordinate is the distance travelled along the
        // box from its top-left corner, picked by the nearest edge (good enough for rounded corners)
        float w = vShape.w;
        float d = shapeDistance(p);
        alpha *= coverage(abs(d + w * 0.5) - w * 0.5);
        vec2 b = vShape.xy;
        vec2 q = p / max(b, vec2(1.0));
        float s;
        if (abs(q.y) * b.y - b.y > abs(q.x) * b.x - b.x) {
            s = q.y < 0.0 ? p.x + b.x : 2.0 * b.x + 2.0 * b.y + (b.x - p.x);
        } else {
            s = q.x > 0.0 ? 2.0 * b.x + (p.y + b.y) : 4.0 * b.x + 2.0 * b.y + (b.y - p.y);
        }
        float period = max(vExtra.w, 2.0);
        float t = fract((s - vExtra.z) / period);
        alpha *= smoothstep(0.0, 0.08, t) * (1.0 - smoothstep(0.5, 0.58, t));
    } else if (kind == 13) {
        // cover art: the whole texture stretched over the box, clipped to the rounded shape
        vec2 uv = clamp(p / (vShape.xy * 2.0) + 0.5, 0.0, 1.0);
        rgb = texture(ArtSampler, uv).rgb * vColor.rgb;
        alpha *= coverage(shapeDistance(p));
    } else if (kind == 22) {
        // a texture region (uv rect in vMerge) over the box, clipped to the rounded corners;
        // vShape.w / vExtra.z texture size, vExtra.w > 0.5 keeps pixel art crisp
        vec2 f = clamp(p / (vShape.xy * 2.0) + 0.5, 0.0, 1.0);
        vec2 uv = mix(vMerge.xy, vMerge.zw, f);
        if (vExtra.w > 0.5) {
            vec2 size = vec2(vShape.w, vExtra.z);
            vec2 texel = uv * size;
            vec2 seam = floor(texel + 0.5);
            vec2 dudv = max(fwidth(texel), vec2(1.0e-4));
            texel = seam + clamp((texel - seam) / dudv, -0.5, 0.5);
            uv = texel / size;
        }
        vec4 t = texture(ArtSampler, uv);
        rgb = t.rgb * vColor.rgb;
        alpha *= t.a * coverage(sdRoundBox(p, vShape.xy, vRadius));
    } else if (kind == 14) {
        // the vanilla vignette (misc/vignette.png, fitted within 4%): black with a radial falloff, so a
        // plain alpha blend gives the same darkening as the multiplicative original
        vec2 uv = p / max(vShape.xy, vec2(1.0));
        float t = max(length(uv) - 0.1, 0.0) / 0.9;
        alpha *= clamp(0.3862 * t * t, 0.0, 1.0);
    } else if (kind == 15) {
        // wavy stroke: a sine along the box whose amplitude eases in and out at both ends; round caps.
        // vShape.w line width, vExtra.z phase in px, vExtra.w wavelength in px
        float hw = vShape.w * 0.5;
        float bx = max(vShape.x - hw, 0.0);
        float k = 6.2831853 / max(vExtra.w, 1.0);
        float amp = max(vShape.y - hw - 0.5, 0.0);
        float px = clamp(p.x, -bx, bx);
        float edge = min(px + bx, bx - px);
        float ease = smoothstep(0.0, vExtra.w * 0.6, edge);
        float a = amp * ease;
        float y = a * sin(k * (px + vShape.x) - vExtra.z * k);
        float slope = a * k * cos(k * (px + vShape.x) - vExtra.z * k);
        vec2 q = vec2(p.x - px, (p.y - y) / sqrt(1.0 + slope * slope));
        alpha *= coverage(length(q) - hw);
    } else if (kind == 16) {
        // haze: domain-warped fbm mist drifting between two colours. The warp makes the banks
        // curl and stretch like real fog instead of sliding sine bands; density follows the same
        // field, so thick banks also take more of the light, and a faint sheen leaks through the
        // thin patches from the top-left. vExtra.z time, vExtra.w second colour as 0xRRGGBB.
        float d = shapeDistance(p);
        float c2 = vExtra.w;
        vec3 second = vec3(floor(c2 / 65536.0), mod(floor(c2 / 256.0), 256.0), mod(c2, 256.0)) / 255.0;
        vec2 uv = p / max(vShape.xy, vec2(1.0));
        float t = vExtra.z;
        vec2 q = uv * 1.45 + vec2(t * 0.020, -t * 0.012);
        vec2 warp = vec2(wpFbm(q + vec2(0.0, t * 0.007)),
                         wpFbm(q + vec2(5.2, 1.3) - vec2(t * 0.005, 0.0)));
        float n = wpFbm(q + 1.9 * (warp - 0.5) + vec2(-t * 0.015, t * 0.009));
        float banks = smoothstep(0.20, 0.80, n);
        rgb = mix(vColor.rgb, second, banks);
        float sheen = pow(clamp(0.55 - 0.28 * (uv.x + uv.y), 0.0, 1.0), 2.0) * 0.12 * (1.0 - banks);
        rgb += sheen;
        float density = 0.42 + 0.58 * smoothstep(0.12, 0.88, n);
        alpha *= coverage(d) * density;
    } else if (kind == 17) {
        // gradient fill. vShape.w mode: 0 vertical (own color at the top), 1 horizontal (own color at the
        // left), 2 horizontal fading out toward both ends. vExtra.z end alpha (relative), vExtra.w end rgb
        float d = shapeDistance(p);
        float c2 = vExtra.w;
        vec3 second = vec3(floor(c2 / 65536.0), mod(floor(c2 / 256.0), 256.0), mod(c2, 256.0)) / 255.0;
        vec2 uv = p / max(vShape.xy, vec2(1.0));
        float mode = vShape.w;
        if (mode > 4.5) {
            // 5: a soft diagonal band of light at vExtra.z (0 top-left corner .. 1 bottom-right), slightly
            // brighter in its middle and with long, gentle shoulders so it never reads as a stripe
            float t = (uv.x + uv.y) * 0.25 + 0.5;
            float x = (t - vExtra.z) / 0.16;
            alpha *= exp(-x * x) * 0.8 + exp(-x * x * 0.16) * 0.2;
        } else if (mode > 1.5 && mode < 2.5) {
            float t = abs(uv.x);
            rgb = mix(vColor.rgb, second, t);
            alpha *= 1.0 - smoothstep(0.15, 1.0, t);
        } else {
            // 3 and 4: vertical / horizontal with the own color at the far end (a start that is fully clear)
            bool horizontal = (mode > 0.5 && mode < 1.5) || mode > 3.5;
            float t = clamp((horizontal ? uv.x : uv.y) * 0.5 + 0.5, 0.0, 1.0);
            if (mode > 2.5) {
                t = 1.0 - t;
            }
            rgb = mix(vColor.rgb, second, t);
            alpha = min(alpha * mix(1.0, vExtra.z, t), 1.0);
        }
        alpha *= coverage(d);
    } else if (kind == 18) {
        // line segment with round caps: endpoints relative to the quad center in vMerge, half width in vShape.w
        vec2 a = vMerge.xy;
        vec2 ba = vMerge.zw - a;
        vec2 pa = p - a;
        float h = clamp(dot(pa, ba) / max(dot(ba, ba), 1.0e-4), 0.0, 1.0);
        alpha *= coverage(length(pa - ba * h) - vShape.w);
    } else if (kind == 19) {
        // arc stroke around the quad center, round caps. vRadius: radius, start angle, sweep (clockwise on
        // screen, radians); vShape.w half width
        float r = vRadius.x;
        float from = vRadius.y;
        float sweep = vRadius.z;
        float ang = atan(p.y, p.x);
        float rel = mod(ang - from, 6.2831853);
        float d;
        if (rel <= sweep) {
            d = abs(length(p) - r) - vShape.w;
        } else {
            vec2 e0 = r * vec2(cos(from), sin(from));
            vec2 e1 = r * vec2(cos(from + sweep), sin(from + sweep));
            d = min(length(p - e0), length(p - e1)) - vShape.w;
        }
        alpha *= coverage(d);
    } else if (kind == 20) {
        // live ClickGui wallpaper. vShape.w mode (1 aurora, 2 liquid metal, 3 particles), vExtra.z time in
        // seconds, vExtra.w second colour as 0xRRGGBB. uv: x 0..aspect, y 0..1 from the top
        float c2 = vExtra.w;
        vec3 second = vec3(floor(c2 / 65536.0), mod(floor(c2 / 256.0), 256.0), mod(c2, 256.0)) / 255.0;
        vec2 uv = (p + vShape.xy) / max(vShape.y * 2.0, 1.0);
        float t = vExtra.z;
        int mode = int(vShape.w + 0.5);
        vec3 base = vec3(0.016, 0.021, 0.028);
        vec3 col;
        if (mode == 2) {
            col = wpLiquid(uv, t, vColor.rgb, second, base);
        } else if (mode == 3) {
            col = wpParticles(uv, t, vColor.rgb, second, base);
        } else {
            col = wpAurora(uv, t, vColor.rgb, second, base);
        }
        vec2 cuv = p / max(vShape.xy, vec2(1.0));
        col *= 1.0 - 0.32 * dot(cuv, cuv) * 0.5;
        // a little dither against banding in the dark gradients
        col += (wpHash(vScreen) - 0.5) / 255.0;
        rgb = col;
    } else if (kind == 23) {
        // ClickGui burn sheet: a cover of the theme colour is burnt away by a noisy ember front, so the
        // finished panel underneath is revealed through the shader, not by a coded fade.
        // Attributes: vShape.w direction (0 left to right, 1 right to left, 2 top to bottom,
        // 3 bottom to top, 4 radial out of the centre); vRadius the corner radii; vMerge.rgb the
        // accent colour; vExtra.x progress 0..1 (0 covered, 1 gone); vExtra.y heat 0..1; vColor the sheet.
        vec2 q = p / max(vShape.xy, vec2(1.0));
        float dir = vShape.w;
        vec3 accent = vMerge.rgb;
        vec4 result;
        if (dir > 3.5) {
            result = burnSheet(q, 1.0 - length(q) * 0.72, vExtra.x, vExtra.y, accent, vColor.rgb);
        } else if (dir > 2.5) {
            result = burnSheet(q, 0.5 - q.y * 0.5, vExtra.x, vExtra.y, accent, vColor.rgb);
        } else if (dir > 1.5) {
            result = burnSheet(q, 0.5 + q.y * 0.5, vExtra.x, vExtra.y, accent, vColor.rgb);
        } else if (dir > 0.5) {
            result = burnSheet(q, 0.5 - q.x * 0.5, vExtra.x, vExtra.y, accent, vColor.rgb);
        } else {
            result = burnSheet(q, 0.5 + q.x * 0.5, vExtra.x, vExtra.y, accent, vColor.rgb);
        }
        rgb = result.rgb;
        alpha = result.a * coverage(sdRoundBox(p, vShape.xy, vRadius)) * vColor.a * clipMask();
        if (alpha <= 0.002) {
            discard;
        }
        fragColor = vec4(rgb, alpha);
        return;
    } else if (kind == 8) {    } else if (kind == 8) {    } else if (kind == 8) {
        float r = vRadius.x;
        vec2 b = vShape.xy - vec2(r * 1.6);
        float d = sdTriangle(p, vec2(b.x, -b.y), vec2(b.x, b.y), vec2(-b.x, b.y)) - r;
        alpha *= coverage(d);
    }

    alpha *= clipMask();
    if (alpha <= 0.002) {
        discard;
    }
    fragColor = vec4(rgb, alpha);
}
