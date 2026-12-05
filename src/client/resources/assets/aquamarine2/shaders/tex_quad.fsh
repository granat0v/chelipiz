#version 330 core

in vec2 vUV;
in vec4 vColor;
in vec2 vExtra;
in vec2 vPosPx;

uniform sampler2D uTex;

out vec4 fragColor;

vec3 hsbToRgb(vec3 c) {
    vec3 rgb = clamp(abs(mod(c.x * 6.0 + vec3(0.0, 4.0, 2.0), 6.0) - 3.0) - 1.0, 0.0, 1.0);
    rgb = rgb * rgb * (3.0 - 2.0 * rgb);
    return c.z * mix(vec3(1.0), rgb, c.y);
}

void main() {
    int mode = int(vExtra.x + 0.5);
    if (mode == 0) {
        // Mode 0: R8 Oversampled Subpixel Font Atlas
        float cov = texture(uTex, vUV).r;
        // Subtle gamma curve so light-on-dark and dark-on-light strokes look balanced
        float alpha = pow(cov, vExtra.y > 0.01 ? vExtra.y : 0.92) * vColor.a;
        if (alpha <= 0.002) discard;
        fragColor = vec4(vColor.rgb, alpha);
    } else if (mode == 1) {
        // Mode 1: RGBA8 Anti-Aliased Sprite / Logo / Icon
        vec4 texel = texture(uTex, vUV);
        float outA = texel.a * vColor.a;
        if (outA <= 0.002) discard;
        fragColor = vec4(texel.rgb * vColor.rgb, outA);
    } else if (mode == 2) {
        // Mode 2: Analytical HSB Saturation-Brightness Field (vExtra.y = hue [0..1])
        float sat = clamp(vUV.x, 0.0, 1.0);
        float bri = clamp(1.0 - vUV.y, 0.0, 1.0);
        vec3 rgb = hsbToRgb(vec3(vExtra.y, sat, bri));
        fragColor = vec4(rgb, vColor.a);
    } else if (mode == 3) {
        // Mode 3: Analytical Horizontal Hue Spectrum Bar
        vec3 rgb = hsbToRgb(vec3(clamp(vUV.x, 0.0, 1.0), 0.92, 0.96));
        fragColor = vec4(rgb, vColor.a);
    } else {
        // Mode 4: Analytical Alpha Checkerboard + Color Ramp Bar
        vec2 cell = floor(vPosPx / 4.0);
        float checker = mod(cell.x + cell.y, 2.0);
        vec3 bg = mix(vec3(0.16), vec3(0.26), checker);
        vec3 col = mix(bg, vColor.rgb, clamp(vUV.x, 0.0, 1.0));
        fragColor = vec4(col, vColor.a);
    }
}
