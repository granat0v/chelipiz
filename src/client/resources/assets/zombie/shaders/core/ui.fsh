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

// Liquid glass. The backdrop (already blurred by the Kawase chain) is sampled with a lens offset
// inside a bevel band along the edge only: the interior stays flat, so long pills get no seam.
// The bevel height is a circular profile; its slope pulls the content just outside the edge into
// the rim, like light bending through a thick rounded pane.
//   vColor      tint (rgb) and tint amount (a)
//   vShape.w    bevel width in px
//   vExtra.z    group alpha, vExtra.w refraction in px
// The specular rim is a second primitive (kind 10) so its color can come from the theme.

vec2 outwardNormal(vec2 p) {
    vec2 n = vec2(shapeDistance(p + vec2(1.0, 0.0)) - shapeDistance(p - vec2(1.0, 0.0)),
                  shapeDistance(p + vec2(0.0, 1.0)) - shapeDistance(p - vec2(0.0, 1.0)));
    return length(n) > 1.0e-4 ? normalize(n) : vec2(0.0, -1.0);
}

vec4 liquidGlass(vec2 p) {
    float d = shapeDistance(p);
    float cov = coverage(d);
    if (cov <= 0.0) {
        return vec4(0.0);
    }
    float bevel = max(vShape.w, 1.0);
    vec2 uv = gl_FragCoord.xy * ScreenSize.zw;
    vec3 back;
    if (d < -bevel) {
        back = texture(BlurSampler, uv).rgb;      // flat interior: no lens work at all
    } else {
        vec2 n = outwardNormal(p);
        float x = clamp(1.0 + d / bevel, 0.0, 0.985);  // 0 where the bevel starts, 1 at the edge
        float lens = 1.0 - sqrt(1.0 - x * x);           // circular bevel profile
        vec2 offset = n * vExtra.w * lens;              // local space, y down
        vec2 shift = vec2(offset.x, -offset.y) * ScreenSize.zw;   // framebuffer textures are y up
        float disperse = lens * 0.07;
        // chromatic split only where the lens bends, spread along the normal
        back.r = texture(BlurSampler, uv + shift * (1.0 + disperse)).r;
        back.g = texture(BlurSampler, uv + shift).g;
        back.b = texture(BlurSampler, uv + shift * (1.0 - disperse)).b;
    }
    float luma = dot(back, vec3(0.2126, 0.7152, 0.0722));
    back = clamp(mix(vec3(luma), back, 1.12), 0.0, 1.0);
    return vec4(mix(back, vColor.rgb, vColor.a), cov * vExtra.z);
}

// Specular rim of a glass pane: a thin line along the edge, strongest where the edge faces the
// light from the top left, a weaker counter-light on the opposite side and a soft sheen over the bevel.
float glassRim(vec2 p) {
    float d = shapeDistance(p);
    float bevel = max(vShape.w, 1.0);
    if (d > 0.5 || d < -bevel) {
        return 0.0;
    }
    vec2 n = outwardNormal(p);
    float facing = dot(n, normalize(vec2(-0.55, -0.85)));
    float band = clamp(1.0 - (-d) / 1.4, 0.0, 1.0) * coverage(d);
    float rim = band * (0.3 + 0.7 * max(facing, 0.0) + 0.4 * max(-facing, 0.0));
    float x = clamp(1.0 + d / bevel, 0.0, 1.0);
    float sheen = x * x * x * 0.22 * max(facing, 0.0);
    return clamp(rim + sheen, 0.0, 1.0);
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

// smooth polynomial min so neighboring edge waves merge seamlessly around all four corners
float waveSmin(float a, float b, float k) {
    float h = max(k - abs(a - b), 0.0) / k;
    return min(a, b) - h * h * k * 0.25;
}

// filled, luminous neon ocean waves hugging all four borders of the viewport (top, bottom, left, right).
// three overlapping translucent strata with smooth organic crests and soft volumetric outer bloom —
// no sharp laser lines, no corner seams, deep velvety obsidian center.
vec3 wpNeonWaves(vec2 uv, float aspect, float t, vec3 a, vec3 b, vec3 base) {
    float nx = uv.x / max(aspect, 0.01);
    float ny = uv.y;
    float ar = max(aspect, 0.01);
    float pxL = nx * ar;
    float pxR = (1.0 - nx) * ar;
    float pxT = ny;
    float pxB = 1.0 - ny;

    vec3 col = base + vec3(0.005, 0.009, 0.013) * (1.0 - ny);
    vec3 cMint = a;
    vec3 cCyan = mix(b, vec3(0.07, 0.68, 0.88), 0.55);

    // Gentle corner tide pull keeps waves flowing flush right into the four corners
    float cL = exp(-pxL * 2.8);
    float cR = exp(-pxR * 2.8);
    float cT = exp(-pxT * 2.8);
    float cB = exp(-pxB * 2.8);
    float corner = (cL + cR) * (cT + cB);

    // 3 distinct overlapping filled translucent wave strata anchored to all 4 edges
    for (int i = 0; i < 3; i++) {
        float fi = float(i);
        float bd  = (0.126 - fi * 0.036) + corner * (0.044 - fi * 0.012);
        float amp = 0.052 - fi * 0.011;
        float spd = 0.55 + fi * 0.16;
        float ph  = fi * 2.35;

        float wL = bd + amp * (0.65 * sin(ny * (4.4 + fi * 1.5) - t * spd + ph)
                             + 0.35 * sin(ny * (8.8 - fi * 0.8) + t * spd * 0.62 + ph * 1.4));
        float wR = bd + amp * (0.65 * sin(ny * (4.7 + fi * 1.3) + t * spd * 0.92 + ph + 1.8)
                             + 0.35 * cos(ny * (8.2 + fi * 0.9) - t * spd * 0.58 + ph * 1.1));
        float wT = bd * 0.72 + amp * 0.76 * (0.65 * sin(nx * ar * (3.6 + fi * 1.1) + t * spd * 0.86 + ph + 2.4)
                                           + 0.35 * cos(nx * ar * (6.8 - fi * 0.6) - t * spd * 0.54 + ph));
        float wB = bd * 0.78 + amp * 0.82 * (0.65 * sin(nx * ar * (3.9 + fi * 1.2) - t * spd * 0.96 + ph + 0.9)
                                           + 0.35 * sin(nx * ar * (7.4 + fi * 0.8) + t * spd * 0.60 + ph * 1.9));

        float sd = waveSmin(waveSmin(pxL - wL, pxR - wR, 0.10), waveSmin(pxT - wT, pxB - wB, 0.10), 0.10);
        float hueGrad = 0.5 + 0.5 * sin((nx * 2.1 - ny * 1.7) * 1.9 + t * 0.28 + fi * 1.7);
        vec3 hue = mix(cMint, cCyan, hueGrad);

        // Soft atmospheric bloom radiating inward from the wave silhouette onto the dark obsidian canvas
        float msd = max(sd, 0.0);
        float bloom = exp(-msd * (14.5 - fi * 2.0)) * (0.21 + fi * 0.05)
                    + exp(-msd * 4.8) * (0.095 - fi * 0.015);
        col += hue * bloom;

        // Filled translucent liquid wave body extending seamlessly to the viewport border
        float mask = smoothstep(0.0055, -0.0045, sd);
        float inner = clamp(-sd / max(bd * 0.85, 0.01), 0.0, 1.0);
        float sub = exp(-inner * 4.2);
        float deep = mix(0.42, 0.96, pow(inner, 0.75));
        vec3 waveColor = hue * ((0.13 + fi * 0.08) * deep + (0.25 + fi * 0.14) * sub)
                       + vec3(0.82, 1.0, 0.95) * ((0.10 + fi * 0.06) * exp(-inner * 16.0));
        col = mix(col, waveColor, mask * (0.74 + fi * 0.10));
    }

    // Gentle highlight compression keeps neon rich and velvety (never clipping white)
    col = col / (1.0 + col * 0.20);
    return col;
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
        if (vExtra.w > 1.5) {
            // looping gradient: one full cosine wave there and back per span, the origin travels with time
            float t = dot(vScreen - vMerge.xy, vMerge.zw);
            rgb = mix(vColor.rgb, vRadius.rgb, 0.5 - 0.5 * cos(6.2831853 * t));
        } else if (vExtra.w > 9.5) {
            // soft text (a glow): the distance field ramped over a wider band instead of a crisp edge
            float soft = max(vExtra.w - 10.0, 0.5);
            alpha = vColor.a * smoothstep(-soft, soft * 0.35, d);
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
        // haze: the fill drifts between two colors in soft slow blobs, with a faint sheen along the top.
        // vExtra.z time, vExtra.w second color as 0xRRGGBB
        float d = shapeDistance(p);
        float c2 = vExtra.w;
        vec3 second = vec3(floor(c2 / 65536.0), mod(floor(c2 / 256.0), 256.0), mod(c2, 256.0)) / 255.0;
        vec2 uv = p / max(vShape.xy, vec2(1.0));
        float t = vExtra.z;
        float n = 0.5 + 0.25 * sin(uv.x * 2.3 + t * 0.9 + sin(uv.y * 1.7 - t * 0.6))
                      + 0.25 * sin(uv.x * -1.4 + uv.y * 1.9 - t * 0.7);
        rgb = mix(vColor.rgb, second, smoothstep(0.15, 0.85, n));
        float sheen = (1.0 - smoothstep(-1.0, 0.0, uv.y)) * 0.12;
        rgb += sheen;
        alpha *= coverage(d);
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
        } else if (mode == 4) {
            float aspect = vShape.x / max(vShape.y, 1.0);
            col = wpNeonWaves(uv, aspect, t, vColor.rgb, second, vec3(0.020, 0.026, 0.029));
        } else {
            col = wpAurora(uv, t, vColor.rgb, second, base);
        }
        vec2 cuv = p / max(vShape.xy, vec2(1.0));
        col *= 1.0 - (mode == 4 ? 0.06 : 0.32) * dot(cuv, cuv) * 0.5;
        // a little dither against banding in the dark gradients
        col += (wpHash(vScreen) - 0.5) / 255.0;
        rgb = col;
    } else if (kind == 8) {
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
