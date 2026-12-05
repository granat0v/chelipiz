package aquamarine.aquamarine2.client.render;

public final class Shaders {
    public static final String VERT_2D = """
        #version 150
        in vec2 aPos;
        in vec2 aUV;
        in vec4 aColor;
        uniform mat4 uProj;
        uniform mat4 uModel;
        out vec2 vUV;
        out vec4 vColor;
        out vec2 vPos;
        void main() {
            vec4 world = uModel * vec4(aPos, 0.0, 1.0);
            vPos = world.xy;
            vUV = aUV;
            vColor = aColor;
            gl_Position = uProj * world;
        }
        """;

    // Per-corner radius order: r.x = top-right, r.y = bottom-right, r.z = top-left, r.w = bottom-left
    public static final String FRAG_ROUND_RECT = """
        #version 150
        in vec2 vUV;
        in vec4 vColor;
        in vec2 vPos;
        uniform vec2 uCenter;
        uniform vec2 uHalfSize;
        uniform vec4 uRadius;
        uniform float uSoftness;
        uniform float uBorderWidth;
        uniform vec4 uBorderColor;
        out vec4 fragColor;

        float sdRoundBox(vec2 p, vec2 b, vec4 r) {
            r.xy = (p.x > 0.0) ? r.xy : r.zw;
            r.x  = (p.y > 0.0) ? r.y  : r.x;
            vec2 q = abs(p) - b + r.x;
            return min(max(q.x, q.y), 0.0) + length(max(q, 0.0)) - r.x;
        }

        void main() {
            float d = sdRoundBox(vPos - uCenter, uHalfSize, uRadius);
            float aa = max(uSoftness, 0.65);
            float fillAlpha = 1.0 - smoothstep(-aa, aa, d);
            vec4 col = vec4(vColor.rgb, vColor.a * fillAlpha);

            if (uBorderWidth > 0.01) {
                float bd = abs(d + uBorderWidth * 0.5) - uBorderWidth * 0.5;
                float bAlpha = 1.0 - smoothstep(-0.65, 0.65, bd);
                float outMask = 1.0 - smoothstep(-0.5, 0.75, d);
                bAlpha *= outMask;
                col = mix(col, vec4(uBorderColor.rgb, uBorderColor.a), bAlpha * uBorderColor.a);
                col.a = max(vColor.a * fillAlpha, uBorderColor.a * bAlpha);
            }
            if (col.a <= 0.002) discard;
            fragColor = col;
        }
        """;

    // Fixed analytical soft box shadow (smooth Gaussian-like falloff, cutouts interior if needed, normal alpha blend)
    public static final String FRAG_SHADOW = """
        #version 150
        in vec4 vColor;
        in vec2 vPos;
        uniform vec2 uCenter;
        uniform vec2 uHalfSize;
        uniform float uRadius;
        uniform float uSoftness;
        uniform float uSpread;
        uniform vec2 uCutCenter;
        uniform vec2 uCutHalf;
        uniform float uCutRadius;
        out vec4 fragColor;

        float sdBoxR(vec2 p, vec2 b, float r) {
            vec2 q = abs(p) - b + r;
            return min(max(q.x, q.y), 0.0) + length(max(q, 0.0)) - r;
        }

        void main() {
            float sigma = max(uSoftness, 1.5);
            float d = sdBoxR(vPos - uCenter, uHalfSize + vec2(uSpread), uRadius + max(0.0, uSpread));
            // Smooth analytical Gaussian-style falloff from rounded box edge
            float t = max(d + sigma * 0.35, 0.0) / sigma;
            float shadowA = exp(-t * t * 1.45) * (1.0 - smoothstep(sigma * 1.85, sigma * 2.35, d));

            // Keep shadow softly attenuated right under semi-transparent glass so panel stays clean & readable
            float cutD = sdBoxR(vPos - uCutCenter, uCutHalf, uCutRadius);
            float outsideMask = smoothstep(-2.0, 1.2, cutD);
            shadowA *= mix(0.28, 1.0, outsideMask);

            float finalA = vColor.a * shadowA;
            if (finalA <= 0.002) discard;
            fragColor = vec4(vColor.rgb, finalA);
        }
        """;

    public static final String FRAG_GLOW = """
        #version 150
        in vec4 vColor;
        in vec2 vPos;
        uniform vec2 uCenter;
        uniform vec2 uHalfSize;
        uniform float uRadius;
        uniform float uGlowRadius;
        out vec4 fragColor;

        float sdRoundBox(vec2 p, vec2 b, float r) {
            vec2 q = abs(p) - b + r;
            return min(max(q.x, q.y), 0.0) + length(max(q, 0.0)) - r;
        }

        void main() {
            float d = sdRoundBox(vPos - uCenter, uHalfSize, uRadius);
            float gr = max(uGlowRadius, 1.0);
            float x = max(d, 0.0) / gr;
            float a = exp(-x * x * 2.35) * (1.0 - smoothstep(gr * 0.85, gr * 1.25, d));
            // Subtle rim boost right at boundary, softened inside
            float innerFade = smoothstep(-gr * 0.65, 0.5, d);
            a *= mix(0.35, 1.0, innerFade);
            if (a * vColor.a <= 0.002) discard;
            fragColor = vec4(vColor.rgb, vColor.a * a);
        }
        """;

    // Multi-layered Neon Wave Filaments inside panels/menus — ZERO background fill, clipped to rounded rect
    public static final String FRAG_NEON = """
        #version 150
        in vec2 vUV;
        in vec2 vPos;
        uniform float uTime;
        uniform vec4 uColorA;
        uniform vec4 uColorB;
        uniform float uIntensity;
        uniform int uWaves;
        uniform vec2 uCenter;
        uniform vec2 uHalfSize;
        uniform float uRadius;
        out vec4 fragColor;

        float sdBoxR(vec2 p, vec2 b, float r) {
            vec2 q = abs(p) - b + r;
            return min(max(q.x, q.y), 0.0) + length(max(q, 0.0)) - r;
        }

        void main() {
            float boxD = sdBoxR(vPos - uCenter, uHalfSize, uRadius);
            float clipMask = 1.0 - smoothstep(-1.8, -0.3, boxD);
            if (clipMask <= 0.002) discard;

            vec2 uv = vUV;
            float aspect = max(uHalfSize.x / max(uHalfSize.y, 1.0), 0.5);
            vec3 accum = vec3(0.0);
            float alpha = 0.0;

            int count = clamp(uWaves, 1, 4);
            for (int i = 0; i < 4; i++) {
                if (i >= count) break;
                float fi = float(i);
                float phase = uTime * (0.65 + fi * 0.24) + fi * 1.85;

                // Layered multi-harmonic wave trajectory (no fill — pure thin luminous ribbon + soft aura)
                float w1 = sin(uv.x * (3.6 + fi * 0.85) + phase) * 0.13;
                float w2 = cos(uv.x * (7.2 - fi * 0.7) - phase * 1.32) * 0.048;
                float w3 = sin(uv.x * 11.5 + phase * 0.75 + fi) * 0.018;
                float centerLine = 0.52 + (fi - float(count - 1) * 0.5) * 0.11;
                float yWave = centerLine + w1 + w2 + w3;

                float distPx = abs(uv.y - yWave) * (uHalfSize.y * 2.0);
                // Crisp 1.1px neon filament core + delicate secondary harmonic echo + soft atmospheric halo
                float core = smoothstep(1.65, 0.15, distPx);
                float echoDist = abs((uv.y - yWave) * (uHalfSize.y * 2.0) - sin(uv.x * 5.0 + phase) * 2.8);
                float echo = smoothstep(1.3, 0.1, echoDist) * 0.38;
                float aura = exp(-distPx * 0.19) * 0.22;

                // Traveling energy pulse along the ribbon so it feels alive without glaring
                float pulse = 0.68 + 0.32 * sin(uv.x * 4.5 - uTime * 1.9 + fi * 2.1);
                float mixT = clamp(uv.x * 0.75 + 0.25 * sin(phase * 0.6 + uv.x * 2.4), 0.0, 1.0);
                vec3 col = mix(uColorA.rgb, uColorB.rgb, mixT);
                // Subtle specular highlight solely on the thin filament core
                col = mix(col, vec3(1.0), core * 0.28);

                float contrib = (core * 0.88 + echo + aura) * pulse;
                accum += col * contrib;
                alpha += contrib * 0.72;
            }

            // Smooth horizontal & vertical edge vignette so filaments never clip abruptly
            float edgeFade = smoothstep(0.0, 0.10, uv.x) * smoothstep(1.0, 0.90, uv.x)
                           * smoothstep(0.0, 0.08, uv.y) * smoothstep(1.0, 0.92, uv.y);

            alpha = clamp(alpha * uIntensity * edgeFade * clipMask, 0.0, 0.85);
            if (alpha <= 0.002) discard;
            vec3 finalRgb = accum / max(alpha * 1.35, 0.35);
            fragColor = vec4(clamp(finalRgb, 0.0, 1.0), alpha);
        }
        """;

    // Traveling Neon Wave Outline around panels/menus — ZERO interior fill
    public static final String FRAG_NEON_BORDER = """
        #version 150
        in vec2 vPos;
        uniform float uTime;
        uniform vec2 uCenter;
        uniform vec2 uHalfSize;
        uniform float uRadius;
        uniform float uThickness;
        uniform float uIntensity;
        uniform vec4 uColorA;
        uniform vec4 uColorB;
        out vec4 fragColor;

        float sdBoxR(vec2 p, vec2 b, float r) {
            vec2 q = abs(p) - b + r;
            return min(max(q.x, q.y), 0.0) + length(max(q, 0.0)) - r;
        }

        void main() {
            vec2 rel = vPos - uCenter;
            float d = sdBoxR(rel, uHalfSize, uRadius);
            float halfT = max(uThickness * 0.5, 0.55);
            float ringD = abs(d + halfT) - halfT;

            // Crisp outline + whisper-soft outer aura, zero interior fill
            float lineMask = 1.0 - smoothstep(-0.55, 0.65, ringD);
            float softRim = exp(-abs(d + halfT) * 0.42) * 0.24 * smoothstep(-5.0, 0.0, d);
            float mask = max(lineMask, softRim);
            if (mask <= 0.003) discard;

            float ang = atan(rel.y / max(uHalfSize.y, 1.0), rel.x / max(uHalfSize.x, 1.0));
            float wave1 = 0.5 + 0.5 * sin(ang * 2.0 - uTime * 1.45);
            float wave2 = 0.5 + 0.5 * cos(ang * 3.0 + uTime * 0.95);
            float energy = mix(0.28, 1.0, pow(wave1, 1.6) * 0.75 + wave2 * 0.25);

            vec3 col = mix(uColorA.rgb, uColorB.rgb, wave2);
            col = mix(col, vec3(1.0), lineMask * pow(wave1, 4.0) * 0.22);

            float outA = clamp(mask * energy * uIntensity, 0.0, 0.92);
            if (outA <= 0.002) discard;
            fragColor = vec4(col, outA);
        }
        """;

    public static final String FRAG_BLUR = """
        #version 150
        in vec2 vUV;
        uniform sampler2D uTex;
        uniform vec2 uDir;
        uniform float uRadius;
        out vec4 fragColor;

        void main() {
            vec4 sum = texture(uTex, vUV) * 0.2270270270;
            vec2 off1 = uDir * (1.3846153846 * uRadius);
            vec2 off2 = uDir * (3.2307692308 * uRadius);
            sum += texture(uTex, vUV + off1) * 0.3162162162;
            sum += texture(uTex, vUV - off1) * 0.3162162162;
            sum += texture(uTex, vUV + off2) * 0.0702702703;
            sum += texture(uTex, vUV - off2) * 0.0702702703;
            fragColor = vec4(sum.rgb, 1.0);
        }
        """;

    // Samples blurred scene FBO clipped cleanly to a rounded rectangle in screen space
    public static final String FRAG_BLUR_RECT = """
        #version 150
        in vec4 vColor;
        in vec2 vPos;
        uniform sampler2D uTex;
        uniform vec2 uScreen;
        uniform vec2 uCenter;
        uniform vec2 uHalfSize;
        uniform float uRadius;
        out vec4 fragColor;

        float sdBoxR(vec2 p, vec2 b, float r) {
            vec2 q = abs(p) - b + r;
            return min(max(q.x, q.y), 0.0) + length(max(q, 0.0)) - r;
        }

        void main() {
            float d = sdBoxR(vPos - uCenter, uHalfSize, uRadius);
            float mask = 1.0 - smoothstep(-0.7, 0.7, d);
            if (mask * vColor.a <= 0.002) discard;
            // OpenGL FBO texture has v=0 at bottom, screen GUI has y=0 at top
            vec2 uv = vec2(vPos.x / uScreen.x, 1.0 - (vPos.y / uScreen.y));
            vec3 blurred = texture(uTex, clamp(uv, 0.001, 0.999)).rgb;
            fragColor = vec4(blurred, vColor.a * mask);
        }
        """;

    public static final String FRAG_FONT = """
        #version 150
        in vec2 vUV;
        in vec4 vColor;
        uniform sampler2D uTex;
        out vec4 fragColor;
        void main() {
            vec4 texel = texture(uTex, vUV);
            float a = texel.a * vColor.a;
            if (a <= 0.004) discard;
            fragColor = vec4(vColor.rgb * texel.rgb, a);
        }
        """;

    public static final String FRAG_SOLID = """
        #version 150
        in vec4 vColor;
        out vec4 fragColor;
        void main() {
            if (vColor.a <= 0.002) discard;
            fragColor = vColor;
        }
        """;

    private static Shader roundRect;
    private static Shader shadow;
    private static Shader glow;
    private static Shader neon;
    private static Shader neonBorder;
    private static Shader blur;
    private static Shader blurRect;
    private static Shader font;
    private static Shader solid;
    private static boolean initialized;

    public static void init() {
        if (initialized) return;
        roundRect = new Shader(VERT_2D, FRAG_ROUND_RECT);
        shadow = new Shader(VERT_2D, FRAG_SHADOW);
        glow = new Shader(VERT_2D, FRAG_GLOW);
        neon = new Shader(VERT_2D, FRAG_NEON);
        neonBorder = new Shader(VERT_2D, FRAG_NEON_BORDER);
        blur = new Shader(VERT_2D, FRAG_BLUR);
        blurRect = new Shader(VERT_2D, FRAG_BLUR_RECT);
        font = new Shader(VERT_2D, FRAG_FONT);
        solid = new Shader(VERT_2D, FRAG_SOLID);
        initialized = true;
    }

    public static Shader roundRect() { init(); return roundRect; }
    public static Shader shadow() { init(); return shadow; }
    public static Shader glow() { init(); return glow; }
    public static Shader neon() { init(); return neon; }
    public static Shader neonBorder() { init(); return neonBorder; }
    public static Shader blur() { init(); return blur; }
    public static Shader blurRect() { init(); return blurRect; }
    public static Shader font() { init(); return font; }
    public static Shader solid() { init(); return solid; }
}
