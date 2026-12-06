#version 330

// Aquamarine UI uber-shader. Every primitive is a quad; the kind (Shape.z)
// selects how the fragment is evaluated. Geometry is described analytically
// (signed distance fields), so edges stay sharp at any scale.

layout(std140) uniform AquaFrame {
    mat4 ProjMat;
    vec4 ScreenSize;
    vec4 FrameParams;
};

uniform sampler2D FontSampler;
uniform sampler2D BlurSampler;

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

float shapeDistance(vec2 p) {
    float d = sdRoundBox(p, vShape.xy, vRadius);
    if (vMerge.z > 0.0) {
        float m = sdRoundBox(p - vMerge.xy, vMerge.zw, vec4(vExtra.x));
        d = smoothUnion(d, m, vExtra.y);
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
